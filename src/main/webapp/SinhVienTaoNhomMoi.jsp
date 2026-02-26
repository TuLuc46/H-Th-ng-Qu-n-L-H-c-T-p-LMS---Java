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

.header i {
	font-size: 30px;
}

.nav-item-active .nav-link-main:hover {
	color: #0056b3;
}

.form_TaoNhom {
	width: 80%;
	min-height: 70vh;
	background-color: #7FBBE4;
	border-radius: 7px;
	margin: 0 auto;
	margin-top: 5px;
	color: black;
}

.TaoNhom_Title {
	text-align: center;
	font-size: 30px;
	font-weight: bold;
	padding-top: 50px;
	padding-bottom: 50px;
}

.form_TaoNhom label {
	display: block;
	font-size: 18px;
	font-weight: bold;
	margin-top: 15px;
	margin-left: 15%;
}

.form_TaoNhom input {
	width: 70%;
	padding: 10px;
	border: none;
	border-radius: 5px;
	font-size: 16px;
	margin: 15px 0;
	margin-left: 15%;
}

.click {
	display: flex;
}

.btn-submit {
	width: 15%;
	padding: 10px;
	background-color: #0056b3;
	font-size: 18px;
	font-weight: bold;
	border: none;
	border-radius: 5px;
	cursor: pointer;
	transition: 0.3s;
	margin-left: 50%;
	margin-top: 40px;
	color: white;
}

.submit_add {
	background-color: #1BC31B;
}

.submit_del {
	margin-left: 40px;
	background-color: red;
}

.btn-submit:hover {
	opacity: 0.8;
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
					<a href="#"><img src="./images/avata.jpg"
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
						href="SinhVienGiaoTiepController"><i
						class="fas fa-edit fa-lg me-3" style="color: black;"></i></a> <a
						href="SinhVienDangNhapController"><i
						class="fas fa-sign-out-alt fa-lg" style="color: black;"></i></a>
				</div>
			</div>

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


			<div class="form_TaoNhom">
				<h2 class="TaoNhom_Title">Tạo Nhóm Mới</h2>
				<form action="SinhVienTaoNhomMoiController">
					<label>Tên Nhóm:</label> <input type="text" name="tenNhom"
						id="tenNhom" placeholder="Nhập Tên Nhóm ..."> <label>Nhiệm
						vụ:</label> <input type="text" name="nhiemVu" id="nhiemVu"
						placeholder="Nhập Nhiệm Vụ ..."> <input type="hidden"
						name="idLopHoc" id="idLopHoc" value="${idLopHoc }"> <input
						type="hidden" name="idSinhVien" id="idSinhVien"
						value="${dnadmin }">
					<div class="click">
						<button type="submit" name="btnTaoNhom" value="true"
							class="btn-submit submit_add">Tạo Nhóm</button>
						<button type="submit" name="btnHuyTaoNhom" value="true"
							class="btn-submit submit_del">Hủy Tạo Nhóm</button>
					</div>
				</form>
			</div>


		</div>
	</div>
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
