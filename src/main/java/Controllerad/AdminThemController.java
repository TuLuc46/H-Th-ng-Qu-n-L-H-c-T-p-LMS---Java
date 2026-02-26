package Controllerad;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Date;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.FileItemFactory;
import org.apache.commons.fileupload.FileUploadException;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;

import boad.BoxChatBo;
import boad.GiangVienBo;
import boad.HocBo;
import boad.LopHocBo;
import boad.SinhVienBo;

/**
 * Servlet implementation class AdminThemController
 */
@WebServlet("/AdminThemController")
public class AdminThemController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminThemController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
		response.setCharacterEncoding("utf-8");
		response.setContentType("text/plain");

		String add = null;
		String anh = null;
		DiskFileItemFactory fileItemFactory = new DiskFileItemFactory();
		ServletFileUpload upload = new ServletFileUpload(fileItemFactory);
		String nameimg = null;
		//Lấy đường dẫn hiện tại, chủ ý xử lý trên dirUrl để có đường dẫn đúng
        String uploadPath = getServletContext().getRealPath("/assets/fileUpLoad");
		if(request.getContentLength()<=0 ) {//Chay lan dau chua co du lieu
			RequestDispatcher rd=request.getRequestDispatcher("AdminThemDuLieu.jsp");
			rd.forward(request, response);
			return;
		}else {
			List<FileItem> fileItems = null;
			try {
				fileItems = upload.parseRequest(request);
			} catch (FileUploadException e) {
				e.printStackTrace();
			}//Lấy về các đối tượng gửi lên
			//duyệt qua các đối tượng gửi lên từ client gồm file và các control
			
			for (FileItem fileItem : fileItems) {
 			 if (!fileItem.isFormField()) {//Nếu ko phải các control=>upfile lên
				// xử lý file
				 nameimg = fileItem.getName();
				if (!nameimg.equals("")) {
			           
					File dir = new File(uploadPath);
					if (!dir.exists()) {//nếu ko có thư mục thì tạo ra
						dir.mkdir();
					}
				           anh = File.separator + nameimg;
				           File file = new File(uploadPath+anh);//tạo file
				           System.out.println(uploadPath+anh);
				            try {
				               fileItem.write(file);//lưu file
				               System.out.println("Lưu file thành công");
							 } catch (Exception e) {
							    e.printStackTrace();
							}
				}
			 }else {
				 String tentk=fileItem.getFieldName();
				 System.out.println(tentk);
					if(tentk.equals("add"))
						add = fileItem.getString("utf-8");
			 }
			}
		String tb = null;
		if(nameimg!=null) {
			if(add.equals("addLop")) {
				BufferedReader br = new BufferedReader(new FileReader(uploadPath+nameimg));
				LopHocBo lbo = new LopHocBo();
				BoxChatBo bxo = new BoxChatBo();
				String line;
				int ktr = 0;
				String ml = null,tl = null,idGV =null, lich =null,ngayKT =null;
				while((line = br.readLine())!=null) {
					try {
						String[] data = line.split("[;]");
						ml = data[0];
						tl = data[1];
						idGV = data[2];
						lich = data[3];
						ngayKT = data[4];
						Date date = null;
						if(ngayKT!=null && !ngayKT.strip().equals("")) {
							date = Date.valueOf(ngayKT);
						}
						 ktr = lbo.addLopHoc(ml, tl, idGV, lich, date);
							if(ktr ==0) {
								tb ="Thêm thất bại.";
								System.out.println(tb);
							}else {
								String idBox = bxo.TaoIdBox();
								// box chat lop
								bxo.addBoxChat(idBox, ml,"Lớp", null, null);
								
								//box chat gv - nhom truong
								bxo.addBoxChat(idBox, ml,"Giảng Viên - Nhóm trưởng", null, true);
								tb = "Thêm thành công.";
								System.out.println(tb);
							}
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			
				tb = "Thêm thành công.";
				request.setAttribute("tb", tb);
				RequestDispatcher rd  = request.getRequestDispatcher("AdminThemDuLieu.jsp");
				rd.forward(request, response);
				return;
			}
			else if(add.equals("addGV")) {
				BufferedReader br = new BufferedReader(new FileReader(uploadPath+nameimg));
				GiangVienBo gbo = new GiangVienBo();
				String line;
				int ktr = 0;
				String idGV = null, ht =null,email=null,truong=null,khoa=null,mk=null,gt=null,ngaySinh=null;
				while((line = br.readLine())!=null) {
					try {
						String[] data = line.split("[;]");
						idGV = data[0];
						ht = data[1];
						email = data[2];
						truong = data[3];
						khoa = data[4];
						ngaySinh = data[5];
						gt = data[6];
						mk = data[7];
						boolean gioiTinh = true;
						if(gt!=null)
							gioiTinh = Boolean.valueOf(gt);
						Date date = null;
						if(ngaySinh!=null && !ngaySinh.strip().equals("")) {
							date = Date.valueOf(ngaySinh);
						}
						 ktr = gbo.addGiangVien(idGV, ht, email, truong, khoa, date, gioiTinh, mk);
							if(ktr ==0) {
								tb ="Thêm thất bại.";
								System.out.println(tb);
							}else {
								tb = "Thêm thành công.";
								System.out.println(tb);
							}
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			
				tb = "Thêm thành công.";
				request.setAttribute("tb", tb);
				RequestDispatcher rd  = request.getRequestDispatcher("AdminThemDuLieu.jsp");
				rd.forward(request, response);
				return;
			}
			else if(add.equals("addSV")) {
				BufferedReader br = new BufferedReader(new FileReader(uploadPath+nameimg));
				SinhVienBo sbo = new SinhVienBo();
				String line;
				int ktr = 0;
				String idSV = null, ht =null,email=null,khoa=null,mk=null,gt=null,nnh=null,ngaySinh=null;
				while((line = br.readLine())!=null) {
					try {
						String[] data = line.split("[;]");
						idSV = data[0];
						ht = data[1];
						email = data[2];
						khoa = data[3];
						nnh = data[4];
						ngaySinh = data[5];
						gt = data[6];
						mk = data[7];
						int namNhapHoc = 0;
						if(nnh!=null)
							namNhapHoc = Integer.parseInt(nnh);
						boolean gioiTinh = true;
						if(gt!=null)
							gioiTinh = Boolean.valueOf(gt);
						Date date = null;
						if(ngaySinh!=null && !ngaySinh.strip().equals("")) {
							date = Date.valueOf(ngaySinh);
						}
						 ktr = sbo.addSinhVien(idSV, ht, email, khoa, namNhapHoc, date, gioiTinh, mk);
							if(ktr ==0) {
								tb ="Thêm thất bại.";
								System.out.println(tb);
							}else {
								tb = "Thêm thành công.";
								System.out.println(tb);
							}
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			
				tb = "Thêm thành công.";
				request.setAttribute("tb", tb);
				RequestDispatcher rd  = request.getRequestDispatcher("AdminThemDuLieu.jsp");
				rd.forward(request, response);
				return;
			}
			else if(add.equals("addHocSV")) {
				BufferedReader br = new BufferedReader(new FileReader(uploadPath+nameimg));
				HocBo hbo = new HocBo();
				String line;
				int ktr = 0;
				String idSV = null, idLop =null;
				while((line = br.readLine())!=null) {
					try {
						String[] data = line.split("[;]");
						idSV = data[0];
						idLop = data[1];
						 ktr = hbo.addHoc(idSV, idLop);
							if(ktr ==0) {
								tb ="Thêm thất bại.";
								System.out.println(tb);
							}else {
								tb = "Thêm thành công.";
								System.out.println(tb);
							}
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			
				tb = "Thêm thành công.";
				request.setAttribute("tb", tb);
				RequestDispatcher rd  = request.getRequestDispatcher("AdminThemDuLieu.jsp");
				rd.forward(request, response);
				return;
			}
		}
		}

		
		RequestDispatcher rd  = request.getRequestDispatcher("AdminThemDuLieu.jsp");
		rd.forward(request, response);
		doGet(request, response);
	}


}
