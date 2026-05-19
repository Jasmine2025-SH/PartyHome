package com.systop.party4.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.tabs.TabLayout;
import com.systop.party4.R;
import com.systop.party4.adapter.FragPagerAdapter;
import com.systop.party4.base.BaseFragment;
import com.systop.party4.databinding.FragmentHomeBinding;
import com.systop.party4.entity.HomeEntity;
import com.systop.party4.entity.TabVpEntity;
import com.systop.party4.http.MyStringCallback;
import com.systop.party4.utils.GeneralTools;
import com.systop.party4.utils.SPUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static com.systop.party4.http.ComUrl.INDEX;
import static com.systop.party4.utils.StaticDateUtils.SP_TOKEN;

/**
 * 首页
 */
public class HomeFragment extends BaseFragment {

    private FragmentHomeBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        
        binding.homeRefresh.setEnableLoadMore(false);
        binding.homeRefresh.setOnRefreshListener(new com.systop.party4.view.CustomRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                okhttpIndex();
            }
        });
        binding.homeRefresh.setRefreshing(true);
        
        return binding.getRoot();
    }

    private void okhttpIndex() {
        HashMap<String, String> param = new HashMap<>();
        param.put("client", GeneralTools.getDeviceId(getActivity()));
        param.put("token", SPUtils.getPreference(getActivity(), SP_TOKEN));
        commonOkhttp.execute(INDEX, param, new MyStringCallback(getActivity(), false) {
            @Override
            public void onSuccess(String response) {
                binding.homeRefresh.finishRefresh();
                HomeEntity entity = gson.fromJson(response, HomeEntity.class);
                setView(entity);
            }
            @Override
            public void onOther(String response, int status, String message) {
                super.onOther(response, status, message);
                if (binding != null && binding.homeRefresh.isRefreshing()) {
                    binding.homeRefresh.finishRefresh();
                }
            }

            @Override
            public void onError(String error) {
                super.onError(error);
                if (binding != null && binding.homeRefresh.isRefreshing()) {
                    binding.homeRefresh.finishRefresh();
                }
            }
        });
    }

    private void setView(HomeEntity entity) {
        if (entity != null && entity.getData() != null) {
            HomeEntity.DataBeanX dataBeanX = entity.getData();
            List<HomeEntity.DataBeanX.LmListBean> lmList = dataBeanX.getLmList();
            if (lmList != null && lmList.size() > 0) {
                ArrayList<TabVpEntity> mTabVps = new ArrayList<>();
                mTabVps.add(new TabVpEntity("首页", HomeHomeFragment.newInstance(entity.getData())));
                for (HomeEntity.DataBeanX.LmListBean item : lmList) {
                    mTabVps.add(new TabVpEntity(item.getName(), HomeArticleFragment.newInstance(item.getId())));
                }
                FragPagerAdapter adapter = new FragPagerAdapter(getActivity().getSupportFragmentManager(), mTabVps);
                binding.homeVp.setAdapter(adapter);
                binding.homeTab.setupWithViewPager(binding.homeVp);
                binding.homeVp.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
                    @Override
                    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

                    }

                    @Override
                    public void onPageSelected(int position) {
                        if (position == 0) {
                            binding.homeRefresh.setEnableLoadMore(false);
                            binding.homeRefresh.setEnableRefresh(true);
                        } else {
                            binding.homeRefresh.setEnableLoadMore(false);
                            binding.homeRefresh.setEnableRefresh(false);
                        }
                    }

                    @Override
                    public void onPageScrollStateChanged(int state) {

                    }
                });
            }
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}