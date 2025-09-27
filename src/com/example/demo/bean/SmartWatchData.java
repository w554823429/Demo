package com.example.demo.bean;

/**
 * 智能手表数据模型
 */
public class SmartWatchData {
    private String battery;      // 电池电量
    private String date;         // 日期
    private String hour;         // 小时
    private String minute;       // 分钟
    private String steps;        // 步数
    private String distance;     // 距离
    private String distanceValue; // 距离值
    private String brand;        // 品牌
    private String watchFace;    // 表盘类型

    public SmartWatchData() {
    }

    public SmartWatchData(String battery, String date, String hour, String minute, 
                         String steps, String distance, String distanceValue, 
                         String brand, String watchFace) {
        this.battery = battery;
        this.date = date;
        this.hour = hour;
        this.minute = minute;
        this.steps = steps;
        this.distance = distance;
        this.distanceValue = distanceValue;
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

    public String getSteps() {
        return steps;
    }

    public void setSteps(String steps) {
        this.steps = steps;
    }

    public String getDistance() {
        return distance;
    }

    public void setDistance(String distance) {
        this.distance = distance;
    }

    public String getDistanceValue() {
        return distanceValue;
    }

    public void setDistanceValue(String distanceValue) {
        this.distanceValue = distanceValue;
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