<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Form Đăng Ký</title>
    <style>
        body { font-family: Arial; margin: 20px; }
        .form-group { margin: 10px 0; }
        label { display: inline-block; width: 150px; }
        input, select, textarea { padding: 5px; margin: 5px; }
        button { padding: 10px 20px; background: #007bff; color: white; border: none; }
    </style>
</head>
<body>
<h2>Form Đăng Ký Thông Tin</h2>
<form action="RegisterServlet" method="post" enctype="multipart/form-data">
    <div class="form-group">
        <label>Họ tên:</label>
        <input type="text" name="fullName" required>
    </div>

    <div class="form-group">
        <label>Email:</label>
        <input type="email" name="email" required>
    </div>

    <div class="form-group">
        <label>Giới tính:</label>
        <input type="radio" name="gender" value="Nam"> Nam
        <input type="radio" name="gender" value="Nữ"> Nữ
    </div>

    <div class="form-group">
        <label>Sở thích:</label>
        <input type="checkbox" name="hobbies" value="Đọc sách"> Đọc sách
        <input type="checkbox" name="hobbies" value="Du lịch"> Du lịch
        <input type="checkbox" name="hobbies" value="Thể thao"> Thể thao
    </div>

    <div class="form-group">
        <label>Thành phố:</label>
        <select name="city">
            <option value="">--Chọn thành phố--</option>
            <option value="Hà Nội">Hà Nội</option>
            <option value="TP.HCM">TP.HCM</option>
            <option value="Đà Nẵng">Đà Nẵng</option>
            <option value="Cần Thơ">Cần Thơ</option>
        </select>
    </div>

    <div class="form-group">
        <label>Avatar:</label>
        <input type="file" name="avatar" accept="image/*">
    </div>

    <div class="form-group">
        <label>Ghi chú:</label><br>
        <textarea name="note" rows="4" cols="50" placeholder="Nhập ghi chú của bạn..."></textarea>
    </div>

    <button type="submit">Đăng Ký</button>
</form>
</body>
</html>