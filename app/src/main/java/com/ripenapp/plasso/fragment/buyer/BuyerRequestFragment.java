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
import com.google.gson.Gson;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.BuyerDashboardActivity;
import com.ripenapp.plasso.activity.ScrapTypeActivity;
import com.ripenapp.plasso.databinding.FragmentBuyerRequestBinding;
import com.ripenapp.plasso.modelClass.purchaseRequest.request.PurchaseRequest;
import com.ripenapp.plasso.modelClass.purchaseRequest.response.PurchaseRequestResponseWrapper;
import com.ripenapp.plasso.modelClass.quantity.UnitResponseData;
import com.ripenapp.plasso.modelClass.quantity.UnitResponseWrapper;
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
    private List<String> colorList = new ArrayList<>();
    private List<String> washedList = new ArrayList<>();
    private Context context;
    private String scrapTypeId="",colorId="",washedId="",scrapTypeName="",applicationId="",unitId="";
    private List<ScrapColorResponseData> colorData = new ArrayList<>();
    BuyerDashboardActivity activity;
    private List<String> applicationList = new ArrayList<>();
    private List<UnitResponseData> unitData = new ArrayList<>();
    private List<String> unitList = new ArrayList<>();
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = DataBindingUtil.bind(inflater.inflate(R.layout.fragment_buyer_request,container,false));
        setListener();
        return binding.getRoot();
    }

    private void setListener() {
        context = getActivity();
        activity = (BuyerDashboardActivity) getActivity();
        getUnitAPI();
        setScrapColor();
        setWashedData();
        setApplicationType();
        setUnit();
        binding.shortage.setVisibility(View.GONE);
        binding.postButton.setOnClickListener(this);
        binding.scrapType.setOnClickListener(this);
    }

    private void getUnitAPI() {
        new APIUtility().quantityUnit(context, false, new APIUtility.APIResponseListener<UnitResponseWrapper>() {
            @Override
            public void onReceiveResponse(UnitResponseWrapper response) {
                if (response!=null && response.getStatus()==200)
                {
                    if (isAdded()) {
                        unitData.clear();
                        unitData.addAll(response.getData());
                        setUnit();
                    }
                }
            }

            @Override
            public void onStatusFailed(UnitResponseWrapper response) {
                CommonUtils.alert(context,response.getMessage());
            }

            @Override
            public void onFailure() {
                CommonUtils.alert(context,getString(R.string.somethingwentwrong));
            }
        });
    }

    private void setUnit() {
        unitList.clear();
        unitList.add(getString(R.string.select_unit_type));
        for (int i=0;i<unitData.size();i++)
            unitList.add(unitData.get(i).getUnit_name());

        ArrayAdapter unitAdapter = new ArrayAdapter(getActivity(),R.layout.spinner_item,unitList);
        unitAdapter.setDropDownViewResource(R.layout.spinner_item);
        binding.unitSpinner.setAdapter(unitAdapter);

        binding.unitSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i!=0)
                    unitId = String.valueOf(unitData.get(i-1).getId());
                else
                    unitId="";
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

    private void setApplicationType() {
        applicationList.clear();
        applicationList.add(getString(R.string.select_application));
        applicationList.add("abc");
        applicationList.add("def");
        applicationList.add("efg");

        ArrayAdapter appAdapter = new ArrayAdapter(getActivity(),R.layout.spinner_item,applicationList);
        appAdapter.setDropDownViewResource(R.layout.spinner_item);
        binding.applicationSpinner.setAdapter(appAdapter);

        binding.applicationSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i!=0) {
                    applicationId = binding.applicationSpinner.getSelectedItem().toString();
                }else
                    applicationId="";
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
        else if (applicationId.equals("")|| applicationId==null)
            CommonUtils.alert(context,getString(R.string.select_application));
        else if (unitId.equals("") || unitId==null)
            CommonUtils.alert(context,getString(R.string.select_unit_type));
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
        request.setQuantity_unit_id(Integer.parseInt(unitId));
        request.setApplication(applicationId);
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