package com.systop.party4.activity;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import com.google.gson.Gson;
import com.systop.party4.R;
import com.systop.party4.base.BaseActivity;
import com.systop.party4.entity.ArticleDetailEntity;
import com.systop.party4.http.CommonOkhttp;
import com.systop.party4.http.MyStringCallback;
import com.systop.party4.utils.SPUtils;

import java.util.HashMap;

import static com.systop.party4.http.ComUrl.ARTICLE_DETAIL;
import static com.systop.party4.http.ComUrl.ComUrl;
import static com.systop.party4.utils.StaticDateUtils.SP_TOKEN;

public class ArticleDetailActivity extends BaseActivity {

    private WebView wv;
    private CommonOkhttp commonOkhttp;
    private Gson gson;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setBaseContentView(R.layout.activity_article_detail);
        wv = findViewById(R.id.detail_wv);
        
        commonOkhttp = new CommonOkhttp();
        gson = new Gson();
        
        setIvBack();
        setTvTitle("详情");
        initWebView();
        okhttp();
    }

    private void initWebView() {
        WebSettings setting = wv.getSettings();
        setting.setJavaScriptEnabled(true);
        setting.setJavaScriptCanOpenWindowsAutomatically(true);
        setting.setUseWideViewPort(true);
        setting.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        setting.setSupportZoom(true);
        setting.setBuiltInZoomControls(true);
        setting.setDisplayZoomControls(false);
        setting.setBlockNetworkImage(false);
        setting.setAllowFileAccess(true);
        setting.setTextSize(WebSettings.TextSize.NORMAL);
        setting.setDefaultTextEncodingName("UTF-8");
        setting.setCacheMode(WebSettings.LOAD_NO_CACHE);
        setting.setLoadWithOverviewMode(true);
        setting.setDomStorageEnabled(true);

        wv.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                wv.loadUrl(url);
                return true;
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (wv != null) {
            wv.stopLoading();
            wv.removeAllViews();
            wv.destroy();
            wv = null;
        }
    }

    private void okhttp() {
        HashMap<String, String> param = new HashMap<>();
        param.put("token", SPUtils.getPreference(this, SP_TOKEN));
        param.put("artId", getIntent().getStringExtra("id"));
        param.put("lx", getIntent().getStringExtra("type"));
        
        commonOkhttp.execute(ARTICLE_DETAIL, param, new MyStringCallback(this) {
            @Override
            public void onSuccess(String response) {
                ArticleDetailEntity entity = gson.fromJson(response, ArticleDetailEntity.class);
                if (entity != null && entity.getData() != null) {
                    ArticleDetailEntity.DataBean dataBean = entity.getData();
                    String url = dataBean.getUrl();
                    if (url != null && !url.isEmpty()) {
                        wv.loadUrl(ComUrl + url);
                    }
                }
            }
        });
    }
}