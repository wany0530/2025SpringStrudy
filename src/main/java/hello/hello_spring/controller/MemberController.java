package hello.hello_spring.controller;

import hello.hello_spring.domain.Member;
import hello.hello_spring.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

/**
 * DI(Dependency injection) 방법 3가지.
 *
 * 1. 생성자에 @Autowired
 *
 * 2. 필드에 @Autowired
 *    굳이 쓰지않는 방법. 왜냐하면 바꿀수있는 방법이 없다.
 *    스프링 뜰때만 넣어주고 중간에 바꿔치기 할 수가 없다.
 *
 * 3. setter 주입
 *    단점 : 누군가가 멤버 컨트롤을 호출했을 때 이게 public으로 열려 있어야된다.
 *    그러니까 set멤버 서비스를 중간에 바꿔치기를 할 이유가 없거든요.
 *    만약 바꿀일이 없다고 했을 때, public으로 노출되기 때문에.
 *    중간에 잘못바꾸면 문제가 생긴다.
 *
 *    요즘 권장하는 방법은 생성자를 통해서 주입한다.
 *    사실 무조건 생성자로 하는게 맞다. 보통 실무에서 바꿔야한다면 서버를 내리고 고치는방식으로 이루어진다.
 */

@Controller
public class MemberController
{
//    방법1
    private final MemberService memberService;
//
    @Autowired //MemberService를 스프링이 스프링 컨테이너에 있는 MemberService를 가져다가 연결을 시켜준다.
    public MemberController(MemberService memberService)
    {
        this.memberService = memberService;
    };

//    방법2
//    @Autowired private MemberService memberService;

//    방법3
//    private MemberService memberService;
//
//    @Autowired
//    public void setMemberService(MemberService memberService)
//    {
//        this.memberService = memberService;
//    }

    @GetMapping("/members/new")
    public String createForm()
    {
        return "members/createMemberForm";
    };

    @PostMapping("/members/new")
    public String create(MemberForm form)
    {
        Member member = new Member();
        member.setName(form.getName());

        memberService.join(member);

        return "redirect:/";
    };

    @GetMapping("/members")
    public String list(Model model)
    {
        List<Member> members = memberService.findMembers();
        model.addAttribute("members", members);

        return "members/memberList";
    };
}
