package com.trip.board.model;

import java.util.List;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 게시물 정보를 담는 DTO 클래스
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@Getter
@Setter
@ToString
public class BoardDTO {
	
	private String seq;
	private String subject;
	private String content;
	private String id;
	private String regdate;
	private String readcount;
	private String category;
	private String status;
	private String itemName;
	private String price;
	private String url;
	private String useq;
	private String boradTitle;
	private String boradCode;
	private String commentcontent;
	
	private String name;			//작성자
	//private double isnew; 			//최신글?
	private String commentCount;	//댓글 수
	private String img; 			//이미지
	
	/*
	 * private List<String> hashtag; //해시태그 private String secret; //비밀글 private
	 * String notice; //공지글
	 * 
	 * private String scrapbook; //즐겨찾기
	 */
	}
