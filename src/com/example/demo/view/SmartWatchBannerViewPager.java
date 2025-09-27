package com.example.demo.view;

import android.content.Context;
import android.support.v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

import java.lang.reflect.Field;

/**
 * 智能手表风格的Banner ViewPager
 * 实现平滑滑动和页面切换效果
 */
public class SmartWatchBannerViewPager extends ViewPager {

    private FixedSpeedScroller mScroller;
    private boolean isScrolling = false;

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
            mScroller = new FixedSpeedScroller(getContext(), new DecelerateInterpolator());
            field.set(this, mScroller);
            mScroller.setmDuration(500); // 设置滑动时间为500ms
        } catch (Exception e) {
            e.printStackTrace();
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
                // 完全在屏幕左侧
                view.setAlpha(0);
                view.setScaleX(MIN_SCALE);
                view.setScaleY(MIN_SCALE);
            } else if (position <= 0) { // [-1,0]
                // 从左侧滑入
                view.setAlpha(1 + position * (1 - MIN_ALPHA));
                view.setTranslationX(pageWidth * -position * 0.5f);
                
                float scaleFactor = MIN_SCALE + (1 - MIN_SCALE) * (1 + position);
                view.setScaleX(scaleFactor);
                view.setScaleY(scaleFactor);
            } else if (position <= 1) { // (0,1]
                // 向右侧滑出
                view.setAlpha(1 - position * (1 - MIN_ALPHA));
                view.setTranslationX(pageWidth * -position * 0.5f);
                
                float scaleFactor = MIN_SCALE + (1 - MIN_SCALE) * (1 - position);
                view.setScaleX(scaleFactor);
                view.setScaleY(scaleFactor);
            } else { // (1,+Infinity]
                // 完全在屏幕右侧
                view.setAlpha(0);
                view.setScaleX(MIN_SCALE);
                view.setScaleY(MIN_SCALE);
            }
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent ev) {
        switch (ev.getAction()) {
            case MotionEvent.ACTION_DOWN:
                isScrolling = false;
                break;
            case MotionEvent.ACTION_MOVE:
                isScrolling = true;
                break;
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL:
                isScrolling = false;
                break;
        }
        return super.onTouchEvent(ev);
    }

    public boolean isScrolling() {
        return isScrolling;
    }
}