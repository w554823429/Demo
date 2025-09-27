package com.example.demo;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.v4.view.ViewPager;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.example.demo.adapter.BannerPagerAdapter;
import com.example.demo.bean.BannerItem;
import com.example.demo.view.BannerIndicator;
import com.example.demo.view.BannerPageTransformer;
import com.example.demo.view.BannerViewPager;

import java.util.ArrayList;
import java.util.List;

/**
 * 轮播图Activity
 * 实现自动轮播、指示器、手动控制等功能
 */
public class BannerActivity extends Activity {

    private BannerViewPager bannerViewPager;
    private BannerIndicator bannerIndicator;
    private BannerPagerAdapter adapter;
    private List<BannerItem> bannerItems;
    
    private Button btnAutoPlay;
    private Button btnStopPlay;
    
    private boolean isAutoPlay = false;
    private static final int AUTO_SCROLL_DELAY = 3000; // 3秒自动切换
    private static final int MSG_AUTO_SCROLL = 1001;
    
    private Handler autoScrollHandler = new Handler() {
        @Override
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            if (msg.what == MSG_AUTO_SCROLL && isAutoPlay) {
                if (!bannerViewPager.isStopByTouch()) {
                    int currentItem = bannerViewPager.getCurrentItem();
                    int nextItem = (currentItem + 1) % bannerItems.size();
                    bannerViewPager.setCurrentItem(nextItem, true);
                }
                sendEmptyMessageDelayed(MSG_AUTO_SCROLL, AUTO_SCROLL_DELAY);
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_banner);
        
        initViews();
        initData();
        setupBanner();
        setupControls();
    }

    private void initViews() {
        bannerViewPager = (BannerViewPager) findViewById(R.id.banner_viewpager);
        LinearLayout indicatorContainer = (LinearLayout) findViewById(R.id.indicator_container);
        bannerIndicator = new BannerIndicator(this, indicatorContainer);
        
        btnAutoPlay = (Button) findViewById(R.id.btn_auto_play);
        btnStopPlay = (Button) findViewById(R.id.btn_stop_play);
    }

    private void initData() {
        bannerItems = new ArrayList<>();
        
        // 添加示例数据（使用Android系统图标作为示例）
        bannerItems.add(new BannerItem(R.drawable.ic_launcher, "智能手表 - 运动模式"));
        bannerItems.add(new BannerItem(R.drawable.ic_launcher, "健康监测 - 心率追踪"));
        bannerItems.add(new BannerItem(R.drawable.ic_launcher, "时尚设计 - 多种表盘"));
        bannerItems.add(new BannerItem(R.drawable.ic_launcher, "长久续航 - 7天待机"));
        
        // 如果有网络图片，可以这样添加：
        // bannerItems.add(new BannerItem("https://example.com/image1.jpg", "网络图片标题"));
    }

    private void setupBanner() {
        // 设置适配器
        adapter = new BannerPagerAdapter(this, bannerItems);
        bannerViewPager.setAdapter(adapter);
        
        // 初始化指示器
        bannerIndicator.initIndicator(bannerItems.size());
        
        // 设置页面变化监听
        bannerViewPager.setOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                // 页面滚动时的回调
            }

            @Override
            public void onPageSelected(int position) {
                // 更新指示器
                bannerIndicator.updateIndicator(position);
                Log.d("Banner", "Page selected: " + position);
            }

            @Override
            public void onPageScrollStateChanged(int state) {
                // 页面滚动状态改变时的回调
            }
        });
        
        // 设置点击事件
        adapter.setOnBannerItemClickListener(new BannerPagerAdapter.OnBannerItemClickListener() {
            @Override
            public void onItemClick(int position, BannerItem item) {
                Toast.makeText(BannerActivity.this, 
                    "点击了: " + item.getTitle(), 
                    Toast.LENGTH_SHORT).show();
            }
        });
        
        // 设置为自动滚动模式
        bannerViewPager.setAutoScroll(true);
        
        // 设置页面切换动画
        bannerViewPager.setPageTransformer(true, new BannerPageTransformer());
    }

    private void setupControls() {
        btnAutoPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startAutoPlay();
            }
        });
        
        btnStopPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stopAutoPlay();
            }
        });
        
        // 默认开始自动播放
        startAutoPlay();
    }

    /**
     * 开始自动播放
     */
    private void startAutoPlay() {
        if (!isAutoPlay) {
            isAutoPlay = true;
            autoScrollHandler.sendEmptyMessageDelayed(MSG_AUTO_SCROLL, AUTO_SCROLL_DELAY);
            btnAutoPlay.setEnabled(false);
            btnStopPlay.setEnabled(true);
            Toast.makeText(this, "开始自动播放", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * 停止自动播放
     */
    private void stopAutoPlay() {
        if (isAutoPlay) {
            isAutoPlay = false;
            autoScrollHandler.removeMessages(MSG_AUTO_SCROLL);
            btnAutoPlay.setEnabled(true);
            btnStopPlay.setEnabled(false);
            Toast.makeText(this, "停止自动播放", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (isAutoPlay) {
            autoScrollHandler.sendEmptyMessageDelayed(MSG_AUTO_SCROLL, AUTO_SCROLL_DELAY);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        autoScrollHandler.removeMessages(MSG_AUTO_SCROLL);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        autoScrollHandler.removeMessages(MSG_AUTO_SCROLL);
    }
}