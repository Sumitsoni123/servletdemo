<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8">
<title>Students Details</title>
</head>

<body>
	<c:forEach var="tempStudent" items="${student_list}">
			${tempStudent.firstname} ${tempStudent.lastname} ${tempStudent.email} <br />
	</c:forEach>
</body>
</html>b