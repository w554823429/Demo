package com.example.demo.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;

import java.util.ArrayList;
import java.util.List;

/**
 * 页面指示器组件
 * 支持圆形和矩形两种指示器样式
 */
public class PageIndicator extends LinearLayout implements ViewPager.OnPageChangeListener {
    
    private List<ImageView> indicators;
    private ViewPager viewPager;
    private int currentPosition = 0;
    private int indicatorCount = 0;
    
    // 指示器样式
    private Drawable normalDrawable;
    private Drawable selectedDrawable;
    
    public PageIndicator(Context context) {
        this(context, null);
    }
    
    public PageIndicator(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }
    
    private void init() {
        setOrientation(HORIZONTAL);
        setGravity(Gravity.CENTER);
        indicators = new ArrayList<>();
        
        // 设置默认的指示器样式
        normalDrawable = getContext().getResources().getDrawable(
                getContext().getResources().getIdentifier("indicator_normal", "drawable", 
                        getContext().getPackageName()));
        selectedDrawable = getContext().getResources().getDrawable(
                getContext().getResources().getIdentifier("indicator_selected", "drawable", 
                        getContext().getPackageName()));
    }
    
    /**
     * 设置指示器数量
     */
    public void setIndicatorCount(int count) {
        if (count <= 0) return;
        
        this.indicatorCount = count;
        removeAllViews();
        indicators.clear();
        
        for (int i = 0; i < count; i++) {
            ImageView indicator = new ImageView(getContext());
            indicator.setImageDrawable(i == 0 ? selectedDrawable : normalDrawable);
            
            LayoutParams params = new LayoutParams(
                    LayoutParams.WRAP_CONTENT, 
                    LayoutParams.WRAP_CONTENT
            );
            params.setMargins(8, 0, 8, 0);
            indicator.setLayoutParams(params);
            
            addView(indicator);
            indicators.add(indicator);
        }
    }
    
    /**
     * 设置当前选中的指示器
     */
    public void setCurrentPosition(int position) {
        if (position < 0 || position >= indicatorCount) return;
        
        // 更新之前的指示器
        if (currentPosition < indicators.size()) {
            indicators.get(currentPosition).setImageDrawable(normalDrawable);
        }
        
        // 更新当前指示器
        currentPosition = position;
        if (currentPosition < indicators.size()) {
            indicators.get(currentPosition).setImageDrawable(selectedDrawable);
        }
    }
    
    /**
     * 绑定ViewPager
     */
    public void setViewPager(ViewPager viewPager) {
        this.viewPager = viewPager;
        if (viewPager != null && viewPager.getAdapter() != null) {
            setIndicatorCount(viewPager.getAdapter().getCount());
            viewPager.addOnPageChangeListener(this);
        }
    }
    
    /**
     * 设置指示器样式
     */
    public void setIndicatorDrawables(Drawable normal, Drawable selected) {
        this.normalDrawable = normal;
        this.selectedDrawable = selected;
        
        // 更新所有指示器样式
        for (int i = 0; i < indicators.size(); i++) {
            indicators.get(i).setImageDrawable(i == currentPosition ? selectedDrawable : normalDrawable);
        }
    }
    
    @Override
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        // 可以在这里添加滑动过程中的指示器动画效果
    }
    
    @Override
    public void onPageSelected(int position) {
        setCurrentPosition(position);
    }
    
    @Override
    public void onPageScrollStateChanged(int state) {
        // 可以在这里处理滑动状态变化
    }
}