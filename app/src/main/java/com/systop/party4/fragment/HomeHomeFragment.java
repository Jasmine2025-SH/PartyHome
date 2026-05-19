package com.systop.party4.fragment;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;

import com.systop.party4.R;
import com.systop.party4.activity.ArticleDetailActivity;
import com.systop.party4.adapter.BaseCommonAdapter;
import com.systop.party4.adapter.ViewHolder;
import com.systop.party4.base.BaseFragment;
import com.systop.party4.databinding.FragmentHomeHomeBinding;
import com.systop.party4.entity.HomeEntity;
import com.systop.party4.view.CustomBanner;
import com.systop.party4.view.NestingListView;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import static com.systop.party4.http.ComUrl.COMIMG;

public class HomeHomeFragment extends BaseFragment {

    private FragmentHomeHomeBinding binding;
    private HomeEntity.DataBeanX dataBeanX;

    public static HomeHomeFragment newInstance(HomeEntity.DataBeanX dataBeanX) {
        HomeHomeFragment fragment = new HomeHomeFragment();
        Bundle args = new Bundle();
        args.putSerializable("dataBeanX", dataBeanX);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            dataBeanX = (HomeEntity.DataBeanX) getArguments().getSerializable("dataBeanX");
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentHomeHomeBinding.inflate(inflater, container, false);
        initBanner();
        initNlv();
        return binding.getRoot();
    }

    private void initBanner() {
        ArrayList<String> listTitle = new ArrayList<>();
        ArrayList<String> listImages = new ArrayList<>();
        List<HomeEntity.DataBeanX.JdwzListBean> jdwzListBeans = dataBeanX.getJdwzList();
        if (jdwzListBeans != null && jdwzListBeans.size() > 0) {
            binding.fragmentHomeHomeTvBanner.setText(jdwzListBeans.get(0).getTitle());
            for (HomeEntity.DataBeanX.JdwzListBean item : jdwzListBeans) {
                listTitle.add(item.getTitle());
                String imageUrl = item.getFocusPic();
                if (imageUrl != null && !imageUrl.isEmpty()) {
                    String fullUrl;
                    if (imageUrl.startsWith("http://") || imageUrl.startsWith("https://")) {
                        fullUrl = imageUrl;
                    } else if (imageUrl.startsWith("/")) {
                        fullUrl = COMIMG + imageUrl.substring(1);
                    } else {
                        fullUrl = COMIMG + imageUrl;
                    }
                    android.util.Log.d("HomeHomeFragment", "Banner image URL: " + fullUrl);
                    listImages.add(fullUrl);
                }
            }
        }
        
        android.util.Log.d("HomeHomeFragment", "Total banner images: " + listImages.size());
        
        if (listImages.isEmpty()) {
            android.util.Log.w("HomeHomeFragment", "No banner images to display");
            binding.fragmentHomeHomeBanner.setVisibility(View.GONE);
            return;
        }
        
        // 关键修改：先设置 ImageLoader，再设置图片
        binding.fragmentHomeHomeBanner.setImageLoader(new CustomBanner.ImageLoader() {
            @Override
            public void displayImage(android.content.Context context, String url, android.widget.ImageView imageView) {
                android.util.Log.d("HomeHomeFragment", "=== ImageLoader.displayImage called ===");
                android.util.Log.d("HomeHomeFragment", "URL: " + url);
                if (url != null && !url.isEmpty()) {
                    android.util.Log.d("HomeHomeFragment", "Starting ImageLoadTask for: " + url);
                    new ImageLoadTask(imageView).execute(url);
                } else {
                    android.util.Log.w("HomeHomeFragment", "Empty image URL in ImageLoader");
                }
            }
        });
        android.util.Log.d("HomeHomeFragment", "ImageLoader set successfully");
        
        // 然后再设置标题和图片（setImages 会触发 refreshBanner）
        binding.fragmentHomeHomeBanner.setBannerTitles(listTitle);
        binding.fragmentHomeHomeBanner.setImages(listImages);
        
        binding.fragmentHomeHomeBanner.setDelayTime(2000);
        binding.fragmentHomeHomeBanner.isAutoPlay(true);
        binding.fragmentHomeHomeBanner.start();
        android.util.Log.d("HomeHomeFragment", "Banner started");
        
        binding.fragmentHomeHomeBanner.setOnPageChangeListener(new CustomBanner.OnPageChangeListener() {
            @Override
            public void onPageSelected(int position) {
                if (position >= 0 && position < listTitle.size()) {
                    binding.fragmentHomeHomeTvBanner.setText(listTitle.get(position));
                }
            }
        });
        
        binding.fragmentHomeHomeBanner.setOnBannerClickListener(new CustomBanner.OnBannerClickListener() {
            @Override
            public void OnBannerClick(int position) {
                if (jdwzListBeans != null && position >= 0 && position < jdwzListBeans.size()) {
                    Intent intent = new Intent(getActivity(), ArticleDetailActivity.class);
                    intent.putExtra("id", jdwzListBeans.get(position).getId());
                    intent.putExtra("type", jdwzListBeans.get(position).getLx());
                    startActivity(intent);
                }
            }
        });
    }

