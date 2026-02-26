<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Trang Chủ Admin</title>
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.7.2/css/all.min.css">	
  <style>
  @import url('https://fonts.googleapis.com/css2?family=Lexend+Deca:wght@100..900&display=swap');

  * {
    box-sizing: border-box;
    font-family: "Lexend Deca", sans-serif;
  }
  
  body {
    margin: 0;
    position: relative;
  }
  
  a {
    text-decoration: none;
  }
  
  img {
    display: block;
  }
  
  
  li {
    list-style: none;  
  }
  
  :root {
    --color-background: #7FBBE4;
    --color-text: black;
  }
  
  .side {
    background-color: #7FBBE4;
    width: 240px;
    min-height: 100vh;
    padding: 35px 0;
    position: fixed;
    top: 0;
    left: 0;
    z-index: 9999;
  }
  
  .side .inner-user {
    display: flex;
    flex-direction: column;
    align-items: center; 
    gap: 12px; 
    margin-bottom: 60px;
  }
  
  .side .inner-image {
    width: 140px;
    height: 140px;
    border-radius: 50%;
    background-color: #fff;
    display: flex;
    align-items: center;
    justify-content: center;
    overflow: hidden;
  }
  
  .side .inner-image a img {
    width: 100%;
    height: 100%;
    object-fit: cover;
    border-radius: 50%;
  }
  
  .side .inner-user .inner-name {
    margin: 0;
    text-align: center;
    font-size: 20px;
    font-weight: 700;
    color: #fff;
  }
  
  .side .inner-menu {
    background-color: var(--color-background--);
  }
  
  .side .inner-menu ul {
    padding-left: 0;
    margin: 0;
    display: flex;
    flex-direction: column;
    align-items: center;
  }
  
  .side .inner-menu ul li {
    width: 100%;
    text-align: center;
    border: 1px solid #accde3;
    padding: 15px 0;
  }
  
  .side .inner-menu ul li a {
    font-size: 16px;
    font-weight: 700;
    color: #3898d9;
    color: black;
  }
  
  .side .inner-menu ul li:hover .no-active{
    color: #fff;
  }
  
  .click {
    background-color: #fff;
  }
  
  .main {
    position: absolute;
    left: 240px;
    top: 0;
    width: calc(100% - 240px);
    min-height: 100vh;
    background-color: #F5F6FA;
  }
  
  .main .main-top {
    height: 120px;
    padding: 10px 40px 20px 40px;
    position: sticky;
    top: 0;
    left: 0;
    z-index: 9999;
    /* border-bottom: 1px solid var(--color-background); */
    /* background-color: ; */
  }
  
  .main .main-top .inner-list-icon ul {
    margin: 0;
    padding: 0;
    display: flex;
    gap: 25px;
    align-items: center;
    position: absolute;
    top: 20px;
    right: 70px;
  }
  
  .main .main-top .inner-list-icon ul li a {
    font-size: 30px;
    font-weight: 900;
    color: var(--color-text);
  }
  
  .main .main-top .inner-list-icon ul li a:hover{
    color: #3898d9;
  }
  
  .main .main-top .inner-title {
    color: #3898d9;
    text-align: center;
    font-size: 40px;
  }
  
  .section-1 {
    padding: 30px 50px;
    background-color: #fff;
    overflow-y: auto;
    max-height: calc(100vh - 120px);
  }
  
  .section-1 .inner-header {
    display: flex;
    align-items: center;
    justify-content: space-between;
    margin-bottom: 50px;
  }
  
  .section-1 .inner-header .inner-title {
    margin: 0;
    font-size: 30px;
    font-weight: 700;
    color: var(--color-text);
  }
  
  .section-1 .inner-header .inner-find-create {
    display: inline-flex;
    align-items: center;
    gap: 30px;
  }
  
  .section-1 .inner-find-create .inner-form {
    margin-bottom: 0;
    display: inline-flex;
    align-items: center;
    gap: 10px;
  }
  
  .section-1 .inner-form .inner-input {
    width: 300px;
    height: 30px;
    border-radius: 5px;
    outline: none;
    padding: 10px;
    border: 2px solid var(--color-background);
    background-color: var(--color-background);
  }
  
  .section-1 .inner-form .inner-input::placeholder {
    font-size: 15px;
    font-weight: 600;
    /* color: var(--color-text); */
  }
  
  .section-1 .inner-form .inner-button {
    font-size: 20px;
    background-color: transparent;
    border: none;
  }
  .duyet-button{
   padding: 8px 15px;
    border-radius: 8px; 
    outline: none;
    border: none;
    background-color: rgb(6, 193, 6);
    cursor: pointer;
    font-size: 14px;
    font-weight: 500;
    color: #fff;
  }
  .section-1 .inner-form .inner-button i {
    color: #0056b3;
  }
  
  .section-1 .inner-find-create .button-outline {
    width: 150px;
    height: 30px;
    border-radius: 8px; 
    outline: none;
    border: none;
    background-color: rgb(6, 193, 6);
    cursor: pointer;
    font-size: 16px;
    font-weight: 500;
    color: #fff;
  }
  
  .section-1 .inner-find-create .button-outline:hover {
    background-color: rgb(125, 198, 15);
  }
  
  .table-1 table {
    width: 100%;
    border-collapse: collapse; 
     table-layout: fixed;
  }
  
  .table-1 thead th {
    background-color: #3898d9;
    padding: 20px 24px;
    text-align: center;
    font-weight: 900;
    font-size: 14px;
    color: var(--color-text);
    white-space: nowrap;
  }
  
  .table-1 thead th:first-child,
  .table-1 tbody td:first-child{
    border-radius: 8px 0 0 8px;
  }
  
  .table-1 thead th:last-child,
  .table-1 tbody td:last-child {
    border-radius: 0 8px 8px 0;
  }
  
  .table-1 tbody {
    overflow: hidden;
  
  }
  .table-1 tbody tr:nth-child(2n) {
    background-color: var(--color-background);
  }
  
  .table-1 tbody td {
    padding: 30px 24px;
    text-align: center;
    font-size: 13px;
    font-weight: 400;
  }
  
  .table-1 tbody td .inner-name {
    font-size: 14px;
    font-weight: 800;
  }
  
  .table-1 tbody td .inner-code {
    font-size: 12px;
  }
  
  .table-1 .inner-list-button {
    display: inline-flex;
    align-items: center;
    gap: 0px;
  }
  
  .table-1 .inner-list-button .inner-button {
    background-color: transparent;
    border: 0;
    width: 40px;
    height: 40px;
    cursor: pointer;
  }
  
  .table-1 .inner-list-button .inner-button i {
    font-size: 20px;
  }
  
  .table-1 .inner-list-button .inner-button:first-child i {
    color: red;
  }
  
  .table-1 table th:nth-child(1),
  .table-1 table td:nth-child(1) {
    width: 25%;
    overflow:hidden;
    text-overflow: ellipsis;
  }
  .table-1 tbody tr td .inner-name {
    display: -webkit-box;
      -webkit-line-clamp: 1;
      -webkit-box-orient: vertical;
      overflow: hidden;
  }
  
  .table-1 .inner-left {
    text-align: left;
  }
  </style>
