package com.garaman.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
  @Override
  protected void doPost(HttpServletRequest req, HttpServletResponse resp)
      throws ServletException, IOException {

    // Hủy session cũ
    HttpSession session = req.getSession(false);
    if (session != null) session.invalidate();

    // Điều hướng về landing cho khách + gắn cờ logout để hiển thị toast
    String target = req.getContextPath() + "/login.jsp";
    resp.sendRedirect(resp.encodeRedirectURL(target));
  }

  // (tuỳ chọn) hỗ trợ GET nếu muốn
  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp)
      throws ServletException, IOException {
    doPost(req, resp);
  }
}
