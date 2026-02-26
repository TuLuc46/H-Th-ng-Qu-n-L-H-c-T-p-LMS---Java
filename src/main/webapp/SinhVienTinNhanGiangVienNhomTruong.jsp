<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Lớp Học Tán Gái Tây - Tin Nhắn Giảng Viên</title>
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
/*
.content .title{
	font-size: 25px;
	font-weight: bold;
}
.content .text{
margin: 30px; 
font-size: 20px;
}*/
/*Css của phương*/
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
	height: 525px;
	overflow-y: auto;
}

.message-container .message-content {
	display: flex;
	align-items: center;
	margin-bottom: 20px;
}

.message-container img {
	width: 30px;
	height: 30px;
	border-radius: 50%;
	margin-right: 5px;
	margin-left: 5px;
}

.message-text-file {
	max-width: 60%;
	display: flex;
	flex-direction: column;
	align-items: flex-start;
	gap: 10px;
}
.message-text-file-right{
	align-items: flex-end !important;
	
}

.message {
	max-width: 100%;
	padding: 10px;
	border-radius: 15px;
	font-size: 14px;
	overflow-wrap: break-word;
	word-break: break-word;
}

.message-file {
	padding: 10px;
	border-radius: 15px;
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
					<li class="nav-item "><a class="nav-link "
						href="SinhVienBaiTapLopHocController?idLopHoc=${idLopHoc }">Bài
							tập</a></li>
					<li class="nav-item "><a class="nav-link "
						href="SinhVienDanhSachController?idLopHoc=${idLopHoc }">Mọi
							người</a></li>
					<li class="nav-item"><a class="nav-link"
						href="SinhVienNhomController?idLopHoc=${idLopHoc }&idSinhVien=${dnadmin}">Nhóm</a></li>
					<li class="nav-item nav-tabs-active"><a
						class="nav-link nav-link-active"
						href="SinhVienGiaoTiepController?idLopHoc=${idLopHoc }">Giao
							tiếp</a></li>
				</ul>
			</div>

			<!-- Nội dung danh sách hộp tin nhắn và đoạn tin nhắn với giảng viên của sinh viên là nhóm trưởng -->
			<div id="chat-content" class="content p-4" style="margin: 0 30px;">
				<div class="list-box-chat">
					<div class="box-item">
						<a class="nav-link"
							href="SinhVienTinNhanLopNhomTruongController?idLopHoc=${idLopHoc}">Lớp</a>
					</div>
					<div class="box-item">
						<a class="nav-link"
							href="SinhVienTinNhanNhomTruongNhomController?idLopHoc=${idLopHoc}">Nhóm</a>
					</div>
					<div class="box-item active">
						<a class="nav-link"
							href="SinhVienTinNhanGiangVienNhomTruongController?idLopHoc=${idLopHoc}">Giảng
							Viên</a>
					</div>
				</div>
				<div class="chat-container">
					<div class="chat-box">
						<c:if test="${not empty dsTinNhan}">
							<c:forEach var="t" items="${dsTinNhan}">
								<c:if test="${t.idNguoiGui ne sessionScope.dnadmin}">
									<div class="message-container">
										<div class="message-name" style="font-size: 10px;">
											${t.getHoTen()}</div>
										<div class="message-content">

											<c:if test="${idGV eq t.getIdNguoiGui() }">
												<c:if test="${idGV != null || not empty idGV}">
													<a href="#"><img
														src="./images/image${t.getIdNguoiGui() }/${AnhDaiDienGV}"
														class="rounded-circle img-fluid"
														style="width: 40px; height: 40px; object-fit: cover;"
														alt="User Avatar"></a>
												</c:if>
												<c:if test="${idGV == null || !not empty idGV}">
													<a href="#"><img src="./images/avata.jpg"
														class="rounded-circle img-fluid"
														style="width: 40px; height: 40px; object-fit: cover;"
														alt="User Avatar"></a>
												</c:if>
											</c:if>
											<c:if test="${idGV ne t.getIdNguoiGui() }">
												<c:if
													test="${t.getAnhDaiDien() != null || not empty t.getAnhDaiDien() }">
													<a href="#"><img
														src="./images/image${t.getIdNguoiGui() }/${t.getAnhDaiDien()}"
														class="rounded-circle img-fluid"
														style="width: 40px; height: 40px; object-fit: cover;"
														alt="User Avatar"></a>
												</c:if>
												<c:if
													test="${t.getAnhDaiDien() == null || !not empty t.getAnhDaiDien() }">
													<a href="#"><img src="./images/avata.jpg"
														class="rounded-circle img-fluid"
														style="width: 40px; height: 40px; object-fit: cover;"
														alt="User Avatar"></a>
												</c:if>
											</c:if>

											<div class="message-text-file">
												<c:if test="${not empty t.getNoiDungTinNhan()}">
													<div class="message" style="background: #ddd;">
														${t.getNoiDungTinNhan()}</div>
												</c:if>

												<c:if test="${not empty t.getFileDinhKem()}">
													<!-- Hiển thị tên file dưới dạng link để tải về -->
													<div class="message-file" style="background: #ddd;">
														<a
															href="./Messages/Message${idLopHoc }/${t.getFileDinhKem()}"
															download target="_blank"> ${t.getFileDinhKem()}</a>
													</div>
												</c:if>
											</div>
										</div>
									</div>
								</c:if>
								<c:if test="${t.idNguoiGui eq sessionScope.dnadmin}">
									<div class="message-container">
										<div class="message-name"
											style="display: flex; font-size: 10px; justify-content: flex-end;">
											${t.getHoTen()}</div>
										<div class="message-content"
											style="justify-content: flex-end;">
											<div class="message-text-file message-text-file-right">
												<c:if test="${not empty t.getNoiDungTinNhan()}">
													<div class="message" style="background: #ddd;">
														${t.getNoiDungTinNhan()}</div>
												</c:if>
												<c:if test="${not empty t.getFileDinhKem()}">
													<!-- Hiển thị tên file dưới dạng link để tải về -->
													<div class="message-file" style="background: #ddd;">
														<a
															href="./Messages/Message${idLopHoc }/${t.getFileDinhKem()}"
															download target="_blank"> ${t.getFileDinhKem()}</a>
													</div>
												</c:if>
											</div>

											<c:if
												test="${t.getAnhDaiDien() != null || not empty t.getAnhDaiDien() }">
												<a href="#"><img
													src="./images/image${dnadmin}/${t.getAnhDaiDien()}"
													class="rounded-circle img-fluid"
													style="width: 40px; height: 40px; object-fit: cover;"
													alt="User Avatar"></a>
											</c:if>
											<c:if
												test="${t.getAnhDaiDien() == null || !not empty t.getAnhDaiDien() }">
												<a href="#"><img src="./images/avata.jpg"
													class="rounded-circle img-fluid"
													style="width: 40px; height: 40px; object-fit: cover;"
													alt="User Avatar"></a>
											</c:if>
										</div>
									</div>
								</c:if>
							</c:forEach>
						</c:if>

					</div>
					<form
						action="SinhVienTinNhanGiangVienNhomTruongController?idBox=${idBox }&idLopHoc=${idLopHoc }"
						method="post" enctype="multipart/form-data">
						<div class="input-box">
							<input type="text" name="message" placeholder="Nhập tin nhắn...">
							<div class="file-btn">
								<input type="file" id="file" name="file">
							</div>
							<button>Gửi</button>
						</div>
					</form>
				</div>
			</div>
		</div>
	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
	<script>
		document.addEventListener("DOMContentLoaded", function () {
		    const chatContainer = document.querySelector(".chat-box");

		    function scrollToBottom() {
		        chatContainer.scrollTop = chatContainer.scrollHeight;
		    }

		    // Cuộn xuống ngay khi trang tải xong
		    scrollToBottom();

		    // Quan sát sự thay đổi trong chat-box để tự động cuộn khi có tin nhắn mới
		    const observer = new MutationObserver(() => {
		        scrollToBottom();
		    });

		    observer.observe(chatContainer, { childList: true, subtree: true });
		});
	</script>
</body>
</html>
