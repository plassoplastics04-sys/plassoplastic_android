package com.ripenapp.plasso.retrofit;

import android.content.Context;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitInstance {
    public Context context;
    private Retrofit retrofit;

    private OkHttpClient httpClient = new OkHttpClient.Builder().connectTimeout(10, TimeUnit.SECONDS)
            .readTimeout(20, TimeUnit.SECONDS)
            .writeTimeout(60, TimeUnit.SECONDS)
            .addInterceptor(new Interceptor() {
                @Override
                public Response intercept(Chain chain) throws IOException {
                    Request.Builder ongoing = chain.request().newBuilder();
                    ongoing.addHeader("Accept", "application/json;versions=1");

                   /* if (!Preferences.getPreference(context, PrefEntities.TOKEN).isEmpty()) {
                        ongoing.addHeader("Authorization","Bearer " +Preferences.getPreference(context, PrefEntities.TOKEN));
                    }*/
                    return chain.proceed(ongoing.build());
                }
            })
            .build();


    public RetrofitInstance(Context context) {
        this.context = context;
    }

    public Retrofit getRetrofitInstance() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(APIUtility.BASE_URL).client(httpClient)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }
}


