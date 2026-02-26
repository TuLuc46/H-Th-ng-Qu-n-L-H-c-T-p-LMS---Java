<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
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

.list-group-item {
	display: flex;
	justify-content: space-between;
	align-items: center;
	background-color: white;
	border: 1px solid #ddd;
	padding: 15px;
	border-radius: 8px;
	transition: all 0.3s ease-in-out;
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
					<a
						href="SinhVienBangTinController?idThongBao=${idThongBao }&idLopHoc=${idLopHoc}"><i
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
					<li class="nav-item nav-tabs-active"><a
						class="nav-link nav-link-active"
						href="SinhVienBangTinController?idThongBao=${idThongBao }&idLopHoc=${idLopHoc}">Bảng
							tin</a></li>
					<li class="nav-item "><a class="nav-link "
						href="SinhVienBaiTapLopHocController?idLopHoc=${idLopHoc }">Bài
							tập</a></li>
					<li class="nav-item "><a class="nav-link "
						href="SinhVienDanhSachController?idLopHoc=${idLopHoc }">Mọi
							người</a></li>
					<li class="nav-item"><a class="nav-link"
						href="SinhVienNhomController?idLopHoc=${idLopHoc }&idSinhVien=${dnadmin}">Nhóm</a></li>
					<li class="nav-item"><a class="nav-link"
						href="SinhVienGiaoTiepController?idLopHoc=${idLopHoc }">Giao
							tiếp</a></li>
				</ul>
			</div>
			<!-- Nội Dung Bảng Tin -->
			<div class="container p-4">
				<div class="content bg-white p-3 rounded shadow">
					<h5 class="title">Bảng Tin</h5>
					<c:if test="${not empty dsThongBao}">
						<c:forEach var="h" begin="0" end="${dsThongBao.size() - 1}">
							<!-- Bài đăng -->
							<div class="post mt-3 p-3 border rounded" style="min-height: 60vh;">
								<div class="d-flex align-items-center">
									<!-- Avatar -->
									<c:if test="${AnhDaiDienGV != null || not empty AnhDaiDienGV }">
										<img src="./images/image${dsThongBao.get(h).getIdGiangVien() }/${AnhDaiDienGV}" class="rounded-circle me-2"
										style="width: 50px; height: 50px; object-fit: cover;"
										alt="User Avatar">
									</c:if>
									<c:if test="${AnhDaiDienGV == null || !not empty AnhDaiDienGV }">
										<img src="./images/avata.jpg" class="rounded-circle me-2"
										style="width: 50px; height: 50px; object-fit: cover;"
										alt="User Avatar">
									</c:if>

									<!-- Thông tin người đăng -->
									<div>
										<h6 class="m-0">${hoTenGiangVien}</h6>
										<small class="text-muted">${dsThongBao.get(h).getNgayThongBao()}</small>
									</div>
								</div>

								<!-- Nội dung bài viết -->
								<div class="text mt-3">
									<h4>${dsThongBao.get(h).getTieuDeThongBao()}</h4>
									<p style="margin-left: 35px;">Chào các bạn,</p>
									<p style="margin-left: 35px;">
										${fn:replace(dsThongBao.get(h).getNoiDungThongBao(), ".", ".<br>")}
									</p>
									<c:if test="${dsThongBao.get(h).getFileDinhKem() != null}">
										<p style="margin-left: 35px;">
											File: <b><a style="text-decoration: none;" href="./uploads/uploadTB${dsThongBao.get(h).getIdLopHoc() }/${dsThongBao.get(h).getFileDinhKem()}"
												download> 📂 Tải xuống: ${dsThongBao.get(h).getFileDinhKem()} </a></b>
										</p>
									</c:if>
									<p>
										<b>Lưu ý:</b> Khi phản hồi các bạn ghi rõ các nội dung và
										thông tin cá nhân!
									</p>
								</div>
							</div>
						</c:forEach>
					</c:if>
				</div>
			</div>

			<script
				src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
