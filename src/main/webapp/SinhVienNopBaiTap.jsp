<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Sinh Viên Nộp Bài Tập</title>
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
/* Định dạng container bài tập */
.container-bai-tap {
	padding: 20px;
}

/* Tiêu đề "Bài Tập:" */
.container-bai-tap h4 {
	font-size: 22px;
	font-weight: bold;
}

/* Định dạng danh sách bài tập */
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

/* Hover để làm nổi bật bài tập */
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
/* Card chứa bài tập */
.card {
	border-radius: 8px;
	box-shadow: 2px 2px 10px rgba(0, 0, 0, 0.1);
	margin-left: 10px;
	min-height: 65vh;
}

.d-flex {
	display: flex;
	align-items: flex-start; /* Căn phần nộp bài theo đầu bài tập */
}

.submit-section {
	background: #f8f9fa;
	padding: 15px;
	border-radius: 8px;
	width: 250px;
}

.btn-huynop {
	background-color: red;
	border: none;
	padding: 7px;
	border-radius: 5px;
	color: white;
	font-size: 18px;
}

.btn-huynop:hover {
	opacity: 0.8 !important;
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
					<li class="nav-item nav-tabs-active"><a
						class="nav-link nav-link-active"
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
			<div class="d-flex justify-content-between p-4">
				<!-- Nội dung bài tập -->
				<c:if test="${not empty noiDungBaiTap}">
					<c:forEach var="h" begin="0" end="${noiDungBaiTap.size() - 1}">
						<div class="card flex-grow-1 me-5">
							<div class="d-flex align-items-center"
								style="padding: 10px; border-bottom: 1px solid #D6D6D6;">
								<!-- Avatar -->
								<c:if test="${AnhDaiDienGV != null || not empty AnhDaiDienGV }">
									<img
										src="./images/image${noiDungBaiTap.get(h).getIdGiangVien() }/${AnhDaiDienGV}"
										class="rounded-circle me-2"
										style="width: 50px; height: 50px; object-fit: cover;"
										alt="User Avatar">
								</c:if>
								<c:if test="${AnhDaiDienGV == null || !not empty AnhDaiDienGV }">
									<img src="./images/avata.jpg" class="rounded-circle me-2"
										style="width: 50px; height: 50px; object-fit: cover;"
										alt="User Avatar">
								</c:if>
								<div>
									<h6 class="m-0">${hoTenGiangVien }</h6>
									<small class="text-muted">${noiDungBaiTap.get(h).getNgayRaBai()}</small>
								</div>
								<p style="margin-left: 25%; font-weight: bold;">${noiDungBaiTap.get(h).getTenBT() }</p>
								<p style="margin-left: 20%;" class="text-muted">Đến hạn:
									${noiDungBaiTap.get(h).getHanNop() }</p>
							</div>

							<div class="card-body">
								<p>
									<strong>Nội dung:</strong>
								<p>${noiDungBaiTap.get(h).getNoiDungBaiTap() }</p>
								</p>
								<c:if test="${noiDungBaiTap.get(h).getTaiLieuBaiTap() != null}">
									<p style="margin-left: 35px;">
										File: <b><a style="text-decoration: none;"
											href="./uploads/uploadBT${noiDungBaiTap.get(h).getIdLopHoc() }/${noiDungBaiTap.get(h).getTaiLieuBaiTap()}"
											download> 📂 Tải xuống:
												${noiDungBaiTap.get(h).getTaiLieuBaiTap()} </a></b>
									</p>
								</c:if>
							</div>
						</div>

						<!-- Phần Nộp Bài -->
						<form action="SinhVienNopBaiTapController" method="post"
							enctype="multipart/form-data">
							<div class="submit-section p-2 bg-light"
								style="width: 300px; border-radius: 8px;">
								<h5 class="mb-3" style="text-align: center;">Nộp bài tập</h5>
								<input type="hidden" name="idLopHoc" id="idLopHoc"
									value="${noiDungBaiTap.get(h).getIdLopHoc() }"> <input
									type="hidden" name="idBaiTap" id="idBaiTap"
									value="${noiDungBaiTap.get(h).getIdBaiTap() }">
								<c:if test="${not empty file}">
									<p style="text-align: center;">
										Đã nộp: <b><a style="text-decoration: none;"
											href="./uploads/uploadBN${noiDungBaiTap.get(h).getIdBaiTap()}/${file}"
											download>${file} </a></b>
									</p>
									<button class="btn-huynop btn-primary w-100" name="btnHuyNop"
										id="btnHuyNop" value="huy">Hủy</button>
								</c:if>
								<c:if test="${!not empty file}">
									<input type="file" name="nopbaitap" class="form-control mb-3"
										style="width: 280px;">
									<button class="btn btn-primary w-100">Nộp</button>
								</c:if>


							</div>
						</form>

					</c:forEach>
				</c:if>
			</div>
		</div>

		<script
			src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
