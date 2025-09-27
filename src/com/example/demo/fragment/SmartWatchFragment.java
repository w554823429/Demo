package com.example.demo.fragment;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.demo.R;
import com.example.demo.bean.SmartWatchData;

/**
 * 智能手表显示Fragment
 */
public class SmartWatchFragment extends Fragment {
    
    private static final String ARG_SMART_WATCH_DATA = "smart_watch_data";
    
    private SmartWatchData smartWatchData;
    
    // UI组件
    private TextView tvBattery;
    private TextView tvDate;
    private TextView tvHour;
    private TextView tvMinute;
    private TextView tvStepsLeft;
    private TextView tvStepsRight;
    private TextView tvDistance;
    private TextView tvBrand;
    private TextView tvWatchFace;
    
    public static SmartWatchFragment newInstance(SmartWatchData data) {
        SmartWatchFragment fragment = new SmartWatchFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_SMART_WATCH_DATA, data);
        fragment.setArguments(args);
        return fragment;
    }
    
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            smartWatchData = (SmartWatchData) getArguments().getSerializable(ARG_SMART_WATCH_DATA);
        }
    }
    
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_smartwatch, container, false);
        initViews(view);
        updateData();
        return view;
    }
    
    private void initViews(View view) {
        tvBattery = (TextView) view.findViewById(R.id.tv_battery);
        tvDate = (TextView) view.findViewById(R.id.tv_date);
        tvHour = (TextView) view.findViewById(R.id.tv_hour);
        tvMinute = (TextView) view.findViewById(R.id.tv_minute);
        tvStepsLeft = (TextView) view.findViewById(R.id.tv_steps_left);
        tvStepsRight = (TextView) view.findViewById(R.id.tv_steps_right);
        tvDistance = (TextView) view.findViewById(R.id.tv_distance);
        tvBrand = (TextView) view.findViewById(R.id.tv_brand);
        tvWatchFace = (TextView) view.findViewById(R.id.tv_watch_face);
    }
    
    private void updateData() {
        if (smartWatchData != null) {
            tvBattery.setText(smartWatchData.getBattery());
            tvDate.setText(smartWatchData.getDate());
            tvHour.setText(smartWatchData.getHour());
            tvMinute.setText(smartWatchData.getMinute());
            tvStepsLeft.setText(smartWatchData.getStepsLeft());
            tvStepsRight.setText(smartWatchData.getStepsRight());
            tvDistance.setText(smartWatchData.getDistance());
            tvBrand.setText(smartWatchData.getBrand());
            tvWatchFace.setText(smartWatchData.getWatchFace());
        }
    }
    
    /**
     * 更新数据
     */
    public void updateSmartWatchData(SmartWatchData data) {
        this.smartWatchData = data;
        if (getView() != null) {
            updateData();
        }
    }
}