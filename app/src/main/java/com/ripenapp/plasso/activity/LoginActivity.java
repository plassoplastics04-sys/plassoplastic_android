package com.ripenapp.plasso.activity;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;

import android.content.Intent;
import android.graphics.BlurMaskFilter;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.Toast;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.databinding.ActivityLoginBinding;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.utils.CommonUtils;

public class LoginActivity extends BaseActivity {
    ActivityLoginBinding binding;
    private String code,number;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this,R.layout.activity_login);

        binding.sendCode.setOnClickListener(view -> validateLogin());
        binding.backButton.setOnClickListener(view -> finish());
        binding.mobNumber.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (charSequence.toString().trim().length()==10)
                    binding.sendCode.setBackgroundResource(R.drawable.button_color);
                else
                    binding.sendCode.setBackgroundResource(R.drawable.button_unselect);
            }

            @Override
            public void afterTextChanged(Editable editable) {
            }
        });

    }

    private void validateLogin() {
        code = binding.countryCode.getSelectedCountryCode();
        number = binding.mobNumber.getText().toString();

        if (code.equals("") || code==null)
            CommonUtils.alert(this,getString(R.string.select_country_code));
        else if (number.equals("") || number==null)
            CommonUtils.alert(this,getString(R.string.select_mob_number));
        else if (number.length()!=10)
            CommonUtils.alert(this,getString(R.string.enter_valid_mob_number));
        else if (!CommonUtils.isMobileValid(binding.mobNumber.getText().toString()))
            CommonUtils.alert(this, getString(R.string.enter_valid_mob_number));
        else {
            Intent intent = new Intent(this,OTPActivity.class);
            intent.putExtra("code",code);
            intent.putExtra("number",number);
            startActivity(intent);
        }
    }


}