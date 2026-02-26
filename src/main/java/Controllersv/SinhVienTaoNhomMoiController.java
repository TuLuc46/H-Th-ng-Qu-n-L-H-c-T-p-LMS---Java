package Controllersv;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bosv.LopHocBo;
import bosv.SinhVienBo;
import beansv.Hoc;
import beansv.SinhVien;

/**
 * Servlet implementation class SinhVienTaoNhomMoiController
 */
@WebServlet("/SinhVienTaoNhomMoiController")
public class SinhVienTaoNhomMoiController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public SinhVienTaoNhomMoiController() {
		super();
	}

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
			String tenNhom = request.getParameter("tenNhom");
			String nhiemVu = request.getParameter("nhiemVu");
			String btnTaoNhom = request.getParameter("btnTaoNhom");
			String btnHuyTaoNhom = request.getParameter("btnHuyTaoNhom");

			// Kiểm tra giá trị đầu vào
			if (idLopHoc == null || idSinhVien == null) {
				response.sendRedirect("TrangChu.jsp");
				return;
			}

			// Hủy tạo nhóm, quay lại trang trước
			if ("true".equals(btnHuyTaoNhom)) {
				request.setAttribute("idLopHoc", idLopHoc);
				request.setAttribute("idSinhVien", idSinhVien);
				RequestDispatcher rd = request.getRequestDispatcher("SinhVienTaoHoacXinVaoNhomController");
				rd.forward(request, response);
				return;
			}

			// Nếu có đầy đủ thông tin và nhấn nút tạo nhóm
			if ("true".equals(btnTaoNhom) && tenNhom != null && nhiemVu != null 
					&& !tenNhom.isEmpty() && !nhiemVu.isEmpty()) {

				// Kiểm tra sinh viên đã có nhóm chưa
				Hoc sv = lhbo.KiemTraNhomCuaSinhVien(idLopHoc, idSinhVien);
				if (sv != null) {
					// Sinh ID nhóm mới tránh trùng lặp
					String idNhom = lhbo.TaoIdNhom();
					String idBox = lhbo.TaoIdBox();
//					String idNhom = "N" + String.format("%03d", soNhom);
//					String idBox = "BOX" + String.format("%03d", soBox);
					// Tạo nhóm mới và cập nhật thông tin sinh viên
					boolean kqTaoNhom = lhbo.taoNhomMoi(idNhom, idLopHoc, nhiemVu, tenNhom);
					boolean kqUpdate = lhbo.updateSinhVienNhom(idSinhVien, idLopHoc, "Trưởng Nhóm", idNhom, true);
					boolean kqThemBox = lhbo.ThemBoxMoi(idBox, idLopHoc, tenNhom, idNhom, null);
					if (kqTaoNhom && kqUpdate && kqThemBox) {
						request.setAttribute("idLopHoc", idLopHoc);
						request.setAttribute("idSinhVien", idSinhVien);
						request.setAttribute("idNhom", idNhom);
						RequestDispatcher rd = request.getRequestDispatcher("SinhVienNhomTruongDuyetThanhVienController");
						rd.forward(request, response);
						return;
					}
				}
			}

			// Nếu không tạo nhóm thành công, hiển thị lại trang tạo nhóm
			request.setAttribute("idLopHoc", idLopHoc);
			request.setAttribute("tenLopHoc", lhbo.getTenLopHoc(idLopHoc));
			RequestDispatcher rd = request.getRequestDispatcher("SinhVienTaoNhomMoi.jsp");
			rd.forward(request, response);

		} catch (Exception e) {
			e.printStackTrace();
			response.sendRedirect("error.jsp");
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}
}
