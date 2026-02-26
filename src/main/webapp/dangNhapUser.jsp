<%@ page language="java" contentType="text/html; charset=UTF-8"
   pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="en">
<head>
 <meta charset="UTF-8">
 <meta name="viewport" content="width=device-width, initial-scale=1.0">
 <title>User</title>
 <link rel="stylesheet" href="./assets/css/style.css">
</head>
<body>
 <div class="page-account">
   <div class="inner-top">
     <div class="inner-logo">
       <a href="dangNhapUser.jsp">
         <img src="./assets/image/logo.png" alt="logo">
       </a>
     </div>
     <h1 class="inner-title">
       ĐẠI HỌC HUẾ<br>
       <span>TRƯỜNG ĐẠI HỌC KHOA HỌC</span>
     </h1>
   </div>
   <div class="inner-middle">
     <h2 class="inner-title">
       USER
     </h2>
    
     <c:if test="${not empty sessionScope.gv}">
     	<c:redirect url="trangChuGiangVien.jsp"/>
     </c:if>
      <c:if test="${not empty sessionScope.sv}">
     	<c:redirect url="trangChuSinhVien.jsp"/>
     </c:if>
    
     <form action="giangVienDangNhapController" method="get" class="inner-form">
       <div class="inner-group">
         <label for="email" class="inner-label">Email</label>
         <input class="inner-input" type="text" name="txtTaiKhoan" id="email" placeholder="">
       </div>
       <div class="inner-group">
         <label for="password" class="inner-label">Password</label>
         <input class="inner-input" type="password" name="txtPassword" id="password" placeholder="......">
       </div>
       <div class="capcha">
	      	<c:if test="${not empty sessionScope.dem}">
				<c:set var="dem" value="${sessionScope.dem}" />
				<c:if test="${dem > 2 }">
					<img src="simpleCaptcha.jpg" />
					<input type="text" name="answer" />
				</c:if>
			</c:if>	
    	 </div>
    	 <p><c:out value="${tb }" /></p>
       <button class="inner-button">Đăng Nhập</button>
     </form>
   </div>
   <div class="inner-bottom">
     <div class="inner-copyright">
       @Copy-right HUSC
     </div>
   </div>
 </div>
</body>
</html>
