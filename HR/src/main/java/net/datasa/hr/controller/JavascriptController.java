package net.datasa.hr.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

// JavaScript 예제 화면
@Controller
// 이 클래스의 모든 주소 앞에 /javascript 가 붙음
@RequestMapping("/javascript")
public class JavascriptController {

    // JavaScript 실행: templates/javascript/jatest1.html
    @GetMapping("/jatest1")
    public String jatest1() {
        return "javascript/jatest1";
    }

    // 변수, 함수, 연산자: templates/javascript/jstest2.html
    @GetMapping("/jstest2")
    public String jstest2() {
        return "javascript/jstest2";
    }

    // 전역변수, 배열, 범용객체: templates/javascript/jstest3.html
    @GetMapping("/jstest3")
    public String jstest3() {
        return "javascript/jstest3";
    }

    // 반복문 스트링 읽기 예제: templates/javascript/jstestex.html
    @GetMapping("/jstestex")
    public String jstestex() {
        return "javascript/jstestex";
    }

    // 브라우저 객체 모델: templates/javascript/jstest4.html
    @GetMapping("/jstest4")
    public String jstest4() {
        return "javascript/jstest4";
    }

    // 폼 유효성 검사: templates/javascript/jstest5.html
    @GetMapping("/jstest5")
    public String jstest5() {
        return "javascript/jstest5";
    }

    // 계산기 ver1: templates/javascript/clacex.html
    @GetMapping("/clacex")
    public String clacex() {
        return "javascript/clacex";
    }

    // 웹 스토리지: templates/javascript/jstest6.html
    @GetMapping("/jstest6")
    public String jstest6() {
        return "javascript/jstest6";
    }
}
