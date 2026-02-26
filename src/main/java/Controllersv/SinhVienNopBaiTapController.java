package Controllersv;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;

import beansv.BaiTap;
import bosv.GiangVienBo;
import bosv.LopHocBo;
import bosv.SinhVienBo;

/**
 * Servlet implementation class SinhVienNopBaiTapController
 */
@WebServlet("/SinhVienNopBaiTapController")
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 2, // 2MB
		maxFileSize = 1024 * 1024 * 10, // 10MB
		maxRequestSize = 1024 * 1024 * 50 // 50MB
)
public class SinhVienNopBaiTapController extends HttpServlet {

	private static final long serialVersionUID = 1L;
	private static final String UPLOAD_DIR = "uploads";

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public SinhVienNopBaiTapController() {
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
			HttpSession session = request.getSession();
			SinhVienBo svbo = new SinhVienBo();
			LopHocBo lhbo = new LopHocBo();
			GiangVienBo gvbo = new GiangVienBo();
			String idSinhVien = (String) session.getAttribute("dnadmin");
			String idLopHoc = request.getParameter("idLopHoc");
			String tenLopHoc = lhbo.getTenLopHoc(idLopHoc);
			String idBaiTap = request.getParameter("idBaiTap");
			String AnhDaiDien = svbo.getAnhDaiDien(idSinhVien);
			String hoTen = svbo.getHoTenSinhVien(idSinhVien);
			ArrayList<BaiTap> noiDungBaiTap = lhbo.getNoiDungBaiTap(idBaiTap);
			String file = lhbo.KiemTraDaNopBaiChua(idBaiTap, idSinhVien);
			String getIdGiangVien = gvbo.getIdGiangVienBaiTap(idLopHoc);
			String AnhDaiDienGV = gvbo.getAnhDaiDienGV(getIdGiangVien);
			String hoTenGiangVien = gvbo.getHoTenGiangVien(getIdGiangVien);
			request.setAttribute("AnhDaiDienGV", AnhDaiDienGV);
			request.setAttribute("file", file);
			request.setAttribute("idLopHoc", idLopHoc);
			request.setAttribute("noiDungBaiTap", noiDungBaiTap);
			request.setAttribute("tenLopHoc", tenLopHoc);
			request.setAttribute("hoTen", hoTen);
			request.setAttribute("hoTenGiangVien", hoTenGiangVien);
			request.setAttribute("AnhDaiDien", AnhDaiDien);

			RequestDispatcher rd = request.getRequestDispatcher("SinhVienNopBaiTap.jsp");
			rd.forward(request, response);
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
		try {
			request.setCharacterEncoding("utf-8");
            response.setCharacterEncoding("utf-8");
            HttpSession session = request.getSession();
            SinhVienBo svbo = new SinhVienBo();
            LopHocBo lhbo = new LopHocBo();
            String idSinhVien = (String) session.getAttribute("dnadmin");
            String idLopHoc = request.getParameter("idLopHoc");
            String idBaiTap = request.getParameter("idBaiTap");
            String btnHuyNop = request.getParameter("btnHuyNop");
            
            String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads/uploadBN" + idBaiTap;
            
            if (btnHuyNop != null && !btnHuyNop.isEmpty()) {
            	String oldFileName = lhbo.KiemTraDaNopBaiChua(idBaiTap, idSinhVien);
                if (oldFileName != null && !oldFileName.isEmpty()) {
                    File oldFile = new File(uploadPath + File.separator + oldFileName);
                    if (oldFile.exists()) {
                        oldFile.delete(); // Xóa file cũ
                    }
                }
                lhbo.HuyFileBaiNop(idSinhVien, idBaiTap);
            }
            
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) uploadDir.mkdir();
            
            Part filePart = request.getPart("nopbaitap");
            if (filePart != null && filePart.getSize() > 0) {
                String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
                String filePath = uploadPath + File.separator + fileName;
                filePart.write(filePath);


                String idBaiNop = lhbo.CheckBaiNopBaiTapSinhVien(idSinhVien, idBaiTap);
                if (idBaiNop != null && !idBaiNop.isEmpty()) {
                    lhbo.updateBaiNopBaiTap(idBaiNop, fileName);
                } else {
                    String idBaiNopMoi = lhbo.TaoIdBaiNop();
                    lhbo.ThemBaiNopBaiTap(idBaiNopMoi, idBaiTap, idSinhVien, fileName);
                }
            }
            response.sendRedirect("SinhVienNopBaiTapController?idBaiTap=" + idBaiTap + "&idLopHoc=" + idLopHoc);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