    private void initNlv() {
        List<HomeEntity.DataBeanX.WzListBean> wzList = dataBeanX.getWzList();
        BaseCommonAdapter<HomeEntity.DataBeanX.WzListBean> adapter = new BaseCommonAdapter<HomeEntity.DataBeanX.WzListBean>(getActivity(), R.layout.item_home_article, wzList) {
            @Override
            protected void convert(ViewHolder holder, HomeEntity.DataBeanX.WzListBean item, int position) {
                holder.setText(R.id.item_home_article_tv, item.getLnmc());
                NestingListView lv = holder.getView(R.id.item_home_article_nlv);
                List<HomeEntity.DataBeanX.WzListBean.DataBean> data = item.getData();
                lv.setAdapter(new BaseCommonAdapter<HomeEntity.DataBeanX.WzListBean.DataBean>(getActivity(), R.layout.item_article, data) {
                    @Override
                    protected void convert(ViewHolder holder, HomeEntity.DataBeanX.WzListBean.DataBean item, int position) {
                        holder.setText(R.id.item_article_tv_title, item.getTitle());
                        holder.setText(R.id.item_article_tv_date, item.getPubDate());
                    }
                });
                lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                        Intent intent = new Intent(getActivity(), ArticleDetailActivity.class);
                        intent.putExtra("id", data.get(position).getId());
                        intent.putExtra("type", data.get(position).getLx());
                        startActivity(intent);
                    }
                });
            }
        };
        binding.fragmentHomeHomeNlv.setAdapter(adapter);
        binding.fragmentHomeHomeSv.smoothScrollTo(0, 0);
    }

    private static class ImageLoadTask extends AsyncTask<String, Void, Bitmap> {
        private ImageView imageView;
        private String imageUrl;

        public ImageLoadTask(ImageView imageView) {
            this.imageView = imageView;
        }

        @Override
        protected Bitmap doInBackground(String... urls) {
            this.imageUrl = urls[0];
            Bitmap bitmap = null;
            HttpURLConnection connection = null;
            InputStream input = null;
            
            try {
                android.util.Log.d("ImageLoadTask", "=== Starting download ===");
                android.util.Log.d("ImageLoadTask", "URL: " + imageUrl);
                
                URL url = new URL(imageUrl);
                connection = (HttpURLConnection) url.openConnection();
                connection.setDoInput(true);
                connection.setConnectTimeout(5000);
                connection.setReadTimeout(5000);
                connection.setRequestMethod("GET");
                connection.connect();
                
                int responseCode = connection.getResponseCode();
                android.util.Log.d("ImageLoadTask", "HTTP Response Code: " + responseCode);
                
                if (responseCode == HttpURLConnection.HTTP_OK) {
                    input = connection.getInputStream();
                    bitmap = BitmapFactory.decodeStream(input);
                    
                    if (bitmap != null) {
                        android.util.Log.d("ImageLoadTask", "✓ Image loaded: " + bitmap.getWidth() + "x" + bitmap.getHeight());
                    } else {
                        android.util.Log.e("ImageLoadTask", "✗ Failed to decode bitmap");
                    }
                } else {
                    android.util.Log.e("ImageLoadTask", "✗ HTTP Error: " + responseCode);
                }
                
            } catch (IOException e) {
                android.util.Log.e("ImageLoadTask", "✗ IOException: " + e.getMessage());
                e.printStackTrace();
                return null;
            } catch (Exception e) {
                android.util.Log.e("ImageLoadTask", "✗ Exception: " + e.getMessage());
                e.printStackTrace();
                return null;
            } finally {
                if (input != null) {
                    try {
                        input.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                if (connection != null) {
                    connection.disconnect();
                }
            }
            
            return bitmap;
        }

        @Override
        protected void onPostExecute(Bitmap bitmap) {
            if (imageView == null) {
                android.util.Log.w("ImageLoadTask", "ImageView is null");
                return;
            }
            
            if (bitmap != null) {
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                imageView.setImageBitmap(bitmap);
                android.util.Log.d("ImageLoadTask", "✓ Image set to ImageView successfully");
            } else {
                android.util.Log.e("ImageLoadTask", "✗ Bitmap is null, setting placeholder");
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                imageView.setImageResource(R.drawable.bg_top);
            }
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}