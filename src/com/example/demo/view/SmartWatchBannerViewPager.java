package com.example.demo.view;

import android.content.Context;
import android.support.v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

import java.lang.reflect.Field;

/**
 * 智能手表风格的Banner ViewPager
 * 支持自动轮播和页面切换动画
 */
public class SmartWatchBannerViewPager extends ViewPager {
    
    private static final int AUTO_SCROLL_DELAY = 3000; // 自动轮播延迟时间
    private AutoScrollRunnable autoScrollRunnable;
    private boolean isAutoScroll = true;
    
    public SmartWatchBannerViewPager(Context context) {
        this(context, null);
    }
    
    public SmartWatchBannerViewPager(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }
    
    private void init() {
        // 设置页面切换动画
        setPageTransformer(true, new SmartWatchPageTransformer());
        // 设置滑动速度
        setScrollerDuration();
    }
    
    /**
     * 设置滑动速度
     */
    private void setScrollerDuration() {
        try {
            Field field = ViewPager.class.getDeclaredField("mScroller");
            field.setAccessible(true);
            FixedSpeedScroller scroller = new FixedSpeedScroller(getContext(),
                    new DecelerateInterpolator());
            field.set(this, scroller);
            scroller.setmDuration(500); // 设置滑动动画时长
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * 开始自动轮播
     */
    public void startAutoScroll() {
        if (isAutoScroll && getAdapter() != null && getAdapter().getCount() > 1) {
            stopAutoScroll();
            autoScrollRunnable = new AutoScrollRunnable();
            postDelayed(autoScrollRunnable, AUTO_SCROLL_DELAY);
        }
    }
    
    /**
     * 停止自动轮播
     */
    public void stopAutoScroll() {
        if (autoScrollRunnable != null) {
            removeCallbacks(autoScrollRunnable);
            autoScrollRunnable = null;
        }
    }
    
    /**
     * 设置是否自动轮播
     */
    public void setAutoScroll(boolean autoScroll) {
        this.isAutoScroll = autoScroll;
        if (autoScroll) {
            startAutoScroll();
        } else {
            stopAutoScroll();
        }
    }
    
    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isAutoScroll) {
            startAutoScroll();
        }
    }
    
    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopAutoScroll();
    }
    
    /**
     * 自动轮播任务
     */
    private class AutoScrollRunnable implements Runnable {
        @Override
        public void run() {
            if (getAdapter() != null && getAdapter().getCount() > 1) {
                int currentItem = getCurrentItem();
                int nextItem = (currentItem + 1) % getAdapter().getCount();
                setCurrentItem(nextItem, true);
                postDelayed(this, AUTO_SCROLL_DELAY);
            }
        }
    }
    
    /**
     * 智能手表风格的页面切换动画
     */
    private class SmartWatchPageTransformer implements PageTransformer {
        private static final float MIN_SCALE = 0.8f;
        private static final float MIN_ALPHA = 0.5f;
        
        @Override
        public void transformPage(View view, float position) {
            int pageWidth = view.getWidth();
            int pageHeight = view.getHeight();
            
            if (position < -1) { // [-Infinity,-1)
                // 页面在屏幕左侧很远的地方
                view.setAlpha(0);
                view.setScaleX(MIN_SCALE);
                view.setScaleY(MIN_SCALE);
            } else if (position <= 0) { // [-1,0]
                // 页面从左侧滑入
                view.setAlpha(1 + position * (1 - MIN_ALPHA));
                view.setScaleX(1 + position * (1 - MIN_SCALE));
                view.setScaleY(1 + position * (1 - MIN_SCALE));
                view.setTranslationX(0);
            } else if (position <= 1) { // (0,1]
                // 页面向右侧滑出
                view.setAlpha(1 - position * (1 - MIN_ALPHA));
                view.setScaleX(1 - position * (1 - MIN_SCALE));
                view.setScaleY(1 - position * (1 - MIN_SCALE));
                view.setTranslationX(-pageWidth * position * 0.5f);
            } else { // (1,+Infinity]
                // 页面在屏幕右侧很远的地方
                view.setAlpha(0);
                view.setScaleX(MIN_SCALE);
                view.setScaleY(MIN_SCALE);
            }
        }
    }
}