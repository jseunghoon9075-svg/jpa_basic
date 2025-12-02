package com.app.basic.domain.entity;

import com.app.basic.domain.type.ReplyStatus;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Commit;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Slf4j
@Transactional @Commit
class ReplyTest {

    @PersistenceContext
    private EntityManager entityManager;


    @Test
    public void insertTest() {
        Reply reply = new Reply();
        reply.setReplyContent("This is a test reply");
        reply.setReplyWriter("길동");
        reply.setReplyStatus(ReplyStatus.PUBLIC);
        entityManager.persist(reply);
    }

    @Test
    public void findAlltest() {
        // 해당 테이블의 별칭은 반드시 필요하다.
//        *(와일드카드)사용이 불가능하며, 모든 테이블을 조회할 때 별칭을 이용해 조회한다.
//        관례상 키워드는 대문자, 별칭은 소문자로 사용한다.
//        Entity.class: 타입의 안정성을 보장하고 코드의 가독 및 유지보수의 편의성을 위해 타입을 명시한다.

        String query = "SELECT r FROM Reply r";
        List resultList = entityManager.createQuery(query).getResultList();
        log.info("resultList={}", resultList);

        String query2 = "SELECT r FROM Reply r WHERE r.id = :id";
        Reply findReply = entityManager.createQuery(query2, Reply.class).setParameter("id", 1).getSingleResult();
        log.info("findReply={}", findReply);
    }

    @Test
    public void findTest() {
        Reply findReply = entityManager.find(Reply.class, 1);

        log.info("findReply={}", findReply);
    }
}