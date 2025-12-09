<%--
  Created by IntelliJ IDEA.
  User: Administrator
  Date: 2023/11/4
  Time: 23:16
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<html>
<head>
    <title>产品列表</title>
    <link href="${pageContext.request.contextPath }/web/admin/assets/css/app.css" rel="stylesheet" type="text/css">
</head>
<body>
<div>
    <h1>黎园图书商城</h1>
</div>
<form action="${pageContext.request.contextPath}/admin/searchproduct" method="post">
    <div class="form-group row">
        <label class="col-sm-2 col-form-label" align="right">选择查询条件:</label>
        <div class="col-sm-2">
            <select class="form-control" name="select">
                <option value="name" <c:if test="${select=='name'}">selected</c:if>>书名</option>
                <option value="cname" <c:if test="${select=='cname'}">selected</c:if>>产品类别</option>
                <option value="price"
                        <c:if test="${select=='price'}">selected</c:if>>价格(低于)</option>
                <option value="pubDate"
                        <c:if test="${select=='pubDate'}">selected</c:if>>生产日期</option>
            </select>
        </div>
        <div class="col-sm-4">
            <input type="text" class="form-control" name="value"
                   value="${value}">
        </div>
        <div class="col-sm-1">
            <input type="submit" class="form-control" value="查询">
        </div>
        <div class="col-sm-1">
            <input type="button" class="btn btn-danger" value="导出数据" onclick="location.href=''" />
        </div>
    </div>
</form>

<c:if test="${flag==1 }">
    <hr>
    <table class="table table-dark mb-0">
        <thead class="thead-light">
        <tr>
            <td width=5%>序号</td>
            <td width=15%>图片路径</td>
            <td width=13%>名称</td>
            <td width=35%>描述</td>
            <td width=5%>价格</td>
            <td width=5%>数量</td>
            <td width=7%>生产日期</td>
            <td width=5%>分类</td>
                <%--				<td width=5%>二维码</td>--%>
            <td width=10%>操作</td>
        </tr>
        </thead>
        <c:forEach items="${products}" var="product" varStatus="status">
            <tr>
                <td>${status.count }</td>
                <td>
                    <!-- 通过读写文件引入 图片-->
                    <img src="${pageContext.request.contextPath}/DisplayImageServlet?src=${product.cover }"
                         alt="" width="70" height="90" />
                    <img src="${pageContext.request.contextPath}/DisplayImageServlet?src=${product.image1 }"
                         alt="" width="70" height="90" />
                    <img src="${pageContext.request.contextPath}/DisplayImageServlet?src=${product.image2 }"
                         alt="" width="70" height="90" />
                </td>
                <td>${product.name }</td>
                <td>${product.description }</td>
                <td>${product.price }</td>
                <td>${product.stock }</td>
                <td><fmt:formatDate value="${product.mfg }" pattern="yyyy-MM-dd" /></td>
                <td>${product.category.name }</td>
                <td><a href="${pageContext.request.contextPath}/admin/deleteproductbyid?id=${product.id }">删除</a>
                    ｜ <a href="${pageContext.request.contextPath}/admin/updateproductinit?id=${product.id }">修改</a><br />
                    <a href="UpdateFindProductByIdServlet?id=${product.id }">
                        <c:if test="${product.isscroll }">移出条幅</c:if><c:if test="${!product.isscroll }">加入条幅</c:if>
                    </a><br />
                    <a href="UpdateFindProductByIdServlet?id=${product.id }">
                        <c:if test="${product.ishot }">移出热销</c:if><c:if test="${!product.ishot }">加入热销</c:if>
                    </a><br />
                    <a href="UpdateFindProductByIdServlet?id=${product.id }">
                        <c:if test="${product.isnew }">移出新品</c:if><c:if test="${!product.isnew }">加入新品</c:if>
                    </a>
                </td>
            </tr>
        </c:forEach>
    </table>
</c:if>

</body>
</html>
