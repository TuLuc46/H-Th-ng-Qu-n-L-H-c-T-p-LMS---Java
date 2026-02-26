<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Thông Tin Nhóm</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css">
<style>
* {
	margin: 0;
	padding: 0;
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
.nav-item-main .nav-link-main:hover {
	color: white;
	text-decoration: none;
}
.nav-item-active .nav-link-main:hover {
	color: #0056b3;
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
.form_TaoNhom {
	width: 80%;
	min-height: 70vh;
	background-color: #7FBBE4;
	border-radius: 7px;
	margin: 20px auto;
	padding: 20px;
	color: black;
}
.TaoNhom_Title {
	text-align: center;
	font-size: 30px;
	font-weight: bold;
	margin-bottom: 30px;
}
.form_TaoNhom label {
	display: block;
	font-size: 18px;
	font-weight: bold;
	margin: 10px 0;
}
.form_TaoNhom input {
	width: 100%;
	padding: 10px;
	border: none;
	border-radius: 5px;
	font-size: 16px;
	margin-bottom: 15px;
}
.click {
	display: flex;
	justify-content: center;
	gap: 20px;
}
.btn-submit {
	padding: 10px 20px;
	font-size: 18px;
	font-weight: bold;
	border: none;
	border-radius: 5px;
	cursor: pointer;
	transition: 0.3s;
	color: white;
}
.submit_add {
	background-color: #1BC31B;
}
.submit_del {
	background-color: red;
}
.btn-submit:hover {
	opacity: 0.8;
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
	margin-left: auto;
	margin-right: auto;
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
</style>
</head>
<body>
	<div class="container-main" style="display: flex;">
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
		<div class="main-content" style="width: 83%;">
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
			<div class="menu-tabs p-3" style="background-color: #f8f9fa;">
				<ul class="nav"
					style="border-bottom: 1px solid gray; font-weight: bold; font-size: 20px;">
					<li class="nav-item nav-tabs-active"><a
						class="nav-link nav-link-active"
						href="giangVienThongBaoController">Thông báo</a></li>
					<li class="nav-item  "><a class="nav-link "
						href="giangVienBtDanhSachBaiTapController">Bài tập</a></li>
					<li class="nav-item"><a class="nav-link"
						href="giangVienMoiNguoiController">Mọi người</a></li>
					<li class="nav-item"><a class="nav-link"
						href="giangVienGiaoTiepController1">Giao tiếp</a></li>
					<li class="nav-item"><a class="nav-link"
						href="trangDsNhomController">Danh sách nhóm</a></li>
				</ul>
			</div>
			<div class="post-box" style="display: flex;">
				<div class="content p-4" style="margin: 0 30px; width: 90%;">
					<strong style="font-size: 22px;"> <i
						class="fas fa-user-circle"
						style="margin-right: 10px; font-size: 30px;"></i>
						${CTThongBao[0].tieuDeThongBao }
					</strong>
					<p>
						Chào các bạn,<br> "${CTThongBao[0].noiDungThongBao}"
					</p>
					<a
						href="./uploads/${idLh}/${CTThongBao[0].idThongBao}/${CTThongBao[0].fileDinhKem}"
						download class="line"> 📂 Tải xuống:
						${CTThongBao[0].fileDinhKem} </a>
				</div>
				<a
					href="giangVienThongBaoController?Xoa=${CTThongBao[0].idThongBao}">
					<button class="xoatb">Xóa</button>
				</a>
			</div>
		</div>
	</div>
</body>
</html>
