<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="header.html" %>

    <div style="max-width: 500px; margin: 20px auto;">
        <p><a href="index.jsp">&larr; Back to Landing Page</a></p>
        <h2>Register a New Training Session</h2>
  
        
        <form action="BookSessionServlet" method="post">
            <div class="form-group">
                <label for="student_name">Student Name:</label>
                <input type="text" id="student_name" name="student_name" 
                       required placeholder="Enter your name here. e.g., Yap Soo Yan">
            </div>
            
            <div class="form-group">
                <label for="branch_location">Branch Location:</label>
                <select name="branch_location" id="branch_location" required>
                    <option value="Kuala Lumpur">Kuala Lumpur</option>
                    <option value="Penang">Penang</option>
                    <option value="Johor">Johor</option>
                </select>
            </div>
            
            <div class="form-group">
                <label for="lesson_type">Lesson Type:</label>
                <select name="lesson_type" id="lesson_type" required>
                    <option value="Manual Car">Manual Car</option>
                    <option value="Automatic Car">Automatic Car</option>
                    <option value="Motorcycle">Motorcycle</option>
                </select>
            </div>
            
            <button type="submit">Submit Booking Session</button> <Button type="reset">Cancel</button>
        </form>
        
    </div>

<%@ include file="footer.jsp" %>