<%--
  Created by IntelliJ IDEA.
  User: Administrator
  Date: 2023/11/15
  Time: 21:27
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<html>
<head>
    <title>分页产品列表</title>
    <link href="${pageContext.request.contextPath }/web/admin/assets/css/app.css" rel="stylesheet" type="text/css">
</head>
<body>
<%--    <div>--%>
<%--        <h1>黎园图书商城</h1>--%>
<%--    </div>--%>
<br />
    <%--条件选择开始 --%>
    <form action="${pageContext.request.contextPath}/admin/pagesearchproduct" method="post">
        <div class="form-group row">
            <label class="col-sm-2 col-form-label" align="right">选择查询条件:</label>
            <div class="col-sm-2">
                <select class="form-control" name="select">
                    <option value="name" <c:if test="${select=='name'}">selected</c:if>>书名</option>
                    <option value="cname" <c:if test="${select=='cname'}">selected</c:if>>产品类别</option>
                    <option value="price" <c:if test="${select=='price'}">selected</c:if>>价格(低于)</option>
                    <option value="pubDate" <c:if test="${select=='pubDate'}">selected</c:if>>生产日期</option>
                </select>
            </div>
            <div class="col-sm-4">
                <input type="text" class="form-control" name="value" value="${value}">
            </div>
            <div class="col-sm-1">
                <input type="submit" class="form-control" value="查询">
            </div>
            <div class="col-sm-1">
                <input type="button" class="btn btn-danger" value="导出数据" onclick="location.href=''" />
            </div>
        </div>
    </form>
    <%--条件选择结束 --%>
    <%--数据显示开始 --%>
    <c:if test="${flag==1 }">

        <table class="table table-dark mb-0">
            <thead class="thead-light">
            <tr>
                <td width=5%>序号</td>
                <td width=20%>图片路径</td>
                <td width=12%>名称</td>
                <td width=28%>描述</td>
                <td width=5%>价格</td>
                <td width=5%>数量</td>
                <td width=10%>生产日期</td>
                <td width=5%>分类</td>
                    <%--<td width=5%>二维码</td>--%>
                <td width=10%>操作</td>
            </tr>
            </thead>
            <c:forEach items="${page.getList()}" var="product" varStatus="status">
                <tr>
                    <td>${status.count }</td>
                    <td>
                        <!-- 通过读写文件引入 图片-->
                        <img src="${pageContext.request.contextPath}/DisplayImageServlet?src=${product.cover }"
                             alt="" width="70" height="90" />
                        <img src="${pageContext.request.contextPath}/DisplayImageServlet?src=${product.image1 }"
                             alt="" width="70" height="90" />
                        <img src="${pageContext.request.contextPath}/DisplayImageServlet?src=${product.image2 }"
                             alt="" width="70" height="90" />
                    </td>
                    <td>${product.name }</td>
                    <td>${product.description }</td>
                    <td>${product.price }</td>
                    <td>${product.stock }</td>
                    <td><fmt:formatDate value="${product.mfg }" pattern="yyyy-MM-dd" /></td>
                    <td>${product.category.name }</td>
                    <td><a href="${pageContext.request.contextPath}/admin/deleteproductbyid?id=${product.id }">删除</a>
                        ｜ <a href="${pageContext.request.contextPath}/admin/updateproductinit?id=${product.id }">修改</a><br />
                        <a href="UpdateFindProductByIdServlet?id=${product.id }">
                            <c:if test="${product.isscroll }">移出条幅</c:if><c:if test="${!product.isscroll }">加入条幅</c:if>
                        </a><br />
                        <a href="UpdateFindProductByIdServlet?id=${product.id }">
                            <c:if test="${product.ishot }">移出热销</c:if><c:if test="${!product.ishot }">加入热销</c:if>
                        </a><br />
                        <a href="UpdateFindProductByIdServlet?id=${product.id }">
                            <c:if test="${product.isnew }">移出新品</c:if><c:if test="${!product.isnew }">加入新品</c:if>
                        </a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </c:if>
    <%--数据显示结束 --%>
    <%--分页显示的开始 --%>
    <div style="text-align: center; padding:20px 10px; font-size:18px; letter-spacing:2px" >
        每页<input type="text" id="pages" name="pages" value="${page.pageSize}" size="1" onchange="change()"/>条,
        共${page.totalPageNum}页/第${page.currentPageNum}页
        <c:if test="${page.currentPageNum!=1}">
            <a class="disablepage_a" href="${pageContext.request.contextPath}/${page.url}?num=1&select=${select}&value=${value}&pages=${page.pageSize}">首页</a>
            <a class="disablepage_a" href="${pageContext.request.contextPath}/${page.url}?num=${page.prePageNum}&select=${select}&value=${value}&pages=${page.pageSize}">上一页</a>
        </c:if>
        <c:if test="${page.currentPageNum==1}">
            首页 上一页
        </c:if>

            <%--显示的页码，使用forEach遍历显示的页面 --%>
        <c:forEach begin="${page.startPage}" end="${page.endPage}" var="pagenum">
            <c:if test="${page.currentPageNum!=pagenum}">
                <a	href="${pageContext.request.contextPath}/${page.url}?num=${pagenum}&select=${select}&value=${value}&pages=${page.pageSize}">${pagenum}</a>
            </c:if>
            <c:if test="${page.currentPageNum==pagenum}">
                <b style="font-size: 22px;color:red" >${pagenum}</b>
            </c:if>
        </c:forEach>

        <c:if test="${page.currentPageNum!=page.totalPageNum}">
            <a href="${pageContext.request.contextPath}/${page.url}?num=${page.nextPageNum}&select=${select}&value=${value}&pages=${page.pageSize}">下一页</a>
            <a href="${pageContext.request.contextPath}/${page.url}?num=${page.totalPageNum}&select=${select}&value=${value}&pages=${page.pageSize}">末页</a>
        </c:if>
        <c:if test="${page.currentPageNum==page.totalPageNum}">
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
                    + pagenum+"&select=${select}&value=${value}&pages="+pages;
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
                window.location.href = "${pageContext.request.contextPath}/${page.url}?num=1&select=${select}&value=${value}&pages="+pages;
            }
        </script>
    </div>
    <%--分页显示的结束--%>
</body>
</html>