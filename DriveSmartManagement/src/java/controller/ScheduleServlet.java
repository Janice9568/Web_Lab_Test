package controller;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.SessionDAO;
import model.SessionBean;

@WebServlet("/ScheduleServlet")
public class ScheduleServlet extends HttpServlet {
    private SessionDAO sessionDAO;
    private static final long serialVersionUID = 1L;

    public void init(){
        sessionDAO = new SessionDAO();
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException{
        List<SessionBean> list = new ArrayList<>();
        list = sessionDAO.getAllSessions();
        request.setAttribute("sessionList", list);
        RequestDispatcher rd = request.getRequestDispatcher("schedule.jsp");
        rd.forward(request, response);
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}