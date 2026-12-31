package net.datasa.web2.controller;

import lombok.extern.slf4j.Slf4j;
import net.datasa.web2.dto.Person;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.SecureRandom;
/**
 * HTTP요청과
 */
@Controller
@RequestMapping("/param")
@Slf4j
public class ParamController {
    //입력폼 
    @GetMapping("/test1")
    public String test1() {
        return "paramView/test1"; //templat밑에 있는 이름
    }

    @GetMapping("/test2")
    public String test2() {
        return "parmaView/test2";
    }

    /**
     * 메서드를 먼저 정의하고 주석을 달면 편함
     * @param id 가입폼으로부터 전달된 회원아이디
     * @param password 비밓번호
     * @param name 회원 이름
     * @param phone 회원 전화 번호
     * @return 이동할 경로
     */
    @GetMapping("/input1")
    public String input1(
           @RequestParam (name = "id", defaultValue = "") String id,
           @RequestParam (name = "password", defaultValue = "") String password,
           @RequestParam (name = "name", defaultValue = "") String name,
           @RequestParam (name = "phone", defaultValue = "") String phone) {
        log.debug("ID:{},PW:{},NAME:{},PHONE:{}", id, password, name, phone);
        return "redirect:/";

    }

    @GetMapping("/input2")
    public String input2(Person p){

        log.debug("전달된 값: {}",p);
        return "redirect:/";
    }

    // [모델] 컨트롤러의 값을 Model에 담아 화면으로 넘기기
    // GET /param/model 요청을 처리. Model은 스프링이 만들어서 넣어 줌
    // addAttribute("화면에서 쓸 이름", 값)
    @GetMapping("/model")
    public String model(Model model) {
        String str = "<marquee>abcd</marquee>"; // HTML 태그가 든 문자열
        int num = 100; // 숫자
        // 객체: Person의 @AllArgsConstructor가 만든 생성자 사용 (id, password, name, phone 순서)
        Person person = new Person("abc",
                "123","김철수","010");

        // 앞의 "str"은 화면에서 ${str}로 꺼낼 이름, 뒤의 str은 위에서 만든 변수
        model.addAttribute("str",str);
        model.addAttribute("num",num);
        model.addAttribute("person",person);
       // model.addAttribute("list", list);


        // 뷰 이름 반환 -> templates/paramView/model.html
        // redirect:/ 로 하면 새 요청이 되어 Model에 담은 값이 사라짐
        return "paramView/model";
    }


}

