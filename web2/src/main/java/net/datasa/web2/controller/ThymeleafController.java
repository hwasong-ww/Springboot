package net.datasa.web2.controller;

import org.springframework.ui.Model;
import net.datasa.web2.dto.Person;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/th")
/**
 * 타임리프테스트
 */
public class ThymeleafController {
    @GetMapping("thymeleaf1")
    public String th1(Model model) {

        String a= "문지열";
        int b = 123;
        Person c= new Person("aaa","111","김철수",
                "010-1111-8888");
        String d="<h1>HTML TEG</h1>";
        String e="https://www.google.com";
        model.addAttribute("str",a);
        model.addAttribute("number",b);
        model.addAttribute("person",c);
        model.addAttribute("tag",d);
        model.addAttribute("url",e);
        return "thView/th1";
    }

    @GetMapping("thymeleaf2")
    public String th2() {


        return "thView/th2";
    }
}
