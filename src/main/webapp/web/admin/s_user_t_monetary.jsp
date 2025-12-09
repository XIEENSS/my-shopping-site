<%--
  Created by IntelliJ IDEA.
  User: Administrator
  Date: 2023/12/18
  Time: 17:03
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
    <link href="${pageContext.request.contextPath }/web/admin/assets/css/Style.css" rel="stylesheet" type="text/css" />
    <script language="javascript"
            src="${pageContext.request.contextPath }/web/admin/assets/js/public.js"></script>
    <!-- 1引入 ECharts 文件 -->
    <script src="${pageContext.request.contextPath }/web/admin/assets/js/echarts.min.js"></script>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>会员消费总额</title>
</head>
<body>
<!-- 2为ECharts准备一个具备大小（宽高）的Dom -->
<div id="main" style="width: 600px;height:400px;margin:auto"></div>
<script type="text/javascript">
    // 基于准备好的dom，初始化echarts实例
    var myChart = echarts.init(document.getElementById('main'));

    // 指定图表的配置项和数据
    var option = {
        title: {
            text: '会员消费额'
        },
        tooltip: {},
        legend: {
            data:['金额']
        },
        xAxis: {
            data: [ ${xAxis} ]
        },
        yAxis: {},
        series: [{
            name: '消费总金额',
            type: 'bar',
            data: [${yAxis}]
        }]
    };

    // 使用刚指定的配置项和数据显示图表。
    myChart.setOption(option);
</script>
</body>
</html>