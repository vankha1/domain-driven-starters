package org.kha.vo.application.service.event.impl;

import org.kha.vo.application.service.event.EventAppService;
import org.kha.vo.domain.service.HiDomainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EventAppServiceImpl implements EventAppService {

    // Call domain service
    @Autowired
    private HiDomainService hiDomainService;

    @Override
    public String sayHello(String name) {
        return hiDomainService.sayHiTo(name);
    }

}
