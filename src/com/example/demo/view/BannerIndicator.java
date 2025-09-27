package com.example.demo.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;

import com.example.demo.R;

/**
 * 轮播图指示器
 */
public class BannerIndicator {
    
    private Context context;
    private LinearLayout indicatorContainer;
    private int count;
    private int currentPosition = 0;

    public BannerIndicator(Context context, LinearLayout container) {
        this.context = context;
        this.indicatorContainer = container;
    }

    /**
     * 初始化指示器
     * @param count 指示器数量
     */
    public void initIndicator(int count) {
        this.count = count;
        indicatorContainer.removeAllViews();
        
        for (int i = 0; i < count; i++) {
            ImageView indicator = new ImageView(context);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            
            if (i != 0) {
                params.leftMargin = dp2px(8);
            }
            
            indicator.setLayoutParams(params);
            indicator.setImageResource(i == 0 ? R.drawable.indicator_selected : R.drawable.indicator_unselected);
            indicatorContainer.addView(indicator);
        }
    }

    /**
     * 更新指示器状态
     * @param position 当前位置
     */
    public void updateIndicator(int position) {
        if (indicatorContainer.getChildCount() == 0) {
            return;
        }
        
        // 重置所有指示器为未选中状态
        for (int i = 0; i < indicatorContainer.getChildCount(); i++) {
            ImageView indicator = (ImageView) indicatorContainer.getChildAt(i);
            indicator.setImageResource(R.drawable.indicator_unselected);
        }
        
        // 设置当前指示器为选中状态
        if (position >= 0 && position < indicatorContainer.getChildCount()) {
            ImageView currentIndicator = (ImageView) indicatorContainer.getChildAt(position);
            currentIndicator.setImageResource(R.drawable.indicator_selected);
        }
        
        currentPosition = position;
    }

    /**
     * 获取当前位置
     */
    public int getCurrentPosition() {
        return currentPosition;
    }

    /**
     * dp转px
     */
    private int dp2px(float dpValue) {
        final float scale = context.getResources().getDisplayMetrics().density;
        return (int) (dpValue * scale + 0.5f);
    }
}