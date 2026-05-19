package com.systop.party4.view;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.systop.party4.R;

import java.util.ArrayList;
import java.util.List;

public class CustomBanner extends FrameLayout {

    private ViewPager2 viewPager2;
    private LinearLayout indicatorContainer;
    private TextView titleTextView;

    private List<String> imageUrls;
    private List<String> titles;
    private List<ImageView> indicators;

    private Handler handler = new Handler(Looper.getMainLooper());
    private Runnable autoPlayRunnable;
    private int currentPosition = 0;
    private long delayTime = 2000;
    private boolean isAutoPlay = false;

    private OnBannerClickListener listener;
    private ImageLoader imageLoader;
    private OnPageChangeListener pageChangeListener;

    public CustomBanner(@NonNull Context context) {
        this(context, null);
    }

    public CustomBanner(@NonNull Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public CustomBanner(@NonNull Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        View view = inflate(getContext(), R.layout.view_custom_banner, this);
        viewPager2 = view.findViewById(R.id.banner_viewpager);
        indicatorContainer = view.findViewById(R.id.banner_indicator_container);
        titleTextView = view.findViewById(R.id.banner_title);

        imageUrls = new ArrayList<>();
        titles = new ArrayList<>();
        indicators = new ArrayList<>();

        setupViewPager();
    }

    private void setupViewPager() {
        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                currentPosition = position % getImageCount();
                updateIndicator(currentPosition);
                updateTitle(currentPosition);

                if (pageChangeListener != null) {
                    pageChangeListener.onPageSelected(currentPosition);
                }
            }
        });

        viewPager2.setOnTouchListener(new OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        stopAutoPlay();
                        break;
                    case MotionEvent.ACTION_UP:
                    case MotionEvent.ACTION_CANCEL:
                        startAutoPlay();
                        break;
                }
                return false;
            }
        });
    }

    public void setImages(List<String> images) {
        this.imageUrls.clear();
        if (images != null) {
            this.imageUrls.addAll(images);
        }
        refreshBanner();
    }

    public void setBannerTitles(List<String> titles) {
        this.titles.clear();
        if (titles != null) {
            this.titles.addAll(titles);
        }
        updateTitle(currentPosition);
    }

    public void setImageLoader(ImageLoader loader) {
        this.imageLoader = loader;
    }

    public void setDelayTime(long time) {
        this.delayTime = time;
    }

    public void isAutoPlay(boolean autoPlay) {
        this.isAutoPlay = autoPlay;
        if (autoPlay) {
            startAutoPlay();
        } else {
            stopAutoPlay();
        }
    }

    public void start() {
        if (isAutoPlay && getImageCount() > 1) {
            startAutoPlay();
        }
    }

    public void stopAutoPlay() {
        if (autoPlayRunnable != null) {
            handler.removeCallbacks(autoPlayRunnable);
        }
    }

    public void startAutoPlay() {
        if (!isAutoPlay || getImageCount() <= 1) {
            return;
        }

        stopAutoPlay();
        autoPlayRunnable = new Runnable() {
            @Override
            public void run() {
                int nextPosition = viewPager2.getCurrentItem() + 1;
                viewPager2.setCurrentItem(nextPosition, true);
                handler.postDelayed(this, delayTime);
            }
        };
        handler.postDelayed(autoPlayRunnable, delayTime);
    }

    public void setOnBannerClickListener(OnBannerClickListener listener) {
        this.listener = listener;
    }

    public void setOnPageChangeListener(OnPageChangeListener listener) {
        this.pageChangeListener = listener;
    }

    private void refreshBanner() {
        if (imageUrls.isEmpty()) {
            return;
        }

        BannerAdapter adapter = new BannerAdapter(imageUrls, imageLoader, new BannerAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (listener != null) {
                    listener.OnBannerClick(position % getImageCount());
                }
            }
        });

        viewPager2.setAdapter(adapter);

        if (getImageCount() > 1) {
            int middlePosition = Integer.MAX_VALUE / 2 - (Integer.MAX_VALUE / 2 % getImageCount());
            viewPager2.setCurrentItem(middlePosition, false);
        }

        setupIndicators();

        if (isAutoPlay) {
            startAutoPlay();
        }
    }

    private void setupIndicators() {
        indicatorContainer.removeAllViews();
        indicators.clear();

        if (getImageCount() <= 1) {
            indicatorContainer.setVisibility(GONE);
            return;
        }

        indicatorContainer.setVisibility(VISIBLE);

        for (int i = 0; i < getImageCount(); i++) {
            ImageView indicator = new ImageView(getContext());
            LayoutParams params = new LayoutParams(
                    dpToPx(8),
                    dpToPx(8)
            );
            params.setMargins(dpToPx(4), 0, dpToPx(4), 0);
            indicator.setLayoutParams(params);
            indicator.setBackgroundResource(R.drawable.bg_indicator_unselected);
            indicators.add(indicator);
            indicatorContainer.addView(indicator);
        }

        updateIndicator(currentPosition);
    }

    private void updateIndicator(int position) {
        for (int i = 0; i < indicators.size(); i++) {
            if (i == position) {
                indicators.get(i).setBackgroundResource(R.drawable.bg_indicator_selected);
            } else {
                indicators.get(i).setBackgroundResource(R.drawable.bg_indicator_unselected);
            }
        }
    }

    private void updateTitle(int position) {
        if (titles != null && !titles.isEmpty() && position < titles.size()) {
            titleTextView.setText(titles.get(position));
            titleTextView.setVisibility(VISIBLE);
        } else {
            titleTextView.setVisibility(GONE);
        }
    }

    private int getImageCount() {
        return imageUrls.size();
    }

    private int dpToPx(int dp) {
        float density = getContext().getResources().getDisplayMetrics().density;
        return Math.round(dp * density);
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopAutoPlay();
    }

    public interface ImageLoader {
        void displayImage(Context context, String url, ImageView imageView);
    }

    public interface OnBannerClickListener {
        void OnBannerClick(int position);
    }

    public interface OnPageChangeListener {
        void onPageSelected(int position);
    }
}

