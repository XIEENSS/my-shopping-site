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
<hr size="1" color="red"/>
<table class="table mb-0">
  <thead class="thead-light">
  <tr>
    <td>商品编号</td>
    <td>名称</td>
    <td>价格</td>
    <td>分类</td>
    <td>数量</td>
    <td>图片</td>
    <td>描述</td>
    <td>出版日期</td>
    <td>操作</td>
  </tr>
  </thead>
  <c:forEach items="${products}" var="product">
    <tr>
      <td>${product.id }</td>
      <td>${product.name }</td>
      <td>${product.price }</td>
      <td>${product.category }</td>
      <td>${product.pnum }</td>
        <%--			<td><img src="${pageContext.request.contextPath}/assets/${product.imgurl }" alt="" width="70" height="90" /></td>--%>
      <td>
        <img  src="${pageContext.request.contextPath}/DisplayImageServlet?src=${product.cover }"
              alt="" width="70" height="90" />
        <img    src="${pageContext.request.contextPath}/DisplayImageServlet?src=${product.imgurl }"
                alt="" width="70" height="90" />
        <img    src="${pageContext.request.contextPath}/DisplayImageServlet?src=${product.imgurl2 }"
                alt="" width="70" height="90" />
      </td>
      <td>${product.description }</td>
      <td><fmt:formatDate value="${product.pubdate }" pattern="yyyy-mm-dd"/></td>
      <td><a href="DeleteProductByIdServlet?id=${product.id }">删除</a>
        ｜ <a href="UpdateProductByidServlet1?id=${product.id }">修改</a>
      </td>
    </tr>
  </c:forEach>
</table>

</body>
</html>
