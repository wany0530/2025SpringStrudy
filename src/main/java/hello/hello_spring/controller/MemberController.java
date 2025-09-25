package hello.hello_spring.controller;

import hello.hello_spring.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class MemberController
{
    private final MemberService memberService;

    @Autowired //MemberService를 스프링이 스프링 컨테이너에 있는 MemberService를 가져다가 연결을 시켜준다.
    public MemberController(MemberService memberService)
    {
        this.memberService = memberService;
    }
}
