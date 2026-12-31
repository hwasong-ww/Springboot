package net.datasa.hr.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

// 첫 화면
@Controller
public class HomeController {

    // 첫 화면: templates/index.html
    @GetMapping("/")
    public String index() {
        return "index";
    }
}
