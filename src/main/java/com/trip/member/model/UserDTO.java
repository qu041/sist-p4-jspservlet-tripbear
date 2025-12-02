package com.trip.member.model;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 사용자 정보를 담는 DTO 클래스
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
@Getter
@Setter
@ToString

public class UserDTO {
	
	private long userId;          // 회원번호 (user_id)
    private int userStatusId;     // 회원상태번호 (user_status_id)
    private String realName;      // 회원이름 (real_name)
    private String ssn;           // 회원주민번호 (ssn)
    private String phoneNumber;   // 회원전화번호 (phone_number)
    private String username;      // 회원아이디 (username)
    private String password;      // 회원비밀번호 (password)
    private String email;         // 회원이메일 (email)
    private String nickName;      // 회원닉네임 (nickname)
    private String address;       // 회원주소 (address)
    private Date regdate;         // 회원가입날짜 (regdate)
    private Date deletedAt;       // 회원탈퇴날짜 (deleted_at)
    private String gender;        // 회원성별 (gender)
    private String height;        // 키 (height)
    private String weight;        // 몸무게 (weight)
    private String healthGoals;   // 건강 목표 (health_goals
    private String status;
    
    // for compatibility
    private String id;
    private String pw;
    private String seq;
    private String name;

}
