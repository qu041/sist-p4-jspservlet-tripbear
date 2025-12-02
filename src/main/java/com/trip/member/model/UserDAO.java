package com.trip.member.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.test.util.DBUtil;

/**
 * 사용자 관련 데이터베이스 작업을 처리하는 DAO 클래스
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
public class UserDAO {

	private DBUtil util;
	private Connection conn;
	private Statement stat;
	private PreparedStatement pstat;
	private ResultSet rs;

	public UserDAO() {
		try {
			util = new DBUtil();
			conn = util.open();
			stat = conn.createStatement();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public UserDTO login(UserDTO dto) {
		try {
			String sql = "select * from tblUser where username = ? and password = ?";
			
			pstat = conn.prepareStatement(sql);
			pstat.setString(1, dto.getUsername());
			pstat.setString(2, dto.getPassword());
			
			rs = pstat.executeQuery();
			
			if (rs.next()) {
				UserDTO result = new UserDTO();
				
				result.setUserId(rs.getLong("user_id"));
				result.setUsername(rs.getString("username"));
				result.setNickName(rs.getString("nickname"));
				result.setRealName(rs.getString("real_name"));
				return result;
			}	
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return null;
	}

	public UserDTO userInfo(String seq) {
		try {
			String sql = "select * from tblUser where user_id = ?";
			
			pstat = conn.prepareStatement(sql);
			pstat.setString(1, seq);
			
			rs = pstat.executeQuery();
			
			if (rs.next()) {
				UserDTO result = new UserDTO();
				
				result.setUserId(rs.getLong("user_id"));
				result.setUsername(rs.getString("username"));
				result.setNickName(rs.getString("nickname"));
				result.setRealName(rs.getString("real_name"));
				result.setEmail(rs.getString("email"));
				result.setAddress(rs.getString("address"));
				result.setGender(rs.getString("gender"));
				result.setHeight(rs.getString("height"));
				result.setWeight(rs.getString("weight"));
				result.setHealthGoals(rs.getString("health_goals"));
				result.setPhoneNumber(rs.getString("phone_number"));
				return result;
			}	
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return null;
	}

	public int userEdit(UserDTO dto) {
		try {

			String sql = "update tblUser set real_name = ?, phone_number = ?, username = ?, password = ?, email = ?, nickname = ?, address = ?, gender = ?, height = ?, weight = ?, health_goals =? where user_id = ?";

			pstat = conn.prepareStatement(sql);
			pstat.setString(1, dto.getRealName());
			pstat.setString(2, dto.getPhoneNumber());
			pstat.setString(3, dto.getUsername());
			pstat.setString(4, dto.getPassword());
			pstat.setString(5, dto.getEmail());
			pstat.setString(6, dto.getNickName());
			pstat.setString(7, dto.getAddress());
			pstat.setString(8, dto.getGender());
			pstat.setString(9, dto.getHeight());
			pstat.setString(10, dto.getWeight());
			pstat.setString(11, dto.getHealthGoals());
			pstat.setLong(12, dto.getUserId());

			return pstat.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}

		return 0;
	}

	public int register(UserDTO dto) {
		try {

			String sql = "insert into tblUser (user_id, user_status_id, real_name, ssn, phone_number, username, password, email, nickname, address, regdate, deleted_at, gender, height, weight, health_goals) values (seqUser.nextVal, 1, ?, ?, ?, ?, ?, ?, ?, ?, sysdate, null, ?,  ?, ?, ?)";

			pstat = conn.prepareStatement(sql);
			pstat.setString(1, dto.getRealName());
			pstat.setString(2, dto.getSsn());
			pstat.setString(3, dto.getPhoneNumber());
			pstat.setString(4, dto.getUsername());
			pstat.setString(5, dto.getPassword());
			pstat.setString(6, dto.getEmail());
			pstat.setString(7, dto.getNickName());
			pstat.setString(8, dto.getAddress());
			pstat.setString(9, dto.getGender());
			pstat.setString(10, dto.getHeight());
			pstat.setString(11, dto.getWeight());
			pstat.setString(12, dto.getHealthGoals());
			return pstat.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return 0;
	}


	public int  userDelCheck(UserDTO dto) {
		try {
			
			String sql = "select * from tblUser where user_id = ? and password = ?";
			
			pstat = conn.prepareStatement(sql);
			pstat.setLong(1, dto.getUserId());
			pstat.setString(2, dto.getPassword());
		
			
			rs = pstat.executeQuery();
			
			
			if (rs.next()) {
				return 1;
			}	
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return 0;
	}

	public int userDel(UserDTO dto) {
		try {

			String sql = "update tblUser set user_status_id = 2 where user_id = ? and password = ?";

			pstat = conn.prepareStatement(sql);
			pstat.setLong(1, dto.getUserId());
			pstat.setString(2, dto.getPassword());

			return pstat.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}

		return 0;
		
	}

	public int loginCheck(UserDTO dto) {
		try {
			
			String sql = "select user_status_id from tblUser where user_id = ?";
			
			pstat = conn.prepareStatement(sql);
			pstat.setLong(1, dto.getUserId());
			
			rs = pstat.executeQuery();
			
			if (rs.next()) {
				return rs.getInt("user_status_id");
			}	
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return 0;
		
	}

	public int emailCheck(String email) {
		try {
			
			String sql = "select * from tblUser where email = ?";
			
			pstat = conn.prepareStatement(sql);
			pstat.setString(1, email);
			
			rs = pstat.executeQuery();
			
			if (rs.next()) {
				return 1;
			}	
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return 0;
	}

	public int idCheck(String id) {
		try {
			
			String sql = "select * from tblUser where username = ?";
			
			pstat = conn.prepareStatement(sql);
			pstat.setString(1, id);
			
			rs = pstat.executeQuery();
			
			if (rs.next()) {
				return 1;
			}	
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return 0;
	}

	public String idSelect(String email, String name) {
		try {
			
			String sql = "select username from tblUser where email = ? and real_name = ?";
			
			pstat = conn.prepareStatement(sql);
			pstat.setString(1, email);
			pstat.setString(2, name);
			
			rs = pstat.executeQuery();
			
			if (rs.next()) {
				return rs.getString("username");
			}	
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return null;
	}

	public String PwSelect(String email, String id) {
		try {
			String sql = "select username from tblUser where email = ? and username = ?";
			
			pstat = conn.prepareStatement(sql);
			pstat.setString(1, email);
			pstat.setString(2, id);
			
			rs = pstat.executeQuery();
			
			if (rs.next()) {
				return rs.getString("username");
			}	
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return null;
	}

	public void PwUpdate(String email, String id, String validNumber) {
		try {

			String sql = "update tblUser set password = ? where TRIM(email) = ? and TRIM(username) = ?";

			pstat = conn.prepareStatement(sql);
			pstat.setString(1, validNumber);
			pstat.setString(2, email);
			pstat.setString(3, id);

			pstat.executeUpdate();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	// =======================================
	// ✅ [추가] 관리자 기능 (userDAO에서 병합)
	// =======================================

	/**
	 * 모든 사용자의 목록을 가져오는 메서드입니다.
	 * @param searchType 검색 기준 (real_name, email)
	 * @param keyword 검색어
	 * @param status 상태 ID (1=활성, 2=정지 등)
	 * @return 사용자 목록
	 */
	public List<UserDTO> getAllUsers(String searchType, String keyword, String status) {
	    List<UserDTO> list = new ArrayList<>();
	    PreparedStatement pstat = null;
	    ResultSet rs = null;

	    try {
	        StringBuilder sql = new StringBuilder(
	            "SELECT u.user_id, u.nickname, u.real_name, u.email, u.regdate, s.status " +
	            "FROM tblUser u INNER JOIN tblUserStatus s ON u.user_status_id = s.user_status_id " +
	            "WHERE 1=1 "
	        );

	        List<Object> params = new ArrayList<>();

	        // 🔍 검색 조건 추가
	        if (keyword != null && !keyword.trim().isEmpty()) {
	            if ("real_name".equals(searchType)) {
	                sql.append("AND u.real_name LIKE ? ");
	                params.add("%" + keyword + "%");
	            } else if ("email".equals(searchType)) {
	                sql.append("AND u.email LIKE ? ");
	                params.add("%" + keyword + "%");
	            }
	        }

	        // 🔍 상태 필터 추가
	        if (status != null && !status.isEmpty()) {
	            sql.append("AND u.user_status_id = ? ");
	            params.add(Integer.parseInt(status));
	        }

	        sql.append("ORDER BY u.regdate DESC");

	        pstat = conn.prepareStatement(sql.toString());
	        for (int i = 0; i < params.size(); i++) {
	            pstat.setObject(i + 1, params.get(i));
	        }

	        rs = pstat.executeQuery();

	        while (rs.next()) {
	            UserDTO dto = new UserDTO();
	            dto.setUserId(rs.getLong("user_id"));
	            dto.setNickName(rs.getString("nickname"));
	            dto.setRealName(rs.getString("real_name"));
	            dto.setEmail(rs.getString("email"));
	            dto.setRegdate(rs.getDate("regdate"));
	            dto.setStatus(rs.getString("status"));
	            list.add(dto);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        try {
	            if (rs != null) rs.close();
	            if (pstat != null) pstat.close();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	    return list;
	}

	/**
	 * 특정 사용자를 정지시키는 메서드입니다.
	 * @param userId 정지할 사용자 ID
	 * @param adminId 조치한 관리자 ID
	 * @param reason 정지 사유
	 * @param duration 정지 기간(일)
	 */
	public void suspendUser(int userId, int adminId, String reason, int duration) {
	    PreparedStatement pstat1 = null;
	    PreparedStatement pstat2 = null;

	    try {
	        // 1️⃣ 정지 기록 INSERT
	        String sql1 = "INSERT INTO tblMemSuspended (memsuspended_id, user_id, admin_id, suspended_reason, suspended_startdate, suspended_enddate) " +
	                      "VALUES (seq_mem_suspended.NEXTVAL, ?, ?, ?, SYSDATE, SYSDATE + ?)";
	        pstat1 = conn.prepareStatement(sql1);
	        pstat1.setInt(1, userId);
	        pstat1.setInt(2, adminId);
	        pstat1.setString(3, reason);
	        pstat1.setInt(4, duration);
	        pstat1.executeUpdate();

	        // 2️⃣ 회원 상태를 ‘정지(2)’로 변경
	        String sql2 = "UPDATE tblUser SET user_status_id = 2 WHERE user_id = ?";
	        pstat2 = conn.prepareStatement(sql2);
	        pstat2.setInt(1, userId);
	        pstat2.executeUpdate();

	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        try {
	            if (pstat1 != null) pstat1.close();
	            if (pstat2 != null) pstat2.close();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	}

}
