package Controllersv;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import beansv.Hoc;
import beansv.SinhVien;
import bosv.LopHocBo;
import bosv.SinhVienBo;

/**
 * Servlet implementation class SinhVienNhomController
 */
@WebServlet("/SinhVienNhomController")
public class SinhVienNhomController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public SinhVienNhomController() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			request.setCharacterEncoding("utf-8");
			response.setCharacterEncoding("utf-8");
			LopHocBo lhbo = new LopHocBo();
			HttpSession session = request.getSession();
			SinhVienBo svbo = new SinhVienBo();
			String idSinhVien = (String) session.getAttribute("dnadmin");
            String AnhDaiDien = svbo.getAnhDaiDien(idSinhVien);
            request.setAttribute("AnhDaiDien", AnhDaiDien);
			String idLopHoc = request.getParameter("idLopHoc");
			
			String idNhom = "";
			idNhom = request.getParameter("idNhom");
			if(idNhom != "" || idNhom != null || !idNhom.isEmpty()) {
				ArrayList<String> dsIdSinhVienNhom = lhbo.getDanhSachIDSinhVienNhom(idLopHoc, idNhom);
				for(String s:dsIdSinhVienNhom) {
					lhbo.updateKhongDuyetSinhVienNhom(s, idLopHoc, null, null, null);
				}
				String idBox = lhbo.getIdBox(idLopHoc, idNhom);
				lhbo.XoaTinNhanBox(idBox);
				lhbo.XoaBox(idBox);
				lhbo.XoaNhom(idNhom);
			}
			
			Hoc sv = lhbo.KiemTraNhomCuaSinhVien(idLopHoc, idSinhVien);
			boolean kiemTraTTVaoNhomSV = lhbo.KiemTraTrangThaiVaoNhom(idLopHoc, idSinhVien);
			if (sv != null) {
			    String vaiTro = lhbo.KiemTraVaiTroNhomSinhVien(idLopHoc, idSinhVien);
			    if( vaiTro == null || vaiTro.equals("null") || kiemTraTTVaoNhomSV != true ) {
			    	response.sendRedirect("SinhVienTaoHoacXinVaoNhomController?idLopHoc=" + idLopHoc + "&idSinhVien=" + idSinhVien);
			        return;
			    }
			    if (vaiTro.trim().equals("Trưởng Nhóm") || vaiTro.trim() == "Trưởng Nhóm") {
			    	response.sendRedirect("SinhVienNhomTruongDuyetThanhVienController?idLopHoc=" + idLopHoc + "&idSinhVien=" + idSinhVien);
			    	return;
			    } else {
			        response.sendRedirect("SinhVienThongTinNhomController?idLopHoc=" + idLopHoc + "&idSinhVien=" + idSinhVien);
			        return;
			    }
			} else {
			    // Nếu sinh viên chưa có nhóm, chuyển hướng về giao diện tạo nhóm
			    response.sendRedirect("SinhVienTaoHoacXinVaoNhomController");
			    return;
			}

		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
