package com.example.products.Util;


import com.example.products.DTO.PageInfoDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

//기존파일 존재시 복사
@Component
public class PageInfo {
    //공통변수값을 상수화 해서 적용
    @Value("${paging.pageNumber-limit}")
    int blockLimt;

    public PageInfoDTO getPageInfo(Page<?> page){
        int totalPages = page.getTotalPages(); //전체페이지 수
        long totalRecords = page.getTotalElements(); //전체레코드 수

        //유효성검사(페이지 작업이 가능한지)
        if(totalPages == 0) { //페이지가 존재하지 않으면 초기값
            return new PageInfoDTO(0,0,0,0,0,0,0);
        }

        int current = page.getNumber()+1; //데이터베이스 페이지번호+1 =>HTML출력용 번호
        int halfBlock = blockLimt/2; //페이번호 목록에 중간값(1,2,<3>,4,5)
        int start = Math.max(1, current-halfBlock); //시작페이지번호(<1>)
        int end = Math.min(totalPages, start+blockLimt-1); //<5>

        int prev = Math.max(1, current-blockLimt); //current-1 1페이지단위
        int next = Math.min(totalPages, current+blockLimt); //current+1 1페이지단위

        int last = totalPages;

        return new PageInfoDTO(start,end,prev,current,next,last,totalRecords);
    }
}
