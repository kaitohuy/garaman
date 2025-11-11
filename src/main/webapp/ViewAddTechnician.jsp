<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Add Technician</title>
  <link rel="stylesheet" href="assets/css/home.css" />
  <link rel="stylesheet" href="assets/css/flash_message.css" />
  <link rel="stylesheet" href="assets/css/dialogModal.css" />
</head>
<body>
  <%@ include file="/partials/navbar.jspf" %>

  <div class="modal-card">

    <div class="modal-header-row">
      <div class="left-controls">
        <a class="btn btn-ghost"
           href="service-assignment?appointmentId=${appointmentId}">← Back</a>
      </div>

      <div class="search-area">
        <form class="search-form" method="get" action="add-technician">
          <input type="hidden" name="appointmentId" value="${appointmentId}" />
          <input type="text" name="q" placeholder="Search name / specialization..."
                 value="<c:out value='${keyword}'/>" />
          <button class="btn btn-primary" type="submit">Search</button>
          <a class="btn btn-ghost"
             href="add-technician?appointmentId=${appointmentId}">Reset</a>
        </form>
      </div>
    </div>

    <h2 class="page-title">Add Technician</h2>

    <form method="post" action="add-technician">
      <input type="hidden" name="appointmentId" value="${appointmentId}" />

      <div class="table-wrap">
        <table class="table" id="techTable">
          <thead>
            <tr>
              <th class="col-num" style="width:40px">STT</th>
              <th class="col-text">Full Name</th>
              <th class="col-text">Specialization</th>
              <th class="col-center">Select</th>
            </tr>
          </thead>
          <tbody>
            <c:choose>
              <c:when test="${empty technicians}">
                <tr><td colspan="4" style="text-align:center;color:#888;">No technicians found</td></tr>
              </c:when>
              <c:otherwise>
                <c:set var="idx" value="0" />
                <c:forEach var="t" items="${technicians}">
                  <tr data-row-index="${idx}">
                    <td class="stt-cell row-stt"><c:out value="${idx + 1}"/></td>
                    <td class="col-text">${t.fullName}</td>
                    <td class="col-text">${t.specialization}</td>
                    <td class="select-cell">
                      <input type="checkbox" name="technicianId" value="${t.id}" />
                    </td>
                  </tr>
                  <c:set var="idx" value="${idx + 1}" />
                </c:forEach>
              </c:otherwise>
            </c:choose>
          </tbody>
        </table>
      </div>

      <div class="footer-row">
        <div class="pagination-controls">
          <button class="btn btn-ghost" type="button" id="btnPrev">Prev</button>
          <span id="pageInfo">Page 1</span>
          <button class="btn btn-ghost" type="button" id="btnNext">Next</button>
        </div>

        <div class="actions-row">
          <button class="btn btn-primary" type="submit">Add Technician</button>
        </div>
      </div>
    </form>
  </div>

  <script>
    // dùng lại pagination JS như 2 dialog kia
    (function(){
      const ROWS_PER_PAGE = 5;
      const tableBody = document.querySelector('#techTable tbody');
      const allRows = Array.from(tableBody.querySelectorAll('tr[data-row-index]'));
      let currentPage = 0;
      function renderPage() {
        const start = currentPage * ROWS_PER_PAGE;
        const end = start + ROWS_PER_PAGE;
        allRows.forEach((tr, i) => tr.style.display = (i>=start && i<end)? '' : 'none');
        let displayIdx = start + 1;
        allRows.forEach((tr, i) => {
          if (i>=start && i<end) {
            const sttCell = tr.querySelector('.row-stt');
            if (sttCell) sttCell.textContent = displayIdx++;
          }
        });
        const totalPages = Math.max(1, Math.ceil(allRows.length / ROWS_PER_PAGE));
        document.getElementById('pageInfo').textContent = 'Page ' + (currentPage+1) + ' / ' + totalPages;
        document.getElementById('btnPrev').disabled = (currentPage===0);
        document.getElementById('btnNext').disabled = (currentPage>=totalPages-1);
      }
      document.getElementById('btnPrev').addEventListener('click', ()=>{if(currentPage>0){currentPage--;renderPage();}});
      document.getElementById('btnNext').addEventListener('click', ()=>{
        const totalPages = Math.ceil(allRows.length / ROWS_PER_PAGE);
        if(currentPage<totalPages-1){currentPage++;renderPage();}
      });
      renderPage();
    })();
  </script>
</body>
</html>
