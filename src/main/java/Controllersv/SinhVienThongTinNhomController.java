package Controllersv;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import beansv.ViewThongTinSinhVienNhom;
import bosv.LopHocBo;
import bosv.SinhVienBo;

/**
 * Servlet implementation class SinhVienThongTinNhomController
 */
@WebServlet("/SinhVienThongTinNhomController")
public class SinhVienThongTinNhomController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SinhVienThongTinNhomController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			request.setCharacterEncoding("utf-8");
			response.setCharacterEncoding("utf-8");
			LopHocBo lhbo = new LopHocBo();
			SinhVienBo svbo = new SinhVienBo();
			HttpSession session = request.getSession();
			String idSinhVien = (String) session.getAttribute("dnadmin");
            String AnhDaiDien = svbo.getAnhDaiDien(idSinhVien);
            request.setAttribute("AnhDaiDien", AnhDaiDien);
			String idLopHoc = request.getParameter("idLopHoc");
			String tenLopHoc = lhbo.getTenLopHoc(idLopHoc);
			String idNhom = lhbo.getIDNhom(idLopHoc, idSinhVien);
			String tenNhom = lhbo.getTenNhom(idNhom);
			boolean checkTTNhom = lhbo.KiemTraTrangThaiNhom(idLopHoc, idNhom);
			String trangThai = "Chưa Duyệt";
			if(checkTTNhom) {
				trangThai = "Đã Duyệt";
			}
			ArrayList<ViewThongTinSinhVienNhom> dsHoTenSinhVienNhom = lhbo.getDanhSachSinhVienNhom(idLopHoc,idNhom, true);
			int soLuongThanhVienNhom = lhbo.demSoLuongThanhVienNhom(idLopHoc,idNhom, true);
			int soLuongNhomCuaLop = lhbo.demSoLuongNhomCuaLop(idLopHoc);
			ArrayList<String> dsTenNhomCuaLop = lhbo.getDanhSachTenNhomCuaLop(idLopHoc);
			request.setAttribute("tenNhom", tenNhom);
			request.setAttribute("dsTenNhomCuaLop", dsTenNhomCuaLop);
			request.setAttribute("soNhomCuaLop", soLuongNhomCuaLop);
			request.setAttribute("soLuongThanhVienNhom", soLuongThanhVienNhom);
			request.setAttribute("dsHoTenSinhVienNhom", dsHoTenSinhVienNhom);
			request.setAttribute("trangThai", trangThai);
			request.setAttribute("idSinhVien", idSinhVien);
			request.setAttribute("tenLopHoc", tenLopHoc);
			RequestDispatcher rd = request.getRequestDispatcher("SinhVienThongTinNhom.jsp");
			rd.forward(request, response);
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
