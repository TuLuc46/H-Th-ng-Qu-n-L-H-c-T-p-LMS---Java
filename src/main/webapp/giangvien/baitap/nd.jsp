<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Lớp Học Tán Gái Tây</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css">
</head>
<style>
html, body {
	display: flex;
	flex-direction: column;
	height: 100vh;
}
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
.nav-item a:hover {
	color: rgb(19, 19, 219);
	text-decoration: none;
}
.nav-tabs-active {
	border-bottom: 3px solid #0056b3;
}
.nav-link-active {
	color: #0056b3;
}
.container-header {
	display: flex;
	justify-content: space-between;
	align-items: center;
}
.container-header i {
	display: flex;
	font-size: 30px;
}
.content .title {
	font-size: 25px;
	font-weight: bold;
}
.content .text {
	margin: 30px;
	font-size: 20px;
}
.nav-content {
	background-color: white;
	padding: 20px;
	margin: 20px 0;
	border-radius: 10px;
}
.left-header {
	display: flex;
	align-items: center;
	gap: 10px;
}
a {
	text-decoration: none;
	color: black;
}
.post-box {
	background-color: white;
	padding: 20px;
	border-radius: 5px;
	box-shadow: 0 0 10px rgba(0, 0, 0, 0.1); /* Hiệu ứng bóng đổ */
	margin-top: 20px;
	border-left: 5px solid #dee3e7;
	/* Viền màu xanh bên trái để tạo điểm nhấn */
}
.post-box {
	background-color: white;
	padding: 25px;
	border-radius: 5px;
	box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
	margin-top: 30px;
	max-width: 95%;
	height: 70%; margin-left : auto;
	margin-right: auto;
	margin-left: auto;
}
.post-box .user-info {
	display: flex;
	align-items: center;
}
.post-box img {
	width: 50px;
	height: 50px;
	border-radius: 50%;
	margin-right: 15px;
}
.xoatb {
	margin-bottom: 5px;
	padding: 10px 10px;
	border: 1px solid;
	border-radius: 10%;
	color: #fff;
	background-color: #7FBBE4;
}
.xoatb:hover {
	color: #fff;
	background-color: red;
}
a.line:hover {
	color: blue;
}
</style>
<body>
	<div class="container-main" style="display: flex;">
		<!-- Sidebar -->
		<div class="menu-profile"
			style="width: 17%; height: 100vh; padding-top: 20px; background-color: #7FBBE4;">
			<div class="text-center">
				<c:if test="${sessionScope.gv.getAnhDaiDien() != null }">
					<a href="#"><img src="./images/${sessionScope.gv.getIdGiangVien()}/${sessionScope.gv.getAnhDaiDien()}" class="rounded-circle img-fluid"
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
				<li class="nav-item nav-item-main"><a
					href="giangVienTrangChuController" class="nav-link nav-link-main">Trang
						Chủ</a></li>
				<li class="nav-item nav-item-main"><a
					href="giangVienProflieController" class="nav-link nav-link-main">My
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
				<h2 class="m-0">${tenLh}</h2>
				<div>
					<a href="giangVienThongBaoController" style="color: black;"> <i
						class="fas fa-bell fa-lg me-3"></i></a> <a
						href="giangVienGiaoTiepController1" style="color: black;"> <i
						class="fas fa-edit fa-lg me-3"></i></a> <a
						href="giangVienDangXuatController" style="color: black;"><i
						class="fas fa-sign-out-alt fa-lg"></i></a>
				</div>
			</div>
			<!-- Menu Điều Hướng -->
			<div class="menu-tabs p-3" style="background-color: #f8f9fa;">
				<ul class="nav"
					style="border-bottom: 1px solid gray; font-weight: bold; font-size: 20px;">
					<li class="nav-item"><a class="nav-link "
						href="giangVienThongBaoController">Thông báo</a></li>
					<li class="nav-item  nav-tabs-active "><a
						class="nav-link nav-link-active"
						href="giangVienBtDanhSachBaiTapController">Bài tập</a></li>
					<li class="nav-item"><a class="nav-link"
						href="giangVienMoiNguoiController">Mọi người</a></li>
					<li class="nav-item"><a class="nav-link"
						href="giangVienGiaoTiepController1">Giao tiếp</a></li>
					<li class="nav-item"><a class="nav-link"
						href="giangVienDsNhomController">Danh sách nhóm</a></li>
				</ul>
			</div>
			<!-- Nội dung danh sách Giảng viên & Sinh viên -->
			<div class="post-box">
				<div class="content" style="margin: 0 30px;">
					<div class="tieude"
						style="display: flex; align-items: center; justify-content: space-between;">
						<div class="left-tieude"
							style="width: 95%; display: flex; align-items: center; justify-content: space-between;">
							<strong style="font-size: 22px;"> ${bt.getTenBT()} </strong> <span>Đến
								hạn ${bt.getHanNop()}</span>
						</div>
						<div class="right-tieude">
							<a
								href="giangVienBTDanhSachNopBaiTapController?idBt=${bt.getIdBaiTap()}"><i
								class="fas fa-ellipsis-v" style="font-size: 15px;"></i></a> <a
								href="giangVienBtDanhSachBaiTapController?Xoa=${bt.getIdBaiTap()}">
								<button class="xoatb">Xóa</button>
							</a>
						</div>
					</div>
					<hr>
					<p style="width: 95%;">${bt.getNoiDungBaiTap()}</p>
					📂 Tải xuống: <a
						href="./uploads/${sessionScope.idLh}/${bt.getTaiLieuBaiTap()}"
						download class="line"> ${bt.getTaiLieuBaiTap()}</a>
				</div>
			</div>
		</div>
	</div>
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
