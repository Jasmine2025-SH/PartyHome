package com.systop.party4.entity;

import java.util.ArrayList;

/**
 * @创建者 gqf
 * @创建时间 2020/7/24
 * @描述 ${}
 */
public class PersonEntity {
    private String status;
    private DataBean data;

    public String getStatus() {
        return status;
    }

    public DataBean getData() {
        return data;
    }

    public static class DataBean {
        private String sjh;
        private String sfzh;
        private String name;
        private String id;
        private String sfsm;
        private String jfrq;

        public String getJfrq() {
            return jfrq;
        }

        //个人信息
        private String csrq;
        private String sfz;
        private String zbmc;
        private String jsxh;
        private String dzyj;
        private String xb;
        private String mz;
        private String dabh;
        private String dylx;
        private String zzsj;
        private String xl;
        private String byxx;
        private String rdsj;
        private KnxxDateBean knxxDate;//党员困难信息，如果党员有困难记录才会返回
        private ArrayList<BzcfDateBean> bzcfDate;//表彰处分信息，如果党员有相关记录才会返回

        public KnxxDateBean getKnxxDate() {
            return knxxDate;
        }

        public ArrayList<BzcfDateBean> getBzcfDate() {
            return bzcfDate;
        }

        public static class KnxxDateBean {
            private String knyy;
            private String bfzc;
            private String djsj;

            public String getKnyy() {
                return knyy;
            }

            public String getBfzc() {
                return bfzc;
            }

            public String getDjsj() {
                return djsj;
            }
        }

        public static class BzcfDateBean {
            private String jlsj;
            private String jlnr;
            private String jllx;
            private String jljb;

            public String getJlsj() {
                return jlsj;
            }

            public String getJlnr() {
                return jlnr;
            }

            public String getJllx() {
                return jllx;
            }

            public String getJljb() {
                return jljb;
            }
        }

        public String getSfsm() {
            return sfsm;
        }

        public String getSjh() {
            return sjh;
        }

        public String getSfzh() {
            return sfzh;
        }

        public String getName() {
            return name;
        }

        public String getId() {
            return id;
        }

        public String getCsrq() {
            return csrq;
        }

        public String getSfz() {
            return sfz;
        }

        public String getZbmc() {
            return zbmc;
        }

        public String getJsxh() {
            return jsxh;
        }

        public String getDzyj() {
            return dzyj;
        }

        public String getXb() {
            return xb;
        }

        public String getMz() {
            return mz;
        }

        public String getDabh() {
            return dabh;
        }

        public String getDylx() {
            return dylx;
        }

        public String getZzsj() {
            return zzsj;
        }

        public String getXl() {
            return xl;
        }

        public String getByxx() {
            return byxx;
        }

        public String getRdsj() {
            return rdsj;
        }
    }

}
