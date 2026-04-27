package org.kha.vo.domain.service.impl;

import org.kha.vo.domain.repository.HiDomainRepository;
import org.kha.vo.domain.service.HiDomainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HiDomainServiceImpl implements HiDomainService {

    @Autowired
    private HiDomainRepository hiDomainRepository;

    @Override
    public String sayHiTo(String who) {
        return hiDomainRepository.sayHi(who);
    }
}
