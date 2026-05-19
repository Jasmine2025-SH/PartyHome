package com.systop.party4.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;

import com.systop.party4.R;
import com.systop.party4.base.BaseFragment;
import com.systop.party4.databinding.FragmentHomeArticleBinding;
import com.systop.party4.entity.ArticleListEntity;
import com.systop.party4.http.MyStringCallback;
import com.systop.party4.utils.SPUtils;
import com.systop.party4.adapter.BaseCommonAdapter;
import com.systop.party4.adapter.ViewHolder;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static com.systop.party4.http.ComUrl.ARTICLE;
import static com.systop.party4.utils.StaticDateUtils.PAGE;
import static com.systop.party4.utils.StaticDateUtils.SP_TOKEN;

/**
 *
 */
public class HomeArticleFragment extends BaseFragment {

    private FragmentHomeArticleBinding binding;
    private BaseCommonAdapter<ArticleListEntity.DataBeanX.DataBean> adapter;
    private List<ArticleListEntity.DataBeanX.DataBean> list = new ArrayList<>();
    private int page = PAGE;
    private boolean isLoad;

    private String id = "";
    
    public static HomeArticleFragment newInstance(String id) {
        HomeArticleFragment fragment = new HomeArticleFragment();
        Bundle args = new Bundle();
        args.putString("id", id);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            id = getArguments().getString("id");
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentHomeArticleBinding.inflate(inflater, container, false);
        initLv();
        binding.homeArticleRefresh.setRefreshing(true);
        return binding.getRoot();
    }

    private void getData() {
        if (binding != null && !isLoad) {
            page = PAGE;
            isLoad = true;
            okhttp();
        }
    }

    private void initLv() {
        binding.homeArticleRefresh.setOnRefreshListener(new com.systop.party4.view.CustomRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                getData();
            }
        });
        binding.homeArticleRefresh.setOnLoadMoreListener(new com.systop.party4.view.CustomRefreshLayout.OnLoadMoreListener() {
            @Override
            public void onLoadMore() {
                okhttp();
            }
        });
        adapter = new BaseCommonAdapter<ArticleListEntity.DataBeanX.DataBean>(getActivity(), R.layout.item_article, list) {
            @Override
            protected void convert(ViewHolder holder, ArticleListEntity.DataBeanX.DataBean item, int position) {
                holder.setText(R.id.item_article_tv_title, item.getTitle());
                holder.setText(R.id.item_article_tv_date, item.getPubDate());
            }
        };
        binding.homeArticleLv.setAdapter(adapter);
        binding.homeArticleLv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                //新闻详情
            }
        });
    }

    private void okhttp() {
        HashMap<String, String> param = new HashMap<>();
        param.put("catId", id);
        param.put("token", SPUtils.getPreference(getActivity(), SP_TOKEN));
        param.put("pageSize", "10");
        param.put("pageNumber", page + "");
        commonOkhttp.execute(ARTICLE, param, new MyStringCallback(getActivity(), false) {
            @Override
            public void onSuccess(String response) {
                refreshComplete();
                isLoad = false;
                ArticleListEntity result = gson.fromJson(response, ArticleListEntity.class);
                setData(result);
            }

            @Override
            public void onOther(String response, int status, String message) {
                super.onOther(response, status, message);
                refreshComplete();
                isLoad = false;
            }

            @Override
            public void onError(String error) {
                super.onError(error);
                refreshCompleteError();
                isLoad = false;
            }
        });
    }

    private void refreshComplete() {
        if (page == PAGE) {
            binding.homeArticleRefresh.finishRefresh();
        } else {
            binding.homeArticleRefresh.finishLoadMore();
        }
    }

    private void refreshCompleteError() {
        if (page == PAGE) {
            binding.homeArticleRefresh.finishRefresh();
        } else {
            binding.homeArticleRefresh.finishLoadMore();
        }
    }

    private void setData(ArticleListEntity result) {
        if (binding == null) return;
        List<ArticleListEntity.DataBeanX.DataBean> dataBeans = result.getData().getData();
        if (page == PAGE) {
            //第一页 刷新
            list.clear();
            if (dataBeans != null && dataBeans.size() > 0) {
                //有数据
                list.addAll(dataBeans);
                ++page;
                binding.layoutNoData.getRoot().setVisibility(View.GONE);
                binding.homeArticleRefresh.setEnableLoadMore(true);
            } else {
                binding.homeArticleRefresh.setEnableLoadMore(false);
                binding.layoutNoData.getRoot().setVisibility(View.VISIBLE);
            }
        } else {
            //加载下一页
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

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}