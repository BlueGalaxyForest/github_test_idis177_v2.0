package com.example.hello;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * HelloWorld 接口，访问 http://localhost:8080/hello 返回问候信息。
 */
@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello World! Spring Boot 2.x on Java 8.";
    }
}
