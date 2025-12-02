package com.app.basic.respository;

import com.app.basic.domain.entity.Member;
import com.app.basic.domain.type.MemberGender;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Commit;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Slf4j
@Transactional @Commit
public class MemberRepositoryTest {

    @Autowired
    private MemberRepository memberRepository;

    @Test
    void save() {
        Member member = new Member();
        member.setMemberName("고길동");
        member.setMemberEmail("test123@gmail.com");
        member.setMemberGender(MemberGender.MALE);
        member.setMemberAge(20);
        member.setMemberPassword("1234");
        memberRepository.save(member);
    }

    @Test
    void findAll() {
        List<Member> members = memberRepository.findAll();
        log.info("Mebers: {}", members);
    }

    @Test
    public void findById() {
        Optional<Member> member = memberRepository.findById(1L);
        member.orElseThrow(RuntimeException::new).toString();
    }

    @Test
    public void update () {
        Optional<Member> member = memberRepository.findById(1L);

        // 더티체크
        member.ifPresent(members -> {
            members.setMemberAge(25);
        });
    }


    @Test
    void delete() {
        Member foundMember = memberRepository.findById(1L).orElseThrow(RuntimeException::new);
        memberRepository.delete(foundMember);
    }
}