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
 * 智能手表Fragment
 */
public class SmartWatchFragment extends Fragment {

    private static final String ARG_SMARTWATCH_DATA = "smartwatch_data";

    private SmartWatchData mData;

    public static SmartWatchFragment newInstance(SmartWatchData data) {
        SmartWatchFragment fragment = new SmartWatchFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_SMARTWATCH_DATA, data);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mData = (SmartWatchData) getArguments().getSerializable(ARG_SMARTWATCH_DATA);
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
        // 初始化所有TextView
        TextView tvBattery = view.findViewById(R.id.tv_battery);
        TextView tvDate = view.findViewById(R.id.tv_date);
        TextView tvHour = view.findViewById(R.id.tv_hour);
        TextView tvMinute = view.findViewById(R.id.tv_minute);
        TextView tvSteps = view.findViewById(R.id.tv_steps);
        TextView tvDistance = view.findViewById(R.id.tv_distance);
        TextView tvDistanceValue = view.findViewById(R.id.tv_distance_value);
        TextView tvBrand = view.findViewById(R.id.tv_brand);
        TextView tvWatchFace = view.findViewById(R.id.tv_watch_face);
    }

    private void updateData() {
        if (mData == null) return;

        View view = getView();
        if (view == null) return;

        TextView tvBattery = view.findViewById(R.id.tv_battery);
        TextView tvDate = view.findViewById(R.id.tv_date);
        TextView tvHour = view.findViewById(R.id.tv_hour);
        TextView tvMinute = view.findViewById(R.id.tv_minute);
        TextView tvSteps = view.findViewById(R.id.tv_steps);
        TextView tvDistance = view.findViewById(R.id.tv_distance);
        TextView tvDistanceValue = view.findViewById(R.id.tv_distance_value);
        TextView tvBrand = view.findViewById(R.id.tv_brand);
        TextView tvWatchFace = view.findViewById(R.id.tv_watch_face);

        if (tvBattery != null) tvBattery.setText(mData.getBattery());
        if (tvDate != null) tvDate.setText(mData.getDate());
        if (tvHour != null) tvHour.setText(mData.getHour());
        if (tvMinute != null) tvMinute.setText(mData.getMinute());
        if (tvSteps != null) tvSteps.setText(mData.getSteps());
        if (tvDistance != null) tvDistance.setText(mData.getDistance());
        if (tvDistanceValue != null) tvDistanceValue.setText(mData.getDistanceValue());
        if (tvBrand != null) tvBrand.setText(mData.getBrand());
        if (tvWatchFace != null) tvWatchFace.setText(mData.getWatchFace());
    }
}