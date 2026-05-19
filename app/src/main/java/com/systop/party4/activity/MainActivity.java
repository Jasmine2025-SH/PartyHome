package com.systop.party4.activity;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.systop.party4.R;
import com.systop.party4.base.BaseActivity;
import com.systop.party4.databinding.ActivityMainBinding;
import com.systop.party4.fragment.ActivityFragment;
import com.systop.party4.fragment.FeeFragment;
import com.systop.party4.fragment.HomeFragment;
import com.systop.party4.fragment.PersonFragment;
import com.systop.party4.fragment.SchoolFragment;

public class MainActivity extends BaseActivity {
    
    private ActivityMainBinding binding;
    private Fragment[] fragments;
    private int index = 0;
    private int currentTabIndex = -1;

    private long exitTime = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        initClickListeners();
        initData();
    }

    private void initClickListeners() {
        binding.mainLl1.setOnClickListener(v -> {
            index = 0;
            fragmentControl();
        });
        
        binding.mainLl2.setOnClickListener(v -> {
            index = 1;
            fragmentControl();
        });
        
        binding.mainLl3.setOnClickListener(v -> {
            index = 2;
            fragmentControl();
        });
        
        binding.mainLl4.setOnClickListener(v -> {
            index = 3;
            fragmentControl();
        });
        
        binding.mainLl5.setOnClickListener(v -> {
            index = 4;
            fragmentControl();
        });
    }

    public void initData() {
        HomeFragment homeFragment = new HomeFragment();
        ActivityFragment activityFragment = new ActivityFragment();
        SchoolFragment schoolFragment = new SchoolFragment();
        FeeFragment feeFragment = new FeeFragment();
        PersonFragment myFragment = new PersonFragment();

        fragments = new Fragment[]{homeFragment, activityFragment, schoolFragment, feeFragment, myFragment};
        fragmentControl();
    }

    /**
     * 控制fragment的变化
     */
    public void fragmentControl() {
        if (currentTabIndex != index) {
            setBottomColor();
            FragmentTransaction trx = getSupportFragmentManager().beginTransaction();
            if (currentTabIndex != -1) {
                trx.hide(fragments[currentTabIndex]);
            }
            if (!fragments[index].isAdded()) {
                trx.add(R.id.main_fl_content, fragments[index]);
            }
            trx.show(fragments[index]).commit();
            currentTabIndex = index;
        }
    }

    /**
     * 点击底部栏按钮变为选中状态
     */
    private void setBottomColor() {
        removeBottomColor();
        switch (index) {
            case 0:
                binding.mainIv1.setImageResource(R.mipmap.tab_home_selected);
                binding.mainTv1.setTextColor(getResources().getColor(R.color.colorPrimary));
                break;
            case 1:
                binding.mainIv2.setImageResource(R.mipmap.tab_activity_selected);
                binding.mainTv2.setTextColor(getResources().getColor(R.color.colorPrimary));
                break;
            case 2:
                binding.mainTv3.setTextColor(getResources().getColor(R.color.colorPrimary));
                break;
            case 3:
                binding.mainIv4.setImageResource(R.mipmap.tab_dues_selected);
                binding.mainTv4.setTextColor(getResources().getColor(R.color.colorPrimary));
                break;
            case 4:
                binding.mainIv5.setImageResource(R.mipmap.tab_person_selected);
                binding.mainTv5.setTextColor(getResources().getColor(R.color.colorPrimary));
                break;
        }
    }

    /**
     * 清除底部栏颜色
     */
    private void removeBottomColor() {
        switch (currentTabIndex) {
            case 0:
                binding.mainIv1.setImageResource(R.mipmap.tab_home);
                binding.mainTv1.setTextColor(getResources().getColor(R.color.c_333333));
                break;
            case 1:
                binding.mainIv2.setImageResource(R.mipmap.tab_activity);
                binding.mainTv2.setTextColor(getResources().getColor(R.color.c_333333));
                break;
            case 2:
                binding.mainTv3.setTextColor(getResources().getColor(R.color.c_333333));
                break;
            case 3:
                binding.mainIv4.setImageResource(R.mipmap.tab_dues);
                binding.mainTv4.setTextColor(getResources().getColor(R.color.c_333333));
                break;
            case 4:
                binding.mainIv5.setImageResource(R.mipmap.tab_person);
                binding.mainTv5.setTextColor(getResources().getColor(R.color.c_333333));
                break;
        }
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK && event.getAction() == KeyEvent.ACTION_DOWN) {
            if ((System.currentTimeMillis() - exitTime) > 2000) {
                showMessage("再按一次退出");
                exitTime = System.currentTimeMillis();
            } else {
                finish();
            }
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    /**
     * 自定义提示信息
     */
    private void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}