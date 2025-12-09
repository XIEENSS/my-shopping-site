<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Insert title here</title>
    <link href="assets/css/app.css" rel="stylesheet" type="text/css">
</head>
<body>
<div>
    <h1>黎园图书商城</h1>
</div>
<form action="LookupProductServlet2" method="post">
    <div class="form-group row">
        <label class="col-sm-2 col-form-label">选择查询条件</label>
        <div class="col-sm-2">
            <select class="form-control" name="select">
                <option value="Id" <c:if test="${select=='Id'}">selected</c:if>>Id</option>
                <option value="name" <c:if test="${select=='name'}">selected</c:if>>书名</option>
                <option value="price"
                        <c:if test="${select=='price'}">selected</c:if>>价格(低于)</option>
                <option value="pubDate"
                        <c:if test="${select=='pubDate'}">selected</c:if>>出版日期</option>
            </select>
        </div>
        <div class="col-sm-4">
            <input type="text" class="form-control" name="value" value="${value}">
        </div>
        <div class="col-sm-1">
            <input type="submit" class="form-control" value="查询">
        </div>
    </div>
</form>
<c:if test="${flag==1 }">
    <hr>
    <table class="table mb-0">
        <thead class="thead-light">
        <tr>
            <td width=10%>商品编号</td>
            <td width=10%>名称</td>
            <td width=5%>价格</td>
            <td width=5%>分类</td>
            <td width=5%>数量</td>
            <td width=20%>图片路径</td>
            <td width=25%>描述</td>
            <td width=10%>出版日期</td>
            <td width=10%>操作</td>
        </tr>
        </thead>
        <c:forEach items="${products}" var="product">
            <tr>
                <td>${product.id }</td>
                <td>${product.name }</td>
                <td>${product.price }</td>
                <td>${product.category }</td>
                <td>${product.pnum }</td>
                <td>
                    <img  src="${pageContext.request.contextPath}/DisplayImageServlet?src=${product.cover }"
                          alt="" width="60" height="75" />
                    <img    src="${pageContext.request.contextPath}/DisplayImageServlet?src=${product.imgurl }"
                            alt="" width="60" height="75" />
                    <img    src="${pageContext.request.contextPath}/DisplayImageServlet?src=${product.imgurl2 }"
                            alt="" width="60" height="75" />
                </td>
                <td>${product.description }</td>
                <td><fmt:formatDate value="${product.pubdate }" pattern="yyyy-MM-dd" /></td>
                <td><a href="DeleteProductByIdServlet?id=${product.id }">删除</a>
                    ｜ <a href="UpdateProductByidServlet1?id=${product.id }">修改</a>
                </td>
            </tr>
        </c:forEach>
    </table>

</c:if>
</body>
</html>