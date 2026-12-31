package net.datasa.hr.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

// CSS 예제 화면
@Controller
// 이 클래스의 모든 주소 앞에 /css 가 붙음
@RequestMapping("/css")
public class CssController {

    // CSS 기본: templates/css/cssbasic.html
    @GetMapping("/cssbasic")
    public String cssbasic() {
        return "css/cssbasic";
    }

    // CSS 선택자 연습: templates/css/csstest2.html
    @GetMapping("/csstest2")
    public String csstest2() {
        return "css/csstest2";
    }

    // 부트스트랩 연습: templates/css/css3.html
    @GetMapping("/css3")
    public String css3() {
        return "css/css3";
    }

    // CSS 다양한 속성들: templates/css/css2.html
    @GetMapping("/css2")
    public String css2() {
        return "css/css2";
    }
}
