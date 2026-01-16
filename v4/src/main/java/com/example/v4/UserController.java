package com.example.v4;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class UserController {

    @GetMapping("/join")
    public String join() {
        return "join완료";
    }
}
