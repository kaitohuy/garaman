<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<c:if test="${empty viewMode}">
	<c:redirect url="home" />
</c:if>

<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1" />
<title>GaraMan — <c:choose>
		<c:when test="${isPublic}">Welcome</c:when>
		<c:when test="${isCustomer}">Customer</c:when>
		<c:otherwise>Staff</c:otherwise>
	</c:choose> View
</title>
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
<link
	href="https://fonts.googleapis.com/css2?family=Inter:wght@400;600;700&display=swap"
	rel="stylesheet">
<link rel="stylesheet" href="assets/css/home.css" />
<link rel="stylesheet" href="assets/css/flash_message.css" />
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/booking.css" />
</head>
<body>
	<%@ include file="/flash_message.jsp"%>
	<%@ include file="/partials/navbar.jspf"%>

	<!-- Hero -->
	<section class="hero">
		<div class="container hero-inner">
			<div class="hero-copy">
				<h1>${h1}</h1>
				<p>${p1}</p>

				<div class="hero-cta">
					<c:choose>
						<c:when test="${isPublic}">
							<a class="btn btn-primary" href="login.jsp">Login</a>
							<a class="btn btn-ghost" href="register.jsp">Register</a>
						</c:when>
						<c:otherwise>
							<a class="btn btn-primary ${isCustomer ? 'js-open-booking' : ''}"
								href="${ctaHref}"
								<c:if test="${isCustomer}">data-src="${pageContext.request.contextPath}/booking-form"</c:if>>
								${ctaText} </a>
							<c:if test="${isCustomer}">
								<a class="btn btn-ghost" href="#services">Learn more</a>
							</c:if>
						</c:otherwise>
					</c:choose>
				</div>
			</div>

			<div class="hero-visual">
				<div class="mockup">
					<div class="mockup-header">
						<span></span><span></span><span></span>
					</div>
					<div class="mockup-body">
						<div class="card">
							<div>
								<strong> <c:choose>
										<c:when test="${isCustomer}">Available Slots Today</c:when>
										<c:when test="${isStaff}">Today's Appointments</c:when>
										<c:otherwise>Get Started</c:otherwise>
									</c:choose>
								</strong>
								<p>
									<c:choose>
										<c:when test="${isCustomer}">Plenty of options</c:when>
										<c:when test="${isStaff}">${totalAppointments} appointments</c:when>
										<c:otherwise>Login to access your dashboard</c:otherwise>
									</c:choose>
								</p>
							</div>

							<c:choose>
								<c:when test="${isCustomer}">
									<a class="chip js-open-booking" href="${ctaHref}"
										data-src="${pageContext.request.contextPath}/booking-form">Pick
										a time</a>
								</c:when>
								<c:when test="${isStaff}">
									<a class="chip" href="reception">View</a>
								</c:when>
								<c:otherwise>
									<a class="chip" href="login.jsp">Login</a>
								</c:otherwise>
							</c:choose>
						</div>

						<div class="card">
							<div>
								<strong><c:out
										value="${isStaff ? 'Spare Parts in Stock' : 'Popular Services'}" /></strong>
								<p>
									<c:choose>
										<c:when test="${isStaff}">${totalSpareParts} items</c:when>
										<c:otherwise>Oil change, Brake, A/C</c:otherwise>
									</c:choose>
								</p>
							</div>
							<a class="chip" href="#services"> <c:out
									value="${isStaff ? 'Check' : 'Explore'}" />
							</a>
						</div>

						<div class="card">
							<div>
								<strong><c:out
										value="${isStaff ? 'Pending Appointments' : 'Need Help?'}" /></strong>
								<p>
									<c:choose>
										<c:when test="${isStaff}">${pendingAppointments} pending</c:when>
										<c:otherwise>Call or message us</c:otherwise>
									</c:choose>
								</p>
							</div>
							<a class="chip" href="${isStaff ? 'reception' : '#contact'}">
								<c:out value="${isStaff ? 'Process' : 'Contact'}" />
							</a>
						</div>
					</div>
				</div>
			</div>
		</div>
	</section>

	<!-- Services -->
	<section id="services" class="section">
		<div class="container">
			<h2 class="section-title">Highlighted Services</h2>
			<div class="grid-3">
				<div class="feature">
					<div class="icon">🛠️</div>
					<h3>
						<c:out
							value="${isStaff ? 'Work Orders' : 'Vehicle Reception & Assignment'}" />
					</h3>
					<p>
						<c:out
							value="${isStaff
              ? 'Create/track work orders and technician assignments.'
              : 'Select requested services and parts, then assign technicians accordingly.'}" />
					</p>
				</div>
				<div class="feature">
					<div class="icon">📦</div>
					<h3>Spare Parts Management</h3>
					<p>Track imports, monitor inventory, and record usage.</p>
				</div>
				<div class="feature">
					<div class="icon">🧾</div>
					<h3>Billing & Payments</h3>
					<p>Create invoices instantly and generate reports.</p>
				</div>
			</div>
		</div>
	</section>

	<!-- Workflow -->
	<section id="how-it-works" class="section muted">
		<div class="container">
			<h2 class="section-title">How It Works</h2>
			<div class="steps">
				<div class="step">
					<div class="step-number">1</div>
					<h4>
						<c:out value="${isStaff ? 'Check Schedule' : 'Book Online'}" />
					</h4>
					<p>
						<c:out
							value="${isStaff
            ? 'Review incoming bookings and plan capacity.'
            : 'Select the date and time, then confirm customer details.'}" />
					</p>
				</div>
				<div class="step">
					<div class="step-number">2</div>
					<h4>
						<c:out
							value="${isStaff ? 'Receive & Assign' : 'Vehicle Reception'}" />
					</h4>
					<p>
						<c:out
							value="${isStaff
            ? 'Receive vehicles and assign technicians.'
            : 'Choose required services and assign a technician.'}" />
					</p>
				</div>
				<div class="step">
					<div class="step-number">3</div>
					<h4>Complete & Checkout</h4>
					<p>Issue the invoice and confirm payment with the customer.</p>
				</div>
			</div>
		</div>
	</section>

	<!-- Footer -->
	<footer id="contact" class="site-footer">
		<div class="container footer-row">
			<div>
				<div class="logo">GaraMan</div>
				<p>
					© <span id="year"></span> GaraMan. All rights reserved.
				</p>
			</div>
			<div class="footer-links">
				<a href="#services">Services</a> <a href="#how-it-works">Workflow</a>
				<a href="mailto:contact@garaman.local">contact@garaman.local</a>
			</div>
		</div>
	</footer>

	<c:if test="${isCustomer}">
		<dialog id="bookingModal" class="modal">
		<div class="modal-header">
			<div class="modal-title">Book an Appointment</div>
			<button class="btn-icon modal-close" type="button" id="btnCloseModal"
				aria-label="Close">✕</button>
		</div>
		<div class="modal-body" id="modalBody">
			<div class="skeleton"></div>
		</div>
		</dialog>
	</c:if>

	<script>
    function updateCopyrightYear() {
      document.getElementById('year').textContent = new Date().getFullYear();
    }
    function handleLogoutMessage() {
      const params = new URLSearchParams(location.search);
      if (params.get('logout') === '1') {
        const alertBox = document.createElement('div');
        alertBox.textContent = 'You have been logged out.';
        alertBox.className = 'flash flash-success';
        document.body.appendChild(alertBox);
        setTimeout(() => alertBox.remove(), 3000);
      }
    }
    function setupBookingModal() {
      const modal = document.getElementById('bookingModal');
      if (!modal) return;
      const openers = document.querySelectorAll('.js-open-booking');
      const modalBody = document.getElementById('modalBody');
      const btnClose = document.getElementById('btnCloseModal');
      function openModal(e) {
        e.preventDefault();
        modalBody.innerHTML = '<div class="skeleton"></div>';
        const urlToFetch = this.dataset.src;
        fetch(urlToFetch)
          .then(r => r.text())
          .then(html => { modalBody.innerHTML = html; })
          .catch(() => { modalBody.innerHTML = '<p style="color:red;">Failed to load form.</p>'; });
        modal.showModal();
      }
      openers.forEach(b => b.addEventListener('click', openModal));
      btnClose.addEventListener('click', () => modal.close());
      modal.addEventListener('click', (e) => {
        const rect = modal.getBoundingClientRect();
        if (e.clientX < rect.left || e.clientX > rect.right || e.clientY < rect.top || e.clientY > rect.bottom) modal.close();
      });
    }
    document.addEventListener('DOMContentLoaded', function () {
      updateCopyrightYear();
      handleLogoutMessage();
      setupBookingModal();
    });
  </script>
</body>
</html>
