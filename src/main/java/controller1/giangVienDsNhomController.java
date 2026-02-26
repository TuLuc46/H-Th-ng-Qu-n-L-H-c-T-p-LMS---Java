package controller1;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.Nhom;
import daogv.NhomDao;

/**
 * Servlet implementation class giangVienDsNhomController
 */
@WebServlet("/giangVienDsNhomController")
public class giangVienDsNhomController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public giangVienDsNhomController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		NhomDao nDao = new NhomDao();
		String idLh = request.getParameter("idLopHoc");
		if(idLh!=null) 
			session.setAttribute("idLh", idLh);
		else
			idLh =(String) session.getAttribute("idLh");
	
		List<Nhom> lstNhomdd = nDao.getListNhomByIdLop((String)session.getAttribute("idLh"));
		Map<String, Integer> lstSlSVTrongNhom = new HashMap<>();
		for(Nhom x:lstNhomdd) {
			int slSv = nDao.getNumberSinhVienByIdNhom(x.getIdNhom());
//			System.out.println(slSv);
			lstSlSVTrongNhom.put(x.getIdNhom(),slSv);
		}
//		for (int sl : lstSlSVTrongNhom.values()) {
//		    System.out.println("Tên nhóm: " + sl);
//		}
		
		request.setAttribute("lstSlSVTrongNhom", lstSlSVTrongNhom);
		request.setAttribute("lstNdd", lstNhomdd);
		RequestDispatcher rd = request.getRequestDispatcher("giangvien/nhom/dsNhom.jsp");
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
