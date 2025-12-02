package com.trip.board.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 댓글 정보를 담는 DTO 클래스
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@Getter
@Setter
@ToString
public class CommentDTO {
	private String seq;
	private String content;
	private String id;
	private String regdate;
	private String bseq;
	
	private String name;
}

