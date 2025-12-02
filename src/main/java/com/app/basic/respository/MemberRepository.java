package com.app.basic.respository;

import com.app.basic.domain.entity.Member;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class MemberRepository {

    @PersistenceContext
    private EntityManager entityManager;

//    회원가입
    public void save(Member member) {
        entityManager.persist(member);
    }

    // 회원 전체 조회
    public List<Member> findAll() {
        String query = "SELECT m FROM Member m";
        return entityManager.createQuery(query, Member.class).getResultList();
    }

    //회원 단일 조회
    public Optional<Member> findById(Long id) {
        Member member = entityManager.find(Member.class, id);
        return Optional.ofNullable(member);
    }

    // 회원 수정 X
    // Setter - 변경 감지(더티 체크)

    // 회원 탈퇴
    public void delete(Member member) {
        entityManager.remove(member);
    }
}
