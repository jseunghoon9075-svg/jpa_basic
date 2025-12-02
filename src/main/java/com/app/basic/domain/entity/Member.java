package com.app.basic.domain.entity;

import com.app.basic.domain.type.MemberGender;
import jakarta.persistence.*;
import lombok.*;

// 빌드체이닝
@Builder
@Getter @Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="TBL_MEMBER")
public class Member {

//    @GeneratedValue(strategy = GenerationType.IDENTITY) // mySql
//    @GeneratedValue(strategy = GenerationType.SEQUENCE) // oracle
//    @GeneratedValue(strategy = GenerationType.AUTO) // oracle default 값
    @Id
    @GeneratedValue
    private Long id;
    @Column(unique = true, nullable = false)
    private String memberEmail;
    private String memberName;
    private String memberPassword;
    private Integer memberAge;

    @Enumerated(EnumType.STRING)
    private MemberGender memberGender;
}
