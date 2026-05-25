package org.capitec.fraudruleenginespringboot.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.capitec.fraudruleenginespringboot.domain.FraudFlag;
import org.capitec.fraudruleenginespringboot.repository.FraudFlagRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class FraudService {

    private final FraudFlagRepository fraudFlagRepository;

    public List<FraudFlag> getFlagsByCustomer(String customerId) {
        return fraudFlagRepository.findByTransactionCustomerId(customerId);
    }

    public Page<FraudFlag> getAllFlags(Pageable pageable) {
        return fraudFlagRepository.findAll(pageable);
    }

    public Map<String, Long> getFraudSummary() {
        Map<String, Long> summary = new HashMap<>();
        List<Object[]> results = fraudFlagRepository.countFlagsByRule();
        for (Object[] row : results) {
            summary.put((String) row[0], (Long) row[1]);
        }
        return summary;
    }
}