<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <title>Login — GaraMan</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
  <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;600;700&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="assets/css/home.css" />
  <link rel="stylesheet" href="assets/css/auth.css" />
  <link rel="stylesheet" href="assets/css/flash_message.css" />
</head>
<body id="body">
<%@ include file="/flash_message.jsp" %>

  <header class="site-header">
    <div class="container header-row">
      <a href="index.jsp" class="logo">GaraMan</a>
      <div class="auth">
        <a class="btn btn-ghost" href="register.jsp">Register</a>
      </div>
    </div>
  </header>

  <main class="auth-wrap">
    <div class="auth-card">
      <h1 class="auth-title">Welcome back</h1>
      <p class="auth-sub">Log in to continue.</p>

      <form method="post" action="LoginServlet" class="auth-form" autocomplete="off" novalidate>

        <div class="form-field">
          <label>Login as</label>
          <div class="role-switch">
            <label><input type="radio" name="role" value="CUSTOMER" checked /> Customer</label>
            <label><input type="radio" name="role" value="STAFF" /> Staff</label>
          </div>
        </div>

        <!-- USERNAME -->
        <div class="form-field">
          <label for="username">Username</label>
          <input id="username" name="username" type="text" required maxlength="64" />
          <small class="hint">Enter your account username</small>
        </div>

        <!-- PASSWORD -->
        <div class="form-field">
          <label for="password">Password</label>
          <input id="password" name="password" type="password" required minlength="6" maxlength="128" />
        </div>

        <!-- ACTIONS -->
        <div class="form-actions">
          <button class="btn btn-primary" type="submit">Login</button>
          <a class="btn btn-ghost" href="index.jsp" type="button">Back</a>
        </div>
      </form>

      <p class="switch">Don’t have an account? <a href="register.jsp">Create one</a>.</p>
    </div>
  </main>
  <script>
  // Tự ẩn sau 3 giây (nếu tồn tại)
  (function(){
    const el = document.querySelector('.flash');
    if(!el) return;
    setTimeout(()=>{ el.classList.add('hide'); setTimeout(()=>el.remove(), 400); }, 3000);
  })();
</script>
  
</body>
</html>
