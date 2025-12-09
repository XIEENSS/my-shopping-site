<%--
  Created by IntelliJ IDEA.
  User: Administrator
  Date: 2025/10/14
  Time: 16:57
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<html>
<head>
    <title>Title</title>
</head>
<body>

<h1>查询结果：</h1><br />
<table>
    <thead>
    <td >商品编号</td>
    <td>名称</td>
    <td>价格</td>
    <td>分类</td>
    <td>数量</td>
    <td>图片路径</td>
    <td>描述</td>
    <td>出版日期</td>
    </thead>
    <tr >
        <td>${product.id }</td>
        <td>${product.name }</td>
        <td>${product.price }</td>
        <td>${product.category }</td>
        <td>${product.pnum }</td>
        <td>${product.imgurl }</td>
        <td>${product.description }</td>
        <td><fmt:formatDate value="${product.pubdate }" pattern="yyyy-MM-dd" /></td>

    </tr>
</table>
<a href="selectProductByID.jsp">继续查找</a>

</body>
</html>
