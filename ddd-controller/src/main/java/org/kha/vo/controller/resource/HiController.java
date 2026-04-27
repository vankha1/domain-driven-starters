package org.kha.vo.controller.resource;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import org.kha.vo.application.service.event.EventAppService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/hello")
public class HiController {

    @Autowired
    private EventAppService eventAppService;

    @Autowired
    private RestTemplate restTemplate;
    
    @GetMapping("/world")
    @RateLimiter(name="backendA", fallbackMethod = "helloFallback")
    public String hello() {
        return eventAppService.sayHello("Application Service");
    }

    public String helloFallback(Exception e) {
        return "Hi fallback";
    }

    @GetMapping("/circuit/breaker")
    @CircuitBreaker(name="checkRandom", fallbackMethod = "circuitBreakerFallback")
    public String circuitBreaker() {
        String url = "https://fakestoreapi.com/products/1";
        return restTemplate.getForObject(url, String.class);
    }

    public String circuitBreakerFallback(Exception e) {
        return "Circuit breaker fallback";
    }
}
