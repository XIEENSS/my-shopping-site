<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>增加产品</title>

<!-- Icons css -->
<link href="${pageContext.request.contextPath }/web/admin/assets/libs/@mdi/font/css/materialdesignicons.min.css"
	rel="stylesheet" type="text/css" />
<link href="${pageContext.request.contextPath }/web/admin/assets/libs/dripicons/webfont/webfont.css" rel="stylesheet"
	type="text/css" />
<link href="${pageContext.request.contextPath }/web/admin/assets/libs/simple-line-icons/css/simple-line-icons.css"
	rel="stylesheet" type="text/css" />
<!-- App css -->
<!-- build:css -->
<link href="${pageContext.request.contextPath }/web/admin/assets/css/app.css" rel="stylesheet" type="text/css" />
<script>
function change(preview,imgurl) {
	// alert(preview);
	// alert(imgurl);
    var pic = document.getElementById(preview),
        file = document.getElementById(imgurl);
    var ext=file.value.substring(file.value.lastIndexOf(".")+1).toLowerCase();
     // gif在IE浏览器暂时无法显示
     if(ext!='png'&&ext!='jpg'&&ext!='jpeg'){
         alert("图片的格式必须为png或者jpg或者jpeg格式！preview,imgurl");
         file.value='';
         return;
     }
     var isIE = navigator.userAgent.match(/MSIE/)!= null,
         isIE6 = navigator.userAgent.match(/MSIE 6.0/)!= null;
     if(isIE) {
        file.select();
        var reallocalpath = document.selection.createRange().text;
        // IE6浏览器设置img的src为本地路径可以直接显示图片
         if (isIE6) {
            pic.src = reallocalpath;
         }else {
            // 非IE6版本的IE由于安全问题直接设置img的src无法显示本地图片，但是可以通过滤镜来实现
             pic.style.filter = "progid:DXImageTransform.Microsoft.AlphaImageLoader(sizingMethod='image',src=\"" + reallocalpath + "\")";
             // 设置img的src为base64编码的透明图片 取消显示浏览器默认图片
             pic.src = 'data:image/gif;base64,R0lGODlhAQABAIAAAP///wAAACH5BAEAAAAALAAAAAABAAEAAAICRAEAOw==';
         }
     }else {
        // html5Reader(file);
		 var file = file.files[0];
		 var reader = new FileReader();
		 reader.readAsDataURL(file);
		 reader.onload = function(e){
			 var pic = document.getElementById(preview);
			 pic.src=this.result;
		 }
     }
}
 function html5Reader(file){
     var file = file.files[0];
     var reader = new FileReader();
     reader.readAsDataURL(file);
     reader.onload = function(e){
         var pic = document.getElementById("preview");
         pic.src=this.result;
     }
 }
</script>
</head>
<body>
	<div class="wrapper">
		<div class="container-fluid">
			<div class="row">
				<div class="col-12">
					<div class="card-box">
						<h4 class="m-t-0 header-title">增加产品</h4>
						<p class="text-muted m-b-30 font-14"></p>

						<form class="form-horizontal" action="addproduct"
							enctype="multipart/form-data" method="post">

							<div class="form-group row">
								<label class="col-sm-1 col-form-label">产品ID</label>
								<div class="col-sm-10">
									<input type="text" class="form-control" enable="false"
										readonly="true" name="id">
								</div>
							</div>

							<div class="form-group row">
								<label class="col-sm-1 col-form-label">产品名</label>
								<div class="col-sm-10">
									<input type="text" class="form-control" name="name">
								</div>
							</div>

							<div class="form-group row">
								<label class="col-sm-1 col-form-label">价格</label>
								<div class="col-sm-10">
									<input type="text" class="form-control" name="price">
								</div>
							</div>

							<div class="form-group row">
								<label class="col-sm-1 col-form-label">类别</label>
								<div class="col-sm-10">
									<select class="form-control" name="category">
										<c:forEach items="${categorys}" var="category">
											<option value=${category.id }>${category.name }</option>
										</c:forEach>
									</select>
								</div>
							</div>

							<div class="form-group row">
								<label class="col-sm-1 col-form-label">数量</label>
								<div class="col-sm-10">
									<input type="text" class="form-control" name="stock">
								</div>
							</div>

							<div class="form-group row">
								<label class="col-sm-1 col-form-label">简介</label>
								<div class="col-sm-10">
									<textarea class="form-control" rows="5" name="description"></textarea>
								</div>
							</div>

							<div class="form-group row">
								<label class="col-sm-1 col-form-label">生产日期</label>
								<div class="col-sm-10">
									<input class="form-control" type="date" name="mfg">
								</div>
							</div>

							<div class="form-group row">
								<label class="col-sm-1 col-form-label">封面上传</label>
								<div class="col-sm-7">
									<input type="file" class="form-control" name="cover" accept="image/jpeg" id='cover' onchange="change('coverpreview','cover')">
								</div>
								<div class="col-md-2">
									<img src="" alt="" width="70" height="85" id='coverpreview' />
								</div>
							</div>
							<div class="form-group row">
								<label class="col-sm-1 col-form-label">详情图片1</label>
								<div class="col-sm-7">
									<input type="file" class="form-control" name="image1" accept="image/jpeg" id='image1' onchange="change('image1preview','image1')">
								</div>
								<div class="col-md-2">
									<img src="" alt="" width="70" height="85" id='image1preview' />
								</div>
							</div>
							<div class="form-group row">
								<label class="col-sm-1 col-form-label">详情图片2</label>
								<div class="col-sm-7">
									<input type="file" class="form-control" name="image2" accept="image/jpeg" id='image2' onchange="change('image2preview','image2')">
								</div>
								<div class="col-md-2">
									<img src="" alt="" width="70" height="85" id='image2preview' />
								</div>
							</div>

							<div class="form-group row">
								<label class="col-sm-2 col-form-label"> </label>
								<div class="col-sm-10">
									<input class="btn btn-danger" type="submit"
										value="  提      交  ">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
									<button class="btn btn-danger">取 消</button>
								</div>
							</div>
						</form>

					</div>
					<!-- end card-box -->
				</div>
				<!-- end col -->
			</div>
			<!-- end row -->
		</div>
	</div>
	<!-- Footer -->
	<footer class="footer">
	<div class="container-fluid">
		<div class="row">
			<div class="col-12 text-center">
				2023 <a href="https://www.lmu.edu.cn/" target="_blank">soft©Lmu</a>
			</div>
		</div>
	</div>
	</footer>
	<!-- End Footer -->


</body>
</html>