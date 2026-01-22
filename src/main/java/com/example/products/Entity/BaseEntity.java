package com.example.products.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

//기존파일 복사
@Getter
@Setter
@MappedSuperclass //다른 Entity와 연계해서 사용
@EntityListeners(AuditingEntityListener.class) //날짜를 자동생성
public abstract class BaseEntity { //개별사용 금지
    @Column(name="regDate", nullable = false, updatable = false) //변조방지
    @CreatedDate //생성시 자동 적용
    private LocalDateTime regDate; //생성날짜
    @Column(name="modDate")
    @LastModifiedDate //수정시 자동 적용
    private LocalDateTime modDate; //수정날짜
}
