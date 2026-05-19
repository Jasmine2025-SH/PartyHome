package com.systop.party4.http;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;

import com.systop.party4.utils.ToastUtils;
import com.systop.party4.view.MyProgressDialog;

import org.json.JSONObject;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;



/**
 * @author gqf
 * @description 公共网络请求回调（基于原生 OkHttp）
 */
public abstract class MyStringCallback implements Callback {
    
    private static final String TAG = "MyStringCallback";
    
    private Activity activity;
    private MyProgressDialog myProgressDialog;
    private boolean isShowLoading;

    public MyStringCallback(Activity activity) {
        this(activity, true);
    }

    public MyStringCallback(Activity activity, boolean isShowLoading) {
        this.activity = activity;
        this.isShowLoading = isShowLoading;
        if (isShowLoading && activity != null && activity.getWindow() != null) {
            myProgressDialog = new MyProgressDialog(activity);
            myProgressDialog.show();
        }
    }

    @Override
    public void onFailure(Call call, IOException e) {
        dismissDialog();
        Log.e(TAG, "===网络请求失败--", e);
        if (activity != null) {
            activity.runOnUiThread(() -> onError(e.getMessage()));
        }
    }

    @Override
    public void onResponse(Call call, Response response) throws IOException {
        dismissDialog();
        
        String responseBody = "";
        if (response.body() != null) {
            responseBody = response.body().string();
        }
        
        final String finalResponseBody = responseBody;
        
        if (activity != null) {
            activity.runOnUiThread(() -> {
                Log.d(TAG, activity.getLocalClassName() + " 响应数据: " + finalResponseBody);
                
                if (TextUtils.isEmpty(finalResponseBody)) {
                    ToastUtils.getInstance(activity).showMessage("返回信息为空");
                } else {
                    try {
                        JSONObject o = new JSONObject(finalResponseBody);
                        int status = o.getInt("status");
                        String msg = "";
                        if (!o.isNull("msg")) {
                            msg = o.getString("msg");
                        }
                        if (status == 200) {
                            onSuccess(finalResponseBody);
                        } else {
                            onOther(finalResponseBody, status, msg);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        onError(e.getMessage());
                        ToastUtils.getInstance(activity).showMessage("解析异常！");
                    }
                }
            });
        }
    }

    /**
     * 请求成功回调（子类必须实现）
     */
    public abstract void onSuccess(String response);

    /**
     * 请求返回非200状态时的回调
     */
    public void onOther(String response, int status, String message) {
        ToastUtils.getInstance(activity).showMessage(message);
    }

    /**
     * 请求失败回调
     */
    public void onError(String error) {
        ToastUtils.getInstance(activity).showMessage(error);
    }

    /**
     * 关闭加载动画
     */
    public void dismissDialog() {
        if (myProgressDialog != null && isShowLoading) {
            myProgressDialog.dismiss();
        }
    }
}
