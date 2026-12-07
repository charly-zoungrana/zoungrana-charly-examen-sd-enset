package net.zoungrana.beneficiaryservice.query;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BeneficiaryRepository extends JpaRepository<BeneficiaryProjection, String> {
}
