<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <link href='http://fonts.useso.com/css?family=Open+Sans:400,300italic,400italic,600,600italic' rel='stylesheet' type='text/css'>
    <link href='http://fonts.useso.com/css?family=Crete+Round' rel='stylesheet' type='text/css'>
    <link href="${pageContext.request.contextPath }/web/front/assets/css/bootstrap.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath }/web/front/assets/css/bootstrap-responsive.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath }/web/front/assets/css/style.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath }/web/front/assets/css/flexslider.css" type="text/css" media="screen" rel="stylesheet"  />
    <link href="${pageContext.request.contextPath }/web/front/assets/css/jquery.fancybox.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath }/web/front/assets/css/cloud-zoom.css" rel="stylesheet">
    <title>黎园书屋</title>
</head>
<body>
<div class="headerstrip">
    <div class="container">
        <div class="row">
            <div class="span12">
                <a href="" class="logo pull-left"><img src="${pageContext.request.contextPath }/web/front/assets/img/logo.png" alt="SimpleOne" title="SimpleOne"></a>
                <!-- Top Nav Start -->
                <div class="pull-left">
                    <div class="navbar" id="topnav">
                        <div class="navbar-inner">
                            <ul class="nav" >
                                <li><a class="home active" href="${pageContext.request.contextPath }/front/indexservlet">首页</a></li>
                                <c:if test="${user.username!=null}"><li><a class="myaccount" href="#">${user.username}欢迎您！</a></li></c:if>
                                <c:if test="${user.username==null}"><li><a clasnt" href="${pageContext.request.contextPath }/web/front/login.jsp">请登录！</a></li></c:if>
                                <li><a class="shoppingcart" href="${pageContext.request.contextPath }/front/cartservlet">购物车</a></li>
                                <li><a class="checkout" href="${pageContext.request.contextPath }/front/checkout">结算</a></li>
                                <li><a href="${pageContext.request.contextPath }/front/logoutservlet">注销</a></li>
                            </ul>
                        </div>
                    </div>               </div>
                <!-- Top Nav End -->
                <div class="pull-right">
                    <form id="searchform" class="form-search top-search" action="${pageContext.request.contextPath }/front/indexservlet" method="post">
                        <input type="text" class="input-medium search-query" placeholder="产品名称…" id="pname" name="pname" value="${pname}" onmouseleave="searchform.submit()" >
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>

<div id="maincontainer">
    <!-- Slider Start-->
    <section class="slider">
        <div class="container">
            <div class="flexslider" id="mainslider">
                <ul class="slides">
                    <li>
                        <img src="${pageContext.request.contextPath }/web/front/assets/img/banner1.jpg" alt="" />
                    </li>
                    <li>
                        <img src="${pageContext.request.contextPath }/web/front/assets/img/banner2.jpg" alt="" />
                    </li>
                    <li>
                        <img src="${pageContext.request.contextPath }/web/front/assets/img/banner1.jpg" alt="" />
                    </li>
                    <li>
                        <img src="${pageContext.request.contextPath }/web/front/assets/img/banner2.jpg" alt="" />
                    </li>
                </ul>
            </div>
        </div>
    </section>
    <!-- Slider End-->
    <!-- Featured Product-->
    <section id="featured" class="row mt40">
        <div class="container">
            <h1 class="heading1"><span class="maintext">热销产品</span><span class="subtext"> more……</span></h1>
            <ul class="thumbnails">
                <c:forEach items="${page.getList()}" var="p">
                    <li class="span3">
                        <a class="prdocutname" href="${pageContext.request.contextPath }/front/ProductDetailsServlet?id=${p.id }">${p.name}</a>
                        <div class="thumbnail">
                            <a href="${pageContext.request.contextPath }/front/ProductDetailsServlet?id=${p.id }"><img alt=${p.name} src="${pageContext.request.contextPath }/DisplayImageServlet?src=${p.cover }" style="height:200px" ></a>
                            <div class="pricetag">
                                <span class="spiral"></span><a class="productcart" href="${pageContext.request.contextPath }/front/addcart?pid=${p.id }&num=${page.currentPageNum}&pages=${page.pageSize}&pname=${pname}">加入购物车</a>
                                <div class="price">
                                    <div class="pricenew">￥${p.price }</div>
                                    <div class="pnum">库存：${p.stock }</div>
                                </div>
                            </div>
                        </div>
                    </li>
                </c:forEach>
            </ul>
        </div>
    </section>
