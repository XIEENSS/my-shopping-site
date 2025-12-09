<%--
  Created by IntelliJ IDEA.
  User: Administrator
  Date: 2023/10/6
  Time: 17:10
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>选择条件查询</title>
    <link href="assets/css/app.css" rel="stylesheet" type="text/css">
</head>
<body>
<div>
    <h1>黎园图书商城</h1>
</div>
<hr />
<form action="LookupProductServlet" method="post">
    <div class="form-group row">
        <label class="col-sm-2 col-form-label">选择查询条件</label>
        <div class="col-sm-2">
            <select class="form-control" name="select">
                <option value="Id">Id</option>
                <option value="name">书名</option>
                <option value="price">价格(低于)</option>
                <option value="pubDate">出版日期</option>
            </select>
        </div>
        <div class="col-sm-4">
            <input type="text" class="form-control" name="value">
        </div>
        <div class="col-sm-1">
            <input type="submit" class="form-control" value="查询">
        </div>
    </div>
</form>
</body>
</html>
