package com.ripenapp.plasso.retrofit;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.converter.scalars.ScalarsConverterFactory;


public class RetrofitClient {
    private static Retrofit retrofit = null;
    private static Gson gson = new GsonBuilder()
            .setLenient()
            .create();
    public static Retrofit getAPIClient(String baseUrl) {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(baseUrl)
                    .addConverterFactory(GsonConverterFactory.create(gson)).addConverterFactory(ScalarsConverterFactory.create())
                    .client(getOkHttpClient()).build();
        }
        return retrofit;
    }

    private static OkHttpClient getOkHttpClient() {
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
        httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);

        OkHttpClient okHttpClient = new OkHttpClient.Builder()
                .connectTimeout(100, TimeUnit.SECONDS)
                .addInterceptor(httpLoggingInterceptor)
                .addNetworkInterceptor(new Interceptor() {
                    @Override
                    public Response intercept(Chain chain) throws IOException {
                        Request.Builder request = chain.request().newBuilder();
                        HashMap<String, String> headers = APIServiceGenerator.getHeaders();
                        Iterator iterator = headers.keySet().iterator();

                        while (iterator.hasNext()) {
                            String key = (String) iterator.next();
                            String value = headers.get(key);
                            request.addHeader(key, value);
                        }
                        request.method(chain.request().method(), chain.request().body());

                        request.addHeader("Content-Type", "application/json");
                        request.addHeader("Accept", "application/json");

                        request.build();

                        return chain.proceed(request.build());
                    }
                })
                .readTimeout(100, TimeUnit.SECONDS)
                .build();

        return okHttpClient;
    }
}

