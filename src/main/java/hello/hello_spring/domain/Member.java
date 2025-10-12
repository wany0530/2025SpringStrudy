package hello.hello_spring.domain;

import jakarta.persistence.*;

@Entity //@Entity는 JPA가 관리하는 Entity
public class Member
{
    // @Id는 PK를 의미한다.
    // @GeneratedValue는 DB가 알아서 id값인 시퀀스를 자동 생성해주게끔 하는 어노테이션.
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//    @Column(name = "username") //DB의 컬럼명이 username인것과 매핑해 << 라는 의미.
    private String name;

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }
}
