<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/index.css">

</head>
<body>

<div class="container">
    <h2>Welcome Back</h2>

    <form action="${pageContext.request.contextPath}/post/Login" method="post">


        <label>Email</label>
        <input type="email" name="Email" required>

        <label>Password</label>
        <input type="password" name="psd" required>

        <button type="submit" class="main-btn">Login</button>
    </form>

    <p class="switch-text">
        Don’t have an account?
        <a href="${pageContext.request.contextPath}/index.jsp">Sign Up</a>

    </p>
</div>

</body>
</html>
