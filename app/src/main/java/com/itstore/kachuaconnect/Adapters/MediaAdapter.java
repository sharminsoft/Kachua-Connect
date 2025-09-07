package com.itstore.kachuaconnect.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.itstore.kachuaconnect.ModelClasses.MediaModel;
import com.itstore.kachuaconnect.R;

import java.util.List;

public class MediaAdapter extends RecyclerView.Adapter<MediaAdapter.MediaViewHolder> {
    private final List<MediaModel> mediaList;

    public MediaAdapter(List<MediaModel> mediaList) {
        this.mediaList = mediaList;
    }

    @NonNull
    @Override
    public MediaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_media, parent, false);
        return new MediaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MediaViewHolder holder, int position) {
        MediaModel media = mediaList.get(position);

        holder.nameTextView.setText(media.getName());
        holder.aboutTextView.setText(media.getAbout());
        holder.phoneTextView.setText(media.getPhone());
        Glide.with(holder.imageView.getContext())
                .load(media.getImageUrl())
                .placeholder(R.drawable.person)
                .into(holder.imageView);
    }

    @Override
    public int getItemCount() {
        return mediaList.size();
    }

    static class MediaViewHolder extends RecyclerView.ViewHolder {
        TextView nameTextView, aboutTextView, phoneTextView;
        ImageView imageView;

        public MediaViewHolder(@NonNull View itemView) {
            super(itemView);
            nameTextView = itemView.findViewById(R.id.mediaNameTextView);
            aboutTextView = itemView.findViewById(R.id.mediaAboutTextView);
            phoneTextView = itemView.findViewById(R.id.mediaPhoneTextView);
            imageView = itemView.findViewById(R.id.mediaImageView);
        }
    }
}

