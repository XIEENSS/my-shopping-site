<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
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

</head>
<body>
<div class="wrapper">
    <div class="container-fluid">
        <div class="row">
            <div class="col-12">
                <div class="card-box">
                    <h4 class="m-t-0 header-title">增加产品</h4>
                    <p class="text-muted m-b-30 font-14"></p>
                    <form class="form-horizontal" action="UpdateProductByidServlet2"  method="post">
                        <div class="form-group row">
                            <label class="col-sm-1 col-form-label">Id</label>
                            <div class="col-sm-10">
                                <input type="text" class="form-control" enable="false"
                                       readonly="true" name="id" value="${product.id }">
                            </div>
                        </div>
                        <div class="form-group row">
                            <label class="col-sm-1 col-form-label">书名</label>
                            <div class="col-sm-10">
                                <input type="text" class="form-control" name="name" value="${product.name }">
                            </div>
                        </div>
                        <div class="form-group row">
                            <label class="col-sm-1 col-form-label">价格</label>
                            <div class="col-sm-10">
                                <input type="text" class="form-control" name="price" value="${product.price }">
                            </div>
                        </div>
                        <div class="form-group row">
                            <label class="col-sm-1 col-form-label">类别</label>
                            <div class="col-sm-10">
                                <select class="form-control" name="category">
                                    <option <c:if test="${product.category=='原版'}">selected</c:if> >原版</option>
                                    <option <c:if test="${product.category=='励志'}">selected</c:if>>励志</option>
                                    <option <c:if test="${product.category=='生活'}">selected</c:if>>生活</option>
                                    <option <c:if test="${product.category=='外语'}">selected</c:if>>外语</option>
                                    <option <c:if test="${product.category=='艺术'}">selected</c:if>>艺术</option>
                                </select>
                            </div>
                        </div>
                        <div class="form-group row">
                            <label class="col-sm-1 col-form-label">数量</label>
                            <div class="col-sm-10">
                                <input type="text" class="form-control" name="pnum" value="${product.pnum }">
                            </div>
                        </div>
                        <div class="form-group row">
                            <label class="col-sm-1 col-form-label">简介</label>
                            <div class="col-sm-10">
                                <textarea class="form-control" rows="5" name="description"> ${product.description }</textarea>
                            </div>
                        </div>
                        <div class="form-group row">
                            <label class="col-sm-1 col-form-label">出版日期</label>
                            <div class="col-sm-10">
                                <input type="date" class="form-control" name="pubDate"
                                       value=<fmt:formatDate value="${product.pubdate }" pattern="yyyy-MM-dd"/>>
                            </div>
                        </div>
                        <div class="form-group row">
                            <label class="col-sm-1 col-form-label">封面上传</label>
                            <div class="col-sm-10">
                                <%--									<input type="file" class="form-control" name="imgurl" accept="image/jpeg" id='imgurl' onchange='change()'>--%>
                                <input type="text" class="form-control" name="imgurl" value="${product.imgurl }">
                            </div>
                        </div>

                        <div class="form-group row">
                            <label class="col-sm-2 col-form-label"> </label>
                            <div class="col-sm-10">
                                <input class="btn btn-danger" type="submit"
                                       value="  修  改  ">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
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