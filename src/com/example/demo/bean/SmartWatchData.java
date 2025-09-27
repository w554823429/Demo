package com.example.demo.bean;

/**
 * 智能手表数据模型
 */
public class SmartWatchData {
    
    private String battery;          // 电池电量
    private String date;             // 日期
    private String hour;             // 小时
    private String minute;           // 分钟
    private String stepsLeft;        // 左侧步数
    private String stepsRight;       // 右侧步数
    private String distance;         // 距离
    private String brand;            // 品牌
    private String watchFace;        // 表盘标识
    
    public SmartWatchData() {}
    
    public SmartWatchData(String battery, String date, String hour, String minute, 
                         String stepsLeft, String stepsRight, String distance, 
                         String brand, String watchFace) {
        this.battery = battery;
        this.date = date;
        this.hour = hour;
        this.minute = minute;
        this.stepsLeft = stepsLeft;
        this.stepsRight = stepsRight;
        this.distance = distance;
        this.brand = brand;
        this.watchFace = watchFace;
    }
    
    // Getters and Setters
    public String getBattery() {
        return battery;
    }
    
    public void setBattery(String battery) {
        this.battery = battery;
    }
    
    public String getDate() {
        return date;
    }
    
    public void setDate(String date) {
        this.date = date;
    }
    
    public String getHour() {
        return hour;
    }
    
    public void setHour(String hour) {
        this.hour = hour;
    }
    
    public String getMinute() {
        return minute;
    }
    
    public void setMinute(String minute) {
        this.minute = minute;
    }
    
    public String getStepsLeft() {
        return stepsLeft;
    }
    
    public void setStepsLeft(String stepsLeft) {
        this.stepsLeft = stepsLeft;
    }
    
    public String getStepsRight() {
        return stepsRight;
    }
    
    public void setStepsRight(String stepsRight) {
        this.stepsRight = stepsRight;
    }
    
    public String getDistance() {
        return distance;
    }
    
    public void setDistance(String distance) {
        this.distance = distance;
    }
    
    public String getBrand() {
        return brand;
    }
    
    public void setBrand(String brand) {
        this.brand = brand;
    }
    
    public String getWatchFace() {
        return watchFace;
    }
    
    public void setWatchFace(String watchFace) {
        this.watchFace = watchFace;
    }
}