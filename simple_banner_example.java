/**
 * 简化版Banner轮播图实现示例
 * 展示核心实现原理
 */

// 1. 指示器实现核心代码
public class SimpleBannerIndicator {
    
    public void createIndicators(LinearLayout container, int count) {
        container.removeAllViews();
        
        for (int i = 0; i < count; i++) {
            View indicator = new View(context);
            // 设置尺寸：选中16dp宽，未选中8dp宽，都是4dp高
            int width = (i == 0) ? dp2px(16) : dp2px(8);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(width, dp2px(4));
            
            if (i > 0) params.leftMargin = dp2px(8); // 设置间距
            
            indicator.setLayoutParams(params);
            // 设置颜色：选中白色，未选中半透明
            indicator.setBackgroundColor(i == 0 ? 0xFFFFFFFF : 0x4DFFFFFF);
            
            container.addView(indicator);
        }
    }
    
    public void updateIndicator(LinearLayout container, int position) {
        for (int i = 0; i < container.getChildCount(); i++) {
            View indicator = container.getChildAt(i);
            // 更新宽度和颜色
            ViewGroup.LayoutParams params = indicator.getLayoutParams();
            params.width = (i == position) ? dp2px(16) : dp2px(8);
            indicator.setLayoutParams(params);
            indicator.setBackgroundColor(
                i == position ? 0xFFFFFFFF : 0x4DFFFFFF
            );
        }
    }
}

// 2. 自动轮播核心代码
public class SimpleBannerAutoScroll {
    
    private Handler handler = new Handler();
    private Runnable autoScrollRunnable = new Runnable() {
        @Override
        public void run() {
            if (isAutoPlay && !isUserTouching) {
                // 切换到下一页
                int current = viewPager.getCurrentItem();
                int next = (current + 1) % pageCount;
                viewPager.setCurrentItem(next, true);
                
                // 继续下一次自动滚动
                handler.postDelayed(this, 3000);
            }
        }
    };
    
    public void startAutoScroll() {
        isAutoPlay = true;
        handler.postDelayed(autoScrollRunnable, 3000);
    }
    
    public void stopAutoScroll() {
        isAutoPlay = false;
        handler.removeCallbacks(autoScrollRunnable);
    }
    
    // 触摸时暂停
    private boolean isUserTouching = false;
    
    @Override
    public boolean onTouchEvent(MotionEvent event) {
        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:
                isUserTouching = true;
                break;
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL:
                isUserTouching = false;
                break;
        }
        return super.onTouchEvent(event);
    }
}

// 3. 页面切换动画核心代码
public class SimpleBannerTransformer implements ViewPager.PageTransformer {
    
    @Override
    public void transformPage(View page, float position) {
        // position值说明：
        // -1: 页面完全在左边（不可见）
        //  0: 页面在中心（完全可见）
        //  1: 页面完全在右边（不可见）
        
        if (position <= 1 && position >= -1) {
            // 计算缩放比例（0.85 - 1.0）
            float scale = 0.85f + (1 - Math.abs(position)) * 0.15f;
            
            // 应用缩放
            page.setScaleX(scale);
            page.setScaleY(scale);
            
            // 计算透明度（0.5 - 1.0）
            float alpha = 0.5f + (1 - Math.abs(position)) * 0.5f;
            page.setAlpha(alpha);
        } else {
            // 完全不可见的页面
            page.setAlpha(0);
        }
    }
}

// 4. 使用示例
public class BannerUsageExample extends Activity {
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // 初始化ViewPager
        ViewPager viewPager = findViewById(R.id.viewpager);
        LinearLayout indicatorContainer = findViewById(R.id.indicators);
        
        // 设置适配器
        List<String> images = Arrays.asList("image1.jpg", "image2.jpg", "image3.jpg");
        BannerAdapter adapter = new BannerAdapter(images);
        viewPager.setAdapter(adapter);
        
        // 创建指示器
        SimpleBannerIndicator indicator = new SimpleBannerIndicator();
        indicator.createIndicators(indicatorContainer, images.size());
        
        // 监听页面切换
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageSelected(int position) {
                indicator.updateIndicator(indicatorContainer, position);
            }
            
            // 其他方法...
        });
        
        // 设置切换动画
        viewPager.setPageTransformer(true, new SimpleBannerTransformer());
        
        // 开始自动轮播
        SimpleBannerAutoScroll autoScroll = new SimpleBannerAutoScroll();
        autoScroll.startAutoScroll();
    }
}

/*
核心实现要点：

1. 指示器效果：
   - 使用LinearLayout水平排列多个View
   - 选中状态：白色长条（16dp宽）
   - 未选中状态：半透明短条（8dp宽）
   - 切换时动态改变宽度和颜色

2. 自动轮播：
   - Handler + Runnable实现定时器
   - 触摸时暂停，松开后继续
   - 循环切换（取模运算）

3. 切换动画：
   - PageTransformer接口实现
   - 根据position值计算缩放和透明度
   - 创造3D层次感效果

4. 性能优化：
   - 及时清理Handler回调
   - 生命周期管理
   - 图片加载优化
*/