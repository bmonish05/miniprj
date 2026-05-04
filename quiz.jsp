<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*,model.questions" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Quiz Page</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 800px;
            margin: 0 auto;
            padding: 20px;
            background-color: #f5f5f5;
        }
        .quiz-container {
            background-color: white;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
        }
        .question {
            margin-bottom: 30px;
            padding-bottom: 20px;
            border-bottom: 1px solid #ddd;
        }
        .question:last-child {
            border-bottom: none;
        }
        .question p {
            font-weight: bold;
            margin-bottom: 15px;
            color: #333;
        }
        label {
            display: block;
            margin-bottom: 10px;
            cursor: pointer;
            padding: 8px;
            border-radius: 4px;
            transition: background-color 0.2s;
        }
        label:hover {
            background-color: #f0f0f0;
        }
        input[type="radio"] {
            margin-right: 10px;
            cursor: pointer;
        }
        button {
            background-color: #4CAF50;
            color: white;
            padding: 12px 30px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-size: 16px;
            margin-top: 20px;
            width: 100%;
        }
        button:hover {
            background-color: #45a049;
        }
        .header {
            text-align: center;
            margin-bottom: 30px;
        }
    </style>
</head>
<body>

<%
    // FIX 1: Check if user is logged in
    String loggedInUser = (String) session.getAttribute("user");
    if (loggedInUser == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    // This removes BOTH the "Raw Type" and "Unchecked Cast" warnings in Eclipse
    @SuppressWarnings("unchecked")
    List<questions> quiz = (List<questions>) session.getAttribute("quiz");
    
    if (quiz != null && !quiz.isEmpty()) {
%>
    <div class="quiz-container">
        <div class="header">
            <h1>Quiz Time!</h1>
            <p>Welcome, <strong><%= loggedInUser %></strong></p>
            <p>Total Questions: <%= quiz.size() %></p>
        </div>

        <form action="submit" method="post">
            <%
                for (int i = 0; i < quiz.size(); i++) {
                    questions q = quiz.get(i);
            %>
                <div class="question">
                    <p><%= (i + 1) %>. <%= q.getQuestion() %></p>

                    <%
                        String[] opts = q.getOptions();
                        if (opts != null) {
                            for (int j = 0; j < opts.length; j++) {
                    %>
                        <label>
                            <input type="radio" name="q<%=i%>" value="<%=j%>" required>
                            <%= opts[j] %>
                        </label>
                    <%
                            }
                        }
                    %>
                </div>
            <%
                }
            %>
            <button type="submit">Submit Quiz</button>
        </form>
    </div>
<% 
    } else { 
%>
    <div class="quiz-container" style="text-align: center; color: red;">
        <h2>Session Expired or Quiz Not Found</h2>
        <p>Your quiz data is missing.</p>
        <a href="index.jsp" style="display: inline-block; margin-top: 20px; padding: 10px 20px; background-color: #4CAF50; color: white; text-decoration: none; border-radius: 4px;">
            Restart Quiz
        </a>
        <br>
        <a href="logout" style="display: inline-block; margin-top: 10px;">Logout</a>
    </div>
<% 
    } 
%>

</body>
</html>