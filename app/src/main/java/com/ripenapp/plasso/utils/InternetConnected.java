package com.ripenapp.plasso.utils;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;

public class InternetConnected extends BroadcastReceiver {
    private NetworkChangeCallback callback;

    public InternetConnected() {
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        boolean status = isNetworkAvailable(context);
            showLog("" + status);
            if (callback != null) {
                try {
                    callback.onNetworkChanged(status);
                }catch (Exception ignored){

                }
            }
    }

    public InternetConnected(NetworkChangeCallback callback) {
        this.callback = callback;
    }

    public interface NetworkChangeCallback {
        void onNetworkChanged(boolean status);
    }

    private boolean isNetworkAvailable(Context context) {
        try {
                ConnectivityManager cm =
                        (ConnectivityManager)context.getSystemService(Context.CONNECTIVITY_SERVICE);
                NetworkInfo networkInfo = cm.getActiveNetworkInfo();
                return (networkInfo != null && networkInfo.isConnectedOrConnecting());
        } catch (NullPointerException e) {
            showLog(e.getLocalizedMessage());
            return false;
        }
    }
    private void showLog(String message) {
        Log.e("NetworkChangeReceiver", "" + message);
    }
}
