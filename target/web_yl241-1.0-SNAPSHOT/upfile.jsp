<%--
  Created by IntelliJ IDEA.
  User: Administrator
  Date: 2025/11/11
  Time: 14:56
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<form action="UpFileController"  enctype="multipart/form-data" method="post" >
  <table width="600px">
    <tr>
      <td>上传者</td>
      <td><input type="text" name="name" /></td>
    </tr>
    <tr>
      <td>上传文件</td>
      <td><input type="file" name="myfile"></td>
    </tr>
    <tr>
      <td colspan="2"><input type="submit" value="上传" /></td>
    </tr>
  </table>
</form>
</body>
</html>
