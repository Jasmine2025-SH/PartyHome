package com.systop.party4.http;
import okhttp3.*;

import com.systop.party4.http.ComUrl;

import android.content.Context;
import java.util.Map;

import com.systop.party4.utils.GeneralTools;
import com.systop.party4.http.ComUrl;



public class ApiClient {

    private static final OkHttpClient client = new OkHttpClient();

    // 1. 发送验证码
    public static void sendCode(String phone, Callback callback) {
        RequestBody body = new FormBody.Builder()
                .add("phone", phone)
                .build();

        Request request = new Request.Builder()
                .url(ComUrl.SEND_CODE)
                .post(body)
                .build();

        client.newCall(request).enqueue(callback);
    }

    // 2. 校验验证码
    public static void verifyCode(String phone, String code, Callback callback) {
        RequestBody body = new FormBody.Builder()
                .add("phone", phone)
                .add("code", code)
                .build();

        Request request = new Request.Builder()
                .url(ComUrl.VERIFY_CODE)
                .post(body)
                .build();

        client.newCall(request).enqueue(callback);
    }


    // 3. 登录接口（仿照验证码接口风格实现）
    public static void login(Context context, String phone, String password, Callback callback) {
        // 构建请求参数
        FormBody.Builder bodyBuilder = new FormBody.Builder()
                .add("client", GeneralTools.getDeviceId(context))
                .add("phone", phone)
                .add("password", password);

        RequestBody body = bodyBuilder.build();

        // 构建请求
        Request request = new Request.Builder()
                .url(ComUrl.LOGIN_ACOUNT)
                .post(body)
                .build();

        // 异步执行请求
        client.newCall(request).enqueue(callback);
    }

    // 重载方法：支持传入自定义参数Map（兼容原CommonOkhttp的参数格式）
    public static void login(Map<String, String> params, Callback callback) {
        FormBody.Builder bodyBuilder = new FormBody.Builder();
        // 遍历参数构建请求体
        for (Map.Entry<String, String> entry : params.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue() == null ? "" : entry.getValue();
            bodyBuilder.add(key, value);
        }

        RequestBody body = bodyBuilder.build();

        Request request = new Request.Builder()
                .url(ComUrl.LOGIN_ACOUNT)
                .post(body)
                .build();

        client.newCall(request).enqueue(callback);
    }


}