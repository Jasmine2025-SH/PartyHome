package com.systop.party4.entity;

import java.io.Serializable;
import java.util.List;

/**
 * @创建者 gqf
 * @创建时间 2020/7/21
 * @描述 ${}
 */
public class HomeEntity implements Serializable {

    /**
     * msg : 请求成功
     * data : {"lmList":[{"name":"政策文件","id":6},{"name":"活动证管理","id":12},{"name":"服务指南","id":16},{"name":"风采展示","id":21},{"name":"党员学习之友","id":27},{"name":"网上公示","id":22},{"name":"党建动态","id":17},{"name":"新闻动态","id":36},{"name":"最新","id":40}],"jdwzList":[{"focusPic":"/hbrc/image/20200710/20200710170828_561.jpg","id":851,"title":"测试文字","pubDate":1594310400000},{"focusPic":"D:\\hbrc\\articalimg\\202002040928521.jpg","id":825,"title":"战\u201c疫\u201d进行时 我是中共党员我承诺","pubDate":1580745600000},{"focusPic":null,"id":826,"title":"人民日报和音：正是共担风雨时","pubDate":1580745600000}],"wzList":[{"data":[{"name":"关于2020年度\u201c七一\u201d表彰活动的通知","id":256},{"name":"系统升级通知","id":254},{"name":"不急事项延后办、紧急事项预约办！省人才交流服务中心发布倡议书","id":253},{"name":"关于在肺炎疫情防控工作中充分发挥基层党组织战斗堡垒作用和党员先锋模范作用的倡议书","id":252}],"lnmc":"最新通知"},{"data":[{"focusPic":null,"id":828,"title":"习近平主持召开中央全面深化改革委员会第十二次会议","pubDate":"2020-02-14"},{"focusPic":null,"id":826,"title":"人民日报和音：正是共担风雨时","pubDate":"2020-02-04"},{"focusPic":null,"id":830,"title":"习近平：在中央政治局常委会会议研究应对新型冠状病毒肺炎疫情工作时的讲话","pubDate":"2020-02-03"},{"focusPic":null,"id":763,"title":"\u201c冀才杯\u201d河北省第九届流动党员运动会举行","pubDate":"2018-05-14"}],"lnmc":"党建活动"},{"data":[{"focusPic":null,"id":841,"title":"习近平给袁隆平、钟南山、叶培建等25位科技工作者代表的回信","pubDate":"2020-05-29"},{"focusPic":null,"id":842,"title":"习近平\u201c2020两会时间\u201d不寻常","pubDate":"2020-05-29"},{"focusPic":null,"id":839,"title":"习近平出席解放军和武警部队代表团全体会议","pubDate":"2020-05-27"},{"focusPic":null,"id":840,"title":"两会内外，习近平这样谈全面依法治国","pubDate":"2020-05-27"}],"lnmc":"新闻动态"},{"data":[{"focusPic":null,"id":707,"title":"【两学一做】中国共产党党内监督条例（全文）","pubDate":"2017-11-27"},{"focusPic":null,"id":708,"title":"【两学一做】中共中央印发《县以上党和国家机关党员领导干部民主生活会若干规定》","pubDate":"2017-11-27"},{"focusPic":null,"id":710,"title":"【两学一做】习近平：决胜全面建成小康社会 夺取新时代中国特色社会主义伟大胜利","pubDate":"2017-11-27"},{"focusPic":null,"id":711,"title":"【两学一做】中国共产党廉洁自律准则","pubDate":"2017-11-27"}],"lnmc":"两学一做"},{"data":[{"focusPic":null,"id":814,"title":"2019年转正名单","pubDate":"2020-01-02"},{"focusPic":null,"id":802,"title":"关于2019年慰问生活困难党员的公示","pubDate":"2019-01-25"},{"focusPic":null,"id":801,"title":"2018年转正名单","pubDate":"2019-01-24"},{"focusPic":null,"id":748,"title":"2017年第四批转正人员名单","pubDate":"2018-03-09"}],"lnmc":"网上公示"},{"data":[{"focusPic":null,"id":722,"title":"【十九大】习近平：决胜全面建成小康社会 夺取新时代中国特色社会主义伟大胜利\u2014\u2014在中国共产党第十九次全国代表大会上的报告","pubDate":"2017-10-27"},{"focusPic":null,"id":723,"title":"【十九大】中国共产党第十九届中央委员会候补委员名单","pubDate":"2017-10-24"},{"focusPic":null,"id":724,"title":"【十九大】中国共产党第十九次全国代表大会关于《中国共产党章程（修正案）》的决议","pubDate":"2017-10-24"},{"focusPic":null,"id":725,"title":"【十九大】中国共产党第十九次全国代表大会关于十八届中央纪律检查委员会工作报告的决议","pubDate":"2017-10-24"}],"lnmc":"十九大汇编"},{"data":[{"focusPic":null,"id":786,"title":"庆祝改革开放40周年大会心得体会评优结果","pubDate":"2019-01-10"},{"focusPic":null,"id":787,"title":"不忘初心，砥砺前行(曹彦鹏)","pubDate":"2019-01-10"},{"focusPic":null,"id":788,"title":"《我们一起走过致敬改革开放40周年》(范锦地)","pubDate":"2019-01-10"},{"focusPic":null,"id":789,"title":"我和我的祖国(葛川蕾)","pubDate":"2019-01-10"}],"lnmc":"党员文摘"}]}
     * status : 200
     */

