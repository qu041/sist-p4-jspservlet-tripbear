package com.trip.member.service;

import com.trip.member.model.UserDAO;
import com.trip.member.model.UserDTO;

/**
 * 사용자 관련 비즈니스 로직을 처리하는 서비스 클래스
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
public class UserService {

	private UserDAO userDAO;

    public UserService() {
        this.userDAO = new UserDAO();
    }

    public UserDTO login(UserDTO user) {
        return userDAO.login(user);
    }

    public int loginCheck(UserDTO user) {
        return userDAO.loginCheck(user);
    }

    public UserDTO getUserById(String userId) {
        return userDAO.userInfo(userId);
    }

}