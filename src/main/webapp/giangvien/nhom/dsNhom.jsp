<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Thông Tin Nhóm</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.0/css/bootstrap.min.css">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap-icons/1.10.3/font/bootstrap-icons.min.css">
</head>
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
.section-title {
	display: flex;
	color: #06496E;
	font-weight: bold;
	font-size: 30px;
	/* 	margin: 20px 0 10px 10px;
	padding-left: 30px; */
}
.section-title_2 {
	display: flex;
	color: #06496E;
	font-weight: bold;
	font-size: 30px;
	/* 	padding-left: 30px; */
}
.list-item {
	margin-left: 20px;
	display: flex;
	align-items: center;
	padding: 20px;
	font-size: 21px;
	border-top: 1px solid #0e0d0d;
	justify-content: space-between;
}
.list-item i {
	padding-right: 10px;
	font-size: 30px;
	margin-right: 10px;
}
.username {
	font-weight: bold;
	color: #003366;
}
.date {
	margin-left: auto;
	margin-right: 50%;
	font-size: 14px;
	color: gray;
}
.list-item .group {
	font-weight: bold;
}
a {
	text-decoration: none;
}
.xoa:hover {
	color: red;
}
.check:hover {
	color: rgb(25, 254, 25);
}
.sott {
	margin-right: 5px;
	color: #003366;
}
table {
	width: 100%;
	border-collapse: collapse;
}
th, td {
	padding: 10px;
	text-align: left;
}
th {
	background-color: #f4f4f4;
}
.avatar {
	width: 24px;
	height: 24px;
	border-radius: 50%;
	background-color: #ccc;
	display: inline-block;
	margin-right: 10px;
}
.remove-btn {
	background-color: blue;
	color: white;
	border: none;
	border-radius: 50%;
	width: 24px;
	height: 24px;
	cursor: pointer;
}
.user-info {
	display: flex;
	align-items: center;
}
.scrollable-table {
	height: 290px; /* hoặc chiều cao bạn muốn */
	overflow-y: auto;
	border: 1px solid #ccc;
}
.scrollable-table table {
	width: 100%;
	border-collapse: collapse;
}
.scrollable-table th, .scrollable-table td {
	padding: 8px;
	border-bottom: 1px solid #ddd;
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
					<li class="nav-item"><a class="nav-link"
						href="giangVienBtDanhSachBaiTapController">Bài tập</a></li>
					<li class="nav-item "><a class="nav-link "
						href="giangVienMoiNguoiController">Mọi người</a></li>
					<li class="nav-item"><a class="nav-link"
						href="giangVienGiaoTiepController1">Giao tiếp</a></li>
					<li class="nav-item  nav-tabs-active"><a
						class="nav-link nav-link-active" href="giangVienDsNhomController">Danh
							sách nhóm</a></li>
				</ul>
			</div>
			<div class="main-content" style="padding: 20px">
				<!-- Giảng viên -->
				<div class="section-title">Nhóm Đã Duyệt</div>
				<div class="scrollable-table">
					<table>
						<tr>
							<th style="width: 45%; border-right: 1px solid #b3b3b3;">Tên
								nhóm</th>
							<th style="width: 10%; border-right: 1px solid #b3b3b3;">Số
								lượng</th>
							<th>Nhiệm vụ</th>
							<th style="width: 8%;"></th>
						</tr>
						<c:forEach var="n" items="${lstNdd}">
							<c:if test="${n.isTrangThai() == true}">
								<tr>
									<td style="width: 45%; border-right: 1px solid #b3b3b3;">
										<div class="user-info">
											<div class="avatar"></div>
											${n.getTenNhom()}
										</div>
									</td>
									<td style="width: 10%; border-right: 1px solid #b3b3b3;">${lstSlSVTrongNhom.get(n.getIdNhom())}</td>
									<td>${n.getNhiemVu()}</td>
									<td style="text-align: end;"><a
										href="giangVienDsNhomXoaController?cn=xoa&idNhom=${n.getIdNhom()}"
										class="submit-btn">✖</a></td>
								</tr>
							</c:if>
						</c:forEach>
					</table>
				</div>
				<div class="section-title_2">Nhóm Chưa Duyệt</div>
				<div class="scrollable-table">
					<table>
						<tr>
							<th style="width: 45%; border-right: 1px solid #b3b3b3;">Tên
								nhóm</th>
							<th style="width: 10%; border-right: 1px solid #b3b3b3;">Số
								lượng</th>
							<th>Nhiệm vụ</th>
							<th style="width: 8%;"></th>
						</tr>
						<c:forEach var="n" items="${lstNdd}">
							<c:if test="${n.isTrangThai() == false}">
								<tr>
									<td style="width: 45%; border-right: 1px solid #b3b3b3;">
										<div class="user-info">
											<div class="avatar"></div>
											${n.getTenNhom()}
										</div>
									</td>
									<td style="width: 10%; border-right: 1px solid #b3b3b3;">${lstSlSVTrongNhom.get(n.getIdNhom())}</td>
									<td>${n.getNhiemVu()}</td>
									<td style=""><a
										href="giangVienDsNhomXoaController?cn=update&idNhom=${n.getIdNhom()}"
										class="submit-btn" style="margin: 0 25px;">✔</a><a
										href="giangVienDsNhomXoaController?cn=xoa&idNhom=${n.getIdNhom()}"
										class="submit-btn">✖</a></td>
									<%-- <td style=""><a
										href="giangVienDsNhomXoaController?cn=update&idNhom=${n.getIdNhom()}"
										class="submit-btn">✔</a></td> --%>
								</tr>
							</c:if>
						</c:forEach>
					</table>
				</div>
			</div>
		</div>
	</div>
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
