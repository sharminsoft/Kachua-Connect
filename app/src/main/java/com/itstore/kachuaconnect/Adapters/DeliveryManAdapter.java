package com.itstore.kachuaconnect.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import com.itstore.kachuaconnect.ModelClasses.DeliveryManModel;
import com.itstore.kachuaconnect.R;

import java.util.List;

public class DeliveryManAdapter extends RecyclerView.Adapter<DeliveryManAdapter.ViewHolder> {

    private List<DeliveryManModel> deliveryManList;
    private Context context;

    public DeliveryManAdapter(List<DeliveryManModel> deliveryManList, Context context) {
        this.deliveryManList = deliveryManList;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_delivery_man, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        DeliveryManModel deliveryMan = deliveryManList.get(position);

        holder.nameTextView.setText(deliveryMan.getName());
        holder.addressTextView.setText(deliveryMan.getAddress());
        holder.contactTextView.setText(deliveryMan.getContact());

        // Load image using Glide
        Glide.with(context).load(deliveryMan.getImageUrl()).into(holder.imageView);
    }

    @Override
    public int getItemCount() {
        return deliveryManList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView nameTextView, addressTextView, contactTextView;
        ImageView imageView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            nameTextView = itemView.findViewById(R.id.deliveryman_name);
            addressTextView = itemView.findViewById(R.id.deliveryman_address);
            contactTextView = itemView.findViewById(R.id.deliveryman_contact);
            imageView = itemView.findViewById(R.id.deliveryman_image);
        }
    }
}

