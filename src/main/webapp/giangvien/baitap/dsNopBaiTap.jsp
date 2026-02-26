<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Nop bai tap</title>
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
.container-header i {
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
.container-header {
	display: flex;
	justify-content: space-between;
	align-items: center;
	font-size: 24px;
	font-weight: bold;
}
.deadline {
	font-size: 14px;
	color: #555;
}
.section {
	margin-top: 20px;
	font-size: 20px;
	font-weight: bold;
}
table {
	width: 100%;
	background: white;
	border-radius: 5px;
	box-shadow: 0px 0px 10px rgba(0, 0, 0, 0.1);
	border-collapse: collapse;
}
th, td {
	padding: 10px;
	border-bottom: 1px solid #ccc;
	text-align: left;
}
th {
	background: #f1f1f1;
}
.avatar {
	width: 40px;
	height: 40px;
	border-radius: 50%;
	background: #74b9ff;
	display: inline-flex;
	align-items: center;
	justify-content: center;
	color: white;
	font-size: 20px;
	margin-right: 10px;
}
.status {
	font-weight: bold;
}
.submitted {
	color: green;
}
.not-submitted {
	color: red;
}
tr.info:hover {
	background-color: #d6d6d6;
}
table {
	width: 100%;
	border-collapse: collapse;
}
th, td {
	padding: 8px;
	text-align: left;
	border-bottom: 1px solid #ddd;
}
thead th {
	position: sticky;
	top: 0;
	background-color: #f2f2f2;
	z-index: 1;
}
</style>
<body>
	<div class="container-main" style="display: flex;">
		<!-- Sidebar -->
		<div class="menu-profile"
			style="width: 17%; height: 100vh; padding-top: 20px; background-color: #7FBBE4;">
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
		<div class="main-content" style="width: 83%; height: 100vh;">
			<!-- Header -->
			<div class="header p-3"
				style="height: 150px; background-color: #C1E1F4; display: flex; justify-content: space-between; align-items: center;">
				<h2 class="m-0">2024-2025.2.TIN3043.005</h2>
				<div style="margin: -65px 10px 0 0">
					<i class="fas fa-bell fa-lg me-3"></i> <i
						class="fas fa-edit fa-lg me-3"></i> <i
						class="fas fa-sign-out-alt fa-lg"></i>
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
			<div class="contener" style="padding: 30px; height: 70%;">
				<div class="container-header">
					<div>${bt.getTenBT()}</div>
					<div class="deadline">
						<c:if test="${bt.getHanNop() != null}">
				            Hạn nộp: ${bt.getHanNop()}
				        </c:if>
						<c:if test="${bt.getHanNop() == null}">
				            Bài tập này không có hạn nộp.
				        </c:if>
					</div>
				</div>
				<div class="section">Sinh Viên:</div>
				<div
					style="height: 90%; /* max-height: 570px;  */ overflow-y: auto;">
					<table>
						<thead>
							<tr>
								<th>Tên</th>
								<c:if test="${bt.getHanNop() != null}">
									<th>Thời gian nộp</th>
								</c:if>
								<th>Trạng thái</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach var="sv" items="${lstSvNbt}">
								<tr class="info">
									<td><div class="avatar">👤</div>${sv.getHoTen()}</td>
									<c:if test="${bt.getHanNop() != null}">
										<td>${sv.getNgayNop()}</td>
									</c:if>
									<c:choose>
										<c:when test="${sv.getTrangThai() == true}">
											<td class="status submitted">Đã Nộp</td>
										</c:when>
										<c:otherwise>
											<td class="status not-submitted">Chưa nộp</td>
										</c:otherwise>
									</c:choose>
								</tr>
							</c:forEach>
						</tbody>
					</table>
				</div>
			</div>
		</div>
	</div>
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
