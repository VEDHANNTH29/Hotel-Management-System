<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="com.wipro.hotel.bean.HotelBean"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Booking Details</title>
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

HotelBean bean=(HotelBean)request.getAttribute("hotelBean");
%>

<table border="1">

<tr>
<th>Record ID</th>
<td><%=bean.getRecordId()%></td>
</tr>

<tr>
<th>Guest Name</th>
<td><%=bean.getGuestName()%></td>
</tr>

<tr>
<th>Room Type</th>
<td><%=bean.getRoomType()%></td>
</tr>

<tr>
<th>Check In</th>
<td><%=bean.getCheckInDate()%></td>
</tr>

<tr>
<th>Check Out</th>
<td><%=bean.getCheckOutDate()%></td>
</tr>

<tr>
<th>Amount</th>
<td><%=bean.getAmount()%></td>
</tr>

<tr>
<th>Remarks</th>
<td><%=bean.getRemarks()%></td>
</tr>

</table>

<%
}
%>

</body>
</html>