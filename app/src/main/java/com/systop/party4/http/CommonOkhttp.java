package com.systop.party4.http;

import android.text.TextUtils;
import android.util.Log;

import com.google.gson.Gson;

import java.util.Map;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;


/**
 * @author gengqiufang
 * @describtion 公共网络请求
 * @created at 2019/1/9
 */
public class CommonOkhttp {

    private static final String TAG = "CommonOkhttp";
    private static final OkHttpClient client = new OkHttpClient();
    private static final MediaType FORM_CONTENT_TYPE = MediaType.parse("application/x-www-form-urlencoded;charset=utf-8");

    public CommonOkhttp() {
    }

    public void execute(String url, Map<String, String> map, MyStringCallback callback) {
        FormBody.Builder builder = new FormBody.Builder();
        Log.i(TAG, "==网址: " + url);
        
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (TextUtils.isEmpty(entry.getKey())) {
                Log.i(TAG, "存在入参名为空");
            } else if (TextUtils.isEmpty(entry.getValue())) {
                Log.i(TAG, "存在入参值为空");
                builder.add(entry.getKey(), "");
            } else {
                builder.add(entry.getKey(), entry.getValue());
            }
        }
        
        Log.i(TAG, "==入参: " + new Gson().toJson(map));
        
        RequestBody requestBody = builder.build();
        Request request = new Request.Builder()
                .url(url)
                .post(requestBody)
                .build();
        
        client.newCall(request).enqueue(callback);
    }

    public void execute8(String url, Map<String, String> map, MyStringCallback callback) {
        StringBuilder str = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (TextUtils.isEmpty(entry.getKey())) {
                Log.i(TAG, "存在入参名为空");
            } else if (TextUtils.isEmpty(entry.getValue())) {
                Log.i(TAG, "存在入参值为空");
                str.append(entry.getKey()).append("=").append("").append("&");
            } else {
                str.append(entry.getKey()).append("=").append(entry.getValue()).append("&");
            }
        }
        if (str.length() > 0) {
            str = new StringBuilder(str.substring(0, str.length() - 1));
        }
        
        Log.i(TAG, "==网址: " + url);
        Log.i(TAG, "==入参: " + str.toString().replace("&", "\n"));
        
        RequestBody requestBody = RequestBody.create(str.toString(), FORM_CONTENT_TYPE);
        Request request = new Request.Builder()
                .url(url)
                .post(requestBody)
                .build();
        
        client.newCall(request).enqueue(callback);
    }
}
