<%--
  Created by IntelliJ IDEA.
  User: Administrator
  Date: 2025/10/14
  Time: 15:13
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Insert title here</title>
    <style type="text/css">
        table{border-right:1px solid #F00;border-bottom:1px solid #F00}
        table td{border-left:1px solid #F00;border-top:1px solid #F00}
    </style>
</head>
<body>
<table>
    <tr >
        <td >商品编号${product.id }</td>
        <td>名称${product.name }</td>
        <td>价格${product.price }</td>
        <td>分类${product.category }</td>
        <td>数量${product.pnum }</td>
        <td>图片路径${product.imgurl }</td>
        <td>描述${product.description }</td>
    </tr>
</table>
</body>
</html>

