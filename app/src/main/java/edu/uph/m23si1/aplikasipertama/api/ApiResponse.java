package edu.uph.m23si1.aplikasipertama.api;

import java.util.List;
import com.google.gson.annotations.SerializedName;

import edu.uph.m23si1.aplikasipertama.model.Kabupaten;
import edu.uph.m23si1.aplikasipertama.model.Provinsi;

public class ApiResponse<T> {
    @SerializedName("data")
    private List<T> data;
    public List<T> getData() {
        return data;
    }

}
