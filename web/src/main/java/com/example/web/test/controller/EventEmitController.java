package com.example.web.test.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

@RestController
@RequestMapping("/api/stream")
public class EventEmitController {

    @GetMapping(path="/web")
    public SseEmitter getMessage(){
        SseEmitter ssemit = new SseEmitter();
        Executors.newSingleThreadExecutor().submit(() -> {
            try {
                ssemit.send("Hello");
                Thread.sleep(1000);
                ssemit.send("World");
                Thread.sleep(2000);
                ssemit.send("Good Morning");
                Thread.sleep(2000);
                ssemit.send("We will meet again");
                ssemit.complete();
            } catch (Exception e) {
                ssemit.completeWithError(e);
            }
        });
        return ssemit;
    }
}
