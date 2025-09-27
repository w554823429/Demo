package com.example.demo;

import android.os.Bundle;
import android.os.Handler;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentPagerAdapter;
import android.support.v4.view.ViewPager;
import android.view.View;
import android.widget.Toast;

import com.example.demo.bean.SmartWatchData;
import com.example.demo.fragment.SmartWatchFragment;
import com.example.demo.view.PageIndicator;
import com.example.demo.view.SmartWatchBannerViewPager;

import java.util.ArrayList;
import java.util.List;

/**
 * 智能手表Banner效果演示Activity
 */
public class SmartWatchBannerActivity extends FragmentActivity {
    
    private SmartWatchBannerViewPager bannerViewPager;
    private PageIndicator pageIndicator;
    private List<SmartWatchData> smartWatchDataList;
    private Handler handler;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_smartwatch_banner);
        
        initData();
        initViews();
        setupBanner();
    }
    
    private void initData() {
        smartWatchDataList = new ArrayList<>();
        handler = new Handler();
        
        // 创建示例数据
        smartWatchDataList.add(new SmartWatchData(
                "75%", "MAY 26", "10", "08", "328", "7645", "3.66", "HUAWEI", "WATCH FACE"
        ));
        
        smartWatchDataList.add(new SmartWatchData(
                "82%", "MAY 27", "14", "30", "1250", "8920", "5.2", "APPLE", "WATCH FACE"
        ));
        
        smartWatchDataList.add(new SmartWatchData(
                "68%", "MAY 28", "09", "15", "890", "6540", "2.8", "SAMSUNG", "WATCH FACE"
        ));
    }
    
    private void initViews() {
        bannerViewPager = (SmartWatchBannerViewPager) findViewById(R.id.banner_viewpager);
        pageIndicator = (PageIndicator) findViewById(R.id.indicator_container);
        
        // 设置点击事件
        bannerViewPager.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int currentPosition = bannerViewPager.getCurrentItem();
                SmartWatchData currentData = smartWatchDataList.get(currentPosition);
                Toast.makeText(SmartWatchBannerActivity.this, 
                        "当前显示: " + currentData.getBrand() + " 智能手表", 
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
    
    private void setupBanner() {
        // 设置ViewPager适配器
        bannerViewPager.setAdapter(new FragmentPagerAdapter(getSupportFragmentManager()) {
            @Override
            public Fragment getItem(int position) {
                return SmartWatchFragment.newInstance(smartWatchDataList.get(position));
            }
            
            @Override
            public int getCount() {
                return smartWatchDataList.size();
            }
        });
        
        // 设置指示器
        pageIndicator.setIndicatorCount(smartWatchDataList.size());
        pageIndicator.setViewPager(bannerViewPager);
        
        // 开始自动轮播
        bannerViewPager.setAutoScroll(true);
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        if (bannerViewPager != null) {
            bannerViewPager.startAutoScroll();
        }
    }
    
    @Override
    protected void onPause() {
        super.onPause();
        if (bannerViewPager != null) {
            bannerViewPager.stopAutoScroll();
        }
    }
    
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }
}