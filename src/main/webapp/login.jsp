<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<title>Login</title>

<style>
body {
    margin:0;
    font-family: Arial;
    background: linear-gradient(135deg,#ff758c,#ff7eb3);
    height:100vh;
    display:flex;
    justify-content:center;
    align-items:center;
}

.container {
    background:white;
    padding:40px;
    width:320px;
    border-radius:12px;
    box-shadow:0 10px 25px rgba(0,0,0,0.2);
    animation: slideUp 0.8s ease;
}

h2 { text-align:center; }

input {
    width:100%;
    padding:10px;
    margin:12px 0;
    border-radius:6px;
    border:1px solid #ccc;
    transition:0.3s;
}

input:focus {
    border-color:#ff758c;
    box-shadow:0 0 8px rgba(255,117,140,0.5);
}

button {
    width:100%;
    padding:12px;
    background:#ff758c;
    color:white;
    border:none;
    border-radius:6px;
    cursor:pointer;
}

button:hover {
    transform:scale(1.05);
}

@keyframes slideUp {
    from {opacity:0; transform:translateY(50px);}
    to {opacity:1; transform:translateY(0);}
}
</style>
</head>

<body>

<div class="container">
<h2>Login</h2>

<form action="login" method="post">
<input type="text" name="username" placeholder="Username" required>
<input type="password" name="password" placeholder="Password" required>
<button>Login</button>
</form>

<p style="text-align:center;">New user? <a href="register.jsp">Register</a></p>
</div>

</body>
</html>
