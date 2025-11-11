<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<%
// các attribute đã được servlet set
// appointmentId: int
// keyword: String
// services: List<Service>
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Service</title>
<link rel="stylesheet" href="assets/css/home.css" />
<link rel="stylesheet" href="assets/css/flash_message.css" />
<link rel="stylesheet" href="assets/css/dialogModal.css" />
</head>
<body>
	<%@ include file="/partials/navbar.jspf"%>

	<div class="modal-card">

		<!-- header row: Back + Search + Reset -->
		<div class="modal-header-row">

			<div class="left-controls">
				<a class="btn btn-ghost"
					href="service-assignment?appointmentId=${appointmentId}">← Back</a>
			</div>

			<div class="search-area">
				<form class="search-form" method="get" action="add-service">
					<input type="hidden" name="appointmentId" value="${appointmentId}" />
					<input type="text" name="q" placeholder="Search service..."
						value="<c:out value='${keyword}'/>" />
					<button class="btn btn-primary" type="submit">Search</button>
					<!-- NÚT RESET MỚI -->
					<a class="btn btn-ghost"
						href="add-service?appointmentId=${appointmentId}">Reset</a>
				</form>
			</div>

		</div>

		<h2 class="page-title">Add Service</h2>

		<!-- form chọn nhiều service -->
		<form method="post" action="add-service">
			<input type="hidden" name="appointmentId" value="${appointmentId}" />

			<div class="table-wrap">
				<table class="table" id="serviceTable">
					<thead>
						<tr>
							<th class="col-num" style="width: 40px">STT</th>
							<th class="col-text">Service Name</th>
							<th class="col-text">Description</th>
							<th class="col-center">Price</th>
							<th class="col-center" style="white-space: nowrap;">Select</th>
						</tr>
					</thead>
					<tbody>
						<c:choose>
							<c:when test="${empty services}">
								<tr>
									<td colspan="5" style="text-align: center; color: #888;">No
										services found</td>
								</tr>
							</c:when>
							<c:otherwise>
								<c:set var="idx" value="0" />
								<c:forEach var="s" items="${services}">
									<tr data-row-index="${idx}">
										<td class="stt-cell row-stt"><c:out value="${idx + 1}" /></td>
										<td class="col-text">${s.name}</td>
										<td class="col-text">${s.description}</td>
										<td class="price-cell"><span class="price-val"
											data-price="${s.price}"></span></td>
										<td class="select-cell"><input type="checkbox"
											name="serviceId" value="${s.id}" /></td>
									</tr>
									<c:set var="idx" value="${idx + 1}" />
								</c:forEach>
							</c:otherwise>
						</c:choose>
					</tbody>
				</table>
			</div>

			<div class="footer-row">
				<!-- PAGINATION CONTROLS mới -->
				<div class="pagination-controls">
					<button class="btn btn-ghost" type="button" id="btnPrev">Prev</button>
					<span id="pageInfo">Page 1</span>
					<button class="btn btn-ghost" type="button" id="btnNext">Next</button>
				</div>

				<div class="actions-row">
					<button class="btn btn-primary" type="submit">Add Service</button>
				</div>
			</div>

		</form>

	</div>

	<!-- SCRIPT: format giá + phân trang client-side -->
	<script>
    (function(){
      // ====== 1. FORMAT PRICE ======
      // hiển thị "1,500,000" thay vì "1500000.0"
      // logic: parseFloat -> làm tròn xuống int -> toLocaleString('en-US') -> thay dấu , (bạn có thể đổi locale 'vi-VN')
      const priceSpans = document.querySelectorAll('.price-val');
      priceSpans.forEach(span => {
        const raw = span.getAttribute('data-price');
        if (!raw) {
          span.textContent = '';
          return;
        }
        const num = Math.floor(parseFloat(raw)); // ép bỏ .0
        span.textContent = num.toLocaleString('en-US'); 
        // nếu muốn format kiểu Việt Nam dùng:
        // span.textContent = num.toLocaleString('vi-VN');
      });

      // ====== 2. SIMPLE CLIENT-SIDE PAGINATION ======
      // Mục tiêu: hiện 5 dòng / trang
      const ROWS_PER_PAGE = 5;
      const tableBody = document.querySelector('#serviceTable tbody');
      const allRows = Array.from(tableBody.querySelectorAll('tr[data-row-index]'));

      let currentPage = 0; // zero-based

      function renderPage() {
        const start = currentPage * ROWS_PER_PAGE;
        const end   = start + ROWS_PER_PAGE;

        // ẩn/hiện rows
        allRows.forEach((tr, i) => {
          if (i >= start && i < end) {
            tr.style.display = '';
          } else {
            tr.style.display = 'none';
          }
        });

        // cập nhật STT cột đầu (#) để luôn từ 1..5 trong trang
        let displayIdx = start + 1;
		allRows.forEach((tr, i) => {
		  if (i >= start && i < end) {
		    const sttCell = tr.querySelector('.row-stt');
		    if (sttCell) sttCell.textContent = displayIdx++;
		  }
		});

        // cập nhật text Page X / Y
        const pageInfo = document.getElementById('pageInfo');
        const totalPages = Math.max(1, Math.ceil(allRows.length / ROWS_PER_PAGE));
        pageInfo.textContent = 'Page ' + (currentPage+1) + ' / ' + totalPages;

        // disable prev/next nếu cần
        document.getElementById('btnPrev').disabled = (currentPage === 0);
        document.getElementById('btnNext').disabled = (currentPage >= totalPages-1);
      }

      function gotoPrev() {
        if (currentPage > 0) {
          currentPage--;
          renderPage();
        }
      }

      function gotoNext() {
        const totalPages = Math.ceil(allRows.length / ROWS_PER_PAGE);
        if (currentPage < totalPages-1) {
          currentPage++;
          renderPage();
        }
      }

      document.getElementById('btnPrev').addEventListener('click', gotoPrev);
      document.getElementById('btnNext').addEventListener('click', gotoNext);

      renderPage();
    })();
  </script>
</body>
</html>
