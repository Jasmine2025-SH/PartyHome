package com.systop.party4.base;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.systop.party4.R;

public class BaseActivity extends AppCompatActivity {

    private ImageButton baseIbtnBack;
    private TextView baseTvTitle;
    private FrameLayout baseFlContent;
    private RelativeLayout baseRl;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_base);
        initView();
    }
    private  void initView(){
        baseIbtnBack = findViewById(R.id.base_ibtn_back);
        baseTvTitle = findViewById(R.id.base_tv_title);
        baseFlContent = findViewById(R.id.base_fl_content);
        baseRl = findViewById(R.id.base_rl);
    }

    public void setBaseContentView(int layoutID) {

        View view = LayoutInflater.from(this).inflate(layoutID, baseFlContent, false);
        baseFlContent.addView(view);
    }

    /**
     * 标题栏标题
     */
    public void setTvTitle(String title) {
        baseRl.setVisibility(View.VISIBLE);
        baseTvTitle.setVisibility(View.VISIBLE);
        baseTvTitle.setText(title != null ? title : "");
    }

    /**
     * 标题栏返回键
     */
    public void setIvBack() {
        baseRl.setVisibility(View.VISIBLE);
        baseIbtnBack.setVisibility(View.VISIBLE);
        baseIbtnBack.setOnClickListener(v ->  {
                finish();
        });
    }

}