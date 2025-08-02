<%@page import="java.util.List"%>
<%@page import="com.cjc.app.model.Employee"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>

<Script type="text/javascript">
	function deleteData()
	{
		alert("You are deleting record.....!");
		document.myForm.action="delete";
		document.myForm.submit();
	}
	function editData()
	{
		alert("You are editing record......!");
		document.myForm.action="edit";
		document.myForm.submit();
	}
</Script>

</head>

<body>
	<h1>Success Page..!</h1>

	<%
		List<Employee> list = (List<Employee>)request.getAttribute("data");
	%> 

	<form name="myForm">

		<table border="4px" align="center">
			<thead>
				<tr rowspan ="25">
					<th>SELECT</th>
					<th>EMPLOYEE ID</th>
					<th>FULL NAME</th>
					<th>DESIGNATION</th>
					<th>SALARY</th>
					<th>GENDER</th>
					<th>MOBILE NO</th>
					<th>EMAIL ID</th>
					<th>BIRTH DATE</th>
					<th>USER NAME</th>
					<th>PASSWORD</th>
				</tr>
			</thead>
			<tbody>

				<%
					for (Employee emp : list) {
				%>
				<tr>
					<td><input type="radio" name="eid"
						value="<%=emp.getEid()%>"></td>
					<td><%=emp.getEid()%></td>
					<td><%=emp.getFullName()%></td>
					<td><%=emp.getDesignation()%></td>
					<td><%=emp.getSalary()%></td>
					<td><%=emp.getGender()%></td>
					<td><%=emp.getMobileNo()%></td>
					<td><%=emp.getEmailId()%></td>
					<td><%=emp.getBirthDate()%></td>
					<td><%=emp.getUserName()%></td>
					<td><%=emp.getPassword()%></td>
				</tr>
				<%
					}
				%>
			</tbody>
		</table>
		<br>
		<div align = "center">
			<button style = "background-color : yellow; color : red; width : 70px; height : 30px; " onclick="deleteData()">DELETE</button> &nbsp; &nbsp; &nbsp; &nbsp; &nbsp;
			<button style = "background-color : yellow; color : red; width : 70px; height : 30px;" onclick = "editData()">EDIT</button>
		</div>
		
	</form>
</body>
</html>