<%--
  Created by IntelliJ IDEA.
  User: Administrator
  Date: 2023/11/9
  Time: 17:59
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>用户注册</title>
  <link href="${pageContext.request.contextPath }/web/front/assets/css/app.css" rel="stylesheet" type="text/css" />

  <!-- App favicon -->
  <link rel="shortcut icon" href="${pageContext.request.contextPath }/web/front/assets/img/favicon.ico">

  <!-- Icons css -->
  <link href="${pageContext.request.contextPath }/web/front/assets/css/materialdesignicons.min.css" rel="stylesheet"
        type="text/css" />
  <link href="${pageContext.request.contextPath }/web/front/assets/css/webfont.css" rel="stylesheet" type="text/css" />
  <link href="${pageContext.request.contextPath }/web/front/assets/css/simple-line-icons.css" rel="stylesheet" type="text/css" />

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
<body class="bg-account-pages">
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
                  <a href="index.html" class="text-success"> <span><img
                          src="${pageContext.request.contextPath }/web/front/assets/images/logo_register.png" alt="" height="28"></span>
                  </a>
                </h2>
              </div>

              <div class="account-content">
                <form action="${pageContext.request.contextPath}/front/registeruser" enctype="multipart/form-data" method="post">
                  <div class="form-group mb-3">
                    <label for="username" class="font-weight-medium">用户名</label>
                    <input class="form-control" type="text" id="username" name="username"
                           required="" placeholder="请输入用户名">
                  </div>
                  <div class="form-group mb-3">
                    <a href="auth-recoverpassword.html"
                       class="text-muted float-right"><small></small></a>
                    <label for="password" class="font-weight-medium">密码</label>
                    <input class="form-control" type="password" required=""
                          id="password" name="password" placeholder="请输入密码">
                  </div>
                  <div class="form-group mb-3">
                    <a href="auth-recoverpassword.html"
                       class="text-muted float-right"><small></small></a> <label
                          for="password1" class="font-weight-medium">再次输入密码</label> <input
                          class="form-control" type="password" required=""
                          id="password1" name="password1" placeholder="请输入密码">
                  </div>
                  <div class="form-group mb-3">
                    <label for="name" class="font-weight-medium">姓名</label>
                    <input class="form-control" type="text" id="name" name="name" placeholder="请输入姓名！"
                           required/>
                  </div>
                  <div class="form-group mb-3">
                    <label for="gender" class="font-weight-medium">性别</label><br/>
                    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<input type="radio" checked="true"
                                                              name="gender" value="男"><label>男</label>&nbsp;&nbsp;&nbsp;
                    <input type="radio" name="gender" value="女"> <label>女</label>
                  </div>
                  <div class="form-group mb-3">
                    <label for="email" class="font-weight-medium">Email</label>
                    <input class="form-control" type="email" id="email" name="email" placeholder="123@qq.com" required/>
                  </div>
                  <div class="form-group mb-3">
                    <label for="telephone" class="font-weight-medium">电话</label>
                    <input class="form-control" type="text" id="telephone" name="telephone" placeholder="请输入电话号码！"
                           required/>
                  </div>
                  <div class="form-group mb-3">
                    <label for="address" class="font-weight-medium">地址</label>
                    <input class="form-control" type="text" id="address" name="address" placeholder="请输入地址！"
                           required/>
                  </div>
                  <div class="form-group mb-3">
                    <label for="photo" class="font-weight-medium">头像</label>
                    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<input type="file" class="form-control" id='photo' name="photo" accept="image/jpeg" onchange="change('preview','photo')">
                  </div>
                  <div class="form-group mb-3">
                    <label for="preview" class="font-weight-medium">头像预览</label>
                    <img src="" alt="" width="70" height="85" id='preview' />
                  </div>
                   <br />
                  <div class="form-group row text-center">
                    <div class="col-12">
                      <button
                              class="btn btn-block btn-success waves-effect waves-light"
                              type="submit">注册</button>
                    </div>
                  </div>
                </form>
                <!-- end form -->

                <div class="row mt-3">
                  <div class="col-12 text-center">
                    <p class="text-muted">
                      已经有帐号，直接 <a href="${pageContext.request.contextPath }/web/front/login.jsp" class="text-dark m-l-5"><b>登陆</b></a>
                    </p>
                  </div>
                </div>
                <!-- end row-->
              </div>
              <!-- end account-content -->

            </div>
            <!-- end account-box -->
          </div>
          <!-- end account-page-->
        </div>
        <!-- end wrapper-page -->

      </div>
      <!-- end col -->
    </div>
    <!-- end row -->
  </div>
  <!-- end container --> </section>


</body>
</html>
