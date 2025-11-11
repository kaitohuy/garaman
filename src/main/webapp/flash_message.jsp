<%
  // Kiểm tra cả thông báo thành công và thất bại
  String successMessage = (String) session.getAttribute("flash_success");
  String errorMessage = (String) session.getAttribute("flash_error");

  String flashMessage = successMessage != null ? successMessage : errorMessage;
  String flashClass = successMessage != null ? "flash-success" : "flash-error";

  if (flashMessage != null) {
%>
  <div class="flash <%= flashClass %>" role="alert">
    <%= flashMessage %>
    <button class="flash-close" onclick="this.parentElement.remove()">X</button>
  </div>
<%
    // Xóa attribute khỏi session để nó chỉ hiện 1 lần
    if (successMessage != null) session.removeAttribute("flash_success");
    if (errorMessage != null) session.removeAttribute("flash_error");
  }
%>

<script>
  // Script tự động ẩn này chỉ cần tồn tại một lần trên trang
  // và nó sẽ tự tìm đến class '.flash' để xử lý
  (function(){
    const el = document.querySelector('.flash');
    if(!el) return;
    setTimeout(()=>{ el.classList.add('hide'); setTimeout(()=>el.remove(), 400); }, 3000);
  })();
</script>