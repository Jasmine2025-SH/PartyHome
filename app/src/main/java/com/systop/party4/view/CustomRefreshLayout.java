package com.systop.party4.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.ViewCompat;

import com.systop.party4.R;

public class CustomRefreshLayout extends LinearLayout implements NestedScrollingChild {

    private View headerView;
    private ProgressBar progressBar;
    private TextView tvHint;
    private View contentView;
    private View footerView;
    private ProgressBar footerProgressBar;
    private TextView footerTvHint;
    
    private int headerHeight;
    private int footerHeight;
    private float startY;
    private float currentOffset;
    private boolean isRefreshing;
    private boolean isLoadingMore;
    private boolean isEnabled = true;
    private boolean enableLoadMore = false;
    
    private OnRefreshListener refreshListener;
    private OnLoadMoreListener loadMoreListener;
    private NestedScrollingChildHelper scrollingChildHelper;

    public interface OnRefreshListener {
        void onRefresh();
    }

    public interface OnLoadMoreListener {
        void onLoadMore();
    }

    public CustomRefreshLayout(@NonNull Context context) {
        this(context, null);
    }

    public CustomRefreshLayout(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public CustomRefreshLayout(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        setOrientation(VERTICAL);
        init(context);
    }

    private void init(Context context) {
        scrollingChildHelper = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
        
        headerView = LayoutInflater.from(context).inflate(R.layout.layout_refresh, this, false);
        progressBar = headerView.findViewById(R.id.refresh_progress);
        tvHint = headerView.findViewById(R.id.refresh_hint);
        
        headerHeight = (int) (context.getResources().getDisplayMetrics().density * 60);
        LayoutParams headerParams = new LayoutParams(LayoutParams.MATCH_PARENT, headerHeight);
        headerParams.topMargin = -headerHeight;
        addView(headerView, headerParams);
        
        footerView = LayoutInflater.from(context).inflate(R.layout.layout_refresh_footer, this, false);
        footerProgressBar = footerView.findViewById(R.id.refresh_progress);
        footerTvHint = footerView.findViewById(R.id.refresh_hint);
        
        footerHeight = (int) (context.getResources().getDisplayMetrics().density * 50);
        LayoutParams footerParams = new LayoutParams(LayoutParams.MATCH_PARENT, footerHeight);
        footerParams.bottomMargin = -footerHeight;
        addView(footerView, footerParams);
    }

    @Override
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() > 2) {
            contentView = getChildAt(2);
        }
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        if (!isEnabled) {
            return super.dispatchTouchEvent(ev);
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        if (!isEnabled || isRefreshing || isLoadingMore) {
            return false;
        }

        switch (ev.getAction()) {
            case MotionEvent.ACTION_DOWN:
                startY = ev.getY();
                break;
            case MotionEvent.ACTION_MOVE:
                float currentY = ev.getY();
                float diff = currentY - startY;
                
                if (diff > 0 && !canChildScrollUp()) {
                    currentOffset = diff;
                    return true;
                } else if (diff < 0 && canChildScrollDown() && enableLoadMore) {
                    currentOffset = diff;
                    return true;
                }
                break;
        }
        return false;
    }

    @Override
    public boolean onTouchEvent(MotionEvent ev) {
        if (!isEnabled || isRefreshing || isLoadingMore) {
            return false;
        }

        switch (ev.getAction()) {
            case MotionEvent.ACTION_MOVE:
                float currentY = ev.getY();
                float diff = currentY - startY;
                
                if (diff > 0 && !canChildScrollUp()) {
                    currentOffset = Math.min(diff, headerHeight * 2);
                    float offsetRatio = currentOffset / headerHeight;
                    pullHeader(offsetRatio);
                    
                    if (offsetRatio >= 1.0f) {
                        tvHint.setText("释放立即刷新");
                    } else {
                        tvHint.setText("下拉可以刷新");
                    }
                    return true;
                } else if (diff < 0 && canChildScrollDown() && enableLoadMore) {
                    currentOffset = Math.max(diff, -footerHeight * 2);
                    float offsetRatio = Math.abs(currentOffset) / footerHeight;
                    pullFooter(offsetRatio);
                    
                    if (offsetRatio >= 1.0f) {
                        footerTvHint.setText("释放立即加载");
                    } else {
                        footerTvHint.setText("上拉加载更多");
                    }
                    return true;
                }
                break;
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL:
                if (currentOffset > 0) {
                    float offsetRatio = currentOffset / headerHeight;
                    if (offsetRatio >= 1.0f) {
                        startRefresh();
                    } else {
                        resetHeader();
                    }
                } else if (currentOffset < 0 && enableLoadMore) {
                    float offsetRatio = Math.abs(currentOffset) / footerHeight;
                    if (offsetRatio >= 1.0f) {
                        startLoadMore();
                    } else {
                        resetFooter();
                    }
                }
                break;
        }
        return false;
    }

