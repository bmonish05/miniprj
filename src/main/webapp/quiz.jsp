
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, model.Question" %>

<!DOCTYPE html>
<html>
<head>
<title>Quiz</title>

<style>
body {
    margin:0;
    font-family: Arial;
    background: linear-gradient(135deg,#43cea2,#185a9d);
}

.container {
    width:70%;
    margin:60px auto;
    background:white;
    padding:30px;
    border-radius:10px;
}

/* TOP RIGHT BUTTON */
.top-btn {
    position: fixed;
    top: 20px;
    right: 30px;
}

.top-btn button {
    padding:12px 25px;
    background: green;
    color:white;
    border:none;
    border-radius:6px;
    cursor:pointer;
    font-size:16px;
}

.top-btn button:hover {
    background: darkgreen;
}

.question {
    margin:15px 0;
    padding:15px;
    background:#f5f5f5;
    border-radius:8px;
}
</style>
</head>

<body>

<%
List<Question> quiz = (List<Question>) session.getAttribute("quiz");
if(quiz == null){
    response.sendRedirect("login.jsp");
    return;
}
%>

<form action="submit" method="post">

<!-- TOP RIGHT SUBMIT -->
<div class="top-btn">
    <button type="submit">Submit Quiz</button>
</div>

<div class="container">
<h2>Online Quiz</h2>

<%
for(int i=0;i<quiz.size();i++){
    Question q = quiz.get(i);
%>

<div class="question">
<p><%= (i+1)+". "+q.getQuestion() %></p>

<%
String[] opts = q.getOptions();
for(int j=0;j<opts.length;j++){
%>
<label>
<input type="radio" name="q<%=i%>" value="<%=j%>">
<%= opts[j] %>
</label><br>
<% } %>

</div>

<% } %>

</div>
</form>

</body>
</html>

