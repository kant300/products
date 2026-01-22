package com.example.products.DTO;

import lombok.*;

import java.time.LocalDateTime;

@Getter @Setter
@ToString @Builder
@AllArgsConstructor @NoArgsConstructor
public class ProductDTO {

    private Long pid;           //번호
    private String procuct;     //상품명
    private String detail;      //상품설명
    private Integer quantity;   //재고수량
    private Integer price;      //가격
    private Integer sale;       //세일정보
    private Integer state;      //상품상태
    private String img;         //이미지파일
    private LocalDateTime modDate;
}
