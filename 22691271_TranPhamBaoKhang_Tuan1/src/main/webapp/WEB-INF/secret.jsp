<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Trang Bảo Mật</title>
</head>
<body>
<h2>Chào mừng đến trang bảo mật!</h2>
<p>Xin chào: <%= session.getAttribute("user") %></p>
<p>Bạn đã đăng nhập thành công và có thể truy cập trang này.</p>
<a href="../LogoutServlet">Đăng Xuất</a>
</body>
</html>