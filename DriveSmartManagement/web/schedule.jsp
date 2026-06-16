<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="model.SessionBean" %>
<%@ include file="header.html" %>

    <div>
        <p><a href="index.jsp">&larr; Back to Landing Page</a> | <a href="book_session.jsp">➕ Book Another Session</a></p>
        <h2>Centralized Training Sessions Schedule</h2>
        
        <table>
            <thead>
                <tr>
                    <th>Session ID</th>
                    <th>Student Name</th>
                    <th>Branch Location</th>
                    <th>Lesson Type</th>
                    <th>Status</th>
                </tr>
            </thead>
            <tbody>
                <%
                    List<SessionBean> sessionList = (List<SessionBean>) request.getAttribute("sessionList");
                    if (sessionList != null && !sessionList.isEmpty()) {
                        for (SessionBean s : sessionList) {
                %>
                <tr>
                    <td><%= s.getSessionId() %></td>
                    <td><%= s.getStudentName() %></td>
                    <td><%= s.getBranchLocation() %></td>
                    <td><%= s.getLessonType() %></td>
                    <td>
                        <span style="background-color: #d4edda; color: #155724; padding: 3px 8px; border-radius: 3px; font-weight: bold;">
                            <%= s.getStatus() %>
                        </span>
                    </td>
                </tr>
                <%
                        }
                    } else {
                %>
                <tr>
                    <td colspan="5" style="text-align: center; color: #7f8c8d;">No training sessions scheduled at this moment.</td>
                </tr>
                <%
                    }
                %>
            </tbody>
        </table>
    </div>

<%@ include file="footer.jsp" %>