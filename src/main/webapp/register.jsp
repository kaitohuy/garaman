<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <title>Register — GaraMan</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
  <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;600;700&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="assets/css/home.css" />
  <link rel="stylesheet" href="assets/css/auth.css" />
</head>
<body id="body">
  <header class="site-header">
    <div class="container header-row">
      <a href="index.jsp" class="logo">GaraMan</a>
      <div class="auth">
        <a class="btn btn-ghost" href="login.jsp">Login</a>
      </div>
    </div>
  </header>

  <main class="auth-wrap">
    <div class="auth-card">
      <h1 class="auth-title">Create your account</h1>
      <p class="auth-sub">Choose your role and fill the details below.</p>

      <form method="post" action="RegisterServlet" class="auth-form" autocomplete="off" id="registerForm" novalidate>
        <!-- Role -->
        <div class="form-field">
          <label>Role</label>
          <div class="role-switch">
            <label><input type="radio" name="role" value="CUSTOMER" checked /> Customer</label>
            <label><input type="radio" name="role" value="STAFF" /> Staff</label>
          </div>
        </div>

        <!-- Account -->
        <div class="form-grid">
          <div class="form-field">
            <label for="username">Username</label>
            <input id="username" name="username" type="text" required maxlength="64" />
          </div>
          <div class="form-field">
            <label for="email">Email</label>
            <input id="email" name="email" type="email" required maxlength="128" />
          </div>
        </div>

        <div class="form-grid">
          <div class="form-field">
            <label for="password">Password</label>
            <input id="password" name="password" type="password" required minlength="4" maxlength="128" />
          </div>
          <div class="form-field">
            <label for="confirmPassword">Confirm Password</label>
            <input id="confirmPassword" name="confirmPassword" type="password" required minlength="4" maxlength="128" />
          </div>
        </div>

        <!-- Person Name -->
        <div class="form-grid">
          <div class="form-field">
            <label for="firstName">First name</label>
            <input id="firstName" name="firstName" type="text" required maxlength="64" />
          </div>
          <div class="form-field">
            <label for="middleName">Middle name (optional)</label>
            <input id="middleName" name="middleName" type="text" maxlength="64" />
          </div>
          <div class="form-field">
            <label for="lastName">Last name</label>
            <input id="lastName" name="lastName" type="text" required maxlength="64" />
          </div>
        </div>

        <!-- Contact -->
        <div class="form-grid">
          <div class="form-field">
            <label for="phone">Phone</label>
            <input id="phone" name="phone" type="tel" required maxlength="32" />
          </div>
          <div class="form-field">
            <label for="dateOfBirth">Date of birth</label>
            <input id="dateOfBirth" name="dateOfBirth" type="date" />
          </div>
        </div>

        <!-- Address (simple) -->
        <div class="form-grid">
          <div class="form-field">
            <label for="streetNumber">Street no.</label>
            <input id="streetNumber" name="streetNumber" type="text" maxlength="32" />
          </div>
          <div class="form-field">
            <label for="streetName">Street name</label>
            <input id="streetName" name="streetName" type="text" maxlength="128" />
          </div>
          <div class="form-field">
            <label for="ward">Ward</label>
            <input id="ward" name="ward" type="text" maxlength="64" />
          </div>
        </div>
        <div class="form-grid">
          <div class="form-field">
            <label for="city">City</label>
            <input id="city" name="city" type="text" maxlength="64" />
          </div>
          <div class="form-field">
            <label for="province">Province</label>
            <input id="province" name="province" type="text" maxlength="64" />
          </div>
        </div>

        <!-- Role-specific -->
        <div class="form-field hidden">
          
        </div>

		<div class="form-grid hidden" id="staffFields">
          <div class="form-field">
            <label for="position">Position</label>
          	<input id="position" name="position" type="text" maxlength="64" placeholder="Manager / Sales / Warehouse / Technician" />
          </div>
          <div class="form-field">
            <label for="specialization">Specialization</label>
            <input id="specialization" name="specialization" type="text" maxlength="64" placeholder="Automotive / Rebuild / Service / ...." />
          </div>
        </div>
        <!-- Actions -->
        <div class="form-actions">
          <button class="btn btn-primary" type="submit">Create Account</button>
          <a class="btn btn-ghost" href="index.jsp" type="button">Back</a>
        </div>
      </form>

      <p class="switch">Already have an account? <a href="login.jsp">Login here</a>.</p>
    </div>
  </main>
<script>
  document.addEventListener('DOMContentLoaded', () => {
    const staffFields = document.getElementById('staffFields');
    const position = document.getElementById('position');
    const roleInputs = document.querySelectorAll('input[name="role"]');
    const form = document.getElementById('registerForm');

    function updateRoleUI() {
      const selected = document.querySelector('input[name="role"]:checked')?.value || 'CUSTOMER';
      const isStaff = selected === 'STAFF';
      staffFields.classList.toggle('hidden', !isStaff);
      position.required = isStaff;
      position.disabled = !isStaff;
      if (!isStaff) position.value = '';
    }
    roleInputs.forEach(r => r.addEventListener('change', updateRoleUI));
    updateRoleUI();
  });
</script>
</body>
</html>
