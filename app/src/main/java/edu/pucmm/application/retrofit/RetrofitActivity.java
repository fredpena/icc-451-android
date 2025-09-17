package edu.pucmm.application.retrofit;

import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import edu.pucmm.application.databinding.FragmentItemListBinding;
import edu.pucmm.application.list.ItemRecyclerViewAdapter;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import java.util.List;

public class RetrofitActivity extends AppCompatActivity {

    private FragmentItemListBinding binding;
    ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = FragmentItemListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        apiService = RetrofitClient.getInstance().create(ApiService.class);


        RecyclerView recyclerView = binding.list;

//        int orientation = getApplicationContext().getResources().getConfiguration().orientation;
//
//        if (orientation == Configuration.ORIENTATION_PORTRAIT) {
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
//        } else {
//            recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
//        }


        apiService.getPosts().enqueue(new Callback<List<Post>>() {
            @Override
            public void onResponse(Call<List<Post>> call, Response<List<Post>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    recyclerView.setAdapter(new ItemRecyclerViewAdapter(response.body(), new ItemRecyclerViewAdapter.OnItemClickListener() {
                        @Override
                        public void onItemClick(Post post) {

                            apiService.getCommentsByPostId(post.id).enqueue(new Callback<List<Comment>>() {
                                @Override
                                public void onResponse(Call<List<Comment>> call, Response<List<Comment>> response) {
                                    if (response.isSuccessful() && response.body() != null) {
                                        for (Comment comment : response.body()) {
                                            Log.i("RetrofitActivity", "onResponse: " + comment.id);
                                        }
                                    }
                                }

                                @Override
                                public void onFailure(Call<List<Comment>> call, Throwable t) {

                                }
                            });
                        }
                    }));
                }
            }

            @Override
            public void onFailure(Call<List<Post>> call, Throwable t) {

            }
        });

//        apiService.getPostById(1).enqueue(new Callback<Post>() {
//            @Override
//            public void onResponse(Call<Post> call, Response<Post> response) {
//                if (response.isSuccessful() && response.body() != null) {
//                    Log.i("RetrofitActivity", "onResponse: " + response.body().title);
//                    Toast.makeText(RetrofitActivity.this, "Body: " + response.body().title, Toast.LENGTH_SHORT).show();
//                }
//            }
//
//            @Override
//            public void onFailure(Call<Post> call, Throwable t) {
//                Toast.makeText(RetrofitActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
//            }
//        });

    }
}