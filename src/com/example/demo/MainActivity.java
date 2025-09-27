package com.example.demo;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

/**
 * 主Activity - 用于启动智能手表Banner演示
 */
public class MainActivity extends Activity {
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_demo);
        
        Button btnSmartWatchBanner = (Button) findViewById(R.id.btn_smartwatch_banner);
        btnSmartWatchBanner.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, SmartWatchBannerActivity.class);
                startActivity(intent);
            }
        });
    }
}