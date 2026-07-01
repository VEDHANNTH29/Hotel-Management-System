package com.wipro.hotel.dao;
import java.sql.*;
import java.text.*;
import com.wipro.hotel.bean.*;
import com.wipro.hotel.util.*;
import java.util.ArrayList;
import java.util.List;
public class HotelDAO {
	public String createRecord(HotelBean hotelBean) {
		String result="FAIL";
		try {
			Connection con = DBUtil.getConnection();
			String sql="INSERT INTO HOTEL_TB VALUES(?,?,?,?,?,?,?)";
			PreparedStatement ps=con.prepareStatement(sql);
			ps.setString(1, hotelBean.getRecordId());
			ps.setString(2, hotelBean.getGuestName());
			ps.setString(3, hotelBean.getRoomType());
			ps.setDate(4, new java.sql.Date(hotelBean.getCheckInDate().getTime()));
			ps.setDate(5, new java.sql.Date(hotelBean.getCheckOutDate().getTime()));
			ps.setInt(6, hotelBean.getAmount());
			ps.setString(7, hotelBean.getRemarks());
			int rows=ps.executeUpdate();
			if(rows>0) {
				return hotelBean.getRecordId();
			}
			else {
				return result;
			}
		}
		catch(Exception e) {
			return result;
		}
		
	}
	
	public HotelBean fetchRecord(String guestName, Date checkInDate) {
		HotelBean hotelBean=null;
		try {
			Connection con = DBUtil.getConnection();
			String sql="SELECT * FROM HOTEL_TB WHERE GUESTNAME=? AND CHECKIN_DATE=?";
			PreparedStatement ps=con.prepareStatement(sql);
			ps.setString(1, guestName);
			ps.setDate(2, checkInDate);
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				hotelBean=new HotelBean();
				hotelBean.setRecordId(rs.getString("RECORDID"));
				hotelBean.setGuestName(rs.getString("GUESTNAME"));
				hotelBean.setRoomType(rs.getString("ROOMTYPE"));
				hotelBean.setCheckInDate(rs.getDate("CHECKIN_DATE"));
				hotelBean.setCheckOutDate(rs.getDate("CHECKOUT_DATE"));
				hotelBean.setAmount(rs.getInt("AMOUNT"));
				hotelBean.setRemarks(rs.getString("REMARKS"));
			}
			ps.close();
			rs.close();
			con.close();
		}
		catch(Exception e) {
			e.printStackTrace();
	}
		return hotelBean;
		
   }
	public String generateRecordID(String guestName, Date checkInDate) {
		String recId="";
		try {
		    Connection con=DBUtil.getConnection();
		    DateFormat format=new SimpleDateFormat("yyyyMMdd");
		    String date=format.format(checkInDate);
		    String name=guestName.substring(0, 2).toUpperCase();
		    String sql="SELECT HOTEL_SEQ.NEXTVAL FROM DUAL";
		    PreparedStatement ps=con.prepareStatement(sql);
		    ResultSet rs=ps.executeQuery();
		    int sequence=0;
		    if(rs.next()) {
		    	sequence=rs.getInt(1);
		    } 	
		    String seq= String.format("%02d",sequence);
		    recId=date+name+seq;
    }
		catch(Exception e) {
			e.printStackTrace();
		}
		return recId;
	}
	
	public boolean recordExists(String guestName, Date checkInDate) {
	    HotelBean hotelBean=fetchRecord(guestName, checkInDate);
	    if(hotelBean!=null)
	        return true;
	    else
	        return false;
	}
	
	public List<HotelBean> fetchAllRecords() {
	    List<HotelBean> list=new ArrayList<HotelBean>();
	    try {
	        Connection con=DBUtil.getConnection();
	        String sql="SELECT * FROM HOTEL_TB";
	        PreparedStatement ps=con.prepareStatement(sql);
	        ResultSet rs=ps.executeQuery();
	        while(rs.next()) {
	            HotelBean hotelBean = new HotelBean();
	            hotelBean.setRecordId(rs.getString("RECORDID"));
	            hotelBean.setGuestName(rs.getString("GUESTNAME"));
	            hotelBean.setRoomType(rs.getString("ROOMTYPE"));
	            hotelBean.setCheckInDate(rs.getDate("CHECKIN_DATE"));
	            hotelBean.setCheckOutDate(rs.getDate("CHECKOUT_DATE"));
	            hotelBean.setAmount(rs.getInt("AMOUNT"));
	            hotelBean.setRemarks(rs.getString("REMARKS"));
	            list.add(hotelBean);
	        }
	        rs.close();
	        ps.close();
	        con.close();
	    }
	    catch(Exception e) {
	        e.printStackTrace();
	    }
	    return list;
	}
}

	