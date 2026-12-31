package net.datasa.web2.controller;

import lombok.extern.slf4j.Slf4j;
import net.datasa.web2.dto.Person;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

//Log과니를 위한 기능, log객체 생성
@Slf4j
@Controller
public class LombokController {

    @GetMapping("/lombok")
    public String LombokTest(){
        Person a = new Person();
        a.setId("aaa");
        Person b = new Person("bbb","123","김철수","01022222222");
        System.out.println(a);
        System.out.println(b);
        return "redirect:/";
    }

    @GetMapping("logger")
    public String logTest(){
        log.error("error로 출력한 문자열"); //심각한거
        log.warn("warn로 출력한 문자열"); //문제가 될만한거
        log.info("info로 출력한 문자열"); //정상적 실행이지만 기록하고싶을때
        log.debug("debug로 출력한 문자열"); // 테스트용으로 찍는거 서버에는 올리지 않음
        log.trace("trace로 출력한 문자열"); //아주 상세한 것

        String data = "변수 값";
        log.debug("data변수 값: {}", data);

        return "redirect:/";
    }

}
