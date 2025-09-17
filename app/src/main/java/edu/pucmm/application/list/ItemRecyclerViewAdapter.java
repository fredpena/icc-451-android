package edu.pucmm.application.list;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import edu.pucmm.application.databinding.FragmentItemBinding;
import edu.pucmm.application.retrofit.Post;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * @author me@fredpena.dev
 * @created 15/09/2025  - 19:24
 */
public class ItemRecyclerViewAdapter extends RecyclerView.Adapter<ItemRecyclerViewAdapter.ViewHolder> {

    private final List<Post> elements;
    private final OnItemClickListener listener;

    public ItemRecyclerViewAdapter(List<Post> elements, OnItemClickListener listener) {
        this.elements = elements;
        this.listener = listener;
    }


    @Override
    public @NotNull ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        return new ViewHolder(FragmentItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));
    }

    @Override
    public void onBindViewHolder(final ViewHolder holder, int position) {
        Post post = elements.get(position);
        holder.postTitle.setText(post.title);
        holder.postBody.setText(post.body);

        holder.bind(post, listener);

//        holder.details.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Toast.makeText(holder.itemView.getContext(), holder.details.getText(), Toast.LENGTH_SHORT).show();
//            }
//        });
    }

    @Override
    public int getItemCount() {
        return elements.size();
    }

    public interface OnItemClickListener {
        void onItemClick(Post post);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView postTitle;
        TextView postBody;
        ConstraintLayout linearLayout;

        public ViewHolder(FragmentItemBinding binding) {
            super(binding.getRoot());
            postTitle = binding.postTitle;
            postBody = binding.postBody;
            linearLayout = binding.getRoot();

        }

        public void bind(Post post, OnItemClickListener listener) {
            linearLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.onItemClick(post);
                }
            });

        }
    }

}
