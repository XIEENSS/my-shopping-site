<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Insert title here</title>

		<!--Favicon -->
		<link rel="icon" href="${pageContext.request.contextPath }/web/admin/assets/img/favicon.ico" type="image/x-icon"/>

		<!--Bootstrap.min css-->
		<link rel="stylesheet" href="${pageContext.request.contextPath }/web/admin/assets/css/bootstrap.min.css">

		<!--Icons css-->
		<link rel="stylesheet" href="${pageContext.request.contextPath }/web/admin/assets/css/icons.css">

		<!--Style css-->
		<link rel="stylesheet" href="${pageContext.request.contextPath }/web/admin/assets/css/style.css">

		<!--mCustomScrollbar css-->
		<link rel="stylesheet" href="${pageContext.request.contextPath }/web/admin/assets/css/jquery.mCustomScrollbar.css">

		<!--Sidemenu css-->
		<link rel="stylesheet" href="${pageContext.request.contextPath }/web/admin/assets/css/sidemenu.css">

		<!--Chartist css-->
		<link rel="stylesheet" href="${pageContext.request.contextPath }/web/admin/assets/css/chartist.css">
		<link rel="stylesheet" href="${pageContext.request.contextPath }/web/admin/assets/css/chartist-plugin-tooltip.css">

		<!--Full calendar css-->
		<link rel="stylesheet" href="${pageContext.request.contextPath }/web/admin/assets/css/stylesheet1.css">
		
		<!--morris css-->
		<link rel="stylesheet" href="${pageContext.request.contextPath }/web/admin/assets/css/morris.css">
<style>
</style>


</head>
<body >

				<aside class="app-sidebar" >
			
					<ul class="side-menu">
						<li class="slide">
							<a class="side-menu__item"  data-toggle="slide" href="#"><i class="side-menu__icon fa fa-desktop"></i><span class="side-menu__label">产品管理</span><i class="angle fa fa-angle-right"></i></a>
							<ul class="slide-menu">
								<li><a class="slide-item" href="${pageContext.request.contextPath}/admin/addproductinit" target="rightFrame"><span>添加产品</span></a></li>
								<li><a class="slide-item"  href="${pageContext.request.contextPath}/admin/pagesearchproduct" target="rightFrame"><span>产品维护</span></a>
							</ul>
						</li>
						<li class="slide">
						    <a class="side-menu__item" data-toggle="slide" href="#"><i class="side-menu__icon fa fa-paw"></i><span class="side-menu__label">订单管理</span><i class="angle fa fa-angle-right"></i></a>
							<ul class="slide-menu">
								<li><a href="${pageContext.request.contextPath}/admin/findorders" class="slide-item" target="rightFrame">订单列表</a></li>
							</ul>
						</li>
						<li class="slide">
							<a class="side-menu__item" data-toggle="slide" href="#"><i class="side-menu__icon fa fa-table"></i><span class="side-menu__label">信息查询</span><i class="angle fa fa-angle-right"></i></a>
							<ul class="slide-menu">
								<li><a href="${pageContext.request.contextPath}/admin/usertotalpay" class="slide-item" target="rightFrame">消费总额前10的会员</a></li>
								<li><a href="${pageContext.request.contextPath}/admin/categorysell" class="slide-item" target="rightFrame">统计各类商品销售总额</a></li>
								<li><a href="${pageContext.request.contextPath}/admin/yearsellservlet" class="slide-item" target="rightFrame">统计各年销售总额</a></li>
							</ul>
						</li>
						<li class="slide">
							<a class="side-menu__item" data-toggle="slide" href="#"><i class="side-menu__icon fa fa-table"></i><span class="side-menu__label">会员管理</span><i class="angle fa fa-angle-right"></i></a>
							<ul class="slide-menu">
								<li><a href="#" class="slide-item">会员处理</a></li>
								<li><a href="#" class="slide-item">会员查询</a></li>
								<li><a href="#" class="slide-item">会员导出</a></li>
							</ul>
						</li>
						<li class="slide">
							<a class="side-menu__item" data-toggle="slide" href="#"><i class="side-menu__icon fa fa-pie-chart"></i><span class="side-menu__label">系统管理</span><i class="angle fa fa-angle-right"></i></a>
							<ul class="slide-menu">
								<li><a href="${pageContext.request.contextPath }/front/logoutservlet" class="slide-item"> 退出系统</a></li>
							</ul>
						</li>
					</ul>
				</aside>
				
				
	
		<!--Jquery.min js-->
		<script src="${pageContext.request.contextPath }/web/admin/assets/js/jquery.min.js"></script>

		<!--popper js-->
		<script src="${pageContext.request.contextPath }/web/admin/assets/js/popper.js"></script>

		<!--Tooltip js-->
		<script src="${pageContext.request.contextPath }/web/admin/assets/js/tooltip.js"></script>

		<!--Bootstrap.min js-->
		<script src="${pageContext.request.contextPath }/web/admin/assets/js/bootstrap.min.js"></script>

		<!--Jquery.nicescroll.min js-->
		<script src="${pageContext.request.contextPath }/web/admin/assets/js/jquery.nicescroll.min.js"></script>

		<!--Scroll-up-bar.min js-->
		<script src="${pageContext.request.contextPath }/web/admin/assets/js/scroll-up-bar.min.js"></script>

		<!--Sidemenu js-->
		<script src="${pageContext.request.contextPath }/web/admin/assets/js/sidemenu.js"></script>

		<!--mCustomScrollbar js-->
		<script src="${pageContext.request.contextPath }/web/admin/assets/js/jquery.mCustomScrollbar.concat.min.js"></script>

		<!-- ECharts -->
		<script src="${pageContext.request.contextPath }/web/admin/assets/js/echarts.js"></script>

		
		<!--Scripts js-->
		<script src="${pageContext.request.contextPath }/web/admin/assets/js/scripts.js"></script>

		<!--Dashboard js-->
		<script src="${pageContext.request.contextPath }/web/admin/assets/js/dashboard.js"></script>
		<script src="${pageContext.request.contextPath }/web/admin/assets/js/apexcharts.js"></script>
				
				
				
				
</body>
</html>