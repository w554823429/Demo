package com.example.demo;

import android.os.Bundle;
import android.os.Handler;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentPagerAdapter;
import android.support.v4.view.ViewPager;
import android.view.View;
import android.widget.LinearLayout;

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

    private SmartWatchBannerViewPager mBannerViewPager;
    private PageIndicator mPageIndicator;
    private LinearLayout mIndicatorContainer;
    
    private List<SmartWatchData> mSmartWatchDataList;
    private Handler mHandler = new Handler();
    private Runnable mAutoScrollRunnable;
    private boolean mIsAutoScroll = true;
    private int mCurrentPosition = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_smartwatch_banner);
        
        initData();
        initViews();
        setupBanner();
        startAutoScroll();
    }

    /**
     * 初始化数据
     */
    private void initData() {
        mSmartWatchDataList = new ArrayList<>();
        
        // 创建三个不同的智能手表数据
        mSmartWatchDataList.add(new SmartWatchData(
            "75%", "MAY 26", "10", "08", "328", "7645", "3.66", "HUAWEI", "WATCH FACE"
        ));
        
        mSmartWatchDataList.add(new SmartWatchData(
            "82%", "MAY 27", "14", "32", "1250", "8920", "5.2", "APPLE", "WATCH FACE"
        ));
        
        mSmartWatchDataList.add(new SmartWatchData(
            "68%", "MAY 28", "09", "15", "890", "6540", "2.8", "SAMSUNG", "WATCH FACE"
        ));
    }

    /**
     * 初始化视图
     */
    private void initViews() {
        mBannerViewPager = findViewById(R.id.banner_viewpager);
        mIndicatorContainer = findViewById(R.id.indicator_container);
        
        // 创建页面指示器
        mPageIndicator = new PageIndicator(this);
        mIndicatorContainer.addView(mPageIndicator);
    }

    /**
     * 设置Banner
     */
    private void setupBanner() {
        // 设置ViewPager适配器
        mBannerViewPager.setAdapter(new FragmentPagerAdapter(getSupportFragmentManager()) {
            @Override
            public Fragment getItem(int position) {
                return SmartWatchFragment.newInstance(mSmartWatchDataList.get(position));
            }

            @Override
            public int getCount() {
                return mSmartWatchDataList.size();
            }
        });

        // 设置页面指示器
        mPageIndicator.setViewPager(mBannerViewPager);
        mPageIndicator.setIndicatorDrawables(
            getResources().getDrawable(R.drawable.indicator_normal),
            getResources().getDrawable(R.drawable.indicator_selected)
        );
        mPageIndicator.setIndicatorSpacing(16);

        // 设置页面切换监听
        mBannerViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                // 可以在这里添加页面滚动时的效果
            }

            @Override
            public void onPageSelected(int position) {
                mCurrentPosition = position;
                // 停止自动滚动，重新开始计时
                stopAutoScroll();
                startAutoScroll();
            }

            @Override
            public void onPageScrollStateChanged(int state) {
                // 页面滚动状态改变时的处理
                if (state == ViewPager.SCROLL_STATE_DRAGGING) {
                    stopAutoScroll();
                } else if (state == ViewPager.SCROLL_STATE_IDLE) {
                    startAutoScroll();
                }
            }
        });
    }

    /**
     * 开始自动滚动
     */
    private void startAutoScroll() {
        if (!mIsAutoScroll) return;
        
        stopAutoScroll(); // 先停止之前的滚动
        
        mAutoScrollRunnable = new Runnable() {
            @Override
            public void run() {
                if (mIsAutoScroll) {
                    mCurrentPosition = (mCurrentPosition + 1) % mSmartWatchDataList.size();
                    mBannerViewPager.setCurrentItem(mCurrentPosition, true);
                    mHandler.postDelayed(this, 3000); // 3秒后切换到下一页
                }
            }
        };
        
        mHandler.postDelayed(mAutoScrollRunnable, 3000);
    }

    /**
     * 停止自动滚动
     */
    private void stopAutoScroll() {
        if (mAutoScrollRunnable != null) {
            mHandler.removeCallbacks(mAutoScrollRunnable);
            mAutoScrollRunnable = null;
        }
    }

    /**
     * 暂停自动滚动
     */
    public void pauseAutoScroll() {
        mIsAutoScroll = false;
        stopAutoScroll();
    }

    /**
     * 恢复自动滚动
     */
    public void resumeAutoScroll() {
        mIsAutoScroll = true;
        startAutoScroll();
    }

    @Override
    protected void onResume() {
        super.onResume();
        resumeAutoScroll();
    }

    @Override
    protected void onPause() {
        super.onPause();
        pauseAutoScroll();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopAutoScroll();
    }

    /**
     * 点击事件处理
     */
    public void onBannerClick(View view) {
        // 可以在这里处理点击事件，比如跳转到详情页面
        // 根据当前页面显示不同的内容
        SmartWatchData currentData = mSmartWatchDataList.get(mCurrentPosition);
        // 处理点击逻辑
    }
}