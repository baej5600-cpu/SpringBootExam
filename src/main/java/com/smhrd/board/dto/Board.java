package com.smhrd.board.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//DTO 클래스 생성 시 필요한 어노테이션 정의하기
// - Getter&Setter 생성, 기본생성자, 초기화 생성자
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Board {
    private int uid;                // 게시글 고유 번호
    private String b_title;         // 게시글 제목
    private String b_writer;        // 작성자
    private String b_content;       // 게시글 내용
    private String b_img;           // 첨부 이미지 경로
    private String b_created_at;    // 작성일시

}
