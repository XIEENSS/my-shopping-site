<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<html>
<HEAD>
<meta http-equiv="Content-Language" content="zh-cn">
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>订单管理</title>
<link href="${pageContext.request.contextPath }/web/admin/assets/css/Style.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="${pageContext.request.contextPath }/web/admin/assets/js/public.js"></script>
<script type="text/javascript">
	//删除订单
	function o_del() {
		var msg = "您确定要删除该订单吗？";
		if (confirm(msg) == true) {
			return true;
		} else {
			return false;
		}
	}
	//发货
	function o_ship() {
		var msg = "您正在处理发货！";
		if (confirm(msg) == true) {
			return true;
		} else {
			return false;
		}
	}
</script>
</HEAD>
<body>
	<br />
	<form id="Form1" name="Form1" action="${pageContext.request.contextPath}/admin/findorders" method="post">
		<table cellSpacing="1" cellPadding="0" width="100%" align="center"
			bgColor="#f5fafe" border="0">
			<TBODY>
				<tr>
					<td class="ta_01" align="center" bgColor="#afd1f3"><strong>查 询 条 件</strong></td>
				</tr>
				<tr>
					<td>
						<table cellpadding="0" cellspacing="0" border="0" width="100%">
							<tr>
								<td height="22" align="center" bgColor="#f5fafe" class="ta_01">订单编号</td>
								<td class="ta_01" bgColor="#ffffff">
									<input type="text" name="id" size="15" id="id" value="${id}" class="bg" />
								</td>
								<td height="22" align="center" bgColor="#f5fafe" class="ta_01">收件人：</td>
								<td class="ta_01" bgColor="#ffffff">
									<input type="text" name="receiverName" size="15" value="${receiverName}" id="receiverName" class="bg" />
								</td>
								<td height="22" align="center" bgColor="#f5fafe" class="ta_01">订单状态：</td>
								<td class="ta_01" bgColor="#ffffff">
									<select class="form-control" name="paystatus">
										<option value="3" <c:if test="${paystatus==3}">selected</c:if>>全部</option>
										<option value="2" <c:if test="${paystatus==2}">selected</c:if>>已发货</option>
										<option value="1" <c:if test="${paystatus==1}">selected</c:if>>已支付</option>
										<option value="0" <c:if test="${paystatus==0}">selected</c:if>>未支付</option>
									</select>
								</td>
							</tr>
							<tr>
								<td width="100" height="22" align="center" bgColor="#f5fafe" class="ta_01"></td>
								<td class="ta_01" bgColor="#ffffff"><font face="宋体" color="red"> &nbsp;</font></td>
								<td align="right" bgColor="#ffffff" class="ta_01"><br /> <br /></td>
								<td align="right" bgColor="#ffffff" class="ta_01">
									<button type="submit" id="search" name="search"  class="button_view">查询</button> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
									<input	type="reset" id="reset" name="reset" value="重置" class="button_view" />
								</td>
							</tr>
						</table>
					</td>
				</tr>
				<tr>
					<td class="ta_01" align="center" bgColor="#afd1f3"><strong>订 单 列 表</strong></td>
				</tr>
				<tr>
					<td class="ta_01" align="right"></td>
				</tr>
				<tr>
					<td class="ta_01" align="center" bgColor="#f5fafe">
						<table cellspacing="0" cellpadding="1" rules="all"
							bordercolor="gray" border="1" id="DataGrid1"
							style="BORDER-RIGHT: gray 1px solid; BORDER-TOP: gray 1px solid; BORDER-LEFT: gray 1px solid; WIDTH: 100%; WORD-BREAK: break-all; BORDER-BOTTOM: gray 1px solid; BORDER-COLLAPSE: collapse; BACKGROUND-COLOR: #f5fafe; WORD-WRAP: break-word">
							<tr
								style="FONT-WEIGHT: bold; FONT-SIZE: 12pt; HEIGHT: 25px; BACKGROUND-COLOR: #afd1f3">
								<td align="center" width="20%">订单编号</td>
								<td align="center" width="10%">收件人</td>
								<td align="center" width="15%">地址</td>
								<td align="center" width="10%">联系电话</td>
								<td width="9%" align="center">总价</td>
								<td width="8%" align="center">所属用户</td>
								<td width="8%" align="center">订单状态</td>
								<td width="6%" align="center">发货</td>
								<td width="6%" align="center">查看</td>
								<td width="6%" align="center">删除</td>
							</tr>
							<c:forEach items="${page.getList()}" var="order">
								<tr onmouseover="this.style.backgroundColor = 'white'"
									onmouseout="this.style.backgroundColor = '#F5FAFE';">
									<td style="CURSOR: hand; HEIGHT: 22px" align="center" width="20%">${order.id}</td>
									<td style="CURSOR: hand; HEIGHT: 22px" align="center" width="10%">${order.receiverName}</td>
									<td style="CURSOR: hand; HEIGHT: 22px" align="center" width="15%">${order.receiverAddress }</td>
									<td style="CURSOR: hand; HEIGHT: 22px" align="center" width="10%">${order.receiverPhone }</td>
									<td style="CURSOR: hand; HEIGHT: 22px" align="center">${order.money}</td>
									<td width="8%" align="center">${order.user.username}</td>
									<td width="8%" align="center">${order.paystatus==0?"未支付":order.paystatus==1?"已支付":"已发货"}</td>
									<td align="center">
										<!--  已发货 ，不能重发--> <c:if test="${order.paystatus==2 }">
											<a href="javascript:alert('已发货 ,不能重发！')"> <img
												src="${pageContext.request.contextPath }/web/admin/assets/img/ship.gif"
												width="16" height="16" border="0" style="CURSOR: hand">
											</a>
										</c:if>
										<!--  已支付，弹出提示框由操作人确认 --> <c:if test="${order.paystatus==1 }">
											<a
												href="${pageContext.request.contextPath}/admin/shiporderbyid?id=${order.id}&type=admin"
												onclick="javascript:return o_ship()">
												<img src="${pageContext.request.contextPath }/web/admin/assets/img/ship.gif"
												width="16" height="16" border="0" style="CURSOR: hand">
											</a>
										</c:if> <!--  未支付 ，不能发货--> <c:if test="${order.paystatus==0 }">
											<a href="javascript:alert('未支付订单,不能发货！')"> <img
												src="${pageContext.request.contextPath }/web/admin/assets/img/ship.gif"
												width="16" height="16" border="0" style="CURSOR: hand">
											</a>
										</c:if>
									</td>
									<td align="center" style="HEIGHT: 22px">
										<a href="${pageContext.request.contextPath}/admin/findorderbyid?id=${order.id}&type=admin">
											<img
											src="${pageContext.request.contextPath }/web/admin/assets/img/button_view.gif"
											border="0" style="CURSOR: hand">
									</a></td>
									<td align="center" style="HEIGHT: 22px">
										<!--  未支付、已发货，弹出提示框由操作人确认 --> <c:if test="${order.paystatus!=1 }">
											<a
												href="${pageContext.request.contextPath}/admin/delorderbyid?id=${order.id}&type=admin&receiverName=${receiverName}&paystatus=${paystatus}"
												onclick="javascript:return o_del()">
												<img src="${pageContext.request.contextPath }/web/admin/assets/img/i_del.gif"
												width="16" height="16" border="0" style="CURSOR: hand">
											</a>
										</c:if>
										<!--  已支付、未发货 ，不能删除--> <c:if test="${order.paystatus==1 }">
											<a href="javascript:alert('不能删除已支付、未发货的订单')">
												<img src="${pageContext.request.contextPath }/web/admin/assets/img/i_del.gif"
												width="16" height="16" border="0" style="CURSOR: hand">
											</a>
										</c:if>
									</td>
								</tr>
							</c:forEach>
						</table>
					</td>
				</tr>
			</TBODY>
		</table>
	</form>
	<%--分页显示的开始 --%>
	<div style="text-align: center; padding:20px 10px; font-size:18px; letter-spacing:2px" >
		每页<input type="text" id="pages" name="pages" value="${page.pageSize}" size="1" onchange="change()"/>条,
		共${page.totalPageNum}页/第${page.currentPageNum}页
		<c:if test="${page.currentPageNum!=1}">
			<a class="disablepage_a" href="${pageContext.request.contextPath}/${page.url}?num=1&pages=${page.pageSize}&id=${order.id}&receiverName=${receiverName}&paystatus=${paystatus}">首页</a>
			<a class="disablepage_a" href="${pageContext.request.contextPath}/${page.url}?num=${page.prePageNum}&pages=${page.pageSize}&id=${order.id}&receiverName=${receiverName}&paystatus=${paystatus}">上一页</a>
		</c:if>
		<c:if test="${page.currentPageNum==1}">
			首页 上一页
		</c:if>

		<%--显示的页码，使用forEach遍历显示的页面 --%>
		<c:forEach begin="${page.startPage}" end="${page.endPage}" var="pagenum">
			<c:if test="${page.currentPageNum!=pagenum}">
				<a	href="${pageContext.request.contextPath}/${page.url}?num=${pagenum}&pages=${page.pageSize}&id=${order.id}&receiverName=${receiverName}&paystatus=${paystatus}">${pagenum}</a>
			</c:if>
			<c:if test="${page.currentPageNum==pagenum}">
				<b style="font-size: 22px;color:red" >${pagenum}</b>
			</c:if>
		</c:forEach>

		<c:if test="${page.currentPageNum!=page.endPage}">
			<a href="${pageContext.request.contextPath}/${page.url}?num=${page.nextPageNum}&pages=${page.pageSize}&id=${order.id}&receiverName=${receiverName}&paystatus=${paystatus}">下一页</a>
			<a href="${pageContext.request.contextPath}/${page.url}?num=${page.totalPageNum}&pages=${page.pageSize}&id=${order.id}&receiverName=${receiverName}&paystatus=${paystatus}">末页</a>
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
						+ pagenum+"&pages="+pages+"&id=${order.id}&receiverName=${receiverName}&paystatus=${paystatus}";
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
				window.location.href = "${pageContext.request.contextPath}/${page.url}?num=1&pages="+pages+"&id=${order.id}&receiverName=${receiverName}&paystatus=${paystatus}";
			}
		</script>
	</div>
	<%--分页显示的结束--%>
</body>
</HTML>