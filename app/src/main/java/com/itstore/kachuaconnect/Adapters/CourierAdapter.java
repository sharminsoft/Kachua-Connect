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
import com.itstore.kachuaconnect.ModelClasses.CourierModel;
import com.itstore.kachuaconnect.R;

import java.util.List;

public class CourierAdapter extends RecyclerView.Adapter<CourierAdapter.ViewHolder> {

    private List<CourierModel> courierList;
    private Context context;

    public CourierAdapter(List<CourierModel> courierList, Context context) {
        this.courierList = courierList;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_courier, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CourierModel courier = courierList.get(position);

        holder.courierNameTextView.setText(courier.getCourierName());
        holder.contactNumberTextView.setText(courier.getContactNumber());
        holder.addressTextView.setText(courier.getAddress());

        Glide.with(context).load(courier.getImageUrl()).into(holder.courier_image);
    }

    @Override
    public int getItemCount() {
        return courierList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView courierNameTextView, contactNumberTextView, addressTextView;
        ImageView courier_image;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            courierNameTextView = itemView.findViewById(R.id.courier_name);
            contactNumberTextView = itemView.findViewById(R.id.courier_contact_number);
            addressTextView = itemView.findViewById(R.id.courier_address);
            courier_image = itemView.findViewById(R.id.courier_image);
        }
    }
}