    private String msg;
    private DataBeanX data;
    private String status;

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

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

    public static class DataBeanX implements Serializable {
        private List<LmListBean> lmList;
        private List<JdwzListBean> jdwzList;
        private List<WzListBean> wzList;

        public List<LmListBean> getLmList() {
            return lmList;
        }

        public void setLmList(List<LmListBean> lmList) {
            this.lmList = lmList;
        }

        public List<JdwzListBean> getJdwzList() {
            return jdwzList;
        }

        public void setJdwzList(List<JdwzListBean> jdwzList) {
            this.jdwzList = jdwzList;
        }

        public List<WzListBean> getWzList() {
            return wzList;
        }

        public void setWzList(List<WzListBean> wzList) {
            this.wzList = wzList;
        }

        public static class LmListBean implements Serializable {
            /**
             * name : 政策文件
             * id : 6
             */

            private String name;
            private String id;

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getId() {
                return id;
            }
        }

        public static class JdwzListBean implements Serializable {
            /**
             * focusPic : /hbrc/image/20200710/20200710170828_561.jpg
             * id : 851
             * title : 测试文字
             * pubDate : 1594310400000
             */

            private String focusPic;
            private String id;
            private String title;
            private String pubDate;
            private String lx;

            public String getLx() {
                return lx;
            }

            public String getFocusPic() {
                return focusPic;
            }

            public String getId() {
                return id;
            }


            public String getTitle() {
                return title;
            }


            public String getPubDate() {
                return pubDate;
            }

        }

        public static class WzListBean implements Serializable {
            /**
             * data : [{"name":"关于2020年度\u201c七一\u201d表彰活动的通知","id":256},{"name":"系统升级通知","id":254},{"name":"不急事项延后办、紧急事项预约办！省人才交流服务中心发布倡议书","id":253},{"name":"关于在肺炎疫情防控工作中充分发挥基层党组织战斗堡垒作用和党员先锋模范作用的倡议书","id":252}]
             * lnmc : 最新通知
             */

            private String lnmc;
            private List<DataBean> data;

            public String getLnmc() {
                return lnmc;
            }

            public void setLnmc(String lnmc) {
                this.lnmc = lnmc;
            }

            public List<DataBean> getData() {
                return data;
            }

            public void setData(List<DataBean> data) {
                this.data = data;
            }

            public static class DataBean implements Serializable {


                private String focusPic;
                private String id;
                private String title;
                private String lx;
                private String pubDate;

                public String getLx() {
                    return lx;
                }

                public String getFocusPic() {
                    return focusPic;
                }

                public String getId() {
                    return id;
                }

                public String getTitle() {
                    return title;
                }

                public String getPubDate() {
                    return pubDate;
                }
            }
        }
    }
}
