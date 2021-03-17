package com.ripenapp.plasso.fragment.buyer;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import com.google.android.material.tabs.TabLayout;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.BuyerDashboardActivity;
import com.ripenapp.plasso.activity.ScrapTypeActivity;
import com.ripenapp.plasso.databinding.FragmentBuyerRequestBinding;
import com.ripenapp.plasso.modelClass.purchaseRequest.request.PurchaseRequest;
import com.ripenapp.plasso.modelClass.purchaseRequest.response.PurchaseRequestResponseWrapper;
import com.ripenapp.plasso.modelClass.scrapColor.request.ScrapColorRequest;
import com.ripenapp.plasso.modelClass.scrapColor.response.ScrapColorResponseData;
import com.ripenapp.plasso.modelClass.scrapColor.response.ScrapColorResponseWrapper;
import com.ripenapp.plasso.modelClass.scrapType.ScrapTypeData;
import com.ripenapp.plasso.modelClass.scrapType.ScrapTypeWrapper;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.retrofit.APIUtility;
import com.ripenapp.plasso.utils.CommonUtils;

import java.util.ArrayList;
import java.util.List;

public class BuyerRequestFragment extends Fragment implements View.OnClickListener {
    FragmentBuyerRequestBinding binding;
    private List<String> typeList = new ArrayList<>();
    private List<String> colorList = new ArrayList<>();
    private List<String> washedList = new ArrayList<>();
    private Context context;
    private String scrapTypeId="",colorId="",washedId="",scrapTypeName="";
    private List<ScrapColorResponseData> colorData = new ArrayList<>();
    private List<ScrapTypeData> data = new ArrayList<>();
    BuyerDashboardActivity activity;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = DataBindingUtil.bind(inflater.inflate(R.layout.fragment_buyer_request,container,false));
        setListener();
        return binding.getRoot();
    }

    private void setListener() {
        context = getActivity();
        activity = (BuyerDashboardActivity) getActivity();
        setScrapType();
//        getScrapTypeAPI();
        setScrapColor();
        setWashedData();
        binding.shortage.setVisibility(View.GONE);
        binding.postButton.setOnClickListener(this);
        binding.scrapType.setOnClickListener(this);
    }

    private void getScrapTypeAPI() {
        new APIUtility().scrapType(getActivity(), true, new APIUtility.APIResponseListener<ScrapTypeWrapper>() {
            @Override
            public void onReceiveResponse(ScrapTypeWrapper response) {
                if (response!=null && response.getStatus()==200)
                {
                    data.clear();
                    data.addAll(response.getData());
                    setScrapType();
                }
            }

            @Override
            public void onStatusFailed(ScrapTypeWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }

    private void setScrapType(){
        typeList.clear();
        typeList.add(context.getString(R.string.type_of_scrap));
        for (int i=0;i<data.size();i++)
            typeList.add(data.get(i).getScrap_type_name());

        ArrayAdapter typeAdapter = new ArrayAdapter(context,R.layout.spinner_item,typeList);
        typeAdapter.setDropDownViewResource(R.layout.spinner_item);
        binding.scrapTypeSpinner.setAdapter(typeAdapter);

        binding.scrapTypeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i!=0){
                    scrapTypeId = String.valueOf(data.get(i-1).getId());
                    getScrapColorAPI(scrapTypeId);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
    }

    private void getScrapColorAPI(String scrapTypeId) {
        ScrapColorRequest colorRequest= new ScrapColorRequest();
        colorRequest.setScrap_type(Integer.parseInt(scrapTypeId));

        new APIUtility().scrapColor(context, true, colorRequest, new APIUtility.APIResponseListener<ScrapColorResponseWrapper>() {
            @Override
            public void onReceiveResponse(ScrapColorResponseWrapper response) {
                if (response!=null && response.getStatus()==200) {
                    colorData.clear();
                    colorData.addAll(response.getData());
                    setScrapColor();
                }
            }

            @Override
            public void onStatusFailed(ScrapColorResponseWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }

    private void setScrapColor() {
        colorList.clear();
        colorList.add(getString(R.string.color_of_scrap));
        for (int i=0;i<colorData.size();i++)
            colorList.add(colorData.get(i).getColor_name());

        ArrayAdapter colorAdapter = new ArrayAdapter(getActivity(),R.layout.spinner_item,colorList);
        colorAdapter.setDropDownViewResource(R.layout.spinner_item);
        binding.colorSpinner.setAdapter(colorAdapter);

        binding.colorSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i!=0)
                    colorId = String.valueOf(colorData.get(i-1).getId());
                else
                    colorId="";
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
    }

    private void setWashedData() {
        washedList.clear();
        washedList.add(getString(R.string.select_washed_type));
        washedList.add(getString(R.string.washed));
        washedList.add(getString(R.string.unwashed));

        ArrayAdapter washedAdapter = new ArrayAdapter(getActivity(),R.layout.spinner_item,washedList);
        washedAdapter.setDropDownViewResource(R.layout.spinner_item);
        binding.washedSpinner.setAdapter(washedAdapter);

        binding.washedSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i!=0) {
                    if (binding.washedSpinner.getSelectedItem().equals(getString(R.string.washed))) {
                        washedId = "1";
                        binding.shortage.setVisibility(View.VISIBLE);
                        binding.shortage.setHint(getString(R.string.enter_moisture));
                    }
                    else if (binding.washedSpinner.getSelectedItem().equals(getString(R.string.unwashed))) {
                        washedId = "0";
                        binding.shortage.setVisibility(View.VISIBLE);
                        binding.shortage.setHint(getString(R.string.enter_shortage));
                    }else {
                        binding.shortage.setVisibility(View.GONE);
                    }
                }else {
                    binding.shortage.setVisibility(View.GONE);
                    washedId="";
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()){
            case R.id.postButton:
                validate();
                break;
            case R.id.scrapType:
                Intent intent = new Intent(context, ScrapTypeActivity.class);
                startActivityForResult(intent,201);
                break;
        }
    }

    private void validate() {
        if (scrapTypeId.equals("") || scrapTypeId==null)
            CommonUtils.alert(context,getString(R.string.select_type_of_scrap));
        else if (colorId.equals("") || colorId==null)
            CommonUtils.alert(context,getString(R.string.select_type_of_color));
        else if (binding.requireQuantity.getText().toString().trim().isEmpty())
            CommonUtils.alert(context,getString(R.string.enter_require_quantity));
        else if (binding.requireQuantity.getText().toString().trim().equals("0"))
            CommonUtils.alert(context,getString(R.string.quantity_geater_than_zero));
        else if (washedId.equals("") || washedId==null)
            CommonUtils.alert(context,getString(R.string.select_washedtype));
        else if (binding.shortage.getText().toString().trim().isEmpty())
        {
            if (washedId.equals("1"))
                CommonUtils.alert(context,getString(R.string.enter_moisture));
            else if (washedId.equals("0"))
                CommonUtils.alert(context,getString(R.string.enter_shortage));
        }
        else
            postRequestAPI(binding.requireQuantity.getText().toString().trim());
    }

    private void postRequestAPI(String quantity) {
        PurchaseRequest request = new PurchaseRequest();
        request.setScrap_type_id(Integer.parseInt(scrapTypeId));
        request.setScrap_type_color_id(Integer.parseInt(colorId));
        request.setQuantity(quantity);
        request.setWash_type(Integer.parseInt(washedId));
        request.setAdditional_information(binding.information.getText().toString().trim());
        if (washedId.equals("0"))
            request.setShortage(binding.shortage.getText().toString().trim());
        else if (washedId.equals("1"))
            request.setMoisture(binding.shortage.getText().toString().trim());

        new APIUtility().purchaseRequest(context, true, Preferences.getStringPreference(context, PrefEntity.TOKEN), request, new APIUtility.APIResponseListener<PurchaseRequestResponseWrapper>() {
            @Override
            public void onReceiveResponse(PurchaseRequestResponseWrapper response) {
                if (response!=null && response.getStatus()==200)
                {
                    CommonUtils.alert(context,response.getMessage());
                    activity.isRequestClick = false;
                    TabLayout tabLayout = getActivity().findViewById(R.id.tabs);
                    tabLayout.getTabAt(0).select();
                }
            }

            @Override
            public void onStatusFailed(PurchaseRequestResponseWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode==201)
        {
            if (data!=null) {
                scrapTypeName = data.getStringExtra("name");
                scrapTypeId = data.getStringExtra("id");
                binding.scrapType.setText(scrapTypeName);
                getScrapColorAPI(scrapTypeId);
            }
        }
    }
}