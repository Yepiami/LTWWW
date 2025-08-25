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

@WebServlet("/RegisterServlet")
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024 * 2,  // 2MB
        maxFileSize = 1024 * 1024 * 10,       // 10MB
        maxRequestSize = 1024 * 1024 * 50     // 50MB
)
public class RegisterServlet extends HttpServlet {

    private static final String UPLOAD_DIR = "uploads";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // Chuyển hướng đến trang form
        resp.sendRedirect("register.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Thiết lập encoding để xử lý tiếng Việt
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");

        PrintWriter out = resp.getWriter();

        // Tạo thư mục upload nếu chưa có
        String applicationPath = req.getServletContext().getRealPath("");
        String uploadPath = applicationPath + File.separator + UPLOAD_DIR;
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        try {
            // === Lấy dữ liệu text từ form ===
            // req.getParameter() → Trả về String cho text, radio, select
            String fullName = req.getParameter("fullName");
            String email = req.getParameter("email");
            String gender = req.getParameter("gender");
            String city = req.getParameter("city");
            String note = req.getParameter("note");

            // req.getParameterValues() → Trả về mảng String cho checkbox
            String[] hobbies = req.getParameterValues("hobbies");

            // === Xử lý file upload ===
            String fileName = null;
            String fileInfo = "Không có file được upload";

            // Lấy file từ form
            Part avatarPart = req.getPart("avatar");
            if (avatarPart != null && avatarPart.getSize() > 0) {
                fileName = getFileName(avatarPart);
                if (fileName != null && !fileName.isEmpty()) {
                    // Tạo tên file unique để tránh trùng lặp
                    String uniqueFileName = System.currentTimeMillis() + "_" + fileName;
                    String filePath = uploadPath + File.separator + uniqueFileName;

                    // Lưu file lên server
                    avatarPart.write(filePath);
                    fileInfo = "File đã lưu: " + uniqueFileName + " (Kích thước: " + avatarPart.getSize() + " bytes)";
                }
            }

            // === Xuất kết quả ===
            out.println("<!DOCTYPE html>");
            out.println("<html><head>");
            out.println("<title>Thông Tin Đăng Ký</title>");
            out.println("<style>");
            out.println("body { font-family: Arial; margin: 20px; }");
            out.println(".info-box { border: 1px solid #ccc; padding: 15px; margin: 10px 0; }");
            out.println(".success { background-color: #d4edda; border-color: #c3e6cb; }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");

            out.println("<h2>🎉 Đăng Ký Thành Công!</h2>");

            out.println("<div class='info-box success'>");
            out.println("<h3>Thông Tin Bạn Đã Đăng Ký:</h3>");

            // Hiển thị thông tin text
            out.println("<p><strong>Họ tên:</strong> " + (fullName != null ? fullName : "Chưa nhập") + "</p>");
            out.println("<p><strong>Email:</strong> " + (email != null ? email : "Chưa nhập") + "</p>");
            out.println("<p><strong>Giới tính:</strong> " + (gender != null ? gender : "Chưa chọn") + "</p>");
            out.println("<p><strong>Thành phố:</strong> " + (city != null && !city.isEmpty() ? city : "Chưa chọn") + "</p>");

            // Hiển thị checkbox (nhiều giá trị)
            out.println("<p><strong> Sở thích:</strong> ");
            if (hobbies != null && hobbies.length > 0) {
                for (int i = 0; i < hobbies.length; i++) {
                    out.println(hobbies[i]);
                    if (i < hobbies.length - 1) {
                        out.println(", ");
                    }
                }
            } else {
                out.println("Chưa chọn sở thích nào");
            }
            out.println("</p>");

            // Hiển thị textarea
            out.println("<p><strong>Ghi chú:</strong> " +
                    (note != null && !note.trim().isEmpty() ? note : "Không có ghi chú") + "</p>");

            // Hiển thị thông tin file
            out.println("<p><strong> Avatar:</strong> " + fileInfo + "</p>");

            out.println("</div>");

//            // Debug info - hiển thị tất cả parameters
//            out.println("<div class='info-box'>");
//            out.println("<h3> Debug - Tất cả Parameters:</h3>");
//            Collection<String> parameterNames = req.getParameterMap().keySet();
//            for (String paramName : parameterNames) {
//                String[] values = req.getParameterValues(paramName);
//                out.println("<p><strong>" + paramName + ":</strong> ");
//                if (values.length > 1) {
//                    out.println("[");
//                    for (int i = 0; i < values.length; i++) {
//                        out.println(values[i]);
//                        if (i < values.length - 1) out.println(", ");
//                    }
//                    out.println("]");
//                } else {
//                    out.println(values[0]);
//                }
//                out.println("</p>");
//            }
            out.println("</div>");

            out.println("<p><a href='register.jsp' style='background: #007bff; color: white; padding: 10px 15px; text-decoration: none;'>← Quay lại form</a></p>");
            out.println("</body></html>");

        } catch (Exception e) {
            out.println("<h2 style='color: red;'>Lỗi xử lý form:</h2>");
            out.println("<p>" + e.getMessage() + "</p>");
            out.println("<p><a href='register.jsp'>Quay lại form</a></p>");
            e.printStackTrace();
        }
    }

    /**
     * Lấy tên file từ Part header
     */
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
}