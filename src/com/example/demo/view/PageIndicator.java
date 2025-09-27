package com.example.demo.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;

/**
 * 页面指示器组件
 * 支持圆形和矩形两种指示器样式
 */
public class PageIndicator extends LinearLayout implements ViewPager.OnPageChangeListener {

    private Context mContext;
    private ViewPager mViewPager;
    private int mCount;
    private int mCurrentPosition = 0;
    private Drawable mNormalDrawable;
    private Drawable mSelectedDrawable;
    private int mIndicatorSpacing = 12; // 指示器间距

    public PageIndicator(Context context) {
        this(context, null);
    }

    public PageIndicator(Context context, AttributeSet attrs) {
        super(context, attrs);
        mContext = context;
        init();
    }

    private void init() {
        setOrientation(HORIZONTAL);
        setGravity(Gravity.CENTER);
    }

    /**
     * 设置ViewPager
     */
    public void setViewPager(ViewPager viewPager) {
        if (viewPager == null) {
            return;
        }
        
        mViewPager = viewPager;
        mViewPager.addOnPageChangeListener(this);
        mCount = mViewPager.getAdapter().getCount();
        createIndicators();
    }

    /**
     * 设置指示器样式
     */
    public void setIndicatorDrawables(Drawable normalDrawable, Drawable selectedDrawable) {
        mNormalDrawable = normalDrawable;
        mSelectedDrawable = selectedDrawable;
        updateIndicators();
    }

    /**
     * 设置指示器间距
     */
    public void setIndicatorSpacing(int spacing) {
        mIndicatorSpacing = spacing;
        updateIndicators();
    }

    /**
     * 创建指示器
     */
    private void createIndicators() {
        removeAllViews();
        
        for (int i = 0; i < mCount; i++) {
            ImageView indicator = new ImageView(mContext);
            indicator.setImageDrawable(i == mCurrentPosition ? mSelectedDrawable : mNormalDrawable);
            
            LayoutParams params = new LayoutParams(
                LayoutParams.WRAP_CONTENT,
                LayoutParams.WRAP_CONTENT
            );
            
            if (i > 0) {
                params.leftMargin = mIndicatorSpacing;
            }
            
            indicator.setLayoutParams(params);
            addView(indicator);
        }
    }

    /**
     * 更新指示器状态
     */
    private void updateIndicators() {
        for (int i = 0; i < getChildCount(); i++) {
            ImageView indicator = (ImageView) getChildAt(i);
            if (i == mCurrentPosition) {
                indicator.setImageDrawable(mSelectedDrawable);
            } else {
                indicator.setImageDrawable(mNormalDrawable);
            }
        }
    }

    @Override
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        // 可以在这里实现指示器的平滑过渡效果
    }

    @Override
    public void onPageSelected(int position) {
        mCurrentPosition = position;
        updateIndicators();
    }

    @Override
    public void onPageScrollStateChanged(int state) {
        // 页面滚动状态改变时的处理
    }

    /**
     * 设置当前页面
     */
    public void setCurrentItem(int position) {
        if (position >= 0 && position < mCount) {
            mCurrentPosition = position;
            updateIndicators();
        }
    }
}