package com.example.products.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="product")
@ToString @Builder
@Getter
@Setter
@AllArgsConstructor @NoArgsConstructor
public class ProductEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pid;       //번호
    @Column(name="product", nullable = false, length = 100)
    private String procuct; //상품명
    @Column(name="detail", length = 200)
    private String detail;  //상품ㅅ헐명
    @Column(name="quantity")
    private Integer quantity;   //재고수량
    @Column(name="price")
    private Integer price;  //가격
    @Column(name="sale")
    private Integer sale;   //세일정보
    @Column(name="state")
    private Integer state;  //상품상태
    @Column(name="img")
    private String img;     //이미지파일
}