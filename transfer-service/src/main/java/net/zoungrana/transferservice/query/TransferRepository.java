package net.zoungrana.transferservice.query;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TransferRepository extends JpaRepository<TransferProjection, String> {
}
