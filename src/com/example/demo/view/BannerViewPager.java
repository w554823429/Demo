package com.example.demo.view;

import android.content.Context;
import android.support.v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.MotionEvent;

/**
 * 自定义轮播图ViewPager
 * 支持自动轮播和触摸控制
 */
public class BannerViewPager extends ViewPager {

    private boolean isAutoScroll = false;
    private boolean isStopByTouch = false;
    private boolean isScrollble = true;

    public BannerViewPager(Context context) {
        super(context);
    }

    public BannerViewPager(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override
    public boolean onTouchEvent(MotionEvent ev) {
        if (!isScrollble) {
            return false;
        }
        
        switch (ev.getAction()) {
            case MotionEvent.ACTION_DOWN:
                if (isAutoScroll) {
                    isStopByTouch = true;
                }
                break;
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL:
                if (isAutoScroll && isStopByTouch) {
                    isStopByTouch = false;
                }
                break;
        }
        return super.onTouchEvent(ev);
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        if (!isScrollble) {
            return false;
        }
        
        switch (ev.getAction()) {
            case MotionEvent.ACTION_DOWN:
                if (isAutoScroll) {
                    isStopByTouch = true;
                }
                break;
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL:
                if (isAutoScroll && isStopByTouch) {
                    isStopByTouch = false;
                }
                break;
        }
        return super.onInterceptTouchEvent(ev);
    }

    public void setAutoScroll(boolean isAutoScroll) {
        this.isAutoScroll = isAutoScroll;
    }

    public boolean isStopByTouch() {
        return isStopByTouch;
    }

    public boolean isScrollble() {
        return isScrollble;
    }

    public void setScrollble(boolean isScrollble) {
        this.isScrollble = isScrollble;
    }
}