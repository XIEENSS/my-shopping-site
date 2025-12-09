package com.example.web_yl241.bean;

import java.util.List;

public class Page {
    // 基本属性
    /** 当前页数，由用户指定 */
    private int currentPageNum;
    /** 每页显示的条数，可以由用户指定每页显示多少 */
    private int pageSize = 10;
    /** 总记录条数，数据库查出来的 */
    private int totalRecords;
    /** 总页数，计算出来的 */
    private int totalPageNum;
    /** 每页开始记录的索引，计算出来的 （当前页-1）*（每页数量）=起始值 */
    private int startIndex;
    /** 上一页 */
    private int prePageNum;
    /** 下一页 */
    private int nextPageNum;
    /** 已经分好页的结果集,存放我们查出来的结果集 */
    private List list;

    /**
     * 扩展属性 一共每页显示9个页码按钮
     */
    /** 开始页码 */
    private int startPage;
    /** 结束页码 */
    private int endPage;

    /** 完善属性，存放分页按钮链接网页 */
    private String url;

    public int getCurrentPageNum() {
        return currentPageNum;
    }

    public void setCurrentPageNum(int currentPageNum) {
        this.currentPageNum = currentPageNum;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public int getTotalRecords() {
        return totalRecords;
    }

    public void setTotalRecords(int totalRecords) {
        this.totalRecords = totalRecords;
    }

    public int getTotalPageNum() {
        return totalPageNum;
    }

    public void setTotalPageNum(int totalPageNum) {
        this.totalPageNum = totalPageNum;
    }

    public int getStartIndex() {
        return startIndex;
    }

    public void setStartIndex(int startIndex) {
        this.startIndex = startIndex;
    }

    public int getPrePageNum() {
        prePageNum = currentPageNum - 1;
        if (prePageNum < 1) {
            prePageNum = 1;
        }
        return prePageNum;
    }

    public void setPrePageNum(int prePageNum) {
        this.prePageNum = prePageNum;
    }

    public int getNextPageNum() {
        nextPageNum = currentPageNum + 1;
        if (nextPageNum > totalPageNum) {
            nextPageNum = totalPageNum;
        }
        return nextPageNum;
    }

    public void setNextPageNum(int nextPageNum) {
        this.nextPageNum = nextPageNum;
    }

    public List getList() {
        return list;
    }

    public void setList(List list) {
        this.list = list;
    }

    public int getStartPage() {
        return startPage;
    }

    public void setStartPage(int startPage) {
        this.startPage = startPage;
    }

    public int getEndPage() {
        return endPage;
    }

    public void setEndPage(int endPage) {
        this.endPage = endPage;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Page() {
        super();
    }

    /**
     * 要想使用该分页，必须给两个参数。一个是要看哪一页，另一个是总记录条数
     * 如果要指定每页记录数，还应给出每页记录数
     * @return
     */

    public Page(int currentPageNum, int pageSize, int totalRecords) {
        super();
        this.currentPageNum = currentPageNum;
        this.pageSize = pageSize;
        this.totalRecords = totalRecords;

        // 计算查询记录的开始索引
        startIndex = (currentPageNum - 1) * pageSize;
        // 计算总页数
        totalPageNum = totalRecords % pageSize == 0 ? (totalRecords / pageSize) : (totalRecords / pageSize + 1);

        // 显示的页码
        // 开始页码
        startPage = currentPageNum - 4;
        // 结束页码
        endPage = currentPageNum + 4;
        // 看看总页数够不够9页
        if (totalPageNum > 9) {
            // 超过了9页
            if (startPage < 1) {
                startPage = 1;
                endPage = startPage + 8;
            }
            if (endPage > totalPageNum) {
                endPage = totalPageNum;
                startPage = endPage - 8;
            }
        } else {
            // 不够9页
            startPage = 1;
            endPage = totalPageNum;
        }
    }
}
