package com.systop.party4.activity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.systop.party4.R;
import com.systop.party4.base.BaseActivity;
import com.systop.party4.utils.CountDownTimerUtils;
import com.systop.party4.http.ApiClient;

import androidx.annotation.NonNull;
import android.text.TextUtils;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

public class RegisterActivity extends BaseActivity {

    EditText edt_phone;
    EditText edt_code;
    EditText edt_idNo;
    EditText edt_name;
    EditText edt_pwd;

    TextView txt_getCode;
    TextView txt_register;

    String code = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        setIvBack();
        setTvTitle("注册");
        init_controls();

        txt_getCode.setOnClickListener(v->{
            code_validate();
        });

        txt_register.setOnClickListener(v->{
            user_register();
        });

    }

    private void init_controls(){
        edt_phone = findViewById(R.id.register_edt_phone);
        edt_code = findViewById(R.id.register_edt_code);
        edt_idNo = findViewById(R.id.register_edt_idcard);
        edt_name = findViewById(R.id.register_edt_name);
        edt_pwd = findViewById(R.id.register_edt_psw);

        txt_getCode = findViewById(R.id.register_tv_get_code);
        txt_register = findViewById(R.id.register_tv_register);
    }

    private void code_validate(){
        String phone = edt_phone.getText().toString().trim();
        if (TextUtils.isEmpty(phone)) {
            showMessage(edt_phone.getHint().toString());
            return;
        }

        CountDownTimerUtils mCountDownTimerUtils = new CountDownTimerUtils(txt_getCode, 60000, 1000);
        mCountDownTimerUtils.start();

        sendCode(edt_phone.getText().toString());
    }

    private void user_register(){
        boolean be_requred = requirements_check();
        if (!be_requred) return;

        String phone = edt_phone.getText().toString().trim();
        String inputCode = edt_code.getText().toString().trim();

        verifyCode(phone, inputCode);
    }

    private boolean requirements_check(){
        String phone = edt_phone.getText().toString().trim();
        if (TextUtils.isEmpty(phone)) {
            showMessage(edt_phone.getHint().toString());
            return false;
        }
        if (phone.length() != 11) {
            showMessage(getString(R.string.phone_error));
            return false;
        }
        if (TextUtils.isEmpty(edt_code.getText().toString())) {
            showMessage(edt_code.getHint().toString());
            return false;
        }
        String idcard = edt_idNo.getText().toString().trim();
        if (TextUtils.isEmpty(idcard)) {
            showMessage(edt_idNo.getHint().toString());
            return false;
        }
        if (idcard.length() != 18) {
            showMessage(getString(R.string.idcard_error));
            return false;
        }
        String name = edt_name.getText().toString().trim();
        if (TextUtils.isEmpty(name)) {
            showMessage(edt_name.getHint().toString());
            return false;
        }
        String psw = edt_pwd.getText().toString().trim();
        if (TextUtils.isEmpty(psw)) {
            showMessage(edt_pwd.getHint().toString());
            return false;
        }
        if (psw.length() < 8) {
            showMessage(getString(R.string.psw_error));
            return false;
        }
        return true;
    }

    private void showMessage(String msg){
        Toast.makeText(RegisterActivity.this,msg,Toast.LENGTH_SHORT).show();
    }

    public void sendCode(String phone){
        ApiClient.sendCode(phone, new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                Log.e("接口测试", "发送失败：" + e.getMessage());
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                if (response.isSuccessful() && response.body() != null) {
                    code  = response.body().string();
                    Log.e("发送验证码返回：", code);
                }
            }
        });
    }

    public void verifyCode(String phone, String verifyCode){
        ApiClient.verifyCode(phone, verifyCode, new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                Log.e("接口测试", "校验失败：" + e.getMessage());
                runOnUiThread(()-> showMessage("验证码校验失败"));
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                if (!response.isSuccessful() || response.body() == null) return;

                String result = response.body().string();
                Log.e("校验验证码返回：", result);

                if(code.trim().equals(result.trim())){
                    // 验证成功 → 跳登录
                    runOnUiThread(()->{
                        showMessage("注册成功");
                        Intent intent = new Intent(RegisterActivity.this,LoginActivity.class);
                        startActivity(intent);
                        finish();
                    });
                }else{
                    runOnUiThread(()-> showMessage("验证码不正确"));
                }
            }
        });
    }

}