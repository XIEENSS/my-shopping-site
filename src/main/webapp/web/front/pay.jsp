<%--
  Created by IntelliJ IDEA.
  User: Administrator
  Date: 2023/11/25
  Time: 23:31
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>支付</title>
</head>
<body>
<div class="checkoutsteptitle">
    支付方式<a class="modify">Modify</a>
</div>
<div class="row">
    <form class="form-horizontal" action="${pageContext.request.contextPath }/front/payservlet" method="post">
        <input type="hidden" name="id" class="span9" value="${id}">
        <fieldset>
            <div class="span12">
                <div class="control-group">
                    <label class="control-label">支付宝<span class="red">*</span></label>
                    <div class="controls" >
                        <input type="text" name="uname" class="span9" value="${totalprice}" >
                    </div>
                </div>
                <div class="control-group">
                    <label class="control-label">微信<span class="red">*</span></label>
                    <div class="controls">
                        <input type="text" name="tel" class="span9" value="" >
                    </div>
                </div>
                <div class="control-group">
                    <label class="control-label">银行卡<span class="red">*</span></label>
                    <div class="controls">
                        <input type="text" name="address" class="span9" value=""  >
                    </div>
                </div>
            </div>
        </fieldset>
        <div class="container">
            <div class="pull-left">
                <div class="span4 pull-left"></div>
                <div class="span7 pull-right">
                    <input type="submit" value="支付" class="btn btn-orange pull-right">
                </div>
            </div>
        </div>
    </form>
</div>

</body>
</html>
