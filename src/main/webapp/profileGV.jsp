<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Lớp Học Tán Gái Tây - Tin Nhắn Chung Lớp</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css">
</head>
<style>
.nav-item-main {
	background-color: #80C1EE;
}
.nav-item-active {
	background-color: white;
	color: black;
}
.nav-link {
	color: black;
}
.nav-item-main {
	font-weight: 500;
	padding: 10px 0;
	transition: all 0.3s ease;
}
.nav-item-main .nav-link-main:hover {
	color: white;
	text-decoration: none;
}
.nav-item a:hover {
	color: #0056b3;
	text-decoration: none;
}
.nav-tabs-active {
	border-bottom: 3px solid #0056b3;
}
.nav-link-active {
	color: #0056b3;
}
.header i {
	font-size: 30px;
}
.nav-item-active .nav-link-main:hover {
	color: #0056b3;
}
.content .title {
	font-size: 25px;
	font-weight: bold;
}
.content .text {
	margin: 30px;
	font-size: 20px;
}
.list-group-item:hover {
	background-color: #f5f5f5;
}
.content h5, .content p {
	color: black; /* Chuyển thành màu đen */
}
.content .title {
	font-size: 25px;
	font-weight: bold;
}
.content .text {
	margin: 30px;
	font-size: 20px;
}
.btn-rounded {
	border-radius: 20px;
	height: 50px;
	width: 120px;
	font-weight: bold;
	display: flex;
	align-items: center;
	justify-content: center;
}
.btn-choose-file {
	background-color: white;
	border: 2px solid black;
	color: black;
}
.btn-choose-file:hover {
	background-color: #f0f0f0;
	color: black;
}
.btn-save {
	background-color: #007BFF;
	color: white;
}
.btn-save:hover {
	background-color: #0056b3;
	color: white;
}
.text-primary {
	color: rgb(11, 45, 94) !important;
}
</style>
<body>
	<div class="container-main" style="display: flex;">
		<!-- Sidebar -->
		<div class="menu-profile"
			style="width: 17%; min-height: 100vh; padding-top: 20px; background-color: #7FBBE4;">
			<div class="text-center">
				<c:if test="${sessionScope.gv.getAnhDaiDien() != null }">
					<a href="#"><img src="./images/${sessionScope.gv.getIdGiangVien()}/${sessionScope.gv.getAnhDaiDien()}"
						class="rounded-circle img-fluid"
						style="width: 100px; height: 100px; object-fit: cover;"
						alt="User Avatar"></a>
				</c:if>
				<c:if test="${sessionScope.gv.getAnhDaiDien() == null }">
					<a href="#"><img src="./img/avatar.jpg"
						class="rounded-circle img-fluid"
						style="width: 100px; height: 100px; object-fit: cover;"
						alt="User Avatar"></a>
				</c:if>
				<h4 class="mt-2">
					<a href="#" style="text-decoration: none; color: black;">${sessionScope.gv.getHoTen() }
					</a>
				</h4>
			</div>
			<ul class="nav flex-column mt-4"
				style="text-align: center; padding-top: 100px; font-size: 20px;">
				<li class="nav-item nav-item-main "><a
					href="giangVienTrangChuController" class="nav-link nav-link-main">Trang
						Chủ</a></li>
				<li class="nav-item nav-item-main nav-item-active"><a
					href="giangVienProfileController" class="nav-link nav-link-main">My
						Profile</a></li>
				<li class="nav-item nav-item-main"><a
					href="giangVienDangXuatController" class="nav-link nav-link-main">Đăng
						Xuất</a></li>
			</ul>
		</div>
		<!-- Nội dung chính -->
		<div class="main-content" style="width: 83%;">
			<!-- Header -->
			<div class="header p-3"
				style="height: 150px; background-color: #C1E1F4; display: flex; justify-content: space-between; align-items: center;">
				<h2 class="m-0"></h2>
				<div style="margin: -65px 10px 0 0">
					<a href="SinhVienDangNhapController"><i
						class="fas fa-sign-out-alt fa-lg" style="color: black;"></i></a>
				</div>
			</div>
			<!-- Main Content -->
			<main class="col-md-9 col-lg-10 px-md-4" style="margin: 0 auto;">
				<div class="py-4 d-flex align-items-center">
					<h1 class="h2 text-primary me-auto">Thông Tin Giảng Viên:</h1>
				</div>
				<hr style="position: relative; top: -40px">
				<div class="card p-4">
					<div class="row">
						<%-- <c:if test="${not empty dnGV }"> --%>
						<div class="col-md-6">
							<ul class="list-group">
								<li class="list-group-item"><strong>Mã Giảng Viên:</strong>
									${gv.getIdGiangVien()}</li>
								<li class="list-group-item"><strong>Tên Giảng
										Viên:</strong> ${gv.getHoTen()}</li>
								<li class="list-group-item"><strong>Ngày sinh:</strong>
									${gv.getNgaySinh()}</li>
								<li class="list-group-item"><strong>Giới tính:</strong>
									${gv.isGioiTinh() == false?"Nữ":"Nam"}</li>
							</ul>
						</div>
						<div class="col-md-6">
							<ul class="list-group">
								<li class="list-group-item"><strong>Trường:</strong>
									${gv.getTenTruong()}</li>
								<li class="list-group-item"><strong>Email:</strong>
									${gv.getEmail()}</</li>
								<li class="list-group-item"><strong>Khoa:</strong>
									${gv.getKhoa()}</</li>
								<li class="list-group-item"><strong>Tuổi:</strong>
									${java.time.Year.now().getValue() - gv.getNgaySinh().getYear() + 125}</li>
							</ul>
						</div>
						<%-- </c:if> --%>
					</div>
				</div>
				<!-- Form cập nhật thông tin -->
				<div class="card p-4 mt-4">
					<h3 class="text-primary">Cập Nhật Thông Tin</h3>
					<div class="row">
						<form action="giangVienProflieController" method="post"
							enctype="multipart/form-data" style="display: flex;">
							<div class="col-md-6">
								<div class="mb-3">
									<label for="password-old" class="form-label">Nhập lại
										mật khẩu cũ:</label> <input type="password" name="txtmkCU"
										class="form-control" id="password-old">
								</div>
								<div class="mb-3">
									<label for="password-new" class="form-label">Nhập mật
										khẩu mới:</label> <input type="password" name="txtmk1"
										class="form-control" id="password-new">
								</div>
								<div class="mb-3">
									<label for="password-confirm" class="form-label">Xác
										nhận mật khẩu mới:</label> <input type="password" name="txtmk2"
										class="form-control" id="password-confirm">
								</div>
							</div>
							<div
								class="col-md-6 text-center d-flex flex-column align-items-center justify-content-center">
								<h4 class="text-primary mb-3"
									style="margin: -115px 0 0 0; font-size: 30px;">Thay đổi
									ảnh đại diện</h4>
								<input type="file" name="anh" class="form-control mb-3"
									style="width: auto; margin: 40px;">
								<button class="btn btn-save btn-rounded mt-3">Lưu</button>
								<c:if test="${requestScope.submit != null}">
									<b class="tb">${requestScope.submit}</b>
								</c:if>
							</div>
						</form>
					</div>
				</div>
			</main>
		</div>
	</div>
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
