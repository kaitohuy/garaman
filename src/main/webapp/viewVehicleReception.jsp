<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.garaman.model.Appointment"%>
<%@ page import="java.time.format.DateTimeFormatter"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<%
List<Appointment> data = (List<Appointment>) request.getAttribute("appointments");
String error = (String) request.getAttribute("error");
DateTimeFormatter DMY = DateTimeFormatter.ofPattern("dd-MM-yyyy");
%>

<c:if test="${not empty sessionScope.flash_success}">
	<div class="flash flash-success">${sessionScope.flash_success}</div>
	<c:remove var="flash_success" scope="session" />
</c:if>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8" />
<title>Vehicle Reception — Appointments</title>
<link rel="stylesheet" href="assets/css/home.css" />
<link rel="stylesheet" href="assets/css/flash_message.css" />
<link rel="stylesheet" href="assets/css/viewVehicleReception.css" />
</head>
<body>
	<%@ include file="/partials/navbar.jspf"%>

	<main class="page-wrap">
		<div class="card-panel">

			<!-- Back + Title cùng 1 dòng -->
			<div class="header-row">
				<a class="btn btn-ghost" href="home?view=staff">← Back</a>
				<h2 class="page-title">Vehicle Reception — Appointments</h2>
				<div class="spacer"></div>
			</div>

			<%
			if (error != null) {
			%>
			<div class="flash flash-error"><%=error%></div>
			<%
			}
			%>

			<div class="table-wrap">
				<table class="table" id="apptTable">
					<thead>
						<tr>
							<th class="stt-col">STT</th>
							<th>Code</th>
							<th>Date</th>
							<th>Time</th>
							<th>Status</th>
							<th>Customer</th>
							<th>Phone</th>
							<th>Note</th>
							<th class="center">Action</th>
						</tr>
					</thead>
					<tbody>
						<%
						if (data == null || data.isEmpty()) {
						%>
						<tr>
							<td colspan="9" style="text-align: center; color: #888;">No
								appointments</td>
						</tr>
						<%
						} else {
						int idx = 0; // dùng làm data-row-index
						for (Appointment a : data) {
							String dateStr = (a.getAppointmentDate() != null) ? a.getAppointmentDate().format(DMY) : "";
						%>
						<tr data-row-index="<%=idx%>">
							<td class="stt-col row-stt">
								<!-- sẽ set bằng JS -->
							</td>
							<td><%=a.getAppointmentCode()%></td>
							<td><%=dateStr%></td>
							<td class="num"><%=a.getAppointmentTime() != null ? a.getAppointmentTime() : ""%></td>
							<td><span
								class="chip <%=a.getStatus() != null ? a.getStatus() : ""%>">
									<%=a.getStatus()%>
							</span></td>
							<td><%=a.getCustomerName() != null ? a.getCustomerName() : ("#" + a.getCustomerId())%></td>
							<td class="num"><%=a.getCustomerPhone() != null ? a.getCustomerPhone() : ""%></td>
							<td><%=a.getNote() != null ? a.getNote() : ""%></td>
							<td class="center">
								<form method="get" action="service-assignment"
									style="display: inline;">
									<input type="hidden" name="appointmentId"
										value="<%=a.getId()%>" />
									<button class="btn btn-primary" type="submit">Open</button>
								</form>
							</td>
						</tr>
						<%
						idx++;
						}
						}
						%>
					</tbody>
				</table>
			</div>

			<!-- Pagination controls -->
			<div class="pager">
				<button class="btn btn-ghost" id="btnPrev" type="button">Prev</button>
				<span class="page-info" id="pageInfo">Page 1</span>
				<button class="btn btn-ghost" id="btnNext" type="button">Next</button>
			</div>

		</div>
	</main>

	<!-- Phân trang client-side: 5 dòng / trang, STT theo trang -->
	<script>
    (function(){
      const ROWS_PER_PAGE = 5;
      const tbody   = document.querySelector('#apptTable tbody');
      const rows    = Array.from(tbody.querySelectorAll('tr[data-row-index]'));
      const prevBtn = document.getElementById('btnPrev');
      const nextBtn = document.getElementById('btnNext');
      const infoEl  = document.getElementById('pageInfo');

      let page = 0;

      function render() {
        const totalPages = Math.max(1, Math.ceil(rows.length / ROWS_PER_PAGE));
        const start = page * ROWS_PER_PAGE;
        const end   = start + ROWS_PER_PAGE;

        rows.forEach((tr, i) => tr.style.display = (i>=start && i<end) ? '' : 'none');

        // cập nhật STT hiển thị 1..5 theo trang
        let stt = start + 1;
		rows.forEach((tr, i) => {
		  if (i>=start && i<end) {
		    const cell = tr.querySelector('.row-stt');
		    if (cell) cell.textContent = stt++;
		  }
		});

        infoEl.textContent = 'Page ' + (page+1) + ' / ' + totalPages;
        prevBtn.disabled = (page === 0);
        nextBtn.disabled = (page >= totalPages - 1);
      }

      prevBtn.addEventListener('click', () => { if (page>0){ page--; render(); } });
      nextBtn.addEventListener('click', () => {
        const totalPages = Math.ceil(rows.length / ROWS_PER_PAGE);
        if (page < totalPages - 1) { page++; render(); }
      });

      render();
    })();
  </script>
</body>
</html>
