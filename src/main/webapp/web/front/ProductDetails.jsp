<%--
  Created by IntelliJ IDEA.
  User: Administrator
  Date: 2023/11/22
  Time: 21:23
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>黎园书屋——产品详情</title>
    <link
            href='http://fonts.useso.com/css?family=Open+Sans:400,300italic,400italic,600,600italic'
            rel='stylesheet' type='text/css'>
    <link href='http://fonts.useso.com/css?family=Crete+Round'
          rel='stylesheet' type='text/css'>
    <link href="${pageContext.request.contextPath }/web/front/assets/css/bootstrap.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath }/web/front/assets/css/bootstrap-responsive.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath }/web/front/assets/css/style.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath }/web/front/assets/css/flexslider.css" type="text/css" media="screen"
          rel="stylesheet" />
    <link href="${pageContext.request.contextPath }/web/front/assets/css/jquery.fancybox.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath }/web/front/assets/css/cloud-zoom.css" rel="stylesheet">
    <link rel="shortcut icon" href="assets/ico/favicon.html">
</head>
<body>
<div class="headerstrip">
    <div class="container">
        <div class="row">
            <div class="span12">
                <a href="" class="logo pull-left"><img
                        src="${pageContext.request.contextPath }/web/front/assets/img/logo.png" alt="SimpleOne" title="SimpleOne"></a>
                <!-- Top Nav Start -->
                <div class="pull-left">
                    <div class="navbar" id="topnav">
                        <div class="navbar-inner">
                            <ul class="nav">
                                <li><a class="home active" href="${pageContext.request.contextPath }/front/indexservlet">首页</a></li>
                                <c:if test="${user.username!=null}"><li><a class="myaccount" href="#">${user.username}欢迎您！</a></li></c:if>
                                <c:if test="${user.username==null}"><li><a class="myaccount" href="${pageContext.request.contextPath }/web/front/login.jsp">请登录！</a></li></c:if>
                                <li><a class="shoppingcart" href="${pageContext.request.contextPath }/front/cartservlet">购物车</a></li>
                                <li><a class="checkout" href="${pageContext.request.contextPath }/front/checkout">结算</a></li>
                                <li><a href="${pageContext.request.contextPath }/front/logoutservlet">注销</a></li>
                            </ul>
                        </div>
                    </div>
                </div>
                <!-- Top Nav End -->
                <div class="pull-right">
                    <form id="searchform" class="form-search top-search" action="${pageContext.request.contextPath }/front/indexservlet" method="post">
                        <input type="text" class="input-medium search-query" placeholder="产品名称…" id="pname" name="pname" onmouseleave="searchform.submit()" >
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>
<section id="product">
    <div class="container">
        <!-- Product Details-->
        <div class="row">
            <!-- Left Image-->
            <div class="span5" align="center">
                <ul class="thumbnails mainimage">
                    <li class="span5"><a
                            rel="position: 'inside' , showTitle: false, adjustX:-4, adjustY:-4"
                            class="thumbnail cloud-zoom" href="${pageContext.request.contextPath }/DisplayImageServlet?src=${product.cover }"> <img
                            src="${pageContext.request.contextPath }/DisplayImageServlet?src=${product.cover }"
                            style="height: 450px" alt="" title="">
                    </a></li>
                    <br /><br />
                    <li class="span5">
                        <img src="${pageContext.request.contextPath }/DisplayImageServlet?src=${product.cover }" style="height: 100px" >
                        <img src="${pageContext.request.contextPath }/DisplayImageServlet?src=${product.image1 }" style="height: 100px" >
                        <img src="${pageContext.request.contextPath }/DisplayImageServlet?src=${product.image2 }" style="height: 100px" >
                    </li>
                </ul>
                <br />
                <ul class="productpagecart">
                    <li><a class="cart" href="${pageContext.request.contextPath }/front/addcart?pid=${product.id }">加入购物车</a></li>
                    <li><a class="wish" href="#">收藏</a></li>
                    <li><a class="comare" href="#">比价</a></li>
                </ul>
            </div>
            <!-- Right Details-->
            <div class="span7">
                <div class="row">
                    <div class="span7">
                        <h1 class="productname">
                            <span class="bgnone">${product.name }</span>
                        </h1>
                        <div class="productprice">
                            <div class="productpageprice">
                                <span class="spiral"></span>￥${product.price }
                            </div>
                            <ul class="rate">
                                <li class="on"></li>
                                <li class="on"></li>
                                <li class="on"></li>
                                <li class="on"></li>
                                <li class="off"></li>
                            </ul>
                        </div>
                        <div class="quantitybox">
                            <div class="clear"></div>
                            <div class="control-group">
                                <div class="controls">
                                    <label class="checkbox">数量：${product.stock } </label> <label
                                        class="checkbox">分类：${product.category.name } </label> <label
                                        class="checkbox">出版日期：<fmt:formatDate value="${product.mfg }"	pattern="yyyy-MM-dd" /> </label>
                                </div>
                            </div>
                        </div>

                        <!-- Product Description tab & comments-->
                        <div class="productdesc">
                            <ul class="nav nav-tabs" id="myTab">
                                <li class="active"><a href="#description">简介</a></li>
                            </ul>
                            <div class="tab-content">
                                <div class="tab-pane active" id="description">
                                    <h2>${product.name }</h2>
                                    ${product.description } <br>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</section>

<footer id="footer"> <section class="copyrightbottom">
    <div class="container">
        <div class="row">
            <div class="span6">
                黎明职业大学  信息与电子工程学院 软件技术 —— 《网站建设技术》
            </div>
            <div class="span6 textright">Lmu Soft @ 2023</div>
        </div>
    </div></footer>
<!-- javascript
================================================== -->
<!-- Placed at the end of the document so the pages load faster -->
<script src="${pageContext.request.contextPath }/web/front/assets/js/jquery.js"></script>
<script src="${pageContext.request.contextPath }/web/front/assets/js/bootstrap.js"></script>
<script src="${pageContext.request.contextPath }/web/front/assets/js/respond.min.js"></script>
<script src="${pageContext.request.contextPath }/web/front/assets/js/application.js"></script>
<script src="${pageContext.request.contextPath }/web/front/assets/js/bootstrap-tooltip.js"></script>
<script defer src="${pageContext.request.contextPath }/web/front/assets/js/jquery.fancybox.js"></script>
<script defer src="${pageContext.request.contextPath }/web/front/assets/js/jquery.flexslider.js"></script>
<script type="text/javascript" src="${pageContext.request.contextPath }/web/front/assets/js/jquery.tweet.js"></script>
<script src="${pageContext.request.contextPath }/web/front/assets/js/cloud-zoom.1.0.2.js"></script>
<script type="text/javascript" src="${pageContext.request.contextPath }/web/front/assets/js/jquery.validate.js"></script>
<script type="text/javascript"
        src="${pageContext.request.contextPath }/web/front/assets/js/jquery.carouFredSel-6.1.0-packed.js"></script>
<script type="text/javascript" src="${pageContext.request.contextPath }/web/front/assets/js/jquery.mousewheel.min.js"></script>
<script type="text/javascript" src="${pageContext.request.contextPath }/web/front/assets/js/jquery.touchSwipe.min.js"></script>
<script type="text/javascript"
        src="${pageContext.request.contextPath }/web/front/assets/js/jquery.ba-throttle-debounce.min.js"></script>
<script defer src="${pageContext.request.contextPath }/web/front/assets/js/custom.js"></script>
</body>
</html>
