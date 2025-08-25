<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Upload Files</title>
    <style>
        body { font-family: Arial; margin: 20px; }
        .upload-form { border: 1px solid #ccc; padding: 20px; max-width: 500px; }
        input { margin: 10px 0; }
        button { padding: 10px 20px; background: #007bff; color: white; border: none; }
    </style>
</head>
<body>
<div class="upload-form">
    <h2>Upload Nhiều File</h2>
    <form action="UploadServlet" method="post" enctype="multipart/form-data">
        <div>
            <label>Tên người upload:</label><br>
            <input type="text" name="uploaderName" required>
        </div>

        <div>
            <label>Chọn files:</label><br>
            <input type="file" name="files" multiple required>
        </div>

        <div>
            <label>Mô tả:</label><br>
            <textarea name="description" rows="3" cols="40"></textarea>
        </div>

        <button type="submit">Upload Files</button>
    </form>
</div>
</body>
</html>