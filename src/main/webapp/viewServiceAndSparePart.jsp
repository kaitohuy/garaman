<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Service and Spare</title>
<link rel="stylesheet" href="assets/css/home.css" />
<link rel="stylesheet" href="assets/css/flash_message.css" />
<link rel="stylesheet" href="assets/css/appointmentDetail.css" />
<style>

</style>
</head>
<body>
	<%@ include file="/partials/navbar.jspf"%>

	<main class="page-wrap">
		<div class="card-panel">

			<div class="toolbar">
				<div class="btn-row-left">
					<a class="btn btn-ghost" href="reception">← Back</a>
				</div>
				<div class="toolbar-center">
					<h2 class="toolbar-note">Appointment detail overview</h2>
				</div>
			</div>

			<h2 class="page-title">
				View Service and Spare — Appointment <c:out
						value="${appointmentCode}" />
			</h2>

			<div class="grid2">

				<!-- SERVICES TABLE -->
				<section class="subcard">
					<div class="sub-header-row">
						<div class="section-title-sm">Services</div>
						<form method="get" action="add-service">
							<input type="hidden" name="appointmentId"
								value="${appointmentId}">
							<button class="btn btn-primary" type="submit">Add New
								Service</button>
						</form>
					</div>

					<div class="table-wrap">
						<table class="table">
							<thead>
								<tr>
									<th style="width: 40px">#</th>
									<th>Name</th>
									<th>Description</th>
									<th class="num">Price</th>
									<th style="text-align: center;">Delete</th>
								</tr>
							</thead>
							<tbody>
								<c:choose>
									<c:when test="${empty services}">
										<tr>
											<td colspan="5" style="text-align: center; color: #888;">No
												service selected</td>
										</tr>
									</c:when>
									<c:otherwise>
										<c:set var="idx" value="1" />
										<c:forEach var="s" items="${services}">
											<tr>
												<td>${idx}</td>
												<td>${s.serviceName}</td>
												<td>${s.serviceDescription}</td>
												<td class="num"><fmt:formatNumber
														value="${s.servicePrice}" type="number"
														groupingUsed="true" maxFractionDigits="0" /></td>
												<td style="text-align: center;">
													<form method="post" action="delete-service"
														style="display: inline;">
														<input type="hidden" name="appointmentId"
															value="${appointmentId}" /> <input type="hidden"
															name="serviceId" value="${s.serviceId}" />
														<button class="btn btn-ghost btn-danger" type="submit">✕</button>
													</form>
												</td>
											</tr>
											<c:set var="idx" value="${idx + 1}" />
										</c:forEach>
									</c:otherwise>
								</c:choose>
							</tbody>
						</table>
					</div>
				</section>

				<!-- SPARE PART TABLE -->
				<section class="subcard">
					<div class="sub-header-row">
						<div class="section-title-sm">Spare Parts</div>
						<form method="get" action="add-sparepart">
							<input type="hidden" name="appointmentId"
								value="${appointmentId}">
							<button class="btn btn-primary" type="submit">Add New
								SparePart</button>
						</form>
					</div>

					<div class="table-wrap">
						<table class="table">
							<thead>
								<tr>
									<th style="width: 40px">#</th>
									<th>Name</th>
									<th>Part Code</th>
									<th class="num">Quantity</th>
									<th class="num">Total Price</th>
									<th style="text-align: center;">Delete</th>
								</tr>
							</thead>
							<tbody>
								<c:choose>
									<c:when test="${empty parts}">
										<tr>
											<td colspan="6" style="text-align: center; color: #888;">No
												spare part usage</td>
										</tr>
									</c:when>
									<c:otherwise>
										<c:set var="pidx" value="1" />
										<c:forEach var="p" items="${parts}">
											<tr>
												<td>${pidx}</td>
												<td>${p.sparePartName}</td>
												<td>${p.partCode}</td>
												<td class="num">${p.quantity}</td>
												<td class="num"><fmt:formatNumber
														value="${p.totalPrice}" type="number" groupingUsed="true"
														maxFractionDigits="0" /></td>
												<td style="text-align: center;">
													<form method="post" action="delete-sparepart"
														style="display: inline;">
														<input type="hidden" name="appointmentId"
															value="${appointmentId}" /> <input type="hidden"
															name="sparePartId" value="${p.sparePartId}" />
														<button class="btn btn-ghost btn-danger" type="submit">✕</button>
													</form>
												</td>
											</tr>
											<c:set var="pidx" value="${pidx + 1}" />
										</c:forEach>
									</c:otherwise>
								</c:choose>
							</tbody>
						</table>
					</div>
				</section>

			</div>
			<!-- /.grid2 -->

			<!-- totals box -->
			<div class="totals-box">
				<div class="totals-values">
					<div>
						<span class="label">Total Service Price</span> <span class="value"><fmt:formatNumber
								value="${totalServicePrice}" type="number" groupingUsed="true"
								maxFractionDigits="0" /></span>
					</div>
					<div>
						<span class="label">Total SparePart Price</span> <span
							class="value"><fmt:formatNumber value="${totalSparePrice}"
								type="number" groupingUsed="true" maxFractionDigits="0" /></span>
					</div>
					<div>
						<span class="label">Grand Total</span> <span class="value"><fmt:formatNumber
								value="${grandTotal}" type="number" groupingUsed="true"
								maxFractionDigits="0" /></span>
					</div>
				</div>
			</div>

			<h2 class="page-title" style="margin-top: 24px;">
				View Technician — Appointment <c:out
						value="${appointmentCode}" />
			</h2>
			
			<div class="grid2">
				<!-- TECHNICIAN TABLE -->
				<section class="subcard">
					<div class="sub-header-row">
						<div class="section-title-sm">Technicians</div>
						<form method="get" action="add-technician">
							<input type="hidden" name="appointmentId"
								value="${appointmentId}">
							<button class="btn btn-primary" type="submit">Add
								Technician</button>
						</form>
					</div>

					<div class="table-wrap">
						<table class="table">
							<thead>
								<tr>
									<th style="width: 40px;">#</th>
									<th>Full Name</th>
									<th>Specialization</th>
									<th style="text-align: center;">Delete</th>
								</tr>
							</thead>
							<tbody>
								<c:choose>
									<c:when test="${empty technicians}">
										<tr>
											<td colspan="4" style="text-align: center; color: #888;">No
												technician assigned</td>
										</tr>
									</c:when>
									<c:otherwise>
										<c:set var="tidx" value="1" />
										<c:forEach var="t" items="${technicians}">
											<tr>
												<td>${tidx}</td>
												<td>${t.fullName}</td>
												<td>${t.specialization}</td>
												<td style="text-align: center;">
													<form method="post" action="delete-technician"
														style="display: inline;">
														<input type="hidden" name="appointmentId"
															value="${appointmentId}" /> <input type="hidden"
															name="technicianId" value="${t.id}" />
														<button class="btn btn-ghost btn-danger" type="submit">✕</button>
													</form>
												</td>
											</tr>
											<c:set var="tidx" value="${tidx + 1}" />
										</c:forEach>
									</c:otherwise>
								</c:choose>
							</tbody>
						</table>
					</div>
				</section>
			</div>
			<div class="technician-footer-row">
				<form method="post" action="update-appointment-status"
					style="display: inline;">
					<input type="hidden" name="appointmentId" value="${appointmentId}" />
					<input type="hidden" name="status" value="COMPLETED" />
					<button class="btn btn-primary" type="submit">Mark as
						Completed</button>
				</form>
			</div>

		</div>
	</main>
</body>
</html>
