package com.systop.party4.http;

/**
 * @创建者 gqf
 * @创建时间 2019/9/26
 * @描述 ${}
 */
public class ComUrl {
//    public static String BASE_URL = "http://10.13.183.173:8080/";
    public static String BASE_URL = "http://192.168.1.102:8080/";
    public static String ComUrl = "http://www.hbrcdw.cn/";
    public static String COMIMG = BASE_URL+"banner_imgs/";

    public static String SEND_CODE = BASE_URL + "sms/getCode";//发送验证码
    public static String VERIFY_CODE = BASE_URL + "sms/verifyCode"; //检查验证码
    public static String REGISTER = BASE_URL + "api/register";//用户注册
    public static String LOGIN_ACOUNT = BASE_URL + "api/login";//登录接口

    public static String GRZX = BASE_URL + "api/grzx";//个人中心
    public static String LOGIN_OUT = BASE_URL + "api/loginOut";//退出
    public static String DJHD = BASE_URL + "api/djhd";//党建活动
    public static String INDEX = BASE_URL + "api/index";//首页
    public static String ARTICLE = BASE_URL + "api/catalogArticle";//首页-文章列表
    public static String ARTICLE_DETAIL = BASE_URL + "api/article";//首页-文章详情
}
