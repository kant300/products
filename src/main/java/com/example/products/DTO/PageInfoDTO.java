package com.example.products.DTO;

import lombok.*;

//기존파일 복사
@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PageInfoDTO {
    private int start;      //시작페이지번호
    private int end;        //끝페이지번호
    private int prev;       //이전페이지번호
    private int current;    //현재페이지번호
    private int next;       //다음페이지번호
    private int last;       //마지막페이지번호
    private long totalRecords;  //전체갯수
}
//처음 이전  1,2,3,  5, 7,8, 9   다음 끝
//    prev,start,current,  end,next,last,totalRecords