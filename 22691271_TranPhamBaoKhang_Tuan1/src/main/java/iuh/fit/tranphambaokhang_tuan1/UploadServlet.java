package iuh.fit.tranphambaokhang_tuan1;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Collection;

@WebServlet("/UploadServlet")
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024 * 2,  // 2MB
        maxFileSize = 1024 * 1024 * 10,       // 10MB
        maxRequestSize = 1024 * 1024 * 50     // 50MB
)
public class UploadServlet extends HttpServlet {

    private static final String UPLOAD_DIR = "uploads";

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");

        // Tạo thư mục upload
        String applicationPath = req.getServletContext().getRealPath("");
        String uploadPath = applicationPath + File.separator + UPLOAD_DIR;
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        PrintWriter out = resp.getWriter();

        try {
            // Lấy thông tin text
            String uploaderName = req.getParameter("uploaderName");
            String description = req.getParameter("description");

            out.println("<!DOCTYPE html>");
            out.println("<html><head><title>Kết Quả Upload</title></head>");
            out.println("<body>");
            out.println("<h2>Kết Quả Upload Files</h2>");
            out.println("<p><strong>Người upload:</strong> " + uploaderName + "</p>");
            out.println("<p><strong>Mô tả:</strong> " + description + "</p>");
            out.println("<h3>Các file đã upload:</h3>");

            // Xử lý files
            Collection<Part> parts = req.getParts();
            int fileCount = 0;

            for (Part part : parts) {
                if (part.getName().equals("files") && part.getSize() > 0) {
                    String fileName = getFileName(part);
                    if (fileName != null && !fileName.isEmpty()) {
                        // Tạo tên file unique
                        String uniqueFileName = System.currentTimeMillis() + "_" + fileName;
                        String filePath = uploadPath + File.separator + uniqueFileName;

                        // Lưu file
                        part.write(filePath);
                        fileCount++;

                        out.println("<p>" + fileCount + ". " + fileName +
                                " (Size: " + part.getSize() + " bytes)</p>");
                    }
                }
            }

            out.println("<p><strong>Tổng số file upload: " + fileCount + "</strong></p>");
            out.println("<a href='upload.jsp'>Upload thêm file</a>");
            out.println("</body></html>");

        } catch (Exception e) {
            out.println("<p style='color: red;'>Lỗi upload: " + e.getMessage() + "</p>");
        }
    }

    private String getFileName(Part part) {
        String contentDisposition = part.getHeader("content-disposition");
        String[] tokens = contentDisposition.split(";");
        for (String token : tokens) {
            if (token.trim().startsWith("filename")) {
                return token.substring(token.indexOf("=") + 2, token.length() - 1);
            }
        }
        return null;
    }
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Upload Form</title></head><body>");
        out.println("<h2>Upload File</h2>");
        out.println("<form action='UploadServlet' method='post' enctype='multipart/form-data'>");
        out.println("Người upload: <input type='text' name='uploaderName'><br><br>");
        out.println("Mô tả: <input type='text' name='description'><br><br>");
        out.println("Chọn file: <input type='file' name='files' multiple><br><br>");
        out.println("<button type='submit'>Upload</button>");
        out.println("</form>");
        out.println("</body></html>");
    }

}