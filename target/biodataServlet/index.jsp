<!DOCTYPE html>
<html>
<head>
    <title>Signup</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/index.css">

</head>
<body>

<div class="container">
    <h2>Create your account</h2>

    <form action="${pageContext.request.contextPath}/Post/signUp" method="post">

        <label>Email</label>
        <input type="email" name="Email" required>

        <label>Password</label>
        <input type="password" name="passWord" required>

        <label>Confirm Password</label>
        <input type="password" name="ConfirmPassWord" required>

        <button type="submit" class="main-btn">Sign Up</button>
    </form>

    <p class="switch-text">
        Already have an account?
        <a href="${pageContext.request.contextPath}/Login.jsp">Login</a>
        

    </p>
</div>

</body>
</html>
