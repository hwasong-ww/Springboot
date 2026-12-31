package net.datasa.hr.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

// HTML 예제 화면
@Controller
// 이 클래스의 모든 주소 앞에 /html 가 붙음
@RequestMapping("/html")
public class HtmlController {

    // 텍스트 관련 태그: templates/html/text.html
    @GetMapping("/text")
    public String text() {
        return "html/text";
    }

    // 테이블 관련 태그: templates/html/table.html
    @GetMapping("/table")
    public String table() {
        return "html/table";
    }

    // 이미지와 링크: templates/html/link.html
    @GetMapping("/link")
    public String link() {
        return "html/link";
    }

    // Form 태그: templates/html/from.html
    @GetMapping("/from")
    public String from() {
        return "html/from";
    }

    // 회원가입폼 예제: templates/html/from2.html
    @GetMapping("/from2")
    public String from2() {
        return "html/from2";
    }

    // 자기소개: templates/html/test.html
    @GetMapping("/test")
    public String test() {
        return "html/test";
    }

    // from.html의 전송 버튼(post)을 눌렀을 때 실행, 값은 아직 받지 않고 화면만 보여 줌
    @PostMapping("/test")
    public String testPost() {
        return "html/test";
    }
}
