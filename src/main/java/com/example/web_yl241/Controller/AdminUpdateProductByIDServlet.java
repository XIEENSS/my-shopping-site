package com.example.web_yl241.Controller;

import com.example.web_yl241.bean.Product;
import com.example.web_yl241.service.ProductService;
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

@WebServlet(name = "AdminUpdateProductByIDServlet", value = "/admin/updateproduct")
@MultipartConfig
public class AdminUpdateProductByIDServlet extends HttpServlet {
    private ProductService pService = new ProductService();
    UploadFileUtil uploadFileUtil = new UploadFileUtil();
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");//防止请求对象的中文乱码
        DiskFileItemFactory factory=new DiskFileItemFactory();
        ServletFileUpload upload = new ServletFileUpload(factory);
        try {
            List<FileItem> list = upload.parseRequest(request);
            Product p = new Product();
            for(FileItem item:list) {
                if(item.isFormField()) {
                    switch(item.getFieldName()) {
                        case "id":
                            p.setId(item.getString("utf-8"));
                            break;
                        case "name":
                            p.setName(item.getString("utf-8"));
                            break;
                        case "price":
                            p.setPrice(Double.parseDouble(item.getString("utf-8")));
                            break;
                        case "category":
                            p.setCategory_id(Integer.parseInt(item.getString("utf-8")));
                            break;
                        case "stock":
                            p.setStock(Integer.parseInt(item.getString("utf-8")));
                            break;
                        case "description":
                            p.setDescription(item.getString("utf-8"));
                            break;
                        case "mfg":
                            p.setMfg(item.getString("utf-8"));
                            break;
                        case "old_cover":
                            //在jsp页面，保存原来图片名的单元要在上传文件单元前;没有上传新图片时，不更改原来的图片
                            p.setCover(item.getString("utf-8"));
                            break;
                        case "old_image1":
                            p.setImage1(item.getString("utf-8"));
                            break;
                        case "old_image2":
                            p.setImage2(item.getString("utf-8"));
                            break;
                    }
                }else {
                    if(item.getInputStream().available()<=0){
                        continue;
                    }
                    String fileName = item.getName();
                    fileName = fileName.substring(fileName.lastIndexOf("."));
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
                    switch(item.getFieldName()) {
                        case "cover":
                            // 当有上传新图片时，删除原来的图片
                            // 本地
                            uploadFileUtil.delete("d:/upload/" + p.getCover());
                            // 云主机
//                             uploadFileUtil.delete("/var/lib/tomcat8/upload/"+p.getCover());
                            p.setCover(fileName);
                            break;
                        case "image1":
                            uploadFileUtil.delete("d:/upload/" + p.getImage1());
//                            uploadFileUtil.delete("/var/lib/tomcat8/upload/"+p.getImage1());
                            p.setImage1(fileName);
                            break;
                        case "image2":
                            uploadFileUtil.delete("d:/upload/" + p.getImage2());
//                            uploadFileUtil.delete("/var/lib/tomcat8/upload/"+p.getImage2());
                            p.setImage2(fileName);
                            break;
                    }
                }
            }
            int n=pService.UpdateProductByID(p);
            if (n>=1) {
                request.setAttribute("infomation", "修改成功！");
                request.setAttribute("url", "/admin/pagesearchproduct");
                RequestDispatcher dis=request.getRequestDispatcher("/web/admin/tip.jsp");
                dis.forward(request, response);
            }else {
                request.setAttribute("infomation", "修改失败……");
                request.setAttribute("url", "/admin/pagesearchproduct");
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
