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

.nav-item-active .nav-link-main:hover {
	color: #0056b3;
}

.header i {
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

.ttNhom {
	display: flex;
	justify-content: space-between;
	margin-bottom: 20px;
	align-items: center;
}

.btn-huyNhom {
	margin-left: 15px;
	border: none;
	background-color: red;
	color: white;
	font-weight: bold;
	border-radius: 10px;
	padding: 5px 10px;
	margin-top: 10px;
}

.ttNhom_DanhSach {
	margin-bottom: 100px;
}

.ttNhom_DanhSachChiTiet {
	display: flex;
	justify-content: space-between;
	align-items: center;
}

.ttNhom_DanhSachChiTiet_SL {
	margin: 0px 15px 0 0;
}

.icon-x, .icon-check {
	width: 30px;
	height: 30px;
	line-height: 30px;
	text-align: center;
	border-radius: 50%;
	color: white;
	font-size: 20px;
	display: inline-block;
	margin-right: 22px;
}

.icon-x {
	background-color: red;
}

.icon-check {
	background-color: green;
}
</style>
<body>
	<div class="container-main" style="display: flex;">
		<!-- Sidebar -->
		<div class="menu-profile"
			style="width: 17%; min-height: 100vh; padding-top: 20px; background-color: #7FBBE4; position: fixed;">
			<div class="text-center">
				<c:if test="${AnhDaiDien != null || not empty AnhDaiDien }">
					<a href="#"><img src="./images/image${dnadmin }/${AnhDaiDien}"
					class="rounded-circle img-fluid"
					style="width: 100px; height: 100px; object-fit: cover;"
					alt="User Avatar"></a>
				</c:if>
				<c:if test="${AnhDaiDien == null || !not empty AnhDaiDien }">
					<a href="#"><img  src="./images/avata.jpg"
					class="rounded-circle img-fluid"
					style="width: 100px; height: 100px; object-fit: cover;"
					alt="User Avatar"></a>
				</c:if>
				<c:if test="${hoTen != null }">
					<a href="SinhVienProfileController"
						style="text-decoration: none; color: black;"><h4 class="mt-2">${hoTen }</h4></a>
				</c:if>
			</div>
			<ul class="nav flex-column mt-4"
				style="text-align: center; padding-top: 100px; font-size: 20px;">
				<li class="nav-item nav-item-main "><a
					href="SinhVienTrangChuController" class="nav-link nav-link-main">Trang
						Chủ</a></li>
				<li class="nav-item nav-item-main"><a
					href="SinhVienProfileController" class="nav-link nav-link-main">My
						Profile</a></li>
				<li class="nav-item nav-item-main"><a
					href="SinhVienDangNhapController" class="nav-link nav-link-main">Đăng
						Xuất</a></li>
			</ul>
		</div>

		<!-- Nội dung chính -->
		<div class="main-content" style="width: 83%; margin-left: 17%;">
			<!-- Header -->
			<div class="header p-3"
				style="height: 150px; background-color: #C1E1F4; display: flex; justify-content: space-between; align-items: center; position: sticky; top: 0; z-index: 1020;">
				<h2 class="m-0">${tenLopHoc }</h2>
				<div style="margin: -65px 10px 0 0">
					<a href="SinhVienBangTinController?idLopHoc=${idLopHoc }"><i
						class="fas fa-bell fa-lg me-3" style="color: black;"></i></a> <a
						href="SinhVienGiaoTiepController?idLopHoc=${idLopHoc }"><i
						class="fas fa-edit fa-lg me-3" style="color: black;"></i></a> <a
						href="SinhVienDangNhapController"><i
						class="fas fa-sign-out-alt fa-lg" style="color: black;"></i></a>
				</div>
			</div>

			<!-- Menu Điều Hướng -->
		<div class="menu-tabs p-3"
				style="background-color: #f8f9fa; position: sticky; top: 150px; z-index: 1010;">
				<ul class="nav"
					style="border-bottom: 1px solid gray; font-weight: bold; font-size: 20px;">
					<li class="nav-item "><a class="nav-link "
						href="SinhVienBangTinController?idLopHoc=${idLopHoc }">Bảng
							tin</a></li>
					<li class="nav-item "><a class="nav-link "
						href="SinhVienBaiTapLopHocController?idLopHoc=${idLopHoc }">Bài
							tập</a></li>
					<li class="nav-item "><a class="nav-link "
						href="SinhVienDanhSachController?idLopHoc=${idLopHoc }">Mọi
							người</a></li>
					<li class="nav-item nav-tabs-active"><a
						class="nav-link nav-link-active"
						href="SinhVienNhomController?idLopHoc=${idLopHoc }&idSinhVien=${dnadmin}">Nhóm</a></li>
					<li class="nav-item"><a class="nav-link"
						href="SinhVienGiaoTiepController?idLopHoc=${idLopHoc }">Giao
							tiếp</a></li>
				</ul>
			</div>


			<div class="content p-4" style="margin: 0 30px;">
				<div class="ttNhom">
					<h5 class="title">NHÓM CỦA TÔI</h5>
					<div style="display: flex;">
						<c:if test="${not empty trangThai }">
							<p class="ttNhomCheck" style="padding-top: 15px;">${trangThai }</p>
						</c:if>
						<form action="SinhVienNhomController?idNhom=${idNhom }&idSinhVien=${dnadmin}&idLopHoc=${idLopHoc}" method="post">
							<button class="btn-huyNhom">Hủy Nhóm</button>
						</form>
						
					</div>

				</div>


				<div class="ttNhom_DanhSach">

					<h5 class="title">
						Thành Viên ${tenNhom }<span class="text-muted"
							style="margin-left: 73%; font-size: 20px;">${soLuongThanhVienNhom }
							Thành Viên</span>
					</h5>
					<hr>
					<c:if test="${not empty dsHoTenSinhVienNhom }">
						<c:forEach var="h" begin="0"
							end="${dsHoTenSinhVienNhom.size() - 1}">
							<p class="text">
								<i class="fas fa-user-circle" style="margin-right: 10px;"></i>${dsHoTenSinhVienNhom.get(h).getHoTen() }</p>
							<hr style="margin: -15px 15px;">
						</c:forEach>
					</c:if>
				</div>


				<div class="ttNhom_DanhSach">
					<h5 class="title">
						Thành Viên Xin Vào Nhóm ${tenNhom }<span class="text-muted"
							style="margin-left: 62%; font-size: 20px;">Duyệt</span>
					</h5>
					<hr>
					<c:if test="${not empty dsHoTenSinhVienXinVaoNhom }">
						<c:forEach var="h" begin="0"
							end="${dsHoTenSinhVienXinVaoNhom.size() - 1}">
							<div class="ttNhom_DanhSachChiTiet">
								<p class="text">
									<i class="fas fa-user-circle" style="margin-right: 10px;"></i>${dsHoTenSinhVienXinVaoNhom.get(h).getHoTen() }</p>
								<div class="check_SinhVien" style="margin-right: 45px;">
									<a href="SinhVienNhomTruongDuyetThanhVienController?name=no&idNhom=${dsHoTenSinhVienXinVaoNhom.get(h).getIdNhom() }&idSinhVien=${dsHoTenSinhVienXinVaoNhom.get(h).getIdSinhVien() }&idLopHoc=${dsHoTenSinhVienXinVaoNhom.get(h).getIdLopHoc() }"><i class="fa-solid fa-xmark icon-x"></i></a> 
									<a href="SinhVienNhomTruongDuyetThanhVienController?name=yes&idNhom=${dsHoTenSinhVienXinVaoNhom.get(h).getIdNhom() }&idSinhVien=${dsHoTenSinhVienXinVaoNhom.get(h).getIdSinhVien() }&idLopHoc=${dsHoTenSinhVienXinVaoNhom.get(h).getIdLopHoc() }"><i class="fa-solid fa-check icon-check"></i></a>
								</div>
							</div>
							<hr style="margin: -15px 15px;">
						</c:forEach>
					</c:if>
				</div>


				<div class="ttNhom_DanhSach">
					<h5 class="title" style="margin-top: 100px;">
						Danh Sách Nhóm<span class="text-muted"
							style="margin-left: 76%; font-size: 20px;">${soNhomCuaLop }
							Nhóm</span>
					</h5>
					<hr>
					<c:if test="${not empty dsTenNhomCuaLop }">
						<c:forEach var="h" begin="0" end="${dsTenNhomCuaLop.size() - 1}">
							<p class="text">
								<i class="fas fa-user-circle" style="margin-right: 10px;"></i>${dsTenNhomCuaLop.get(h) }</p>
							<hr style="margin: -15px 15px;">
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
