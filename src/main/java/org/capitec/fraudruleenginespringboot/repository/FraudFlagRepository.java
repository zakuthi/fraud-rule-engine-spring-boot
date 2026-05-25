package org.capitec.fraudruleenginespringboot.repository;

import org.capitec.fraudruleenginespringboot.domain.FraudFlag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface FraudFlagRepository extends JpaRepository<FraudFlag, UUID> {

    List<FraudFlag> findByTransactionCustomerId(String customerId);

    Page<FraudFlag> findAll(Pageable pageable);

    @Query("SELECT f.ruleName, COUNT(f) FROM FraudFlag f GROUP BY f.ruleName")
    List<Object[]> countFlagsByRule();
}