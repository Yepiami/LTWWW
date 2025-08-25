<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Đăng Nhập</title>
    <style>
        body { font-family: Arial; text-align: center; margin-top: 50px; }
        .login-form { display: inline-block; border: 1px solid #ccc; padding: 20px; }
        input { margin: 10px; padding: 5px; }
        button { padding: 10px 20px; background: #28a745; color: white; border: none; }
    </style>
</head>
<body>
<div class="login-form">
    <h2>Đăng Nhập Hệ Thống</h2>
    <form action="LoginServlet" method="post">
        <div>
            <input type="text" name="username" placeholder="Tên đăng nhập" required>
        </div>
        <div>
            <input type="password" name="password" placeholder="Mật khẩu" required>
        </div>
        <button type="submit">Đăng Nhập</button>
    </form>

    <% String error = request.getParameter("error");
        if ("1".equals(error)) { %>
    <p style="color: red;">Sai tên đăng nhập hoặc mật khẩu!</p>
    <% } %>
</div>
</body>
</html>