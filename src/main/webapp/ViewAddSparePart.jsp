<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<%
// req attributes:
// appointmentId : int
// keyword       : String
// parts         : List<SparePart>
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Spare Part</title>

<!-- bạn có thể bỏ home.css / navbar vì dialog fullscreen hide header bằng CSS -->
<link rel="stylesheet" href="assets/css/home.css" />
<link rel="stylesheet" href="assets/css/flash_message.css" />
<link rel="stylesheet" href="assets/css/dialogModal.css" />
</head>
<body>
	<%-- navbar.jspf có thể include hoặc không; nếu include thì CSS .site-header {display:none;} giống viewAddService.css --%>
	<%@ include file="/partials/navbar.jspf"%>

	<div class="modal-card">

		<!-- header row: Back + Search + Reset -->
		<div class="modal-header-row">

			<div class="left-controls">
				<a class="btn btn-ghost"
					href="service-assignment?appointmentId=${appointmentId}">← Back</a>
			</div>

			<div class="search-area">
				<form class="search-form" method="get" action="add-sparepart">
					<input type="hidden" name="appointmentId" value="${appointmentId}" />
					<input type="text" name="q"
						placeholder="Search part name / code..."
						value="<c:out value='${keyword}'/>" />
					<button class="btn btn-primary" type="submit">Search</button>
					<a class="btn btn-ghost"
						href="add-sparepart?appointmentId=${appointmentId}">Reset</a>
				</form>
			</div>

		</div>

		<h2 class="page-title">Add Spare Part</h2>

		<!-- form chọn nhiều sparepart -->
		<form method="post" action="add-sparepart">
			<input type="hidden" name="appointmentId" value="${appointmentId}" />

			<div class="table-wrap">
				<table class="table" id="partTable">
					<thead>
						<tr>
							<th class="col-num" style="width: 40px">STT</th>
							<th class="col-text">Part Name</th>
							<th class="col-text">Part Code</th>
							<th class="col-center">Unit Price</th>
							<th class="col-center">Quantity</th>
							<th class="col-center" style="white-space: nowrap;">Select</th>
						</tr>
					</thead>
					<tbody>
						<c:choose>
							<c:when test="${empty parts}">
								<tr>
									<td colspan="6" style="text-align: center; color: #888;">No
										spare parts found</td>
								</tr>
							</c:when>
							<c:otherwise>
								<c:set var="idx" value="0" />
								<c:forEach var="p" items="${parts}">
									<tr data-row-index="${idx}">
										<td class="stt-cell row-stt"><c:out value="${idx + 1}" /></td>

										<td class="col-text">${p.name}</td>
										<td class="col-text">${p.partCode}</td>

										<td class="price-cell"><span class="price-val"
											data-price="${p.unitPrice}"></span></td>

										<td class="qty-cell"><input type="number"
											class="qty-input" name="qty_${p.id}" value="1" min="1" /></td>

										<td class="select-cell"><input type="checkbox"
											name="partId" value="${p.id}" /></td>
									</tr>
									<c:set var="idx" value="${idx + 1}" />
								</c:forEach>
							</c:otherwise>
						</c:choose>
					</tbody>
				</table>
			</div>

			<div class="footer-row">
				<!-- Pagination giống bên service -->
				<div class="pagination-controls">
					<button class="btn btn-ghost" type="button" id="btnPrev">Prev</button>
					<span id="pageInfo">Page 1</span>
					<button class="btn btn-ghost" type="button" id="btnNext">Next</button>
				</div>

				<div class="actions-row">
					<button class="btn btn-primary" type="submit">Add Spare
						Part</button>
				</div>
			</div>

		</form>
	</div>

	<!-- JS để format tiền và phân trang client-side (5 rows/page) -->
	<script>
    (function(){
      // 1. Format unit price kiểu "1,500,000"
      const priceSpans = document.querySelectorAll('.price-val');
      priceSpans.forEach(span => {
        const raw = span.getAttribute('data-price');
        if (!raw) {
          span.textContent = '';
          return;
        }
        const num = Math.floor(parseFloat(raw));
        span.textContent = num.toLocaleString('en-US');
        // nếu bạn muốn kiểu vi-VN:
        // span.textContent = num.toLocaleString('vi-VN');
      });

      // 2. Pagination 5 dòng/trang
      const ROWS_PER_PAGE = 5;
      const tableBody = document.querySelector('#partTable tbody');
      const allRows = Array.from(tableBody.querySelectorAll('tr[data-row-index]'));

      let currentPage = 0; // 0-based

      function renderPage() {
        const start = currentPage * ROWS_PER_PAGE;
        const end   = start + ROWS_PER_PAGE;

        allRows.forEach((tr, i) => {
          if (i >= start && i < end) {
            tr.style.display = '';
          } else {
            tr.style.display = 'none';
          }
        });

        // cập nhật STT hiển thị 1..5 trong trang hiện tại
        let displayIdx = start + 1;
		allRows.forEach((tr, i) => {
		  if (i >= start && i < end) {
		    const sttCell = tr.querySelector('.row-stt');
		    if (sttCell) sttCell.textContent = displayIdx++;
		  }
		});

        const pageInfo = document.getElementById('pageInfo');
        const totalPages = Math.max(1, Math.ceil(allRows.length / ROWS_PER_PAGE));
        pageInfo.textContent = 'Page ' + (currentPage+1) + ' / ' + totalPages;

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
