package edu.pucmm.application.retrofit;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

import java.util.List;

/**
 * @author me@fredpena.dev
 * @created 17/09/2025  - 19:01
 */
public interface ApiService {

    @GET("/posts")
    Call<List<Post>> getPosts();

    @GET("/posts")
    Call<List<Post>> getPosts(@Query("_limit") int limit);

    @GET("posts/{id}")
    Call<Post> getPostById(@Path("id") int id);

    @GET("posts/{id}/comments")
    Call<List<Comment>> getCommentsByPostId(@Path("id") int id);


}
