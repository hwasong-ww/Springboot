package com.example.ex8888;

import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Example {
    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/sample")
    public String sample(Model model) {
        return "sample";
    }
}