    private void pullHeader(float ratio) {
        LayoutParams params = (LayoutParams) headerView.getLayoutParams();
        params.topMargin = (int) (currentOffset - headerHeight);
        headerView.setLayoutParams(params);
    }

    private void pullFooter(float ratio) {
        LayoutParams params = (LayoutParams) footerView.getLayoutParams();
        params.bottomMargin = (int) (Math.abs(currentOffset) - footerHeight);
        footerView.setLayoutParams(params);
    }

    private void startRefresh() {
        isRefreshing = true;
        LayoutParams params = (LayoutParams) headerView.getLayoutParams();
        params.topMargin = 0;
        headerView.setLayoutParams(params);
        
        progressBar.setVisibility(VISIBLE);
        tvHint.setText("正在刷新...");
        
        if (refreshListener != null) {
            refreshListener.onRefresh();
        }
    }

    private void startLoadMore() {
        isLoadingMore = true;
        LayoutParams params = (LayoutParams) footerView.getLayoutParams();
        params.bottomMargin = 0;
        footerView.setLayoutParams(params);
        
        footerProgressBar.setVisibility(VISIBLE);
        footerTvHint.setText("正在加载...");
        
        if (loadMoreListener != null) {
            loadMoreListener.onLoadMore();
        }
    }

    public void finishRefresh() {
        isRefreshing = false;
        resetHeader();
    }

    public void finishLoadMore() {
        isLoadingMore = false;
        resetFooter();
    }

    private void resetHeader() {
        currentOffset = 0;
        LayoutParams params = (LayoutParams) headerView.getLayoutParams();
        params.topMargin = -headerHeight;
        headerView.setLayoutParams(params);
        progressBar.setVisibility(GONE);
        tvHint.setText("下拉可以刷新");
    }

    private void resetFooter() {
        currentOffset = 0;
        LayoutParams params = (LayoutParams) footerView.getLayoutParams();
        params.bottomMargin = -footerHeight;
        footerView.setLayoutParams(params);
        footerProgressBar.setVisibility(GONE);
        footerTvHint.setText("上拉加载更多");
    }

    private boolean canChildScrollUp() {
        if (contentView == null) {
            return false;
        }
        return ViewCompat.canScrollVertically(contentView, -1);
    }

    private boolean canChildScrollDown() {
        if (contentView == null) {
            return false;
        }
        return ViewCompat.canScrollVertically(contentView, 1);
    }

    public void setOnRefreshListener(OnRefreshListener listener) {
        this.refreshListener = listener;
    }

    public void setOnLoadMoreListener(OnLoadMoreListener listener) {
        this.loadMoreListener = listener;
    }

    public void setRefreshing(boolean refreshing) {
        if (refreshing && !isRefreshing) {
            startRefresh();
        } else if (!refreshing && isRefreshing) {
            finishRefresh();
        }
    }

    public boolean isRefreshing() {
        return isRefreshing;
    }

    public void setEnableRefresh(boolean enabled) {
        this.isEnabled = enabled;
    }

    public void setEnableLoadMore(boolean enabled) {
        this.enableLoadMore = enabled;
        if (!enabled) {
            footerView.setVisibility(GONE);
        } else {
            footerView.setVisibility(VISIBLE);
        }
    }

    @Override
    public void setNestedScrollingEnabled(boolean enabled) {
        scrollingChildHelper.setNestedScrollingEnabled(enabled);
    }

    @Override
    public boolean isNestedScrollingEnabled() {
        return scrollingChildHelper.isNestedScrollingEnabled();
    }

    @Override
    public boolean startNestedScroll(int axes) {
        return scrollingChildHelper.startNestedScroll(axes);
    }

    @Override
    public void stopNestedScroll() {
        scrollingChildHelper.stopNestedScroll();
    }

    @Override
    public boolean hasNestedScrollingParent() {
        return scrollingChildHelper.hasNestedScrollingParent();
    }

    @Override
    public boolean dispatchNestedScroll(int dxConsumed, int dyConsumed, int dxUnconsumed, 
                                       int dyUnconsumed, int[] offsetInWindow) {
        return scrollingChildHelper.dispatchNestedScroll(dxConsumed, dyConsumed, dxUnconsumed, 
                dyUnconsumed, offsetInWindow);
    }

    @Override
    public boolean dispatchNestedPreScroll(int dx, int dy, int[] consumed, int[] offsetInWindow) {
        return scrollingChildHelper.dispatchNestedPreScroll(dx, dy, consumed, offsetInWindow);
    }

    @Override
    public boolean dispatchNestedFling(float velocityX, float velocityY, boolean consumed) {
        return scrollingChildHelper.dispatchNestedFling(velocityX, velocityY, consumed);
    }

    @Override
    public boolean dispatchNestedPreFling(float velocityX, float velocityY) {
        return scrollingChildHelper.dispatchNestedPreFling(velocityX, velocityY);
    }
}
