package com.garaman.servlet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;

public class ServletUtil {

    public static void forwardError(HttpServletRequest req, HttpServletResponse resp, String msg, String des)
            throws ServletException, IOException {
        req.setAttribute("errorMessage", msg);
        req.getRequestDispatcher(des).forward(req, resp);
    }
    
    public static void forwardSuccess(HttpServletRequest req, HttpServletResponse resp, String msg, String des) throws IOException {
		HttpSession session = req.getSession();
        session.setAttribute("flash_success", msg);
        resp.sendRedirect(des);
	}
}