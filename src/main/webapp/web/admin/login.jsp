<%--
  Created by IntelliJ IDEA.
  User: Administrator
  Date: 2023/11/13
  Time: 16:38
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>用户登录</title>
<%--    <link href="${pageContext.request.contextPath }/web/admin/assets/css/app.css" rel="stylesheet" type="text/css" />--%>
<%--    <!-- App favicon -->--%>
<%--    <link rel="shortcut icon" href="${pageContext.request.contextPath }/web/admin/assets/img/favicon.ico">--%>
<%--    <!-- Icons css -->--%>
<%--    <link href="${pageContext.request.contextPath }/web/admin/assets/css/materialdesignicons.min.css" rel="stylesheet" type="text/css" />--%>
<%--    <link href="${pageContext.request.contextPath }/web/admin/assets/css/webfont.css" rel="stylesheet" type="text/css" />--%>
<%--    <link href="${pageContext.request.contextPath }/web/admin/assets/css/simple-line-icons.css" rel="stylesheet" type="text/css" />--%>

    <link href="${pageContext.request.contextPath }/web/admin/assets/css/app.css" rel="stylesheet" type="text/css" />
    <!-- App favicon -->
    <link rel="shortcut icon" href="${pageContext.request.contextPath }/web/admin/assets/img/favicon.ico">
    <!-- Icons css -->
    <link href="${pageContext.request.contextPath }/web/admin/assets/css/materialdesignicons.min.css" rel="stylesheet" type="text/css" />
    <link href="${pageContext.request.contextPath }/web/admin/assets/css/webfont.css" rel="stylesheet" type="text/css" />
    <link href="${pageContext.request.contextPath }/web/admin/assets/css/simple-line-icons.css" rel="stylesheet" type="text/css" />

    <link href='http://fonts.useso.com/css?family=Open+Sans:400,300italic,400italic,600,600italic' rel='stylesheet' type='text/css'>
    <link href='http://fonts.useso.com/css?family=Crete+Round' rel='stylesheet' type='text/css'>
    <link href="${pageContext.request.contextPath }/web/admin/assets/css/bootstrap.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath }/web/admin/assets/css/bootstrap-responsive.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath }/web/admin/assets/css/style.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath }/web/admin/assets/css/flexslider.css" type="text/css" media="screen" rel="stylesheet"  />
    <link href="${pageContext.request.contextPath }/web/admin/assets/css/jquery.fancybox.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath }/web/admin/assets/css/cloud-zoom.css" rel="stylesheet">
</head>
<body class="bg-account-pages">
<%--<a href="${pageContext.request.contextPath }/web/admin/assets/images/cards/visa.png">${pageContext.request.contextPath}</a>--%>
<!-- Login -->
<section>
    <div class="container">
        <div class="row">
            <div class="col-12">
                <div class="wrapper-page">
                    <div class="account-pages">
                        <div class="account-box">
                            <!-- Logo box-->
                            <div class="account-logo-box">
                                <h2 class="text-uppercase text-center">
                                    <a href="index.html" class="text-success">
                                        <span><img src="${pageContext.request.contextPath }/web/admin/assets/images/cards/visa.png" alt="" height="28"></span>
                                    </a>
                                </h2>
                            </div>
                            <div class="account-content">
                                <form action="${pageContext.request.contextPath}/admin/loginservlet" method="post">
                                    <div class="form-group mb-3">
                                        <label for="username" class="font-weight-medium">用户名</label>
                                        <input class="form-control" type="text" id="username" name="username" required="" value="admin" placeholder="请输入用户名">
                                    </div>

                                    <div class="form-group mb-3">
                                        <a href="auth-recoverpassword.html" class="text-muted float-right"><small>忘记密码?</small></a>
                                        <label for="password" class="font-weight-medium">密码</label>
                                        <input class="form-control" type="password" required="" name="password" value="123456"  id="password" placeholder="请输入密码">
                                    </div>


                                    <br/>
                                    <br/>

                                    <div class="form-group row text-center">
                                        <div class="col-12">
                                            <input class="btn btn-block btn-success waves-effect waves-light" type="submit" value="登  陆">
                                        </div>
                                    </div>
                                </form> <!-- end form -->

                                <!-- end row-->
                            </div> <!-- end account-content -->

                        </div> <!-- end account-box -->
                    </div>
                    <!-- end account-page-->
                </div>
                <!-- end wrapper-page -->

            </div> <!-- end col -->
        </div> <!-- end row -->
    </div> <!-- end container -->
</section>
<!-- END HOME -->


<!-- jQuery  -->
<script src="assets/libs/jquery/jquery.min.js"></script>
<script src="assets/libs/bootstrap/js/bootstrap.bundle.min.js"></script>
<script src="assets/libs/jquery-slimscroll/jquery.slimscroll.min.js"></script>

<!-- App js -->
<script src="assets/js/jquery.core.js"></script>
<script src="assets/js/jquery.app.js"></script>

</body>
</html>
