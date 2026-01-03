package com.example.webflux.test.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.time.Duration;

@RestController
@RequestMapping("api/stream")
public class SSEController {
    @GetMapping(path = "/webflux", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> getMessages() {
        return Flux.just("Hello", "World", "Good Morning", "We will meet again")
                .delayElements(Duration.ofSeconds(2));
    }
}
