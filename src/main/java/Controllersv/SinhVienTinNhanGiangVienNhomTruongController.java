package Controllersv;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.tomcat.util.http.fileupload.FileItem;
import org.apache.tomcat.util.http.fileupload.FileUploadException;
import org.apache.tomcat.util.http.fileupload.disk.DiskFileItemFactory;
import org.apache.tomcat.util.http.fileupload.servlet.ServletFileUpload;
import org.apache.tomcat.util.http.fileupload.servlet.ServletRequestContext;

import beansv.ViewTinNhan;
import bosv.GiangVienBo;
import bosv.LopHocBo;
import bosv.SinhVienBo;

/**
 * Servlet implementation class SinhVienTinNhanGiangVienNhomTruongController
 */
@WebServlet("/SinhVienTinNhanGiangVienNhomTruongController")
public class SinhVienTinNhanGiangVienNhomTruongController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SinhVienTinNhanGiangVienNhomTruongController() {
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
			HttpSession session = request.getSession();
			SinhVienBo svbo = new SinhVienBo();
			LopHocBo lhbo = new LopHocBo();
			String idSinhVien = (String) session.getAttribute("dnadmin");
            String AnhDaiDien = svbo.getAnhDaiDien(idSinhVien);
            request.setAttribute("AnhDaiDien", AnhDaiDien);
          //code Phương
			String idLopHoc = request.getParameter("idLopHoc");
			GiangVienBo gvbo = new GiangVienBo();
			String idGV = gvbo.getidGiangVienCuaLop(idLopHoc);
			String AnhDaiDienGV = gvbo.getAnhDaiDienGV(idGV);
			//phần lấy tin nhắn

			String tenLopHoc = lhbo.getTenLopHoc(idLopHoc);
			String idbox = lhbo.getIdBoxGVNT(idLopHoc);
			ArrayList<ViewTinNhan> dsTinNhan = lhbo.getMessagesGVNT();
			if (dsTinNhan == null) {
			    dsTinNhan = new ArrayList<>();  // Khởi tạo danh sách rỗng nếu không có tin nhắn
			}
			request.setAttribute("AnhDaiDienGV", AnhDaiDienGV);
			request.setAttribute("idGV", idGV);
			request.setAttribute("idBox", idbox);
			request.setAttribute("dsTinNhan", dsTinNhan);
			request.setAttribute("idLopHoc", idLopHoc);
			request.setAttribute("tenLopHoc", tenLopHoc);

			RequestDispatcher rd = request.getRequestDispatcher("SinhVienTinNhanGiangVienNhomTruong.jsp");
			rd.forward(request, response);
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			//phần nhập tin nhắn
			request.setCharacterEncoding("utf-8");
			response.setCharacterEncoding("utf-8");
			HttpSession session = request.getSession();
			String id = (String) session.getAttribute("dnadmin");
			LopHocBo lhbo = new LopHocBo();
			SinhVienBo svbo = new SinhVienBo();
			// Lấy dữ liệu từ form
			String idLopHoc = request.getParameter("idLopHoc");
		    String idBox = request.getParameter("idBox");
		    if (idBox == null || idBox.trim().isEmpty()) {
		        System.out.println("Lỗi: idBox không có giá trị hợp lệ!");
		    }
		    String NoiDungTinNhan = null;
		    String fileDinhKem = null;
		    //phần xử lí
			if(request.getContentLength()<=0) {//Chay lan dau chua co du lieu
				RequestDispatcher rd=request.getRequestDispatcher("SinhVienTinNhanLop.jsp");
				rd.forward(request, response);
			}else {
				DiskFileItemFactory factory = new DiskFileItemFactory();
				DiskFileItemFactory fileItemFactory = new DiskFileItemFactory();
				ServletFileUpload upload = new ServletFileUpload(fileItemFactory);
				String dirUrl1 = request.getServletContext().getRealPath("") +  File.separator + "Messages/Message" + idLopHoc;
					try {
						List<FileItem> fileItems = upload.parseRequest(new ServletRequestContext(request));//Lấy về các đối tượng gửi lên
						//duyệt qua các đối tượng gửi lên từ client gồm file và các control
						for (FileItem fileItem : fileItems) {
				 			if (!fileItem.isFormField()) {//Nếu ko phải các control=>upfile lên
								// xử lý file
								fileDinhKem = fileItem.getName();
								if (!fileDinhKem.equals("")) {
							           //Lấy đường dẫn hiện tại, chủ ý xử lý trên dirUrl để có đường dẫn đúng
									String dirUrl = request.getServletContext().getRealPath("") +  File.separator + "Messages/Message" + idLopHoc;
									File dir = new File(dirUrl);
									if (!dir.exists()) {//nếu ko có thư mục thì tạo ra
										dir.mkdir();
									}
								           String fileDK = dirUrl + File.separator + fileDinhKem;
								           File file = new File(fileDK);//tạo file
								            try {
								               fileItem.write(file);//lưu file
//								              System.out.println("UPLOAD THÀNH CÔNG...!");
//								              System.out.println("Đường dẫn lưu file là: "+fileDK);
								            }catch (Exception e) {
								            	e.printStackTrace();
								            	request.setAttribute("message", "Lỗi khi tải ảnh lên!");
								            }
								}
						 }else{//Neu la control
								String tentk=fileItem.getFieldName();
								if(tentk.equals("message")) {
									NoiDungTinNhan=fileItem.getString("UTF-8");
								}	
						 }
						}
						if ((NoiDungTinNhan != null && !NoiDungTinNhan.trim().isEmpty()) || (fileDinhKem != null && !fileDinhKem.trim().isEmpty())) {

						     String file = fileDinhKem;
							 String idTinNhan = lhbo.TaoIdMessage();

						     lhbo.insertMessageClassFile(idTinNhan, id, NoiDungTinNhan,file,idBox);
//						     System.out.println("Tin nhắn đã được thêm: " + NoiDungTinNhan);
//						     System.out.println(idBox);
						     request.setAttribute("idBox", idBox);
						     // Chuyển hướng để tránh gửi lại form khi refresh
						     response.sendRedirect("SinhVienTinNhanGiangVienNhomTruongController?idLopHoc=" + idLopHoc);
						     return;
						    }
					
					} catch (FileUploadException e) {
						e.printStackTrace();
					}
					RequestDispatcher rd=request.getRequestDispatcher("SinhVienTinNhanGiangVienNhomTruong.jsp");
					rd.forward(request, response);
				}
		} catch (Exception e) {
			e.printStackTrace();
		    response.getWriter().println("Lỗi xảy ra: " + e.getMessage());
		}
	}


}
