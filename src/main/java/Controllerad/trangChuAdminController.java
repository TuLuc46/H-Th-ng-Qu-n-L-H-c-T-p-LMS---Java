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

import Daoad.BaiNopBaiTapDao;
import bean.Admin;
import bean.LopHoc;
import bean.Nhom;
import boad.AdminBo;
import boad.BaiNopBaiTapBo;
import boad.BaiTapBo;
import boad.BoxChatBo;
import boad.GiangVienBo;
import boad.HocBo;
import boad.LopHocBo;
import boad.NhomBo;
import boad.ThongBaoBo;
import boad.TinNhanBo;


/**
 * Servlet implementation class trangChuAdminController
 */
@WebServlet("/trangChuAdminController")
public class trangChuAdminController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public trangChuAdminController() {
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
		if(session.getAttribute("txtTCTK")!=null)
			txtTK= (String) session.getAttribute("txtTCTK");
		txtTK = request.getParameter("txtTimKiem");
		String xoaLop = request.getParameter("xoaLopHoc");
		LopHocBo l = new LopHocBo();
		BoxChatBo b = new BoxChatBo();
		BaiTapBo bt = new BaiTapBo();
		NhomBo n = new NhomBo();
		ThongBaoBo t = new ThongBaoBo();
		HocBo h = new HocBo();
		BaiNopBaiTapBo bn = new BaiNopBaiTapBo();
		TinNhanBo tn = new TinNhanBo();
		
		request.setAttribute("lbo",lbo);
		request.setAttribute("gvb", gvb);
		// tim kiem
		if( txtTK!=null && !txtTK.equals("")) {
			session.setAttribute("txtTCTK", txtTK);
			try {
				dsLop = l.TimKiemDaDuyet(txtTK);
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
			RequestDispatcher rd = request.getRequestDispatcher("trangChuAdmin.jsp");
			rd.forward(request, response);
			return;
		}
		//xoa lop hoc
				if(xoaLop!=null && !xoaLop.equals("")) {
					int ktr =0;
					try {
						
						// xoa nhom, boxchat, tin nhan
						List<String> dsn = n.getDSidNhom(xoaLop);
						for(String n1:dsn) {
							List<String> dsb = b.getDSidBoxChatNhom(n1.toString());
							for(String n2: dsb) {
								tn.deleteTinNhanBox(n2.toString());
							}
							b.deleteBoxChatNhom(n1.toString());
						}
						//xoa tin nhan tong
						tn.deleteTinNhanBox(b.getIdBoxLopHoc(xoaLop));
						//xoa boxchat tong
						b.deleteBoxChatNhom(xoaLop);
						// xoa sv dang hoc lop nay
						h.deleteHocLopHoc(xoaLop);
						// xoa nhom
						n.deleteNhomLopHoc(xoaLop);
						
						//xoa bai tap, bai nop bt
						List<String> dsbt = bt.getDSidBaiTap(xoaLop);
						for(String n3:dsbt) {
							bn.deleteBaiNopBaiTap(n3.toString());
						}
						bt.deleteBaiTapLopHoc(xoaLop);
						
						// xoa thong bao
						t.deleteThongBaoLopHoc(xoaLop);
						
						
						// xoa lop
						ktr = l.deleteLopHoc(xoaLop);
					} catch (Exception e) {
						e.printStackTrace();
					}
					if(ktr==0) tb="Xóa Lớp thất bại.";
					else {
							tb="Xóa Lớp thành công.";
						}
					
					
					try {
						dsLop = lbo.getDSDaDuyet();
					} catch (Exception e) {
						e.printStackTrace();
					}
					request.setAttribute("tb", tb);
					request.setAttribute("dsLop", dsLop);
					RequestDispatcher rd = request.getRequestDispatcher("trangChuAdmin.jsp");
					rd.forward(request, response);
					return;
				}
		// lay danh sach lop default
		try {
			dsLop = lbo.getDSDaDuyet();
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
		RequestDispatcher rd = request.getRequestDispatcher("trangChuAdmin.jsp");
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
