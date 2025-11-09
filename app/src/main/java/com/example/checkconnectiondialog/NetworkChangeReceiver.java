package com.example.checkconnectiondialog;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

public class NetworkChangeReceiver extends BroadcastReceiver {
    public interface NetworkChangeListener{
        void onNetworkChanged(boolean isConnected);
    }
    private NetworkChangeListener listener;
    public NetworkChangeReceiver(NetworkChangeListener listener){this.listener=listener;}

    @Override
    public void onReceive(Context context, Intent intent){
        boolean isConnected=isInternetAvailable(context);
        if (listener!=null){
            listener.onNetworkChanged(isConnected);
        }
    }
    private boolean isInternetAvailable(Context context){
        ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        if (cm!=null){
            NetworkInfo activeNetwork=cm.getActiveNetworkInfo();
            return activeNetwork!=null&&activeNetwork.isConnected();
        }
        return false;
    }
}
