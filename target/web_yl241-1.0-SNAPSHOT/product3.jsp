<%--
  Created by IntelliJ IDEA.
  User: Administrator
  Date: 2025/10/14
  Time: 16:33
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>
    <title>Title</title>
    <style type="text/css">
        table
        {
            font-family:"Trebuchet MS", Arial, Helvetica, sans-serif;
            width:100%;
            border-collapse:collapse;
        }

        table td, table th
        {
            font-size:1em;
            border:1px solid #98bf21;
            padding:3px 7px 2px 7px;
        }
    </style>
</head>
<body>
<br/>
<table>
    <thead>
    <td >商品编号</td>
    <td>名称</td>
    <td>价格</td>
    <td>分类</td>
    <td>数量</td>
    <td>图片路径</td>
    <td>描述</td>
    </thead>
    <c:forEach items="${products}"  var="product">
        <tr >
            <td >${product.id }</td>
            <td>${product.name }</td>
            <td>${product.price }</td>
            <td>${product.category }</td>
            <td>${product.pnum }</td>
            <td>${product.imgurl }</td>
            <td>${product.imgurl }</td>
        </tr>
    </c:forEach>
</table>
</body>
</html>
