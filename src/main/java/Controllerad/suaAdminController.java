package Controllerad;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bean.GiangVien;
import bean.LopHoc;
import boad.GiangVienBo;
import boad.LopHocBo;

/**
 * Servlet implementation class suaAdminController
 */
@WebServlet("/suaAdminController")
public class suaAdminController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public suaAdminController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
		response.setCharacterEncoding("utf-8");
		String idLop  = request.getParameter("txtIdLopHoc");
		LopHocBo lbo = new LopHocBo();
		GiangVienBo gbo = new GiangVienBo();
		String TenLop = request.getParameter("txtTenLop");
		String NgayKetThuc = request.getParameter("txtNgayKetThuc");
		String LichHoc = request.getParameter("txtLichHoc");
		String IdGiangVien = request.getParameter("txtIdGiangVien");
		String tb = null;
		//lay ds giang vien 
		List<GiangVien> dsGv = null;
		try {
			dsGv = gbo.getAll();
		} catch (Exception e) {
			e.printStackTrace();
		}
		request.setAttribute("gbo", gbo);
		request.setAttribute("dsGv", dsGv);
	
		//kiem trea dau vao
		if(idLop!=null && TenLop!=null && NgayKetThuc !=null && LichHoc!=null && IdGiangVien!=null) {
			if(idLop.equals("") || TenLop.equals("")|| NgayKetThuc.equals("")|| LichHoc.equals("")|| IdGiangVien.equals("")) {
				tb = "Hãy nhập đầy đủ thông tin";
			}else {
				int ktr = 0;
				Date date = Date.valueOf(NgayKetThuc); 
				try {
					ktr =lbo.updateLopHoc(idLop, TenLop, IdGiangVien, LichHoc,date);
				} catch (Exception e) {
					e.printStackTrace();
				}
				if(ktr ==0) tb ="Cập nhật không thành công.";
				else {
					tb = "Cập nhật thành công";
				}
			}
		}else {
			tb = "Hãy nhập đầy đủ thông tin";
		}
		
		//lay lop hoc
		List<LopHoc> dsLop = null;
		try {
			dsLop = lbo.TimKiemDaDuyet(idLop);
		} catch (Exception e) {
			e.printStackTrace();
		}
		LopHoc l = dsLop.get(0);
		request.setAttribute("l", l);
		request.setAttribute("tb", tb);
		RequestDispatcher rd = request.getRequestDispatcher("suaAdmin.jsp");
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
