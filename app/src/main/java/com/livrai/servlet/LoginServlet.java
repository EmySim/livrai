package com.livrai.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.livrai.bean.User;
import com.livrai.dao.UserDao;

/**
 * Servlet implementation class LoginServlet
 */
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        if (session != null && session.getAttribute("userId") != null) {
            response.sendRedirect(request.getContextPath());
        } else {
            this.getServletContext().getRequestDispatcher("/WEB-INF/login.jsp").forward(request, response);
        }
    }

    @Override
protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    String email = request.getParameter("email");
    String password = request.getParameter("password");
    
    System.out.println("DEBUG: Email reçu = " + email);
    System.out.println("DEBUG: Password reçu = " + password);

    UserDao userDao = new UserDao();
    User user = userDao.getUserByEmail(email);
    
    System.out.println("DEBUG: User trouvé = " + (user != null ? user.getEmail() : "NULL"));
    if (user != null) {
        System.out.println("DEBUG: Password DB = " + user.getPassword());
        System.out.println("DEBUG: Password match = " + user.getPassword().equals(password));
    }

    if (user != null && user.getPassword().equals(password)) {
        System.out.println("DEBUG: Login réussi !");
        HttpSession session = request.getSession();
        session.setAttribute("userId", user.getId());
        request.setAttribute("email", email);
        response.sendRedirect(request.getContextPath());
    } else {
        System.out.println("DEBUG: Login échoué !");
        doGet(request, response);
    }

}
