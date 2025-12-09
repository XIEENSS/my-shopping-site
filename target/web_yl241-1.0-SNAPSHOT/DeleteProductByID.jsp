<%--
  Created by IntelliJ IDEA.
  User: Administrator
  Date: 2023/10/3
  Time: 23:32
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>删除产品</title>
</head>
<body>
    <form action="DeleteProductByIdServlet">
        请输入产品ID:<input type="text" name="id" />
        <input type="submit" value="删除">
    </form>
</body>
</html>
