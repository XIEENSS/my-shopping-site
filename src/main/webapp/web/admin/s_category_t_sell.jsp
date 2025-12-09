<%--
  Created by IntelliJ IDEA.
  User: Administrator
  Date: 2023/12/18
  Time: 16:36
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
    <title>产品类别销售情况</title>
</head>
<body>
<!-- 2为ECharts准备一个具备大小（宽高）的Dom -->
<div id="main" style="width: 600px; height: 400px; margin: auto"></div>
<script type="text/javascript">
    // 基于准备好的dom，初始化echarts实例
    var myChart = echarts.init(document.getElementById('main'));

    // 指定图表的配置项和数据

    var option = option = {
        title: {
            text: '产品类别销售情况',
            subtext: '',
            left: 'center'
        },
        tooltip: {
            trigger: 'item',
            formatter: '{a} <br/>{b} : {c} ({d}%)'
        },
        legend: {
            orient: 'vertical',
            left: 'left',
            data: [${xAxis}]
        },
        series: [
            {
                name: '产品类别',
                type: 'pie',
                radius: '55%',
                center: ['50%', '60%'],
                data: [
                    ${yAxis}
                ],
                emphasis: {
                    itemStyle: {
                        shadowBlur: 10,
                        shadowOffsetX: 0,
                        shadowColor: 'rgba(0, 0, 0, 0.5)'
                    }
                }
            }
        ]
    };


    // 使用刚指定的配置项和数据显示图表。
    myChart.setOption(option);
</script>
</body>
</html>
