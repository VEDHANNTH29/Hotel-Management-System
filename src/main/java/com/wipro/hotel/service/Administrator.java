package com.wipro.hotel.service;
import java.util.Date;
import java.util.List;
import com.wipro.hotel.bean.HotelBean;
import com.wipro.hotel.dao.HotelDAO;
import com.wipro.hotel.util.InvalidInputException;

public class Administrator {
    HotelDAO dao=new HotelDAO();	
    public String addRecord(HotelBean hotelBean) {
        try {
            if(hotelBean==null || hotelBean.getGuestName()==null || hotelBean.getCheckInDate()==null) {
                throw new InvalidInputException();
            }
            if(hotelBean.getGuestName().length()<2) {
                return "INVALID GUEST NAME";
            }
            if(hotelBean.getCheckOutDate()==null||hotelBean.getCheckOutDate().before(hotelBean.getCheckInDate())) {
                return "INVALID DATE";
            }
            if(dao.recordExists(hotelBean.getGuestName(),new java.sql.Date(hotelBean.getCheckInDate().getTime()))) {

                return "ALREADY EXISTS";
            }
            String id=dao.generateRecordID(hotelBean.getGuestName(),new java.sql.Date(hotelBean.getCheckInDate().getTime()));
            hotelBean.setRecordId(id);
            return dao.createRecord(hotelBean);
        }
        catch(InvalidInputException e) {
            return "INVALID INPUT";
        }
        catch(Exception e) {
        	e.printStackTrace();
            return "FAIL";
        }
    }

    public HotelBean viewRecord(String guestName, Date checkInDate) {
        return dao.fetchRecord(guestName,new java.sql.Date(checkInDate.getTime()));
    }

    public List<HotelBean> viewAllRecords() {
             return dao.fetchAllRecords();
    }
}