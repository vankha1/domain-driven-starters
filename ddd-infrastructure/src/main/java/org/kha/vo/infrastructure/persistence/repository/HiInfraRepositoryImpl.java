package org.kha.vo.infrastructure.persistence.repository;

import org.kha.vo.domain.repository.HiDomainRepository;
import org.springframework.stereotype.Service;

@Service
public class HiInfraRepositoryImpl implements HiDomainRepository {
    @Override
    public String sayHi(String s) {
        return "Hi infrastructure";
    }
}
