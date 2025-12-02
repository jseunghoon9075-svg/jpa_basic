package com.app.basic.domain.entity;

import com.app.basic.domain.type.ReplyStatus;
import jakarta.persistence.*;
import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Builder
@Entity
@Table(name="TBL_REPLY")
public class Reply {

    @EqualsAndHashCode.Include
    @Id @GeneratedValue
    private Long id;
    private String replyContent;
    private String replyWriter;

    @Enumerated(EnumType.STRING)
    private ReplyStatus replyStatus;
}
