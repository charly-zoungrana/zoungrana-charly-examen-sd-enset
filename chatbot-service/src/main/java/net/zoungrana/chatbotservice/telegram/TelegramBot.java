package net.zoungrana.chatbotservice.telegram;

import jakarta.annotation.PostConstruct;
import net.zoungrana.chatbotservice.ai.BankingAssistant;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.api.methods.ActionType;
import org.telegram.telegrambots.meta.api.methods.send.SendChatAction;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

@Component
@ConditionalOnProperty(name = "telegram.enabled", havingValue = "true", matchIfMissing = true)
public class TelegramBot extends TelegramLongPollingBot {
    private static final Logger LOGGER = LoggerFactory.getLogger(TelegramBot.class);
    private static final int TELEGRAM_MESSAGE_LIMIT = 4000;

    private final BankingAssistant assistant;

    @Value("${telegram.token:}")
    private String token;

    @Value("${telegram.bot-username:enset_bank_assistant_bot}")
    private String botUsername;

    public TelegramBot(BankingAssistant assistant) {
        this.assistant = assistant;
    }

    @PostConstruct
    public void register() {
        if (token == null || token.isBlank()) {
            throw new IllegalStateException("TELEGRAM_TOKEN est requis lorsque telegram.enabled=true.");
        }
        try {
            new TelegramBotsApi(DefaultBotSession.class).registerBot(this);
            LOGGER.info("Bot Telegram enregistré.");
        } catch (TelegramApiException exception) {
            throw new IllegalStateException("Impossible d'enregistrer le bot Telegram ("
                    + exception.getClass().getSimpleName() + ").");
        }
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update == null || !update.hasMessage() || !update.getMessage().hasText()) {
            return;
        }

        long chatId = update.getMessage().getChatId();
        String text = update.getMessage().getText().trim();
        Long senderId = update.getMessage().getFrom() == null
                ? chatId
                : update.getMessage().getFrom().getId();
        String conversationId = "telegram:" + chatId + ":" + senderId;

        try {
            if ("/start".equalsIgnoreCase(text)) {
                sendText(chatId, "Bonjour ! Je peux répondre aux questions sur les bénéficiaires et les virements. "
                        + "Essaie par exemple : « Liste mes virements ».");
                return;
            }
            if ("/reset".equalsIgnoreCase(text)) {
                assistant.clearConversation(conversationId);
                sendText(chatId, "La conversation a été réinitialisée.");
                return;
            }

            SendChatAction typing = new SendChatAction();
            typing.setChatId(Long.toString(chatId));
            typing.setAction(ActionType.TYPING);
            execute(typing);

            sendText(chatId, assistant.answer(conversationId, text));
        } catch (Exception exception) {
            LOGGER.warn("Échec du traitement Telegram pour le chat {} ({}).",
                    chatId, exception.getClass().getSimpleName());
            try {
                sendText(chatId, "Je rencontre un problème temporaire. Réessaie dans un instant.");
            } catch (TelegramApiException sendException) {
                LOGGER.warn("Impossible d'envoyer le message d'erreur Telegram pour le chat {} ({}).",
                        chatId, sendException.getClass().getSimpleName());
            }
        }
    }

    @Override
    public String getBotUsername() {
        return botUsername;
    }

    @Override
    public String getBotToken() {
        return token;
    }

    private void sendText(long chatId, String text) throws TelegramApiException {
        String remaining = text;
        while (remaining.length() > TELEGRAM_MESSAGE_LIMIT) {
            int splitAt = remaining.lastIndexOf('\n', TELEGRAM_MESSAGE_LIMIT);
            if (splitAt < TELEGRAM_MESSAGE_LIMIT / 2) {
                splitAt = TELEGRAM_MESSAGE_LIMIT;
            }
            execute(new SendMessage(Long.toString(chatId), remaining.substring(0, splitAt)));
            remaining = remaining.substring(splitAt).stripLeading();
        }
        if (!remaining.isBlank()) {
            execute(new SendMessage(Long.toString(chatId), remaining));
        }
    }
}
