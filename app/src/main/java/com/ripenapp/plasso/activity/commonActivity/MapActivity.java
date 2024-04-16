package com.ripenapp.plasso.activity.commonActivity;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.libraries.places.api.Places;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.widget.AutocompleteSupportFragment;
import com.google.android.libraries.places.widget.listener.PlaceSelectionListener;
import com.google.gson.Gson;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.commonActivity.BaseActivity;
import com.ripenapp.plasso.utils.CommonUtils;
import com.ripenapp.plasso.utils.GPSTracker;

import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class MapActivity extends BaseActivity implements OnMapReadyCallback, View.OnClickListener {

    private GoogleMap mMap;
    private static final String TAG = "AddressMapActivity";
    private Marker mCurrLocationMarker;
    private GoogleMap.OnCameraIdleListener onCameraIdleListener;
    private boolean isInitial = true;
    private String fullAddress = "", city = "", state = "", pincode = "";
    private double lat = 0, lon = 0;
    private Geocoder geocoder;
    private EditText textView;
    private AutocompleteSupportFragment autocompleteSupportFragment;
    private ImageButton back;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map);
        if ((ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED)) {
            String[] permission = new String[]{Manifest.permission.ACCESS_COARSE_LOCATION, Manifest.permission.ACCESS_FINE_LOCATION};
            CommonUtils.requestMultiplePermissions(this, permission);
        }
        setId();
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
        if (!Places.isInitialized()) {
            Places.initialize(getApplicationContext(), getString(R.string.google_map_key));
        }
    }

    private void setId() {
        textView = findViewById(R.id.address);
        Button continueButton = findViewById(R.id.confirm_button);
        back = findViewById(R.id.backButton);
        continueButton.setOnClickListener(this);
        back.setOnClickListener(this);

        autocompleteSupportFragment = (AutocompleteSupportFragment) getSupportFragmentManager().findFragmentById(R.id.autocomplete_fragment);
        final LocationManager manager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
        if (!manager.isProviderEnabled(LocationManager.GPS_PROVIDER)) {
            Intent intent = new Intent(android.provider.Settings.ACTION_LOCATION_SOURCE_SETTINGS);
            CommonUtils.showDialog(this, getString(R.string.gps_enable_message), intent);
        } else {
            GPSTracker gpsTracker = new GPSTracker(this);
            lat = gpsTracker.getLatitude();
            lon = gpsTracker.getLongitude();
        }
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;
        if ((ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED)) {
            String[] permission = new String[]{Manifest.permission.ACCESS_COARSE_LOCATION, Manifest.permission.ACCESS_FINE_LOCATION};
            CommonUtils.requestMultiplePermissions(this, permission);
        } else {
            mMap.setMyLocationEnabled(true);
            mMap.getUiSettings().setScrollGesturesEnabled(true);
            getCurrentLocation();
        }
        geocoder = new Geocoder(this);
      //  Log.i(TAG, "onMapReady: " + new Gson().toJson(geocoder));


        List<Address> addressList = new ArrayList<>();
        mMap.clear();
        if (mCurrLocationMarker != null) {
            mCurrLocationMarker.remove();
        }

        try {
            addressList = geocoder.getFromLocation(lat, lon, 1);
            Log.i(TAG, "onMapReady: " + new Gson().toJson(addressList));
        } catch (IOException e) {
            Log.i(TAG, "onMapReady: " + e.getMessage());
            e.printStackTrace();
        }

        if (addressList.size() > 0) {
            fullAddress = addressList.get(0).getAddressLine(0);
            lat = addressList.get(0).getLatitude();
            lon = addressList.get(0).getLongitude();
            city = addressList.get(0).getLocality();
            state = addressList.get(0).getAdminArea();
            pincode = addressList.get(0).getPostalCode();
            autocompleteSupportFragment.setText(fullAddress);
            textView.setText(fullAddress);
        }

        moveCamera();

        searchLocation();

        mMap.setOnCameraIdleListener(onCameraIdleListener);
        mMap.setMapType(GoogleMap.MAP_TYPE_NORMAL);
        LatLng pos = new LatLng(lat, lon);

        mMap.addMarker(new MarkerOptions().position(pos)).remove();
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(pos, 17));
    }

    private void searchLocation() {
        autocompleteSupportFragment.getView().findViewById(R.id.places_autocomplete_search_button).setVisibility(View.GONE);
        ((EditText) autocompleteSupportFragment.getView().findViewById(R.id.places_autocomplete_search_input)).setTextSize(14f);
        assert autocompleteSupportFragment != null;
        autocompleteSupportFragment.setPlaceFields(Arrays.asList(Place.Field.ID, Place.Field.NAME, Place.Field.ADDRESS, Place.Field.LAT_LNG));

        autocompleteSupportFragment.setOnPlaceSelectedListener(new PlaceSelectionListener() {
            @Override
            public void onPlaceSelected(@NotNull Place place) {
                // Toast.makeText(MapActivity.this, "OnPlace", Toast.LENGTH_SHORT).show();
                //  Log.d(TAG, "onPlaceSelected: "+new Gson().toJson(place));


                mMap.clear();
                geocoder = new Geocoder(MapActivity.this);
                List<Address> addressList = new ArrayList<>();
                if (mCurrLocationMarker != null) {
                    mCurrLocationMarker.remove();
                }
                try {
                    Log.d(TAG, "onPlace: " + place.getLatLng());

                    addressList = geocoder.getFromLocationName(String.valueOf(place.getAddress()), 5);
                    Log.d(TAG, "onPlaceSelected: " + addressList);
                } catch (IOException e) {
                    e.printStackTrace();
                }
                if (addressList.size() > 0) {
                    Address address = addressList.get(0);
                    fullAddress = address.getAddressLine(0);
                    autocompleteSupportFragment.setText(fullAddress);
                    textView.setText(fullAddress);
                    lat = address.getLatitude();
                    lon = address.getLongitude();
                    city = address.getLocality();
                    state = address.getAdminArea();
                    if (address.getPostalCode() != null) {
                        pincode = address.getPostalCode();
                    } else {
                        try {
                            pincode =getPostalCodeByCoordinates(mContext, lat, lon);
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    LatLng latLng = new LatLng(address.getLatitude(), address.getLongitude());
                    mMap.clear();
                    mMap.addMarker(new MarkerOptions().position(latLng).icon(BitmapDescriptorFactory.fromResource(R.mipmap.marker)).draggable(true));
                    mMap.animateCamera(CameraUpdateFactory.newLatLng(latLng));
                } else {

                }
            }

            @Override
            public void onError(@NotNull Status status) {
                // TODO: Handle the error.
               // Log.i(TAG, "An error occurred: " + status);

                autocompleteSupportFragment.getView().getId();
                Log.i(TAG, "An error occurred: " + autocompleteSupportFragment.getView().getId());


                //  Toast.makeText(MapActivity.this, "Error", Toast.LENGTH_SHORT).show();

            }
        });
    }


    private void getCurrentLocation() {                         //it will show current location
        LocationManager locationManager = (LocationManager) getSystemService(LOCATION_SERVICE);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            if (locationManager != null && locationManager.isLocationEnabled())
                if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                    return;
                }
            if (locationManager != null) {
                locationManager.requestLocationUpdates(LocationManager.NETWORK_PROVIDER, 0, 0, new LocationListener() {
                    @Override
                    public void onLocationChanged(Location location) {
                        if (isInitial) {
                            lat = location.getLatitude();
                            lon = location.getLongitude();
                            Log.d("MY_Location3", new Gson().toJson(lat) + "--->" + lon);

                            Geocoder geocoder = new Geocoder(MapActivity.this);//gooole class can access google libarry
                            try {
                                List<Address> adr = geocoder.getFromLocation(lat, lon, 1);
                                isInitial = false;
                                fullAddress = adr.get(0).getAddressLine(0);
                                autocompleteSupportFragment.setText(fullAddress);
                                lat = adr.get(0).getLatitude();
                                lon = adr.get(0).getLongitude();
                                city = adr.get(0).getLocality();
                                state = adr.get(0).getAdminArea();
                                pincode = adr.get(0).getPostalCode();
                                textView.setText(fullAddress);
                                LatLng latLng = new LatLng(lat, lon);
                                mMap.clear();
                                mMap.addMarker(new MarkerOptions().position(latLng).icon(BitmapDescriptorFactory.fromResource(R.mipmap.marker)).draggable(true));
                                mMap.animateCamera(CameraUpdateFactory.newLatLng(latLng));

                            } catch (Exception e) {
                            }
                        }
                    }

                    @Override
                    public void onStatusChanged(String s, int i, Bundle bundle) {
                    }

                    @Override
                    public void onProviderEnabled(String s) {
                    }

                    @Override
                    public void onProviderDisabled(String s) {
                    }
                });
            }
        } else {
            CommonUtils.showToast(MapActivity.this, "Please enable Location");
        }
    }

    private void moveCamera() {
        LatLng latLng = new LatLng(lat, lon);
        mMap.animateCamera(CameraUpdateFactory.newLatLng(latLng));
        mCurrLocationMarker = mMap.addMarker(new MarkerOptions()
                .position(latLng)
                .icon(BitmapDescriptorFactory.fromResource(R.mipmap.marker))
                .draggable(true));

        mMap.setOnMarkerDragListener(new GoogleMap.OnMarkerDragListener() {
            @Override
            public void onMarkerDragStart(Marker marker) {
            }

            @Override
            public void onMarkerDrag(Marker marker) {
            }

            @Override
            public void onMarkerDragEnd(Marker marker) {
                LatLng position = marker.getPosition();

                lat = position.latitude;
                lon = position.longitude;
                try {
                    List<Address> adr = geocoder.getFromLocation(lat, lon, 1);
                    fullAddress = adr.get(0).getAddressLine(0); //0 stores the address
                    city = adr.get(0).getLocality();
                    state = adr.get(0).getAdminArea();
                    pincode = adr.get(0).getPostalCode();
                    autocompleteSupportFragment.setText(fullAddress);
                    textView.setText(fullAddress);
                } catch (Exception e) {
                    Log.i(TAG, "onMarkerDragEnd: " + e.getMessage());
                }

            }
        });
    }

    public String getPostalCodeByCoordinates(Context context, double lat, double lon) throws IOException {

        Geocoder mGeocoder = new Geocoder(context, Locale.getDefault());
        String zipcode = null;
        Address address = null;

        if (mGeocoder != null) {

            List<Address> addresses = mGeocoder.getFromLocation(lat, lon, 5);

            if (addresses != null && addresses.size() > 0) {

                for (int i = 0; i < addresses.size(); i++) {
                    address = addresses.get(i);
                    if (address.getPostalCode() != null) {
                        zipcode = address.getPostalCode();
                        Log.d(TAG, "Postal code: " + address.getPostalCode());
                        break;
                    }
                }
                return zipcode;
            }
        }

        return null;
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.confirm_button:
                fullAddress = textView.getText().toString();
                Log.d(TAG, "Addresssss: " +fullAddress );


                Intent intent = new Intent();
                intent.putExtra("lat", lat);
                intent.putExtra("lon", lon);
                intent.putExtra("address", fullAddress);
                intent.putExtra("city", city);
                intent.putExtra("state", state);
                intent.putExtra("pincode", pincode);
                setResult(RESULT_OK, intent);
                finish();
//                }else
//                    Toast.makeText(this, getString(R.string.pincode_not_found), Toast.LENGTH_SHORT).show();
                break;
            case R.id.backButton:
                onBackPressed();
                break;
        }
    }
}