</div>
<!-- /maincontainer -->
<%--分页显示的开始 --%>
<div style="text-align: center; padding:20px 10px; font-size:18px; letter-spacing:2px" >
    每页<input type="text" id="pages" name="pages" value="${page.pageSize}" size="1" onchange="change()"/>条,
    共${page.totalPageNum}页/第${page.currentPageNum}页
    <c:if test="${page.currentPageNum!=1}">
        <a class="disablepage_a" href="${pageContext.request.contextPath}/${page.url}?num=1&pages=${page.pageSize}&pname=${pname}">首页</a>
        <a class="disablepage_a" href="${pageContext.request.contextPath}/${page.url}?num=${page.prePageNum}&pages=${page.pageSize}&pname=${pname}">上一页</a>
    </c:if>
    <c:if test="${page.currentPageNum==1}">
        首页 上一页
    </c:if>

    <%--显示的页码，使用forEach遍历显示的页面 --%>
    <c:forEach begin="${page.startPage}" end="${page.endPage}" var="pagenum">
        <c:if test="${page.currentPageNum!=pagenum}">
            <a	href="${pageContext.request.contextPath}/${page.url}?num=${pagenum}&pages=${page.pageSize}&pname=${pname}">${pagenum}</a>
        </c:if>
        <c:if test="${page.currentPageNum==pagenum}">
            <b style="font-size: 22px;color:red" >${pagenum}</b>
        </c:if>
    </c:forEach>

    <c:if test="${page.currentPageNum!=page.endPage}">
        <a href="${pageContext.request.contextPath}/${page.url}?num=${page.nextPageNum}&pages=${page.pageSize}&pname=${pname}">下一页</a>
        <a href="${pageContext.request.contextPath}/${page.url}?num=${page.totalPageNum}&pages=${page.pageSize}&pname=${pname}">末页</a>
    </c:if>
    <c:if test="${page.currentPageNum==page.endPage}">
        下一页  末页
    </c:if>
    <input type="text" id="pagenum" name="pagenum" size="1" value="${page.currentPageNum}"/>
    <input type="button" value="前往" onclick="jump()" />
    <script type="text/javascript">
        function jump() {
            var totalpage = ${page.totalPageNum};
            var pagenum = document.getElementById("pagenum").value;
            var pages = document.getElementById("pages").value;
            //判断输入的是一个数字
            var reg = /^[1-9][0-9]{0,1}$/;
            if (!reg.test(pagenum) || !reg.test(pages)) {
                //不是一个有效数字
                alert("请输入符合规定的数字");
                return;
            }
            //判断输入的数字不能大于总页数
            if (parseInt(pagenum) > parseInt(totalpage)) {
                //超过了总页数
                alert("不能大于总页数");
                return;
            }
            //转向分页显示的Servlet
            window.location.href = "${pageContext.request.contextPath}/${page.url}?num="
                + pagenum+"&pages="+pages+"&pname=${pname}";
        }

        function change() {
            var pages = document.getElementById("pages").value;
            //判断输入的是一个数字
            var reg = /^[1-9][0-9]{0,1}$/;
            if (!reg.test(pages)) {
                //不是一个有效数字
                alert("请输入符合规定的数字");
                return;
            }
            //转向分页显示的Servlet
            window.location.href = "${pageContext.request.contextPath}/${page.url}?num=1&pages="+pages+"&pname=${pname}";
        }
    </script>
</div>
<%--分页显示的结束--%>

<footer id="footer">
    <section class="copyrightbottom">
        <div class="container">
            <div class="row">
                <div class="span6"> 黎明职业大学  信息与电子工程学院 软件技术 —— 《网站建设技术》</div>
                <div class="span6 textright"> lmusoft @ 2023 </div>
            </div>
        </div>
    </section>
</footer>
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
<script  src="${pageContext.request.contextPath }/web/front/assets/js/cloud-zoom.1.0.2.js"></script>
<script  type="text/javascript" src="${pageContext.request.contextPath }/web/front/assets/js/jquery.validate.js"></script>
<script type="text/javascript"  src="${pageContext.request.contextPath }/web/front/assets/js/jquery.carouFredSel-6.1.0-packed.js"></script>
<script type="text/javascript"  src="${pageContext.request.contextPath }/web/front/assets/js/jquery.mousewheel.min.js"></script>
<script type="text/javascript"  src="${pageContext.request.contextPath }/web/front/assets/js/jquery.touchSwipe.min.js"></script>
<script type="text/javascript"  src="${pageContext.request.contextPath }/web/front/assets/js/jquery.ba-throttle-debounce.min.js"></script>
<script defer src="${pageContext.request.contextPath }/web/front/assets/js/custom.js"></script>

</body>
</html>