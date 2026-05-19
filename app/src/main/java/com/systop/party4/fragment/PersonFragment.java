package com.systop.party4.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.systop.party4.R;
import com.systop.party4.activity.LoginActivity;
import com.systop.party4.activity.MainActivity;
import com.systop.party4.base.BaseFragment;
import com.systop.party4.entity.ComEntity;
import com.systop.party4.entity.PersonEntity;
import com.systop.party4.http.MyStringCallback;
import com.systop.party4.utils.SPUtils;

import java.util.HashMap;

import static com.systop.party4.http.ComUrl.GRZX;
import static com.systop.party4.http.ComUrl.LOGIN_OUT;
import static com.systop.party4.utils.StaticDateUtils.SP_TOKEN;


public class PersonFragment extends BaseFragment {

    private TextView personTvName;
    private TextView personTvIdcard;
    private TextView personTvPhone;
    private SwipeRefreshLayout refreshLayout;

    private View view;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_person, container, false);
        initViews();
        refreshLayout.setOnRefreshListener(() -> {
            okhttp();
        });
        refreshLayout.post(() -> {
            refreshLayout.setRefreshing(true);
            okhttp();
        });
        return view;
    }

    private void initViews() {
        personTvName = view.findViewById(R.id.person_tv_name);
        personTvIdcard = view.findViewById(R.id.person_tv_idcard);
        personTvPhone = view.findViewById(R.id.person_tv_phone);
        refreshLayout = view.findViewById(R.id.person_refresh);
        
        view.findViewById(R.id.person_ll_person).setOnClickListener(v -> {
        });
        
        view.findViewById(R.id.person_ll_branch).setOnClickListener(v -> {
        });
        
        view.findViewById(R.id.person_ll_change).setOnClickListener(v -> {
        });
        
        view.findViewById(R.id.person_ll_gywm).setOnClickListener(v -> {
        });
        
        view.findViewById(R.id.person_ll_tcxt).setOnClickListener(v -> {
            okhttpLoginOut();
        });
    }

    private void okhttp() {
        HashMap<String, String> param = new HashMap<>();
        param.put("token", SPUtils.getPreference(getActivity(), SP_TOKEN));
        commonOkhttp.execute(GRZX, param, new MyStringCallback(getActivity(), false) {
            @Override
            public void onSuccess(String response) {
                refreshLayout.setRefreshing(false);
                PersonEntity entity = gson.fromJson(response, PersonEntity.class);
                PersonEntity.DataBean yhxxBean = entity.getData();
                personTvName.setText(yhxxBean.getName());
                personTvIdcard.setText("(" + yhxxBean.getSfzh() + ")");
                personTvPhone.setText(yhxxBean.getSjh());
            }
            @Override
            public void onOther(String response, int status, String message) {
                super.onOther(response, status, message);
                refreshLayout.setRefreshing(false);
            }

            @Override
            public void onError(String error) {
                super.onError(error);
                refreshLayout.setRefreshing(false);
            }
        });
    }

    private void okhttpLoginOut() {
        HashMap<String, String> param = new HashMap<>();
        param.put("token", SPUtils.getPreference(getActivity(), "token"));
        commonOkhttp.execute(LOGIN_OUT, param, new MyStringCallback(getActivity(), false) {
            @Override
            public void onSuccess(String response) {
                ComEntity comEntity = gson.fromJson(response, ComEntity.class);
                showMessage(comEntity.getMsg());
                SPUtils.clearSP(getActivity());
                MainActivity activity = (MainActivity) getActivity();
                activity.finish();
                Intent intent = new Intent(getActivity(), LoginActivity.class);
                startActivity(intent);
            }
        });
    }

}