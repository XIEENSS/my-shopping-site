package com.example.web_yl241.Controller;


import com.example.web_yl241.bean.User;
import com.example.web_yl241.service.UserService;
import com.example.web_yl241.util.UploadFileUtil;
import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.FileUploadException;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Date;
import java.util.List;

@WebServlet(name = "FrontRegisterServlet", value = "/front/registeruser")
@MultipartConfig
public class FrontRegisterServlet extends HttpServlet {
    private UserService uService = new UserService();
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");//请求对象的中文乱码
        String fileName=null;
        DiskFileItemFactory factory=new DiskFileItemFactory();
        ServletFileUpload upload = new ServletFileUpload(factory);
        try {
            List<FileItem> list = upload.parseRequest(request);
            User u = new User();
            for(FileItem item:list) {
                if(item.isFormField()) {
                    switch(item.getFieldName()) {
                        case "username":
                            u.setUsername(item.getString("utf-8"));
                            break;
                        case "password":
                            u.setPassword(item.getString("utf-8"));
                            break;
                        case "name":
                            u.setName(item.getString("utf-8"));
                            break;
                        case "gender":
                            u.setGender(item.getString("utf-8"));
                            break;
                        case "email":
                            u.setEmail(item.getString("utf-8"));
                            break;
                        case "telephone":
                            u.setTelephone(item.getString("utf-8"));
                            break;
                        case "address":
                            u.setAddress(item.getString("utf-8"));
                            break;
                    }
                }else {
                    if(item.getInputStream().available()<=0)continue;
                    fileName = item.getName();
                    fileName = fileName.substring(fileName.lastIndexOf("."));//取得上传文件的扩展名  .jpg
                    fileName = new Date().getTime()+fileName;
                    //图片存放在项目外部目录
                    String path = "D:/upload/"+fileName;   //本地测试（ /用一个，\\为转意，两者代表意思一致）
                    //云主机测试
//                    String path = "/var/lib/tomcat8/upload/"+fileName;

                    InputStream in = item.getInputStream();
                    FileOutputStream out = new FileOutputStream(path);
                    byte[] buffer = new byte[1024];
                    int len=0;
                    while( (len=in.read(buffer))>0 ) {
                        out.write(buffer);
                    }
                    in.close();
                    out.close();
                    item.delete();
                    u.setPhoto(fileName);
                }
            }
            String msg=uService.UserRegister(u);
            if (msg.equals("注册成功")) {
                request.setAttribute("infomation", msg);
                request.setAttribute("url", "searchuser");
                RequestDispatcher dis=request.getRequestDispatcher("/web/admin/tip.jsp");
                dis.forward(request, response);
            }else {
                //记录插入失败，删除已上传的图片文件
                UploadFileUtil uploadFileUtil = new UploadFileUtil();
                uploadFileUtil.delete("d:/upload/" + fileName);

                request.setAttribute("infomation", msg);
                request.setAttribute("url", "/web/front/register.jsp");
                RequestDispatcher dis=request.getRequestDispatcher("/web/admin/tip.jsp");
                dis.forward(request, response);
            }
        } catch (FileUploadException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request,response);
    }
}
