package net.zoungrana.chatbotservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "telegram.enabled=false",
        "spring.ai.mcp.client.enabled=false",
        "spring.ai.openai.api-key=test-key"
})
class ChatbotServiceApplicationTests {

    @Test
    void contextLoads() {
    }

}
