package com.ripenapp.plasso.activity.commonActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;

import androidx.databinding.DataBindingUtil;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.commonActivity.BaseActivity;
import com.ripenapp.plasso.databinding.ActivitySetUpAccountBinding;
import com.ripenapp.plasso.utils.CommonUtils;

public class SetUpAccountActivity extends BaseActivity implements View.OnClickListener {
    ActivitySetUpAccountBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this,R.layout.activity_set_up_account);
        setCLickListeners();
    }

    private void setCLickListeners() {
        binding.idNextButton.setOnClickListener(this);
        binding.idBackPress.setOnClickListener(this);

    }

    @Override
    public void onClick(View view) {
        switch (view.getId())
        {
            case R.id.idNextButton:
                validation();
                break;
            case  R.id.idBackPress:
                finish();
                break;
        }

    }

    private void validation() {
        String name = binding.idNameEditText.getText().toString().trim();
        String namePattern = "[a-zA-Z ]+";
        String email = binding.idEmailAddress.getText().toString().trim();
        String emailPattern = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+";
        // String emailRegistration = binding.idEmailAddress.getText().toString();


        if(TextUtils.isEmpty(name))
        {
            binding.idNameEditText.requestFocus();
            binding.idNameEditText.setError("Please Enter Your Name");
        }
        else if (!email.matches(emailPattern)) {
            binding.idEmailAddress.requestFocus();
            binding.idEmailAddress.setError("Invalid Email Address");
        }
        else if(!name.matches(namePattern))
        {
            binding.idNameEditText.requestFocus();
            binding.idNameEditText.setError(getString(R.string.incorrect_name));
        }
        else if(TextUtils.isEmpty(email))
        {
            binding.idEmailAddress.requestFocus();
            binding.idEmailAddress.setError("Please Enter Your Email");
        }
        else {
            Intent intent = new Intent(this,SignUpActivity.class);
            intent.putExtra("Name", name);
            intent.putExtra("Email",email);
            intent.putExtra("number",getIntent().getStringExtra("number"));
            //Toast.makeText(this, ""+name, Toast.LENGTH_SHORT).show();
            startActivity(intent);
            finish();
        }
    }
}