package com.example.web_yl241.util;

import javax.servlet.http.Part;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;

public class UploadFileUtil {
    private Part part;   //用于接收上传的文件
    private String path;  //指定接收文件的存储位置
    private String fname;//保存重命名后的文件名


    public Part getPart() {
        return part;
    }

    public void setPart(Part part) {
        this.part = part;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getFname() {
        return fname;
    }

    public void setFname(String fname) {
        this.fname = fname;
    }

    @Override
    public String toString() {
        return "UploadFileUtil{" +
                "part=" + part +
                ", path='" + path + '\'' +
                ", fname='" + fname + '\'' +
                '}';
    }

//    public String getFilename1(){
//        String contentDispositionHeader=part.getHeader("content-disposition"); //取得上传文件信息
//        System.out.println(contentDispositionHeader);
//        String []elements=contentDispositionHeader.split(";");  //分隔各部分，形成字符数组
//        for(String element:elements){  //遍历数组取得文件名和文件扩展名
//            if(element.trim().startsWith("filename")){
//                System.out.println(element);
//                String filename=element.substring(element.indexOf('=') + 1).trim().replace("\"", "");
//                int n=filename.lastIndexOf('\\');
//                filename=filename.substring(n+1); //取得文件名含文件扩展名
//                return filename;
//            }
//        }
//        return null;
//    }

    //文件重命名
    public String getFilename() {
        String contentDispositionHeader = part.getHeader("content-disposition");
        // System.out.println(contentDispositionHeader);
        String[] elements = contentDispositionHeader.split(";");
        for (String element : elements) {
            if (element.trim().startsWith("filename")) {
                System.out.println(element);
                String filename = element.substring(element.indexOf('=') + 1).trim().replace("\"", "");
                int n = filename.lastIndexOf('\\');
                filename = filename.substring(n + 1);
                //重命名
                SimpleDateFormat df = new SimpleDateFormat("yyyyMMddHHmmss");// 设置日期格式
                String fname = df.format(new Date()).toString();  //日期构建字符串
                n = filename.lastIndexOf('.');
                String expf = filename.substring(n + 1);  //取文件扩展名
                filename = fname + "." + expf;  //日期构建字符串与扩展名构成新的文件名
                return filename;
            }
        }
        return null;
    }

    //    保存文件
    public int saveFile(){
        Collection<String> headerNames = part.getHeaderNames();
        for (String header : headerNames) {
            System.out.println(header + "=" + part.getHeader(header));
        }
        try {
            InputStream is = part.getInputStream();
            String filename = new String(getFilename().getBytes(), "UTF-8");
            //保存新的文件名
            this.fname=filename;
            File file = new File(path);
            if (!file.exists() || !file.isDirectory()) {
                file.mkdir();
            }
            FileOutputStream fos = new FileOutputStream(new File(file + File.separator + filename));
            byte[] buf = new byte[1024];
            while (is.read(buf) != -1) {
                fos.write(buf);
            }
            fos.flush();
            fos.close();
            is.close();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return 0;
        }
        return 1;
    }



    //    删除文件
    public  boolean delete(String path){
        File file = new File(path);
        if(!file.isFile()){
            return false;
        }
        file.delete();
        return true;
    }
}
