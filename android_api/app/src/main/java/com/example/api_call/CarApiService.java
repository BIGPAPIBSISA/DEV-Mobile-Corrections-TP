package com.example.api_call;

import retrofit2.Call;
import retrofit2.http.GET;

public interface CarApiService {
    @GET("listings")
    Call<ApiResponse> getCarListings();

    public static final String BASE_URL = "https://auto.dev/api/";
}