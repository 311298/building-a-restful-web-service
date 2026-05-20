package com.example.restservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.atomic.AtomicLong;

// combination of @Controller and @ResponseBody
@RestController
public class GreetingController {

    private final String template = "hello %s";
    private final AtomicLong counter = new AtomicLong();


    //@RequestMapping(method=GET) can also the it instead of @GetMapping
    @GetMapping("/greeting")
    public Greeting greeting(
            // @RequestParam ?name="name"
            @RequestParam(defaultValue = "world") String name
    ) {
        return new Greeting(
                counter.incrementAndGet(),
                template.formatted(name)
        );
    }
}
