package hello.hello_spring.repository;

import hello.hello_spring.domain.Member;
//import org.junit.jupiter.api.Assertions;
//import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

public class MemoryMemberRepositoryTest
{
    MemoryMemberRepository repository = new MemoryMemberRepository();

//    @AfterEach는 메소드가 끝날때마다 실행시켜주는 메소드.
    @AfterEach
    public void afterEach()
    {
        repository.clearStore();
    }

    @Test
    public void save()
    {
        Member member = new Member();
        member.setName("spring");

        repository.save(member);
        Member result = repository.findById(member.getId()).get();
//        같은지 비교.
//        System.out.println("result = " + (result == member));

//        방법 1.
//        org.junit.jupiter의 방식
//        Assertions.assertEquals(result, null);

//        방법 2.
//        org.assertj.core의 방식
        assertThat(result).isEqualTo(member);
    }

    @Test
    public void findByName()
    {
        Member member1 = new Member();
        member1.setName("spring1");
        repository.save(member1);

        Member member2 = new Member();
        member2.setName("spring2");
        repository.save(member2);


        Member result = repository.findByName("spring1").get();
//        Member result = repository.findByName("spring2").get();

//        spring1 일 때 정상, spring2 일 때 오류
        assertThat(result).isEqualTo(member1);
    }

    @Test
    public void findAll()
    {
        Member member1 = new Member();
        member1.setName("spring1");
        repository.save(member1);

        Member member2 = new Member();
        member2.setName("spring2");
        repository.save(member2);

        List<Member> result = repository.findAll();

//        assertThat(result.size()).isEqualTo(2);
        assertThat(result).hasSize(2);
    }
}
