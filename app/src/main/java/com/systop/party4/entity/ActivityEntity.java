package com.systop.party4.entity;

import java.util.List;

/**
 * @创建者 gqf
 * @创建时间 2020/7/23
 * @描述 ${}
 */
public class ActivityEntity {

    /**
     * data : {"startIndex":0,"pageSize":10,"data":[{"ybmrs":4,"hdsj":"2020-07-13","zdrs":12,"hdjs":"fdsafd","nd":"2020","name":"65ytrgs","anzt":"1","id":70,"hddd":"ghfs"},{"ybmrs":0,"hdsj":"2020-07-09","zdrs":null,"hdjs":"感受感受","nd":"2020","name":"股份第三个","anzt":"1","id":67,"hddd":"鬼斧神工"},{"ybmrs":0,"hdsj":"2020-07-09","zdrs":null,"hdjs":"鬼斧神工","nd":"2020","name":"ghfs各方","anzt":"1","id":66,"hddd":"发高大上"},{"ybmrs":0,"hdsj":"2020-07-09","zdrs":null,"hdjs":"gtrfgfs","nd":"2020","name":"111432","anzt":"1","id":65,"hddd":"43432"},{"ybmrs":0,"hdsj":"2020-07-09","zdrs":null,"hdjs":"fdasfds","nd":"2020","name":"fdafd","anzt":"1","id":69,"hddd":"fdasf"},{"ybmrs":85,"hdsj":"2020-06-13","zdrs":null,"hdjs":"学习党章","nd":"2020","name":"2020年第二季度首次党课","anzt":"1","id":59,"hddd":"4楼会议室"},{"ybmrs":228,"hdsj":"2019-12-28","zdrs":null,"hdjs":"","nd":"2019","name":"2019年北京地区党课","anzt":"1","id":57,"hddd":"北京"},{"ybmrs":108,"hdsj":"2019-11-30","zdrs":null,"hdjs":"学习宣传贯彻第十九届四中全会会议精神培训班","nd":"2019","name":"2019年第四季度第二次党课","anzt":"1","id":58,"hddd":"石家庄邮电职业技术学院"},{"ybmrs":349,"hdsj":"2019-11-16","zdrs":null,"hdjs":"","nd":"2019","name":"2019年第四季度党课","anzt":"1","id":56,"hddd":"石家庄邮电职业技术学院"},{"ybmrs":264,"hdsj":"2019-08-25","zdrs":null,"hdjs":"创业经验分享，短视频拍摄制作技巧","nd":"2019","name":"2019年第三季度第二次党课","anzt":"1","id":55,"hddd":"大厦4楼会议室"}],"rows":60,"pageNumber":1,"totalpage":0,"startPage":0,"endPage":0,"hasPreviousPage":false,"pageNo":1,"hasNextPage":true,"orderStr":"","pages":6}
     * status : 200
     */

    private DataBeanX data;
    private String status;

    public DataBeanX getData() {
        return data;
    }

