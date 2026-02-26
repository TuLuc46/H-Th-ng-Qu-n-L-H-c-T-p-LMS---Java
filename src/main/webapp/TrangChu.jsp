<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Trang Chủ Sinh viên</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css">
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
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
.nav-link-active {
	color: #0056b3;
}
.header i {
	font-size: 40px;
}
.nav-item-active .nav-link-main:hover {
	color: #0056b3;
}
.title {
	background-color: #80C1EE;
	text-align: center;
	height: 85px;
	width: 80%;
	margin: 100px auto;
	border-radius: 10px;
}
.title_text {
	font-weight: bold;
	font-size: 40px;
	padding: 12px 0;
}
.card-custom {
	width: 400px;
	height: 250px;
	border-radius: 10px;
	overflow: hidden;
	margin: 25px;
	box-shadow: 2px 2px 5px rgba(0, 0, 0, 0.4);
}
.card-custom:hover {
	transform: scale(1.05);
	transition: transform 0.3s ease, box-shadow 0.3s ease;
}
.card-top {
	height: 50%;
	background-color: #d3d3d3;
}
.card-bottom {
	height: 50%;
	background-color: #1e90ff;
	color: white;
	display: flex;
	flex-direction: column;
	justify-content: center;
	font-size: 18px;
	padding: 15px;
}
.card-bottom .text {
	white-space: nowrap;
	overflow: hidden;
	text-overflow: ellipsis;
	max-width: 100%;
	display: block;
	margin: 5px 0;
}
</style>
<body>
	<div class="container-main" style="display: flex;">
		<!-- Sidebar -->
		<div class="menu-profile"
			style="width: 17%; min-height: 100vh; padding-top: 20px; background-color: #7FBBE4;">
			<div class="text-center">
				<c:if test="${sessionScope.gv.getAnhDaiDien() != null || not empty sessionScope.gv.getAnhDaiDien() }">
					<a href="#"><img src="./images/${sessionScope.gv.getIdGiangVien()}/${sessionScope.gv.getAnhDaiDien()}"
						class="rounded-circle img-fluid"
						style="width: 100px; height: 100px; object-fit: cover;"
						alt="User Avatar"></a>
				</c:if>
				<c:if test="${sessionScope.gv.getAnhDaiDien() == null || empty sessionScope.gv.getAnhDaiDien() }">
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
				<li class="nav-item nav-item-main nav-item-active"><a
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
			<!-- <div class="header p-3"
				style="position: absolute;left: 155px;/* display: flex; */margin: 30px 0 30px 86%;justify-content: space-between;align-items: center;">
				<div>
					<a href="SinhVienDangNhapController"><i
						class="fas fa-sign-out-alt fa-lg" style="color: black;"></i></a>
				</div>
			</div> -->
			<div class="title">
				<h2 class="title_text">Trang Chủ</h2>
			</div>
			<div class="container mt-4">
				<div class="row g-3">
					<c:if test="${not empty sessionScope.lstLH}">
						<c:forEach var="lh" items="${sessionScope.lstLH}">
							<div class="col-md-4 d-flex justify-content-center">
								<a
									href="giangVienThongBaoController?idLopHoc=${lh.getIdLopHoc()}&tenLh=${lh.getTenLopHoc()}"
									style="text-decoration: none;">
									<div class="card-custom">
										<div class="card-top"></div>
										<div class="card-bottom">
											<p class="text">${lh.getTenLopHoc()}</p>
											<p class="text">${lh.getLichHoc()}</p>
										</div>
									</div>
								</a>
							</div>
						</c:forEach>
					</c:if>
				</div>
			</div>
		</div>
	</div>
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
