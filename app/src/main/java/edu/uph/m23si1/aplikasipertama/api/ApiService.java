package edu.uph.m23si1.aplikasipertama.api;

import edu.uph.m23si1.aplikasipertama.api.ApiResponse;
import edu.uph.m23si1.aplikasipertama.model.Kabupaten;
import edu.uph.m23si1.aplikasipertama.model.Provinsi;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface ApiService {
    @GET("api/provinces.json")
    Call<ApiResponse<Provinsi>> getProvinces();

    @GET("api/regencies/{provinceCode}.json")
    Call<ApiResponse<Kabupaten>> getRegencies(@Path("provinceCode") String provinceCode);
}
