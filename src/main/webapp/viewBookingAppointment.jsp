<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/flatpickr/dist/flatpickr.min.css">
<script src="https://cdn.jsdelivr.net/npm/flatpickr"></script>
<style>
.form-card {
	padding: 16px;
	background-color: #fff;
}

.form-card .row {
	display: grid;
	grid-template-columns: 1fr 1fr; /* 2 cột bằng nhau */
	gap: 20px; /* Khoảng cách giữa các ô */
}

/* Trường "Notes" sẽ chiếm trọn 2 cột */
.form-card .col-1 {
	grid-column: 1/-1;
}

/* Định dạng chung cho các trường input và label */
.form-card label {
	display: block;
	margin-bottom: 6px;
	font-weight: 600;
	font-size: 14px;
	color: #333;
}

.form-card input[type="text"], .form-card input[type="date"], .form-card input[type="time"],
	.form-card textarea {
	width: 100%;
	padding: 10px 12px;
	border: 1px solid #e2e8f0; /* Màu viền xám nhạt */
	border-radius: 10px;
	font-size: 16px;
	font-family: inherit;
	box-sizing: border-box; /* Đảm bảo padding không làm vỡ layout */
}

.form-card textarea {
	resize: vertical;
}

/* CSS cho Icon của Flatpickr */
.flatpickr-wrapper {
	position: relative;
	width: 100%;
}

.flatpickr-wrapper input {
	width: 100%;
	box-sizing: border-box;
}

.flatpickr-wrapper .input-icon {
	position: absolute;
	top: 50%;
	right: 12px;
	transform: translateY(-50%);
	cursor: pointer;
	opacity: 0.7;
	font-size: 1.1em;
	color: #555;
}

.flatpickr-wrapper .input-icon:hover {
	opacity: 1;
}
</style>

<%-- 3. NỘI DUNG HTML CỦA FORM --%>
<form class="form-card" method="post" action="booking">
	<div class="row">
		<div>
			<label for="firstName">First name</label> <input id="firstName"
				name="firstName" required value="${personName.firstName}" />
		</div>
		<div>
			<label for="middleName">Middle name</label> <input id="middleName"
				name="middleName" value="${personName.middleName}" />
		</div>
		<div>
			<label for="lastName">Last name</label> <input id="lastName"
				name="lastName" required value="${personName.lastName}" />
		</div>
		<div>
			<label for="phone">Phone</label> <input id="phone" name="phone"
				required value="${customer.phone}" />
		</div>
		
		<%-- Ô chọn ngày (đã sửa) --%>
		<div>
			<label for="date">Preferred date</label>
			<div class="flatpickr-wrapper" id="date-wrapper">
				<input id="date" name="date" type="text" required
					placeholder="dd-mm-yyyy" data-input />
				<a class="input-icon" data-toggle>📅</a>
			</div>
		</div>
		
		<%-- Ô chọn giờ (đã sửa) --%>
		<div>
			<label for="time">Preferred time</label>
			<div class="flatpickr-wrapper" id="time-wrapper">
				<input id="time" name="time" type="text" required
					placeholder="-- : --" data-input />
				<a class="input-icon" data-toggle>⏰</a>
			</div>
		</div>
		
		<div class="col-1">
			<label for="note">Notes</label>
			<textarea id="note" name="note" rows="3"
				placeholder="Vehicle plate, issues, etc."></textarea>
		</div>
	</div>

	<div
		style="margin-top: 12px; display: flex; gap: 10px; justify-content: flex-end">
		<button class="btn btn-ghost" type="button"
			onclick="this.closest('dialog').close()">Cancel</button>
		<button class="btn btn-primary" type="submit">Confirm Booking</button>
	</div>
</form>

<%-- 4. SCRIPT KHỞI TẠO FLATPICKR --%>
<script>
    flatpickr("#date-wrapper", {
        wrap: true,
        dateFormat: "Y-m-d", 
        altInput: true,     
        altFormat: "d-m-Y", 
    });

    flatpickr("#time-wrapper", {
        wrap: true,
        enableTime: true,
        noCalendar: true,
        dateFormat: "H:i",
        time_24hr: true
    });
</script>