package io.store.controller;

import io.store.dao.impl.CategoryDAOImpl;
import io.store.model.User;
import io.store.model.Category;

import java.io.IOException;
import java.util.List;

import io.store.dao.CategoryDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet({ "/user/home", "/manager/home", "/admin/home", "/category/add", "/category/edit", "/category/delete" })
public class CategoryController extends HttpServlet {

	private CategoryDAO dao = new CategoryDAOImpl();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String uri = req.getRequestURI();
		HttpSession session = req.getSession();
		User user = (User) session.getAttribute("user");

		if (uri.endsWith("/home")) {
			List<Category> list;
			if (user.getRoleId() == 2) { // manager
				list = dao.findByUserId(user.getId());
			} else {
				list = dao.findAll();
			}
			req.setAttribute("list", list);
			req.getRequestDispatcher("/views/category-list.jsp").forward(req, resp);
		}

		if (uri.endsWith("/category/delete")) {
			Long id = Long.parseLong(req.getParameter("id"));
			Category c = dao.findById(id);

			// chỉ cho phép xóa nếu là owner hoặc admin
			if (c != null && (user.getRoleId() == 3 || c.getUser().getId().equals(user.getId()))) {
				dao.delete(id);
			}
			resp.sendRedirect(req.getContextPath() + "/"
					+ (user.getRoleId() == 2 ? "manager/home" : user.getRoleId() == 1 ? "user/home" : "admin/home"));
		}
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String uri = req.getRequestURI();
		HttpSession session = req.getSession();
		User user = (User) session.getAttribute("user");

		if (uri.endsWith("/category/add")) {
			String name = req.getParameter("name");
			Category c = new Category();
			c.setName(name);
			c.setUser(user);
			dao.add(c);
			req.getRequestDispatcher("/views/category-form.jsp").forward(req, resp);
		}

		if (uri.endsWith("/category/edit")) {
			Long id = Long.parseLong(req.getParameter("id"));
			String name = req.getParameter("name");
			Category c = dao.findById(id);

			if (c != null && (user.getRoleId() == 3 || c.getUser().getId().equals(user.getId()))) {
				c.setName(name);
				dao.update(c);
			}
			req.getRequestDispatcher("/views/category-form.jsp").forward(req, resp);
		}

// redirect về home theo role
		String home = user.getRoleId() == 1 ? "user/home" : user.getRoleId() == 2 ? "manager/home" : "admin/home";
		resp.sendRedirect(req.getContextPath() + "/" + home);
	}
}
