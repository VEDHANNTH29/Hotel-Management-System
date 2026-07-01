package com.wipro.hotel.servlets;
import java.io.IOException
;
import java.text.SimpleDateFormat;
import java.util.List;
import com.wipro.hotel.bean.HotelBean;
import com.wipro.hotel.service.Administrator;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    Administrator admin=new Administrator();
    public String addRecord(HttpServletRequest request) {
        try {
            HotelBean bean=new HotelBean();
            bean.setGuestName(request.getParameter("guestName"));
            bean.setRoomType(request.getParameter("roomType"));
            SimpleDateFormat sd=new SimpleDateFormat("yyyy-MM-dd");
            bean.setCheckInDate(sd.parse(request.getParameter("checkInDate")));
            bean.setCheckOutDate(sd.parse(request.getParameter("checkOutDate")));
            bean.setAmount(Integer.parseInt(request.getParameter("amount")));
            bean.setRemarks(request.getParameter("remarks"));
            return admin.addRecord(bean);
        } 
        catch (Exception e) {
            return "FAIL";
        }
    }

    public HotelBean viewRecord(HttpServletRequest request) {
        try {
            String guestName=request.getParameter("guestName");
            SimpleDateFormat sd=new SimpleDateFormat("yyyy-MM-dd");
            java.util.Date checkInDate=sd.parse(request.getParameter("checkInDate"));
            return admin.viewRecord(guestName,checkInDate);
        } 
        catch (Exception e) {
            return null;
        }
    }
    
    public List<HotelBean> viewAllRecords(HttpServletRequest request) {

        return admin.viewAllRecords();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String operation=request.getParameter("operation");
        if(operation.equals("newRecord")) {
            String result=addRecord(request);
            if(result.equals("FAIL")) {
                response.sendRedirect("error.html");
            } 
            else {
                response.sendRedirect("success.html");
            }

        }
        
        else if(operation.equals("viewRecord")) {
            HotelBean bean = viewRecord(request);
            if(bean==null) {
                request.setAttribute("message","No matching records exists! Please try again!");
            } 
            else {
                request.setAttribute("hotelBean", bean);
            }
            RequestDispatcher rd=request.getRequestDispatcher("displayBooking.jsp");
            rd.forward(request, response);
        }
        
        else if(operation.equals("viewAllRecords")) {
            List<HotelBean> list=viewAllRecords(request);
            if(list==null||list.isEmpty()) {
                request.setAttribute("message","No records available!");
            } 
            else {
                request.setAttribute("hotelList", list);
            }
            RequestDispatcher rd =request.getRequestDispatcher("displayAllBookings.jsp");
            rd.forward(request, response);
        }
    }
}