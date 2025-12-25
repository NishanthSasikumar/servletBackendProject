<!DOCTYPE html>
<html>
<head>
    <title>Enter Details</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/index.css">
</head>
<body>

<div class="container container-wide">
<h2>Enter Your Details</h2>

<form action="${pageContext.request.contextPath}/Post/userInfo" method="post">

    <label>Name:</label>
    <input type="text" name="Name" required>

    <label>DOB:</label>
    <input type="date" name="Dob" required>

    <label>Phone Number:</label>
    <input type="text" name="phoneNum" required>

    <label>Skills:</label>
    <input type="checkbox" name="Skills" value="Java"> Java<br>
    <input type="checkbox" name="Skills" value="SQL"> SQL<br>
    <input type="checkbox" name="Skills" value="Spring"> Spring<br>
    <input type="checkbox" name="Skills" value="HTML"> HTML<br>

    <br>

    <label>College:</label>
    <input type="text" name="College" required>

    <button type="submit">Save</button>

</form>
</div>

</body>
</html>
