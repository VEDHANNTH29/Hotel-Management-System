
<%@ page language="java" contentType="text/html;charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Booking</title>
</head>
<body>

<h2>Add Booking Record</h2>

<form action="MainServlet" method="post">

<input type="hidden" name="operation" value="newRecord">

Guest Name:
<input type="text" name="guestName"><br><br>

Room Type:
<select name="roomType">
<option value="Single">Single</option>
<option value="Double">Double</option>
<option value="Deluxe">Deluxe</option>
</select><br><br>

Check In Date:
<input type="date" name="checkInDate"><br><br>

Check Out Date:
<input type="date" name="checkOutDate"><br><br>

Amount:
<input type="number" name="amount"><br><br>

Remarks:
<textarea name="remarks"></textarea><br><br>

<input type="submit" value="Add Booking">

</form>

</body>
</html>
