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

import beansv.ViewThongTinSinhVienNhom;
import bosv.LopHocBo;
import bosv.SinhVienBo;

@WebServlet("/SinhVienNhomTruongDuyetThanhVienController")
public class SinhVienNhomTruongDuyetThanhVienController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    public SinhVienNhomTruongDuyetThanhVienController() {
        super();
    }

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
            String idNhom = lhbo.getIDNhom(idLopHoc, idSinhVien);
            String DuyetSinhVien = request.getParameter("name");
            String IdSinhVienCheck = request.getParameter("idSinhVien");
            boolean checkTrangThaiNhom = lhbo.KiemTraTrangThaiNhom(idLopHoc, idNhom);
            if ("yes".equals(DuyetSinhVien) && checkTrangThaiNhom) {
            	lhbo.updateSinhVienNhom(IdSinhVienCheck, idLopHoc, "Thành Viên", idNhom, true);
            }
            
            if ("no".equals(DuyetSinhVien) && checkTrangThaiNhom) {
                lhbo.updateKhongDuyetSinhVienNhom(IdSinhVienCheck, idLopHoc, null, null, null);
            }

            String tenLopHoc = lhbo.getTenLopHoc(idLopHoc);
            String tenNhom = lhbo.getTenNhom(idNhom);
            int soLuongThanhVienNhom = lhbo.demSoLuongThanhVienNhom(idLopHoc,idNhom, true);
            int soLuongNhomCuaLop = lhbo.demSoLuongNhomCuaLop(idLopHoc);
            boolean checkTTNhom = lhbo.KiemTraTrangThaiNhom(idLopHoc, idNhom);
            String trangThai = checkTTNhom ? "Đã Duyệt" : "Chưa Duyệt";
            ArrayList<ViewThongTinSinhVienNhom> dsHoTenSinhVienNhom = lhbo.getDanhSachSinhVienNhom(idLopHoc,idNhom, true);
            ArrayList<ViewThongTinSinhVienNhom> dsHoTenSinhVienXinVaoNhom = lhbo.getDanhSachSinhVienNhom(idLopHoc,idNhom, false);
            ArrayList<String> dsTenNhomCuaLop = lhbo.getDanhSachTenNhomCuaLop(idLopHoc);
            request.setAttribute("idNhom", idNhom);
            request.setAttribute("dsHoTenSinhVienNhom", dsHoTenSinhVienNhom);
            request.setAttribute("dsHoTenSinhVienXinVaoNhom", dsHoTenSinhVienXinVaoNhom);
            request.setAttribute("dsTenNhomCuaLop", dsTenNhomCuaLop);
            request.setAttribute("soNhomCuaLop", soLuongNhomCuaLop);
            request.setAttribute("soLuongThanhVienNhom", soLuongThanhVienNhom);
            request.setAttribute("tenNhom", tenNhom);
            request.setAttribute("trangThai", trangThai);
            request.setAttribute("tenLopHoc", tenLopHoc);
            
            RequestDispatcher rd = request.getRequestDispatcher("SinhVienNhomTruongDuyetThanhVien.jsp");
            rd.forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}
