<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.wipro.hotel.bean.HotelBean"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All Bookings</title>
</head>
<body>

<%

String message=(String)request.getAttribute("message");

if(message!=null){

%>

<h3><%=message%></h3>

<%

}
else{

List<HotelBean> list=(List<HotelBean>)request.getAttribute("hotelList");

%>

<table border="1">

<tr>

<th>Record ID</th>
<th>Guest Name</th>
<th>Room Type</th>
<th>Check In</th>
<th>Check Out</th>
<th>Amount</th>
<th>Remarks</th>

</tr>

<%

for(HotelBean bean:list){

%>

<tr>

<td><%=bean.getRecordId()%></td>
<td><%=bean.getGuestName()%></td>
<td><%=bean.getRoomType()%></td>
<td><%=bean.getCheckInDate()%></td>
<td><%=bean.getCheckOutDate()%></td>
<td><%=bean.getAmount()%></td>
<td><%=bean.getRemarks()%></td>

</tr>

<%

}

%>

</table>

<%

}

%>

</body>
</html>
