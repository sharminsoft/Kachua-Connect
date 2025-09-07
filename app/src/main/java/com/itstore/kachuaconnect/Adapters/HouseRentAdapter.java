package com.itstore.kachuaconnect.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.itstore.kachuaconnect.R;

import java.util.List;
import java.util.Map;

public class HouseRentAdapter extends RecyclerView.Adapter<HouseRentAdapter.HouseRentViewHolder> {

    private final List<Map<String, Object>> houseRentList;

    public HouseRentAdapter(List<Map<String, Object>> houseRentList) {
        this.houseRentList = houseRentList;
    }

    @NonNull
    @Override
    public HouseRentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.house_rent_item, parent, false);
        return new HouseRentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HouseRentViewHolder holder, int position) {
        Map<String, Object> houseData = houseRentList.get(position);

        holder.houseType.setText(String.valueOf(houseData.get("type")));
        holder.houseAddress.setText(String.valueOf(houseData.get("address")));
        holder.houseDetails.setText(String.valueOf(houseData.get("details")));

        // Load image using Glide or any other library
        Glide.with(holder.houseImage.getContext())
                .load(String.valueOf(houseData.get("imageUrl")))
                .into(holder.houseImage);
    }

    @Override
    public int getItemCount() {
        return houseRentList.size();
    }

    public static class HouseRentViewHolder extends RecyclerView.ViewHolder {
        TextView houseType, houseAddress, houseDetails;
        ImageView houseImage;

        public HouseRentViewHolder(@NonNull View itemView) {
            super(itemView);
            houseType = itemView.findViewById(R.id.house_type_textView);
            houseAddress = itemView.findViewById(R.id.house_address_textView);
            houseDetails = itemView.findViewById(R.id.house_details_textView);
            houseImage = itemView.findViewById(R.id.house_image);
        }
    }
}