    public void setData(DataBeanX data) {
        this.data = data;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public static class DataBeanX {
        /**
         * startIndex : 0
         * pageSize : 10
         * data : [{"ybmrs":4,"hdsj":"2020-07-13","zdrs":12,"hdjs":"fdsafd","nd":"2020","name":"65ytrgs","anzt":"1","id":70,"hddd":"ghfs"},{"ybmrs":0,"hdsj":"2020-07-09","zdrs":null,"hdjs":"感受感受","nd":"2020","name":"股份第三个","anzt":"1","id":67,"hddd":"鬼斧神工"},{"ybmrs":0,"hdsj":"2020-07-09","zdrs":null,"hdjs":"鬼斧神工","nd":"2020","name":"ghfs各方","anzt":"1","id":66,"hddd":"发高大上"},{"ybmrs":0,"hdsj":"2020-07-09","zdrs":null,"hdjs":"gtrfgfs","nd":"2020","name":"111432","anzt":"1","id":65,"hddd":"43432"},{"ybmrs":0,"hdsj":"2020-07-09","zdrs":null,"hdjs":"fdasfds","nd":"2020","name":"fdafd","anzt":"1","id":69,"hddd":"fdasf"},{"ybmrs":85,"hdsj":"2020-06-13","zdrs":null,"hdjs":"学习党章","nd":"2020","name":"2020年第二季度首次党课","anzt":"1","id":59,"hddd":"4楼会议室"},{"ybmrs":228,"hdsj":"2019-12-28","zdrs":null,"hdjs":"","nd":"2019","name":"2019年北京地区党课","anzt":"1","id":57,"hddd":"北京"},{"ybmrs":108,"hdsj":"2019-11-30","zdrs":null,"hdjs":"学习宣传贯彻第十九届四中全会会议精神培训班","nd":"2019","name":"2019年第四季度第二次党课","anzt":"1","id":58,"hddd":"石家庄邮电职业技术学院"},{"ybmrs":349,"hdsj":"2019-11-16","zdrs":null,"hdjs":"","nd":"2019","name":"2019年第四季度党课","anzt":"1","id":56,"hddd":"石家庄邮电职业技术学院"},{"ybmrs":264,"hdsj":"2019-08-25","zdrs":null,"hdjs":"创业经验分享，短视频拍摄制作技巧","nd":"2019","name":"2019年第三季度第二次党课","anzt":"1","id":55,"hddd":"大厦4楼会议室"}]
         * rows : 60
         * pageNumber : 1
         * totalpage : 0
         * startPage : 0
         * endPage : 0
         * hasPreviousPage : false
         * pageNo : 1
         * hasNextPage : true
         * orderStr :
         * pages : 6
         */

        private int startIndex;
        private int pageSize;
        private int rows;
        private int pageNumber;
        private int totalpage;
        private int startPage;
        private int endPage;
        private boolean hasPreviousPage;
        private int pageNo;
        private boolean hasNextPage;
        private String orderStr;
        private int pages;
        private List<DataBean> data;

        public int getStartIndex() {
            return startIndex;
        }

        public void setStartIndex(int startIndex) {
            this.startIndex = startIndex;
        }

        public int getPageSize() {
            return pageSize;
        }

        public void setPageSize(int pageSize) {
            this.pageSize = pageSize;
        }

        public int getRows() {
            return rows;
        }

        public void setRows(int rows) {
            this.rows = rows;
        }

        public int getPageNumber() {
            return pageNumber;
        }

        public void setPageNumber(int pageNumber) {
            this.pageNumber = pageNumber;
        }

        public int getTotalpage() {
            return totalpage;
        }

        public void setTotalpage(int totalpage) {
            this.totalpage = totalpage;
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

        public boolean isHasPreviousPage() {
            return hasPreviousPage;
        }

        public void setHasPreviousPage(boolean hasPreviousPage) {
            this.hasPreviousPage = hasPreviousPage;
        }

        public int getPageNo() {
            return pageNo;
        }

        public void setPageNo(int pageNo) {
            this.pageNo = pageNo;
        }

        public boolean isHasNextPage() {
            return hasNextPage;
        }

        public void setHasNextPage(boolean hasNextPage) {
            this.hasNextPage = hasNextPage;
        }

        public String getOrderStr() {
            return orderStr;
        }

        public void setOrderStr(String orderStr) {
            this.orderStr = orderStr;
        }

        public int getPages() {
            return pages;
        }

        public void setPages(int pages) {
            this.pages = pages;
        }

        public List<DataBean> getData() {
            return data;
        }

        public void setData(List<DataBean> data) {
            this.data = data;
        }

        public static class DataBean {
            /**
             * ybmrs : 4
             * hdsj : 2020-07-13
             * zdrs : 12
             * hdjs : fdsafd
             * nd : 2020
             * name : 65ytrgs
             * anzt : 1
             * id : 70
             * hddd : ghfs
             */

            private int ybmrs;
            private String hdsj;
            private int zdrs;
            private String hdjs;
            private String nd;
            private String name;
            private String anzt;
            private String id;
            private String hddd;

            public int getYbmrs() {
                return ybmrs;
            }

            public void setYbmrs(int ybmrs) {
                this.ybmrs = ybmrs;
            }

            public String getHdsj() {
                return hdsj;
            }

            public void setHdsj(String hdsj) {
                this.hdsj = hdsj;
            }

            public int getZdrs() {
                return zdrs;
            }

            public void setZdrs(int zdrs) {
                this.zdrs = zdrs;
            }

            public String getHdjs() {
                return hdjs;
            }

            public void setHdjs(String hdjs) {
                this.hdjs = hdjs;
            }

            public String getNd() {
                return nd;
            }

            public void setNd(String nd) {
                this.nd = nd;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getAnzt() {
                return anzt;
            }

            public void setAnzt(String anzt) {
                this.anzt = anzt;
            }

            public String getId() {
                return id;
            }

            public void setId(String id) {
                this.id = id;
            }

            public String getHddd() {
                return hddd;
            }

            public void setHddd(String hddd) {
                this.hddd = hddd;
            }
        }
    }
}
