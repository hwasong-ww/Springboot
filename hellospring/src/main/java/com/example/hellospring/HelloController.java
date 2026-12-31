package com.example.hellospring;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
 @Controller
public class HelloController {
     @GetMapping("/")
     public String index() {
         return "index";
     }
     @GetMapping("/test")
     public String test(Model model) {
         model.addAttribute("name", "홍길동");
         return "test";
     }

 }
