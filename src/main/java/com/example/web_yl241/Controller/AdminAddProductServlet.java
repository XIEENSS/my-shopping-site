package com.example.web_yl241.Controller;


import com.example.web_yl241.bean.Product;
import com.example.web_yl241.service.ProductService;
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
import java.util.UUID;

@WebServlet(name = "AdminAddProductServlet", value = "/admin/addproduct")
@MultipartConfig
public class AdminAddProductServlet extends HttpServlet {
    private ProductService pService = new ProductService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");//请求对象的中文乱码

            DiskFileItemFactory factory=new DiskFileItemFactory();
            ServletFileUpload upload = new ServletFileUpload(factory);
            try {
                List<FileItem> list = upload.parseRequest(request);
                Product p = new Product();
                p.setId(UUID.randomUUID().toString());
                for(FileItem item:list) {
                    if(item.isFormField()) {
                        switch(item.getFieldName()) {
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
                        }
                    }else {
                        if(item.getInputStream().available()<=0)continue;
                        String fileName = item.getName();
                        fileName = fileName.substring(fileName.lastIndexOf("."));//取得上传文件的扩展名  .jpg
                        fileName = new Date().getTime()+fileName;
                        //图片存放在项目外部目录
                        String path = "D:/upload/"+fileName;   //本地测试（ /用一个，\\为转意，两者代表意思一致）
                        //云主机测试
//                       String path = "/var/lib/tomcat8/upload/"+fileName;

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
                                p.setCover(fileName);
                                break;
                            case "image1":
                                p.setImage1(fileName);
                                break;
                            case "image2":
                                p.setImage2(fileName);
                                break;
                        }
                    }
                }
                int n=pService.AddProduct(p);
                if (n>=1) {
                    request.setAttribute("infomation", "添加成功！");
                    request.setAttribute("url", "/admin/pagesearchproduct");
                    RequestDispatcher dis=request.getRequestDispatcher("/web/admin/tip.jsp");
                    dis.forward(request, response);
                }else {
                    request.setAttribute("infomation", "添加失败……");
                    request.setAttribute("url", "/web/admin/addProduct.jsp");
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
