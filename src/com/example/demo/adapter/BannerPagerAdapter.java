package com.example.demo.adapter;

import android.content.Context;
import android.support.v4.view.PagerAdapter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.demo.R;
import com.example.demo.bean.BannerItem;
import com.nostra13.universalimageloader.core.ImageLoader;

import java.util.List;

/**
 * 轮播图适配器
 */
public class BannerPagerAdapter extends PagerAdapter {

    private Context context;
    private List<BannerItem> bannerItems;
    private LayoutInflater inflater;
    private OnBannerItemClickListener onItemClickListener;

    public interface OnBannerItemClickListener {
        void onItemClick(int position, BannerItem item);
    }

    public BannerPagerAdapter(Context context, List<BannerItem> bannerItems) {
        this.context = context;
        this.bannerItems = bannerItems;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return bannerItems == null ? 0 : bannerItems.size();
    }

    @Override
    public boolean isViewFromObject(View view, Object object) {
        return view == object;
    }

    @Override
    public Object instantiateItem(ViewGroup container, final int position) {
        View itemView = inflater.inflate(R.layout.item_banner, container, false);
        
        ImageView bannerImage = (ImageView) itemView.findViewById(R.id.banner_image);
        TextView bannerTitle = (TextView) itemView.findViewById(R.id.banner_title);
        
        final BannerItem item = bannerItems.get(position);
        
        // 设置标题
        if (item.getTitle() != null) {
            bannerTitle.setText(item.getTitle());
        }
        
        // 加载图片
        if (item.getImageResId() != 0) {
            // 加载本地图片
            bannerImage.setImageResource(item.getImageResId());
        } else if (item.getImageUrl() != null && !item.getImageUrl().isEmpty()) {
            // 加载网络图片
            ImageLoader.getInstance().displayImage(item.getImageUrl(), bannerImage);
        }
        
        // 设置点击事件
        itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (onItemClickListener != null) {
                    onItemClickListener.onItemClick(position, item);
                }
            }
        });
        
        container.addView(itemView);
        return itemView;
    }

    @Override
    public void destroyItem(ViewGroup container, int position, Object object) {
        container.removeView((View) object);
    }

    public void setOnBannerItemClickListener(OnBannerItemClickListener listener) {
        this.onItemClickListener = listener;
    }
}