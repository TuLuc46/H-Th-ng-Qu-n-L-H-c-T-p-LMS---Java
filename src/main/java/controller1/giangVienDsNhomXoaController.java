package controller1;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import daogv.NhomDao;

/**
 * Servlet implementation class giangVienDsNhomXoaController
 */
@WebServlet("/giangVienDsNhomXoaController")
public class giangVienDsNhomXoaController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public giangVienDsNhomXoaController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		NhomDao nDao = new NhomDao();
		String cn = request.getParameter("cn");
		String idNhom = request.getParameter("idNhom");
		int kq = 0;
		if (cn.equals("xoa")) {
			try {
				kq = nDao.deleteNhomByIdNhom(idNhom);
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			}
			if(kq > 0)
				System.out.println("Xoa thanh cong.");
			else
				System.out.println("Xoa khong thanh cong.");
				
		}

		if (cn.equals("update")) {
			kq = nDao.updateTrangThaiNhomByIdNhom(idNhom);
			if(kq > 0)
				System.out.println("Update thanh cong.");
			else
				System.out.println("Update khong thanh cong.");
		}

		response.sendRedirect("giangVienDsNhomController");

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
