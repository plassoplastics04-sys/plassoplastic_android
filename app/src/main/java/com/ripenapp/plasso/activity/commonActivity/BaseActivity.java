package com.ripenapp.plasso.activity.commonActivity;


import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.provider.Settings;
import android.view.MotionEvent;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;

public class BaseActivity extends AppCompatActivity {

    public static Context mContext;
    private ProgressDialog dialog;
    protected static boolean isVisible = false;

    FragmentManager fragManager;
    public FragmentTransaction fragTransaction;
    public long mLastClickTime = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mContext = BaseActivity.this;

        fragManager = getSupportFragmentManager();
        fragTransaction = fragManager.beginTransaction();

    }

    @Override
    protected void onPause() {
        super.onPause();

        //Toast.makeText(getApplicationContext(),"onpause",Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onResume() {
        super.onResume();

        //Toast.makeText(getApplicationContext(),"onresume",Toast.LENGTH_SHORT).show();
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        if (getCurrentFocus() != null) {
            InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
        }
        return super.dispatchTouchEvent(ev);
    }

    public void hideKeyboard() {

        try {
            InputMethodManager imm = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
            if (imm.isAcceptingText()) {
                imm.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
            }
        } catch (Exception e) {

        }
    }

    public void showToastShort(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    public void callAlertDialog(int message, Context context) {
        final AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage(message)
                .setTitle(getResources().getString(R.string.app_name))
                .setCancelable(false)
                .setPositiveButton("ok", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        dialog.dismiss();

                    }
                });

        AlertDialog alert = builder.create();
        alert.show();
    }

    public void callAlertDialog(String message, Context context) {
        final AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage(message)
                .setTitle(getResources().getString(R.string.app_name))
                .setCancelable(false);

        AlertDialog alert = builder.create();
        alert.show();
    }

    public void setPreference(String fullname,String mobileno,String countrycode,String email,String avatar,String id,int walletbalance,String myreferalcode) {

        Preferences.setStringPreference(getApplicationContext(), PrefEntity.NAME,fullname);
        Preferences.setStringPreference(getApplicationContext(),PrefEntity.MOBILE,mobileno);
        Preferences.setStringPreference(getApplicationContext(),PrefEntity.COUNRYCODE,countrycode);
        Preferences.setStringPreference(getApplicationContext(),PrefEntity.EMAIL,email);
        Preferences.setStringPreference(getApplicationContext(),PrefEntity.USER_ID,id);


    }

    public void removePreference() {

        Preferences.removePreference(getApplicationContext(),PrefEntity.NAME);
        Preferences.removePreference(getApplicationContext(),PrefEntity.MOBILE);
        Preferences.removePreference(getApplicationContext(),PrefEntity.COUNRYCODE);
        Preferences.removePreference(getApplicationContext(),PrefEntity.EMAIL);
        Preferences.removePreference(getApplicationContext(),PrefEntity.USER_ID);
        Preferences.removePreference(getApplicationContext(),PrefEntity.AUTH_TOKEN);
        Preferences.removePreference(getApplicationContext(),PrefEntity.IS_LOGIN);

    }
    @SuppressLint("HardwareIds")
    public String getDeviceId()
    {
        return Settings.Secure.getString(getApplicationContext().getContentResolver(), Settings.Secure.ANDROID_ID);
    }

}
