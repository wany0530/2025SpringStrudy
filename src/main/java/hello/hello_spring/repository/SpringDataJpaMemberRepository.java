package hello.hello_spring.repository;

import hello.hello_spring.domain.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * 스프링 데이터 JPA 강의
 *
 *
 */
// 스프링 데이터 JPA가 JPA 리파지토리를 받고 있으면 구현체를 자동으로 만들어주고, 스프링빈을 자동으로 등록해준다.
public interface SpringDataJpaMemberRepository extends JpaRepository<Member, Long>, MemberRepository
{
    // select m from Member m where m.name = ?
    //
    @Override
    Optional<Member> findByName(String name);
}
