<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<title>Register</title>

<style>
body {
    margin:0;
    font-family: Arial;
    background: linear-gradient(135deg,#667eea,#764ba2);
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
    animation: fadeIn 0.8s ease;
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
    border-color:#667eea;
    box-shadow:0 0 8px rgba(102,126,234,0.5);
}

button {
    width:100%;
    padding:12px;
    background:#667eea;
    color:white;
    border:none;
    border-radius:6px;
    cursor:pointer;
    transition:0.3s;
}

button:hover {
    transform:scale(1.05);
}

@keyframes fadeIn {
    from {opacity:0; transform:translateY(20px);}
    to {opacity:1; transform:translateY(0);}
}
</style>
</head>

<body>

<div class="container">
<h2>Register</h2>

<form action="register" method="post">
<input type="text" name="username" placeholder="Username" required>
<input type="password" name="password" placeholder="Password" required>
<button>Register</button>
</form>

<p style="text-align:center;">Already user? <a href="login.jsp">Login</a></p>
</div>

</body>
</html>
