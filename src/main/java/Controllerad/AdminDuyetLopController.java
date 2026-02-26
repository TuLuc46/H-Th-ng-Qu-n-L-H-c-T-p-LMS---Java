package Controllerad;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.Admin;
import bean.LopHoc;
import boad.GiangVienBo;
import boad.LopHocBo;

/**
 * Servlet implementation class AdminDuyetLopController
 */
@WebServlet("/AdminDuyetLopController")
public class AdminDuyetLopController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminDuyetLopController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
		response.setCharacterEncoding("utf-8");
		
		HttpSession session = request.getSession();
		Admin admin = (Admin) session.getAttribute("admin");
		LopHocBo lbo = new LopHocBo();
		List<LopHoc> dsLop =null;
		String tb = null;
		GiangVienBo gvb = new GiangVienBo();
		String txtTK = null;
		if(session.getAttribute("txtTDTK")!=null)
			txtTK= (String) session.getAttribute("txtTDTK");
		txtTK = request.getParameter("txtTimKiem");
		String txtIdLop = request.getParameter("txtIdLopHoc");
		LopHocBo l = new LopHocBo();
		String xoaLop = request.getParameter("xoaLopHoc");
		
		request.setAttribute("lbo",lbo);
		request.setAttribute("gvb", gvb);
		// tim kiem
		if( txtTK!=null && !txtTK.equals("")) {
			session.setAttribute("txtTDTK", txtTK);
			try {
				dsLop = l.TimKiemChuaDuyet(txtTK);
			} catch (Exception e) {
				e.printStackTrace();
			}
			if(dsLop.isEmpty()) {
				tb ="Không tìm được lớp nào.";
			}else {
				tb = "Tìm kiếm thành công.";
			}
			request.setAttribute("tb", tb);
			request.setAttribute("dsLop", dsLop);
			RequestDispatcher rd = request.getRequestDispatcher("AdminDuyetLop.jsp");
			rd.forward(request, response);
			return;
		}
		//xoa lop hoc
		if(xoaLop!=null && !xoaLop.equals("")) {
			int ktr =0;
			try {
				ktr = l.deleteLopHoc(xoaLop);
			} catch (Exception e) {
				e.printStackTrace();
			}
			if(ktr==0) tb="Xóa đơn thất bại.";
			else {
				tb="Xóa đơn thành công.";
			}
			try {
				dsLop = lbo.getDSChuaDuyet();
			} catch (Exception e) {
				e.printStackTrace();
			}
			request.setAttribute("tb", tb);
			request.setAttribute("dsLop", dsLop);
			RequestDispatcher rd = request.getRequestDispatcher("AdminDuyetLop.jsp");
			rd.forward(request, response);
			return;
		}
		// duyet don
		if(txtIdLop!=null && !txtIdLop.equals("")) {
			int ktr =0;
			try {
				ktr = l.DuyetLopHoc(txtIdLop);
			} catch (Exception e) {
				e.printStackTrace();
			}
			if(ktr==0) tb="Duyệt đơn thất bại.";
			else {
				tb="Duyệt đơn thành công.";
			}
			try {
				dsLop = lbo.getDSChuaDuyet();
			} catch (Exception e) {
				e.printStackTrace();
			}
			request.setAttribute("tb", tb);
			request.setAttribute("dsLop", dsLop);
			RequestDispatcher rd = request.getRequestDispatcher("AdminDuyetLop.jsp");
			rd.forward(request, response);
			return;
		}
		// lay danh sach lop chua duyet
		try {
			dsLop = lbo.getDSChuaDuyet();
		} catch (Exception e) {
			e.printStackTrace();
		}
		if(dsLop == null) {
			tb = "Hiện đang không có lớp nào.";
		}else {
			tb = "Lấy danh sách thành công.";
		}
		
		
		request.setAttribute("dsLop", dsLop);
		request.setAttribute("tb", tb);
		RequestDispatcher rd = request.getRequestDispatcher("AdminDuyetLop.jsp");
		rd.forward(request, response);

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
