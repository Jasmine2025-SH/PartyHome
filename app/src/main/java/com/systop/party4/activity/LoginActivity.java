package com.systop.party4.activity;

import com.systop.party4.utils.GeneralTools;
import com.systop.party4.entity.LoginEntity;
import com.systop.party4.utils.SPUtils;
import com.systop.party4.utils.StaticDateUtils;
import com.systop.party4.http.ApiClient;

import com.google.gson.Gson;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.EditText;
import android.widget.Toast;
import android.content.Intent;
import android.content.SharedPreferences;


import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.systop.party4.R;

import java.io.IOException;
import androidx.annotation.NonNull;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

import java.util.HashMap;
import android.text.TextUtils;


public class LoginActivity extends AppCompatActivity {
    EditText loginEdtPhone;
    EditText loginEdtPsw;
    Button btn_login;
    TextView loginTvForgetPsw;
    TextView loginTvRegister;
    private Gson gson = new Gson();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_login);

        loginEdtPhone = findViewById(R.id.login_edt_phone);
        loginEdtPsw = findViewById(R.id.login_edt_psw);
        btn_login = findViewById(R.id.btn_login);
        loginTvForgetPsw = findViewById(R.id.login_tv_forget_psw);
        loginTvRegister = findViewById(R.id.login_tv_register);

        btn_login.setOnClickListener(v->{

            String phone = loginEdtPhone.getText().toString().trim();
            String pwd = loginEdtPsw.getText().toString().trim();


            if (phone.isEmpty()) {
                showMessage(loginEdtPhone.getHint().toString());
                return;
            }
            if (phone.length() != 11) {
                showMessage(getString(R.string.phone_error));
                return;
            }
            if (pwd.isEmpty()) {
                showMessage(loginEdtPsw.getHint().toString());
                return;
            }

            okhttpLogin();

        });

        loginTvForgetPsw.setOnClickListener(v->{

        });

        loginTvRegister.setOnClickListener(v->{
            startActivity(new Intent(this, RegisterActivity.class));
        });
    }

    private void showMessage(String msg){
        Toast.makeText(LoginActivity.this,msg,Toast.LENGTH_SHORT).show();
    }



    private void okhttpLogin() {
        // 方式1：直接传参调用（推荐，更简洁）
        ApiClient.login(this,
                loginEdtPhone.getText().toString().trim(),
                loginEdtPsw.getText().toString().trim(),
                new Callback() {
                    @Override
                    public void onFailure(Call call, IOException e) {
                        // 主线程处理失败逻辑
                        runOnUiThread(() -> {
                            showMessage("网络请求失败：" + e.getMessage());
                        });
                    }

                    @Override
                    public void onResponse(Call call, Response response) throws IOException {
                        String responseStr = null;
                        int responseCode = response.code();
                        
                        try {
                            if (response.isSuccessful() && response.body() != null) {
                                responseStr = response.body().string();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            runOnUiThread(() -> showMessage("读取响应失败：" + e.getMessage()));
                            return;
                        }

                        final String finalResponseStr = responseStr;
                        final int finalResponseCode = responseCode;
                        
                        runOnUiThread(() -> {
                            try {
                                if (finalResponseStr == null) {
                                    showMessage("登录失败：" + finalResponseCode);
                                    return;
                                }
                                
                                if (TextUtils.isEmpty(finalResponseStr)) {
                                    showMessage("返回信息为空");
                                    return;
                                }
                                
                                android.util.Log.d("LoginResponse", "服务器返回: " + finalResponseStr);
                                
                                LoginEntity entity = gson.fromJson(finalResponseStr, LoginEntity.class);
                                
                                if (entity != null && !TextUtils.isEmpty(entity.getAccess_token())) {
                                    showMessage(entity.getMsg());
                                    SPUtils.savePreference(LoginActivity.this, StaticDateUtils.SP_TOKEN, entity.getAccess_token());
                                    SPUtils.savePreference(LoginActivity.this, StaticDateUtils.SP_DYID, entity.getDyId() + "");
                                    startActivity(new Intent(LoginActivity.this, MainActivity.class));
                                    finish();
                                } else {
                                    if (entity != null && !TextUtils.isEmpty(entity.getMsg())) {
                                        showMessage(entity.getMsg());
                                    } else {
                                        showMessage("登录失败：token为空");
                                    }
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                                showMessage("解析异常：" + e.getMessage());
                            }
                        });
                    }
                });

        // 方式2：传参Map调用（兼容原逻辑）
        /*
        HashMap<String, String> param = new HashMap<>();
        param.put("client", GeneralTools.getDeviceId(this));
        param.put("phone", loginEdtPhone.getText().toString().trim());
        param.put("password", loginEdtPsw.getText().toString().trim());
        ApiClient.login(param, new Callback() {
            // 回调逻辑同方式1
            @Override
            public void onFailure(Call call, IOException e) {
                runOnUiThread(() -> showMessage("网络请求失败：" + e.getMessage()));
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                // 解析逻辑同方式1

            }
        });
        */
    }

    // 原finishActivity()可能是笔误，替换为finish()
    private void finishActivity() {
        this.finish();
    }
}