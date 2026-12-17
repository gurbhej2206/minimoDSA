package edu.upc.dsa.shooterandroid.api;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface ApiService {
    @GET("jugadores/{id}/insignias")
    Call<List<Insignia>> getInsignias(@Path("id") String id);
}