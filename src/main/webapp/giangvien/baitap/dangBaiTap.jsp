<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Lớp Học Tán Gái Tây - Đăng Bài Tập</title>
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
#chat-content {
	display: flex;
}
.list-box-chat {
	width: 200px;
	display: flex;
	flex-direction: column;
	gap: 10px;
}
.list-box-chat div {
	padding: 5px;
	background: #b6b3b3;
	border-radius: 15px;
	text-align: center;
	cursor: pointer;
	color: white;
}
.list-box-chat .active {
	background: #4a90e2;
}
.chat-container {
	flex: 1;
	background: #f9f7f7;
	display: flex;
	flex-direction: column;
	justify-content: space-between;
	height: 600px;
	border-radius: 10px;
	margin-left: 5px;
	box-shadow: 3px 3px lightblue;
}
.title-box {
	border-bottom: 2px solid black;
	padding-left: 5px;
	margin: 5px;
}
.chat-box {
	overflow-y: auto;
	padding: 20px;
	display: flex;
	flex-direction: column;
	height: 425px;
}
.message-container .message-content {
	display: flex;
	align-items: center;
	margin-bottom: 10px;
}
.message-container img {
	width: 30px;
	height: 30px;
	border-radius: 50%;
	margin-right: 5px;
	margin-left: 5px;
}
.message {
	padding: 10px;
	border-radius: 15px;
	max-width: 60%;
	font-size: 14px;
}
.user-message {
	align-self: flex-end;
	background: #d0e7ff;
	padding: 10px;
	border-radius: 15px;
	max-width: 60%;
	font-size: 14px;
}
.input-box {
	display: flex;
	padding: 10px;
	background: #f9f7f7;
	border-top: 1px solid #ccc;
	position: sticky;
	bottom: 0;
	align-items: center;
}
.input-box input {
	flex: 1;
	padding: 10px;
	border: none;
	border-radius: 30px;
	box-shadow: 3px 3px lightblue;
}
.input-box .file-btn i {
	font-size: 35px;
	margin: 0 15px;
}
.input-box button {
	padding: 10px;
	background: #4a90e2;
	color: white;
	border: none;
	border-radius: 5px;
	cursor: pointer;
}
.baitap-container {
	margin-top: -20px;
	padding: 40px;
}
.baitap-header {
	background-color: #82bcea;
	padding: 25px;
	font-size: 20px;
	font-weight: bold;
	color: #004a80;
	border-radius: 50px;
}
.assignment-list {
	margin-top: 30px;
}
.assignment {
	display: flex;
	margin: 10px 40px 2px 40px;;
	align-items: center;
	justify-content: space-between;
	background: white;
	padding: 5px;
	margin-bottom: 10px;
	border-radius: 8px;
	box-shadow: 0 0 5px rgba(0, 0, 0, 0.1);
}
.assignment .icon {
	background: #eee;
	border-radius: 50%;
	padding: 10px;
	display: flex;
	align-items: center;
	justify-content: center;
	margin-right: 10px;
}
.assignment .title {
	flex-grow: 1;
}
.assignment .deadline {
	color: gray;
	font-size: 14px;
}
.assignment .options {
	cursor: pointer;
}
.dangbaitap-container {
	background: #e7e7e7;
	padding: 20px;
	border-radius: 10px;
	box-shadow: 0 0 5px rgba(0, 0, 0, 0.1);
	max-width: 80%;
	margin: 30px auto;
}
label {
	font-weight: bold;
	display: block;
	margin-top: 10px;
}
input, textarea, select {
	width: 100%;
	padding: 8px;
	margin-top: 5px;
	border: 1px solid #ccc;
	border-radius: 5px;
}
.group-select {
	width: 100%;
	margin-top: 5px;
}
.button-container {
	display: flex;
	justify-content: flex-end;
	margin-top: 15px;
}
button {
	padding: 10px 15px;
	border: none;
	border-radius: 5px;
	cursor: pointer;
	width: 22%;
}
.file-button {
	background-color: #007bff;
	color: white;
}
.deadline-button {
	background-color: #007bff;
	color: white;
}
.submit-button {
	background-color: #007bff;
	color: white;
}
.cancel-button {
	background-color: #dc3545;
	color: white;
	width: 100%;
	border-radius: 3px;
	height: 42px;
	padding: 8px;
	text-align: center;
	text-decoration: none;
	margin-top: 5px;
}
/*đến đây    */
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
				<h2 class="m-0">${tenLh}
					- <span>${idLh}</span>
				</h2>
				<div style="margin: -65px 10px 0 0">
					<i class="fas fa-bell fa-lg me-3"></i> <i
						class="fas fa-edit fa-lg me-3"></i> <i
						class="fas fa-sign-out-alt fa-lg"></i>
				</div>
			</div>
			<!-- Menu Điều Hướng -->
			<div class="menu-tabs p-3" style="background-color: white;">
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
			<!-- Giao diện bài tập, đăng bài tập và danh sách bài tập đã đăng -->
			<div class="dangbaitap-container">
				<form action="giangVienBTDangBaiTapController" method="POST"
					enctype="multipart/form-data">
					<p>${tb}</p>
					<label for="title">Tiêu đề:</label> <input type="text" name="title"
						value="" placeholder="Tiêu đề" required> <label
						for="content">Nội dung:</label>
					<textarea name="content" rows="7" placeholder="Nội dung bài tập"></textarea>
					<label for="hanNop">Hạn nộp bài:</label> <input
						type="datetime-local" name="hanNop"> <label for="file">Tải
						lên tài liệu:</label> <input type="file" name="file">
					<div class="button-container"
						style="width: 30%; position: relative; left: 70%;">
						<input type="submit" class="submit-button"
							style="margin-right: 20px;" value="Đăng bài tập">
						<!-- <input type="submit" class="cancel-button" name="huy" value="Hủy đăng"> -->
						<a href="giangVienBtDanhSachBaiTapController"
							class="cancel-button">Hủy đăng</a>
					</div>
				</form>
			</div>
		</div>
	</div>
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
