package com.itstore.kachuaconnect.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import com.itstore.kachuaconnect.ModelClasses.TransportModel;
import com.itstore.kachuaconnect.R;

import java.util.List;

public class TransportAdapter extends RecyclerView.Adapter<TransportAdapter.TransportViewHolder> {

    private List<TransportModel> transportList;

    public TransportAdapter(List<TransportModel> transportList) {
        this.transportList = transportList;
    }

    @NonNull
    @Override
    public TransportViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_transport, parent, false);
        return new TransportViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TransportViewHolder holder, int position) {
        TransportModel transport = transportList.get(position);
        holder.nameTextView.setText(transport.getName());
        holder.addressTextView.setText(transport.getAddress());
        holder.phoneTextView.setText(transport.getPhone());
        Glide.with(holder.itemView.getContext()).load(transport.getImageUrl()).into(holder.transportImageView);
    }

    @Override
    public int getItemCount() {
        return transportList.size();
    }

    public static class TransportViewHolder extends RecyclerView.ViewHolder {
        ImageView transportImageView;
        TextView nameTextView, addressTextView, phoneTextView;

        public TransportViewHolder(@NonNull View itemView) {
            super(itemView);
            transportImageView = itemView.findViewById(R.id.transportImageView);
            nameTextView = itemView.findViewById(R.id.nameTextView);
            addressTextView = itemView.findViewById(R.id.addressTextView);
            phoneTextView = itemView.findViewById(R.id.phoneTextView);
        }
    }
}