</head>



<body>
<c:if test="${empty sessionScope.admin }">
	<c:redirect url="dangNhap.jsp" />
</c:if>

  <nav class="side">
    <div class="inner-user">
      <div class="inner-image">
        <a href="AdminDuyetLopController">
          <img src="./assets/image/myself.png" alt="">
        </a>
      </div>
      <h2 class="inner-name"> 
        	<c:out value="${admin.getIdAdmin() }" />
     </h2>
    </div>
    <div class="inner-menu">
      <ul>
        <li class="click">
          <a href="AdminDuyetLopController">
            Trang Chủ
          </a>
        </li>
        <li>
        	<a class="no-active" href="AdminThemDuLieu.jsp">
        		Thêm dữ liệu
        	</a>
        </li>
        <li>
          <a class="no-active" href="dangXuatAdmin">
            Đăng Xuất
          </a>
        </li>
      </ul>
    </div>
  </nav>
  <div class="main" style="outline: none;">
    <div class="main-top">
      <div class="inner-list-icon">
        <ul>
          <li><a href="#"><i class="fa-solid fa-bell"></i></a></li>
			<li><a href="dangXuatAdmin"><i class="fa-solid fa-right-from-bracket"></i></a></li>  
        </ul>
      </div>
      <h1 class="inner-title">
        Trang Chủ
      </h1>
    </div>
    <div class="section-1">
      <div class="inner-header">
        <h2 class="inner-title">
          Danh sách lớp đợi duyệt
        </h2>
        <div class="inner-find-create">
      	 <form action="AdminDuyetLopController" method="post" class="inner-form">
                        <input type="text" name="txtTimKiem" value="<c:out value="${sessionScope.txtTDTK}"/>" id="find" placeholder="Tìm kiếm Lớp hoặc Giảng Viên" class="inner-input">

            <button type="submit" class="inner-button">
              <i class="fa-solid fa-magnifying-glass"></i>
            </button>
          </form>
            <a href="trangChuAdminController"><button class="button-outline">Đã duyệt</button></a>
        </div>
      </div>
       <p style="text-align: center; margin-bottom: 30px;" > <c:out value="${tb }"/> </p>
      <div class="table-1">
        <table  style="outline: none;" >
          <thead> 
            <tr>
              <th class="inner-left">Tên Lớp</th>
              <th>Mã Lớp</th>
              <th>Lịch Học</th>
              <th>Ngày Kết Thúc</th>
              <th>Số Sinh Viên</th>
              <th>Tên Giảng Viên</th>
              <th>Hành động</th>
            </tr>
          </thead>
          <tbody>
          
          <c:forEach var="l" items="${dsLop}">
            <tr>
              <td class="inner-left">
                <div class="inner-name"><c:out value="${l.getTenLopHoc() }"/></div>
              </td>
              <td>
                <div class="inner-item"><c:out value="${l.getIdLopHoc() }"/></div>
              </td>
               <td>
                <div class="inner-item"><c:out value="${l.getLichHoc() }"/></div>
              </td>
              <td>
                <div class="inner-item"><c:out value="${l.getNgayKetThuc() }"/></div>
              </td>
              <td>
                <div class="inner-item"><c:out value="${lbo.getSoLuongSinhVien(l.getIdLopHoc())}"/></div>
              </td>
              <td>
                <div class="inner-item"><c:out value=" ${gvb.getGiangVien(l.getIdGiangVien())}" /></div>
              </td>
              <td>
                <div class="inner-list-button">
                	 <form action="AdminDuyetLopController" method="post" >
                  		<input type="hidden" name="xoaLopHoc" value='<c:out value="${ l.getIdLopHoc()}"/>' />
		                <button class="inner-button" >
	                    	<i style="color:red;font-size: 27px;" class="fa-solid fa-circle-xmark"></i>
	                  </button>
                  </form>
                  <form action="AdminDuyetLopController" method="post" >
                  		<input type="hidden" name="txtIdLopHoc" value='<c:out value="${ l.getIdLopHoc()}"/>' />
		                  <button class="duyet-button" type="submit">
		                    Duyệt
		                  </button>
                  </form>
                </div>
              </td>
            </tr>
          </c:forEach>
          
          </tbody>
        </table>
      </div>
    </div>
    </div>
  
</body>
</html>
