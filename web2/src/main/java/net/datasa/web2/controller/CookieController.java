package net.datasa.web2.controller;


import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

// [쿠키] 브라우저에 값을 저장하고, 읽고, 삭제하기
@Slf4j // log 객체 자동 생성
@Controller // 요청을 처리하는 컨트롤러
@RequestMapping("/ck") // 이 클래스의 모든 경로 앞에 /ck가 붙음
public class CookieController {

    //쿠키 저장
    // res : 브라우저로 보낼 응답 객체. 여기에 쿠키를 담아 보냄
    @GetMapping("/cookie1")
    public String cookie1(HttpServletResponse res){
        // 생성 - new Cookie(이름, 값). 값은 문자열만 가능
        Cookie a = new Cookie("name", "Kim");
        Cookie b = new Cookie("age", "10");

        // 수명 - 초 단위: 60초*60분*24시간*3일 = 3일
        a.setMaxAge(60*60*24*3);
        b.setMaxAge(60*60*24*3);

        // 사용 경로 (사이트 전체)
        a.setPath("/");
        b.setPath("/");

        // 보내기 - 응답의 Set-Cookie 헤더로 나가고 브라우저가 저장함
        res.addCookie(a);
        res.addCookie(b);

        return "redirect:/";
    }

    //쿠키 읽기
    // @CookieValue : 요청에 담겨 온 쿠키 값을 변수에 넣어 줌
    // name은 쿠키 이름, defaultValue는 쿠키가 없을 때 쓸 값
    @GetMapping("/cookie2")
    public String cookie2(
            @CookieValue(name="name", defaultValue = "")String s,
            @CookieValue(name = "age", defaultValue = "") int n
    ){
        log.debug("name:{}",s); // 결과는 콘솔에서 확인
        log.debug("age:{}",n);
        return "redirect:/";
    }

    //쿠키 삭제
    // 삭제 명령이 따로 없어서, 이름과 경로가 같은 쿠키를 수명 0으로 다시 보냄
    @GetMapping("/cookie3")
    public String cookie3(HttpServletResponse res){
        // 생성
        Cookie a = new Cookie("name", "Kim");
        Cookie b = new Cookie("age", "10");

        // 수명 - 0초라서 브라우저가 바로 지움
        a.setMaxAge(0);
        b.setMaxAge(0);

        // 사용 경로 (사이트 전체) - 저장할 때와 경로가 같아야 지워짐
        a.setPath("/");
        b.setPath("/");

        // 보내기
        res.addCookie(a);
        res.addCookie(b);
        return "redirect:/";
    }
}
