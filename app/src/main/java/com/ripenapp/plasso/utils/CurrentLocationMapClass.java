package com.ripenapp.plasso.utils;

import static android.Manifest.permission.ACCESS_FINE_LOCATION;

import android.Manifest;
import android.content.Intent;
import android.location.Address;
import android.location.Geocoder;
import android.net.Uri;
import android.provider.Settings;
import android.content.Context;
import android.util.Log;
import android.widget.Toast;

import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.ripenapp.plasso.R;

import java.util.List;

public class CurrentLocationMapClass {
    public static double lat = 0, lon = 0;
    //public static Context context;
    public static String creditStatus = "", address = "", city = "", state = "", pinCode = "";

    public static void requestPermission(Context context) {
        Dexter.withContext(context)
                .withPermissions(ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            setCurrentLocation(context);
                        } else {
                            Intent intent = new Intent();
                            intent.setAction(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                            Uri uri = Uri.fromParts("package", context.getPackageName(), null);
                            intent.setData(uri);
                            CommonUtils.showDialog(context, context.getString(R.string.you_have_to_turn_location), intent);
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions, PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).withErrorListener(error -> CommonUtils.alert(context, context.getString(R.string.somethingwentwrong)))
                .onSameThread()
                .check();
    }

    public static void setCurrentLocation(Context context) {
        GPSTracker gpsTracker = new GPSTracker(context);
        lat = gpsTracker.getLatitude();
        lon = gpsTracker.getLongitude();
        if (lat == 0 && lon == 0) {
            gpsTracker.getLocation();
            lat = gpsTracker.getLatitude();
            lon = gpsTracker.getLongitude();
        }
        getAddress(lat, lon,context);
    }
    public static void getAddress(double latitude, double lng,Context context) {
        Geocoder geocoder = new Geocoder(context);
        try {
            List<Address> addresses = geocoder.getFromLocation(latitude, lng, 1);
            Address obj = addresses.get(0);
            address = obj.getAddressLine(0);
       //     Toast.makeText(context, ""+address, Toast.LENGTH_SHORT).show();
            lat = obj.getLatitude();
            lon = obj.getLongitude();
            city = obj.getLocality();
            state = obj.getAdminArea();
            pinCode = obj.getPostalCode();
            Log.d("TAG", "getAddress: "+address);
         //   addressA(address);
           // binding.idLocationView.setText(address);

        } catch (IndexOutOfBoundsException e) {
            e.printStackTrace();

        } catch (Exception e) {
           // Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    public static String getAddress() {
        return address;
    }

    public static void setAddress(String address) {
        CurrentLocationMapClass.address = address;
    }
}
