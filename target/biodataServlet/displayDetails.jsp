<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>User Details</title>
</head>
<body>

<h2>User Profile</h2>

Name: ${Name} <br><br>
DOB: ${Dob} <br><br>
Phone Number: ${phoneNum} <br><br>

Skills:
<ul>
    <c:forEach var="skill" items="${Skills}">
        <li>${skill}</li>
    </c:forEach>
</ul>

<br>

College: ${College}

</body>
</html>
