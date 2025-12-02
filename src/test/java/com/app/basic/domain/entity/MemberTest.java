package com.app.basic.domain.entity;

import com.app.basic.domain.type.MemberGender;
import jakarta.persistence.EntityManager;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.annotation.Commit;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
@Transactional @Commit
class MemberTest {


    @Test
    public void mergeTest() {
        Member member = new Member();
        member.setMemberEmail("test123@gmail.com");
        member.setMemberName("홍길동");
        member.setMemberPassword("1234");
        member.setMemberAge(30);
        member.setMemberGender(MemberGender.MALE);
    }
}