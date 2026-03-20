package com.example.retrofitgson.data.remote;

import com.example.retrofitgson.data.models.Category;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {

    @GET("categories")
    Call<List<Category>> getCategories();
}