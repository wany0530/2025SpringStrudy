package hello.hello_spring.service;

import hello.hello_spring.domain.Member;
import hello.hello_spring.repository.MemberRepository;
import hello.hello_spring.repository.MemoryMemberRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Commit;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedList;
import java.util.List;
import java.util.TreeMap;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest //@SpringBootTest는 스프링 컨테이너와 테스트를 함께 실행한다.
@Transactional
// @Transaction은 테스트 시작 전에 트랜잭션(insert, update, delete 여러 연산을 하나의 단위로 묶어 처리하는 것을 말합)을 먼저 실행하고
// 테스트가 끝나면 롤백해준다. 이렇게 하면 DB에 데이터가 남지 않으므로 다음 테스트에 영향을 주지 않는다.
class MemberServiceIntegrationTest
{
    //보통 Test할때는 필드 주입으로 하는경우가 많다. 왜냐하면 테스트할 대상이 명확하니 바뀌거나 할 필요없기 때문에.
    @Autowired MemberService memberService;
    @Autowired MemberRepository memberRepository;

    @Test
    @Commit
    void join()
    {
        // given : 무언가가 주어졌는데
        Member member = new Member();
        member.setName("spring100");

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