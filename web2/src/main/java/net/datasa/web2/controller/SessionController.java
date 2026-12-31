package net.datasa.web2.controller;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.Mapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

// [세션] 로그인 상태를 서버의 HttpSession에 저장해서 유지하기
@Controller // 요청을 처리하는 컨트롤러
@Slf4j // log 객체 자동 생성
@RequestMapping("/ss") // 이 클래스의 모든 경로 앞에 /ss가 붙음
public class SessionController {

    //로그인 폼으로 이동
    @GetMapping("/login")
    public String logintest(){
        return "ssView/login"; // templates/ssView/login.html 화면 열기

    }
    //f로그인 처리
    // id, pw : 폼의 input name과 이름이 같으면 값이 자동으로 들어옴
    // ss : 현재 접속한 사용자의 세션. 스프링이 넣어 줌
    @PostMapping ("/login")
    public String login( String id,
                         String pw,
                         HttpSession ss){
        // null 검사를 먼저 해야 id.equals()에서 NullPointerException이 안 남
        // && 는 왼쪽이 false면 오른쪽을 실행하지 않음 (단락 평가)
        if(id != null &&pw != null &&id.equals("abc")
                &&pw.equals("123")){
            ss.setAttribute("loginID",id); // 로그인 성공: 세션에 "loginID"라는 이름으로 저장
        }
        return "redirect:/"; // 세션 값은 Model과 달리 redirect해도 유지됨
    }

    //로그아웃
    @GetMapping("/logout")
    public String logout(HttpSession ss){
        ss.removeAttribute("loginID"); // 세션에서 로그인 정보만 삭제
        return "redirect:/";
    }

    // 로그인한 사람만 들어갈 수 있는 페이지
    @GetMapping("/test")
    public String test(HttpSession ss){
        // getAttribute()는 Object를 돌려주므로 String으로 형변환. 없으면 null
        String id = (String) ss.getAttribute("loginID");

        if(id == null){ // 로그인하지 않은 상태
            return "redirect:login"; // 현재 경로 기준이라 /ss/login으로 이동
        }
        else{ // 로그인한 상태
            return "ssView/test"; // templates/ssView/test.html 화면 열기
        }
    }

}
