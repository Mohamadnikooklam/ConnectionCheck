package com.example.checkconnectiondialog;

import android.app.AlertDialog;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements NetworkChangeReceiver.NetworkChangeListener {

    private NetworkChangeReceiver networkReceiver;
    private TextView tvStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tvStatus=findViewById(R.id.tvStatus);
        networkReceiver=new NetworkChangeReceiver(this);
    }
    @Override
    protected void onResume(){
        super.onResume();
        registerReceiver(networkReceiver,new IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION));
    }
    @Override
    protected void onPause(){
        super.onPause();
        unregisterReceiver(networkReceiver);
    }
    @Override
    public void onNetworkChanged(boolean isConnected){
        showNetworkStatusDialog(isConnected);
        updateStatusText(isConnected);
    }
    private void showNetworkStatusDialog(boolean isConnected){
        String title, message;

        if (isConnected){
            title="اتصال برقرار شد ✔";
            message="شما به اینترنت متصل هستید.";
        } else {
            title="اتصال برقرار نشد ❌";
            message="لطفا اینترنت خود را بررسی کنید.";
        }
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(message)
                .setCancelable(true)
                .setPositiveButton("باشه",(dialog, which) -> dialog.dismiss())
                .show();
    }
    private void updateStatusText(boolean isConnected){
        if (isConnected){
            tvStatus.setText("اتصال برقرار است ✔");
            tvStatus.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
        }else {
            tvStatus.setText("اتصال قطع شده است ❌");
            tvStatus.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
        }
    }

}