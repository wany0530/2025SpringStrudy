package hello.hello_spring.service;

import hello.hello_spring.domain.Member;
import hello.hello_spring.repository.MemberRepository;
import hello.hello_spring.repository.MemoryMemberRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.*;

class MemberServiceTest
{
    MemberService memberService;
    MemoryMemberRepository memberRepository;

    @BeforeEach
    public void beforeEach()
    {
        memberRepository = new MemoryMemberRepository();
        memberService = new MemberService(memberRepository);
    }

    @AfterEach
    public void storeClear()
    {
        memberRepository.clearStore();
    }

    @Test
    void join()
    {
        // given : 무언가가 주어졌는데
        Member member = new Member();
        member.setName("spring200");

        // when : 이걸로 실행했을때.
        Long saveId = memberService.join(member);

        // then : 결과가 이게 나와야해.
        Member findMember = memberService.findOne(saveId).get();
        assertThat(member.getName()).isEqualTo(findMember.getName());
    }

    @Test
    public void validDuplicateMember()
    {
        //given
        Member member1 = new Member();
        member1.setName("spring");

        Member member2 = new Member();
        member2.setName("spring");

        //when
        memberService.join(member1);
        //assertThrows 메소드는 명시한 에러가 터져야해 << 하는 메소드로 해당 Exception이 안터지면 실패로 간주한다.
        assertThrows(IllegalStateException.class, () -> memberService.join(member2));

//        try
//        {
//            memberService.join(member2);
//        }
//        catch (IllegalStateException e)
//        {
//            assertThat(e.getMessage()).isEqualTo("이미 존재하는 회원입니다.12123");
//        }

        //then

    }

    @Test
    void findMembers()
    {
    }

    @Test
    void findOne()
    {
    }
}