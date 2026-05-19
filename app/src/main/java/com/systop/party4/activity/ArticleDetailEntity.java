package com.systop.party4.activity;

/**
 * @创建者 gqf
 * @创建时间 2020/7/24
 * @描述 ${}
 */
public class ArticleDetailEntity {
    private String status;
    private DataBean data;
    private String msg;

    public String getStatus() {
        return status;
    }

    public DataBean getData() {
        return data;
    }

    public String getMsg() {
        return msg;
    }

    public static class DataBean {
        private String url;
        private String zcsj;
        private String zdsj;
        //修改心得
        private String xdwzzt;
        private String sfxs;
        private String xdwznr;
        private String xdwzbt;

        public String getXdwzzt() {
            return xdwzzt;
        }

        public String getSfxs() {
            return sfxs;
        }

        public String getXdwznr() {
            return xdwznr;
        }

        public String getXdwzbt() {
            return xdwzbt;
        }

        public String getZcsj() {
            return zcsj;
        }

        public String getZdsj() {
            return zdsj;
        }

        public String getUrl() {
            return url;
        }
    }

}
