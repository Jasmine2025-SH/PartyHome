package com.systop.party4.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.systop.party4.R;
import com.systop.party4.adapter.BaseCommonAdapter;
import com.systop.party4.adapter.ViewHolder;
import com.systop.party4.base.BaseFragment;
import com.systop.party4.databinding.FragmentActivityBinding;
import com.systop.party4.entity.ActivityEntity;
import com.systop.party4.http.MyStringCallback;
import com.systop.party4.utils.SPUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static com.systop.party4.http.ComUrl.DJHD;
import static com.systop.party4.utils.StaticDateUtils.PAGE;
import static com.systop.party4.utils.StaticDateUtils.SP_TOKEN;

public class ActivityFragment extends BaseFragment {

    private FragmentActivityBinding binding;
    private BaseCommonAdapter<ActivityEntity.DataBeanX.DataBean> adapter;
    private List<ActivityEntity.DataBeanX.DataBean> list = new ArrayList<>();
    private int page = PAGE;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentActivityBinding.inflate(inflater, container, false);
        initLv();
        binding.activityRefresh.setRefreshing(true);
        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    private void getData() {
        if (binding != null) {
            page = PAGE;
            okhttp();
        }
    }

    private void initLv() {
        binding.activityRefresh.setOnRefreshListener(new com.systop.party4.view.CustomRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                getData();
            }
        });
        adapter = new BaseCommonAdapter<ActivityEntity.DataBeanX.DataBean>(getActivity(), R.layout.item_activity, list) {
            @Override
            protected void convert(ViewHolder holder, ActivityEntity.DataBeanX.DataBean item, int position) {
                holder.setText(R.id.activity_tv_year, item.getNd() + "年");
                holder.setText(R.id.activity_tv_title, item.getName());
                holder.setText(R.id.activity_tv_date, item.getHdsj());
                holder.setText(R.id.activity_tv_address, item.getHddd());
                TextView tvDes = holder.getView(R.id.activity_tv_des);
                if (TextUtils.isEmpty(item.getHdjs())) {
                    tvDes.setVisibility(View.GONE);
                } else {
                    tvDes.setVisibility(View.VISIBLE);
                    tvDes.setText(item.getHdjs());
                }
                holder.setText(R.id.activity_tv_num, "报名人数：" + item.getYbmrs() + "/" + item.getZdrs());
                TextView tv = holder.getView(R.id.activity_tv_btn);
                tv.setVisibility(View.VISIBLE);
                tv.setText("已结束");
                tv.setTextColor(getResources().getColor(R.color.colorPrimary));
                tv.setBackgroundResource(android.R.color.white);
            }
        };
        binding.activityNlv.setAdapter(adapter);
    }

    private void okhttp() {
        HashMap<String, String> param = new HashMap<>();
        param.put("token", SPUtils.getPreference(getActivity(), SP_TOKEN));
        param.put("pageSize", "5");
        param.put("pageNumber", page + "");
        commonOkhttp.execute(DJHD, param, new MyStringCallback(getActivity(), false) {
            @Override
            public void onSuccess(String response) {
                ActivityEntity result = gson.fromJson(response, ActivityEntity.class);
                setData(result);
                if (binding != null && binding.activityRefresh.isRefreshing()) {
                    binding.activityRefresh.finishRefresh();
                }
            }

            @Override
            public void onOther(String response, int status, String message) {
                super.onOther(response, status, message);
                if (binding != null && binding.activityRefresh.isRefreshing()) {
                    binding.activityRefresh.finishRefresh();
                }
            }

            @Override
            public void onError(String error) {
                super.onError(error);
                if (binding != null && binding.activityRefresh.isRefreshing()) {
                    binding.activityRefresh.finishRefresh();
                }
            }
        });
    }

    private void setData(ActivityEntity result) {
        if (binding == null) return;
        List<ActivityEntity.DataBeanX.DataBean> dataBeans = result.getData().getData();
        if (page == PAGE) {
            list.clear();
            if (dataBeans != null && dataBeans.size() > 0) {
                list.addAll(dataBeans);
                ++page;
                binding.layoutNoData.getRoot().setVisibility(View.GONE);
                binding.activityRefresh.setEnableRefresh(true);
            } else {
                binding.activityRefresh.setEnableRefresh(false);
                binding.layoutNoData.getRoot().setVisibility(View.VISIBLE);
            }
        } else {
            if (dataBeans != null && dataBeans.size() > 0) {
                list.addAll(dataBeans);
                ++page;
            } else {
                showMessage(getString(R.string.list_bottom));
            }
        }
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }
}