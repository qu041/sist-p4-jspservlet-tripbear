package com.trip.board.model;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import com.test.util.DBUtil;

/**
 * 좋아요 및 스크랩 관련 데이터베이스 작업을 처리하는 DAO 클래스
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
public class LikeDAO {

	private DBUtil util;
	private Connection conn;
	private Statement stat;
	private PreparedStatement pstat;
	private ResultSet rs;

	public LikeDAO() {
		try {
			util = new DBUtil();
			conn = util.open();
			stat = conn.createStatement();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public int likeCheck(String seq, String bseq) {
		try {

			String sql = "select count(*) from tblHotDealLikes where user_id = ? and hotdeal_id = ?";

			pstat = conn.prepareStatement(sql);
			pstat.setString(1, seq);
			pstat.setString(2, bseq);

			 rs = pstat.executeQuery();
			 
			 if (rs.next()) {

		            return rs.getInt(1); 
		        }

		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return 0;
		
	}

	public void likeDel(String seq, String bseq) {
		try {

			String sql = "delete from tblHotDealLikes where user_id = ? and hotdeal_id = ?";

			pstat = conn.prepareStatement(sql);
			pstat.setString(1, seq);
			pstat.setString(2, bseq);


			pstat.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

	public void likeAdd(String seq, String bseq) {
		try {

			String sql = "insert into tblHotDealLikes (user_id, hotdeal_id) values (?,?)";

			pstat = conn.prepareStatement(sql);
			pstat.setString(1, seq);
			pstat.setString(2, bseq);


			pstat.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	public int scrapCheck(String seq, String bseq) {
		try {

			String sql = "select count(*) from tblHotDealScrap where user_id = ? and hotdeal_id = ?";

			pstat = conn.prepareStatement(sql);
			pstat.setString(1, seq);
			pstat.setString(2, bseq);

			 rs = pstat.executeQuery();
			 
			 if (rs.next()) {

		            return rs.getInt(1); 
		        }

		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return 0;
	}

	public void scrapDel(String seq, String bseq) {
		try {

			String sql = "delete from tblHotDealScrap where user_id = ? and hotdeal_id = ?";

			pstat = conn.prepareStatement(sql);
			pstat.setString(1, seq);
			pstat.setString(2, bseq);


			pstat.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	public void scrapAdd(String seq, String bseq) {
		try {

			String sql = "insert into tblHotDealScrap (hotdeal_scrap_id, user_id, hotdeal_id) values (seqHotDealScrap.nextVal,?,?)";

			pstat = conn.prepareStatement(sql);
			pstat.setString(1, seq);
			pstat.setString(2, bseq);


			pstat.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}


	
	

	
}
