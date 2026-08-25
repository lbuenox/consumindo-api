package com.example.consumindoapilarissabueno;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface Api{

    @GET("ws/{cep}/json/")
    Call<CEP> buscarCep(@Path("cep") String cep);
}

