package com.example.methodexecutiontimeannotation;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/fast-api")
    @MethodExecutionTime
    public String fastApi() {
        return "fast-api";
    }

    @GetMapping("/slow-api")
    @MethodExecutionTime
    public  String slowApi() throws InterruptedException {
        Thread.sleep(3000);
        return "slow-api";
    }
}
