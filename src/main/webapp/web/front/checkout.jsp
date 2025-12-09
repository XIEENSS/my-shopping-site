<%--
  Created by IntelliJ IDEA.
  User: Administrator
  Date: 2023/11/25
  Time: 23:14
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>黎园图书屋——订单</title>
    <link href='http://fonts.useso.com/css?family=Open+Sans:400,300italic,400italic,600,600italic' rel='stylesheet' type='text/css'>
    <link href='http://fonts.useso.com/css?family=Crete+Round' rel='stylesheet' type='text/css'>
    <link href="${pageContext.request.contextPath }/web/front/assets/css/bootstrap.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath }/web/front/assets/css/bootstrap-responsive.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath }/web/front/assets/css/style.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath }/web/front/assets/css/flexslider.css" type="text/css" media="screen" rel="stylesheet"  />
    <link href="${pageContext.request.contextPath }/web/front/assets/css/jquery.fancybox.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath }/web/front/assets/css/cloud-zoom.css" rel="stylesheet">
    <link rel="shortcut icon" href="${pageContext.request.contextPath }/web/front/assets/ico/favicon.html">
    <link rel="stylesheet"
          href="${pageContext.request.contextPath }/web/front/assets/css/main.css"
          type="text/css" />
    <script>
        //当通过+-按钮加减商品数量时触发该方法
        function changeProductNum(count, cid) {
            count = parseInt(count);
            //如果数量为0，判断是否要删除商品
            if (count == 0) {
                var flag = window.confirm("确认删除商品吗?");

                if (!flag) {
                    count = 1;
                }
            }
            location.href = "${pageContext.request.contextPath}/front/changecart?cid="
                + cid + "&count=" + count;
        }
        //当通过修改文本框的值改变商品数量时触发该方法
        function changeTextValue(cid, i) {
            count = parseInt(document.getElementById("text"+i).value);
            //totalCount = parseInt(totalCount);
            //如果数量为0，判断是否要删除商品
            if (count <= 0) {

                var flag = window.confirm("确认删除商品吗?");

                if (!flag) {
                    count = 1;
                }else{
                    count = 0;
                }
            }
            location.href = "${pageContext.request.contextPath}/front/changecart?cid="
                + cid + "&count=" + count;
        }
        //删除购物车中的商品
        function cart_del() {
            var msg = "您确定要删除该商品吗？";
            if (confirm(msg) == true) {
                return true;
            } else {
                return false;
            }
        }
    </script>
