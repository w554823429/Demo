package com.example.demo.bean;

/**
 * 轮播图数据模型
 */
public class BannerItem {
    private String imageUrl;
    private String title;
    private String description;
    private int imageResId; // 本地图片资源ID

    public BannerItem() {
    }

    public BannerItem(String imageUrl, String title) {
        this.imageUrl = imageUrl;
        this.title = title;
    }

    public BannerItem(int imageResId, String title) {
        this.imageResId = imageResId;
        this.title = title;
    }

    public BannerItem(String imageUrl, String title, String description) {
        this.imageUrl = imageUrl;
        this.title = title;
        this.description = description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getImageResId() {
        return imageResId;
    }

    public void setImageResId(int imageResId) {
        this.imageResId = imageResId;
    }
}