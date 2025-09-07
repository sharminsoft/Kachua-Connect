package com.itstore.kachuaconnect.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.itstore.kachuaconnect.ModelClasses.DocumentWriterModel;
import com.itstore.kachuaconnect.R;

import java.util.List;

public class DocumentWriterAdapter extends RecyclerView.Adapter<DocumentWriterAdapter.WriterViewHolder> {
    private List<DocumentWriterModel> writerList;

    public DocumentWriterAdapter(List<DocumentWriterModel> writerList) {
        this.writerList = writerList;
    }

    @NonNull
    @Override
    public WriterViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.writer_item_layout, parent, false);
        return new WriterViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull WriterViewHolder holder, int position) {
        DocumentWriterModel writer = writerList.get(position);
        holder.nameTextView.setText(writer.getName());
        holder.addressTextView.setText(writer.getAddress());
        holder.phoneTextView.setText(writer.getPhone());
        holder.descriptionTextView.setText(writer.getDescription());

        // Load image using Glide or similar library
        Glide.with(holder.itemView.getContext())
                .load(writer.getPhotoUrl())
                .placeholder(R.drawable.person)
                .into(holder.photoImageView);
    }

    @Override
    public int getItemCount() {
        return writerList.size();
    }

    static class WriterViewHolder extends RecyclerView.ViewHolder {
        TextView nameTextView, addressTextView, phoneTextView, descriptionTextView;
        ImageView photoImageView;

        public WriterViewHolder(@NonNull View itemView) {
            super(itemView);
            nameTextView = itemView.findViewById(R.id.writer_name);
            addressTextView = itemView.findViewById(R.id.writer_address);
            phoneTextView = itemView.findViewById(R.id.writer_phone);
            descriptionTextView = itemView.findViewById(R.id.writer_description);
            photoImageView = itemView.findViewById(R.id.writer_photo);
        }
    }
}