</head>
<body class="main">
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
                            <ul class="nav" >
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
<div id="maincontainer">
    <div class="container">
        <div class="span12">
            <h1 class="heading1">
                <span class="maintext">Checkout</span><span class="subtext">
						Checkout Process Steps</span>
            </h1>
            <div class="checkoutsteptitle">
                Step 1: 确认订单<a class="modify">Modify</a>
            </div>
            <!-- Cart-->
            <div class="cart-info">
                <table class="table table-striped table-bordered">
                    <tr>
                        <th class="image" width="8%">序号</th>
                        <th class="image" width="12%">图片</th>
                        <th class="image" width="30%">商品名称</th>
                        <th class="image" width="15%">价格</th>
                        <th class="image" width="15%">数量</th>
                        <th class="image" width="10%">小计</th>
                        <th class="image" width="10%">取消</th>
                    </tr>
                    <!-- 循环输出商品信息 -->
                    <c:set var="total" value="0" />
                    <c:forEach items="${carts}" var="entry" varStatus="vs">
                        <tr>
                            <td class="image" style="valign:middle" width="5%">${vs.count}</td>
                            <td class="image" style="valign:middle" width="10%"><a href="${pageContext.request.contextPath }/front/ProductDetailsServlet?id=${entry.pid }">
                                <img title="${entry.product.cover }" src="${pageContext.request.contextPath }/DisplayImageServlet?src=${entry.product.cover }" height="50" width="50">
                            </a></td>
                            <td class="name" style="valign:middle" width="25%">
                                <a href="${pageContext.request.contextPath }/front/ProductDetailsServlet?id=${entry.pid }">${entry.product.name }</a>
                            </td>
                            <td class="price" style="valign:middle" width="10%">￥${entry.product.price }</td>
                            <td class="image" style="valign:middle" width="20%">
                                <input type="button" value='-' style="width: 20px ; margin:0px 0px 8px 0px " class="span1" onclick="changeProductNum('${entry.amount-1}','${entry.cid}')"><!-- 减少商品数量 -->
                                <input type="text" id="text${vs.count}" name="text${vs.count}" value="${entry.amount}"
                                       class="span1" style="width: 40px; text-align: center" onchange="changeTextValue('${entry.cid}',${vs.count})" /> <!-- 商品数量显示 -->
                                <input type="button" value='+' style="width: 20px ; margin:0px 0px 8px 0px " class="span1" onclick="changeProductNum('${entry.amount+1}','${entry.cid}')"><!-- 增加商品数量 -->
                            </td>
                            <td class="price" width="10%">￥${entry.tprice}</td><!-- 也可写成${entry.product.price*entry.amount} -->
                            <td class="image" width="10%"><!-- 删除商品 -->
                                <a href="${pageContext.request.contextPath}/front/changecart?cid=${entry.cid}&count=0" onclick="javascript:return cart_del()">
                                    <img class="tooltip-test" data-original-title="Remove"  src="${pageContext.request.contextPath }/web/front/assets/img/remove.png" alt="">
                                </a>
                            </td>
                        </tr>
                        <c:set value="${total+entry.tprice}" var="total" />
                    </c:forEach>
                </table>
            </div>
            <div class="container">
                <div class="pull-left">
                    <div class="span4 pull-left">
                        <table class="table table-striped table-bordered ">
                            <tr>
                                <td><span class="extra bold totalamout">合计 :&nbsp;&nbsp;</span></td>
                                <td><span class="bold totalamout">￥${total}元</span></td>
                            </tr>
                        </table>
                    </div>
                    <div class="span7 pull-right">
                        <input type="button" value="继续购物" class="btn btn-orange pull-right mr10"  onclick="location.href='${pageContext.request.contextPath}/front/indexservlet'">
                    </div>
                </div>
            </div>

            <div class="checkoutsteptitle">
                Step 2: 收货方式<a class="modify">Modify</a>
            </div>
            <div class="row">
                <form class="form-horizontal" action="${pageContext.request.contextPath }/front/addorder" method="post">
                    <fieldset>
                        <div class="span12">
                            <div class="control-group">
                                <label class="control-label">收件人<span class="red">*</span></label>
                                <div class="controls" >
                                    <input type="text" name="uname" class="span9" value="" required="" >
                                </div>
                            </div>
                            <div class="control-group">
                                <label class="control-label">电话<span class="red">*</span></label>
                                <div class="controls">
                                    <input type="text" name="tel" class="span9" value="" required="" >
                                </div>
                            </div>
                            <div class="control-group">
                                <label class="control-label">地址<span class="red">*</span></label>
                                <div class="controls">
                                    <input type="text" name="address" class="span9" value="" required="" >
                                </div>
                            </div>
                        </div>
                        <input type="hidden" name="totalprice" class="span9" value="${total}">
                    </fieldset>
                    <div class="container">
                        <div class="pull-left">
                            <div class="span4 pull-left"></div>
                            <div class="span7 pull-right">
                                <input type="submit" value="提交订单" class="btn btn-orange pull-right">
                            </div>
                        </div>
                    </div>
                </form>
            </div>
        </div>
    </div>
</div>
<footer id="footer">
    <section class="copyrightbottom">
        <div class="container">
            <div class="row">
                <div class="span6">
                    黎明职业大学.信息与电子工程学院 <a
                        href="http://www.lmu.edu.cn/" target="_blank" title="软件技术">软件技术</a>
                    ——  <a href="http://www.lmu.edu.cn/" title="网站建设"
                           target="_blank">《网站建设》</a>
                </div>
                <div class="span6 textright">Lmu Soft @ 2023</div>
            </div>
        </div>
    </section>
</footer>

</body>
</html>
