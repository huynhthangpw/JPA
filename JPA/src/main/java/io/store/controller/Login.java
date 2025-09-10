package io.store.controller;

import java.io.IOException;

import io.store.dao.UserDAO;
import io.store.dao.impl.UserDAOImpl;
import io.store.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class Login extends HttpServlet {
	private UserDAO userDAO = new UserDAOImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        User user = userDAO.login(username, password);

        if (user != null) {
            req.getSession().setAttribute("user", user); // ✅ lưu vào session

            int role = user.getRoleId();
            switch (role) {
                case 1: resp.sendRedirect(req.getContextPath() + "/user/home"); break;
                case 2: resp.sendRedirect(req.getContextPath() + "/manager/home"); break;
                case 3: resp.sendRedirect(req.getContextPath() + "/admin/home"); break;
                default: resp.sendRedirect("login.jsp?error=role");
            }
        } else {
            resp.sendRedirect("login.jsp?error=invalid");
        }
    }
}
