<%--
  Created by IntelliJ IDEA.
  User: Administrator
  Date: 2025/11/4
  Time: 15:11
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>增加书籍</title>

    <!-- Icons css -->
    <link href="assets/libs/@mdi/font/css/materialdesignicons.min.css"
          rel="stylesheet" type="text/css" />
    <link href="assets/libs/dripicons/webfont/webfont.css" rel="stylesheet"
          type="text/css" />
    <link href="assets/libs/simple-line-icons/css/simple-line-icons.css"
          rel="stylesheet" type="text/css" />
    <!-- App css -->
    <!-- build:css -->
    <link href="assets/css/app.css" rel="stylesheet" type="text/css" />
    <script>
        function change(preview,imgurl) {
            // alert(preview);
            // alert(imgurl);
            var pic = document.getElementById(preview),
                file = document.getElementById(imgurl);
            var ext=file.value.substring(file.value.lastIndexOf(".")+1).toLowerCase();
            // gif在IE浏览器暂时无法显示
            if(ext!='png'&&ext!='jpg'&&ext!='jpeg'){
                alert("图片的格式必须为png或者jpg或者jpeg格式！preview,imgurl");
                file.value='';
                return;
            }
            var isIE = navigator.userAgent.match(/MSIE/)!= null,
                isIE6 = navigator.userAgent.match(/MSIE 6.0/)!= null;
            if(isIE) {
                file.select();
                var reallocalpath = document.selection.createRange().text;
                // IE6浏览器设置img的src为本地路径可以直接显示图片
                if (isIE6) {
                    pic.src = reallocalpath;
                }else {
                    // 非IE6版本的IE由于安全问题直接设置img的src无法显示本地图片，但是可以通过滤镜来实现
                    pic.style.filter = "progid:DXImageTransform.Microsoft.AlphaImageLoader(sizingMethod='image',src=\"" + reallocalpath + "\")";
                    // 设置img的src为base64编码的透明图片 取消显示浏览器默认图片
                    pic.src = 'data:image/gif;base64,R0lGODlhAQABAIAAAP///wAAACH5BAEAAAAALAAAAAABAAEAAAICRAEAOw==';
                }
            }else {
                // html5Reader(file);
                var file = file.files[0];
                var reader = new FileReader();
                reader.readAsDataURL(file);
                reader.onload = function(e){
                    var pic = document.getElementById(preview);
                    pic.src=this.result;
                }
            }
        }
        function html5Reader(file){
            var file = file.files[0];
            var reader = new FileReader();
            reader.readAsDataURL(file);
            reader.onload = function(e){
                var pic = document.getElementById("preview");
                pic.src=this.result;
            }
        }
    </script>
</head>
<body>
<div class="wrapper">
    <div class="container-fluid">
        <div class="row">
            <div class="col-12">
                <div class="card-box">
                    <h4 class="m-t-0 header-title">增加产品</h4>
                    <p class="text-muted m-b-30 font-14"></p>
                    <form class="form-horizontal" action="AdminAddProductServlet" enctype="multipart/form-data"  method="post">
                        <div class="form-group row">
                            <label class="col-sm-1 col-form-label">Id</label>
                            <div class="col-sm-10">
                                <input type="text" class="form-control" enable="false" readonly="true" name="id">
                            </div>
                        </div>
                        <div class="form-group row">
                            <label class="col-sm-1 col-form-label">书名</label>
                            <div class="col-sm-10">
                                <input type="text" class="form-control" name="name">
                            </div>
                        </div>
                        <div class="form-group row">
                            <label class="col-sm-1 col-form-label">价格</label>
                            <div class="col-sm-10">
                                <input type="text" class="form-control" name="price">
                            </div>
                        </div>
                        <div class="form-group row">
                            <label class="col-sm-1 col-form-label">类别</label>
                            <div class="col-sm-10">
                                <select class="form-control" name="category">
                                    <c:forEach items="${categorys}" var="category">
                                        <option value="${category.name}">${category.name}</option>
                                    </c:forEach>
                                </select>
                            </div>
                        </div>
                        <div class="form-group row">
                            <label class="col-sm-1 col-form-label">数量</label>
                            <div class="col-sm-10">
                                <input type="text" class="form-control" name="pnum">
                            </div>
                        </div>
                        <div class="form-group row">
                            <label class="col-sm-1 col-form-label">简介</label>
                            <div class="col-sm-10">
                                <textarea class="form-control" rows="5" name="description"></textarea>
                            </div>
                        </div>
                        <div class="form-group row">
                            <label class="col-sm-1 col-form-label">出版日期</label>
                            <div class="col-sm-10">
                                <input class="form-control" type="date" name="pubDate">
                            </div>
                        </div>
                        <div class="form-group row">
                            <label class="col-sm-1 col-form-label">封面</label>
                            <div class="col-sm-8">
                                <input type="file" class="form-control" name="cover" accept="image/jpeg" id='cover' onchange="change('preview','cover')">
                            </div>
                            <div class="col-sm-2">
                                <img src="" alt="" width="100" height="120" id='preview'/>
                            </div>
                        </div>
                        <div class="form-group row">
                            <label class="col-sm-1 col-form-label">子图1</label>
                            <div class="col-sm-8">
                                <input type="file" class="form-control" name="imgurl" accept="image/jpeg" id='imgurl' onchange="change('preview1','imgurl')">
                            </div>
                            <div class="col-sm-2">
                                <img src="" alt="" width="100" height="120" id='preview1'/>
                            </div>
                        </div>
                        <div class="form-group row">
                            <label class="col-sm-1 col-form-label">子图2</label>
                            <div class="col-sm-8">
                                <input type="file" class="form-control" name="imgurl2" accept="image/jpeg" id='imgurl2' onchange="change('preview2','imgurl2')">
                            </div>
                            <div class="col-sm-2">
                                <img src="" alt="" width="100" height="120" id='preview2'/>
                            </div>
                        </div>
<%--                        <div class="form-group row">--%>
<%--                            <label class="col-sm-1 col-form-label">预览</label>--%>
<%--                            <div class="col-sm-10">--%>
<%--                                <img src="" alt="" width="100" height="120" id='preview'/>--%>
<%--                            </div>--%>
<%--                        </div>--%>
                        <div class="form-group row">
                            <label class="col-sm-2 col-form-label"> </label>
                            <div class="col-sm-10">
                                <input class="btn btn-danger" type="submit"
                                       value="  提      交  ">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                <button class="btn btn-danger">取 消</button>
                            </div>
                        </div>
                    </form>
                </div>
                <!-- end card-box -->
            </div>
            <!-- end col -->
        </div>
        <!-- end row -->
    </div>
</div>
<!-- Footer -->
<footer class="footer">
    <div class="container-fluid">
        <div class="row">
            <div class="col-12 text-center">
                2020 <a href="http://goodest.com.cn:8080/opple/login" target="_self">©Goodest</a>
            </div>
        </div>
    </div>
</footer>
<!-- End Footer -->
</body>
</html>