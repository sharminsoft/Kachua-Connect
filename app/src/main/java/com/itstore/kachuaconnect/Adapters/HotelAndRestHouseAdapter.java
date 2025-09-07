package com.itstore.kachuaconnect.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.itstore.kachuaconnect.ModelClasses.HotelAndRestHouseModel;
import com.itstore.kachuaconnect.R;

import java.util.List;

public class HotelAndRestHouseAdapter extends RecyclerView.Adapter<HotelAndRestHouseAdapter.HotelViewHolder> {

    private final List<HotelAndRestHouseModel> houseRentList;

    public HotelAndRestHouseAdapter(List<HotelAndRestHouseModel> houseRentList) {
        this.houseRentList = houseRentList;
    }

    @NonNull
    @Override
    public HotelViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_hotel_and_rest_house, parent, false);
        return new HotelViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HotelViewHolder holder, int position) {
        HotelAndRestHouseModel hotel = houseRentList.get(position);

        holder.hotelName.setText(hotel.getName());
        holder.hotelAddress.setText(hotel.getAddress());
        holder.hotelContact.setText(hotel.getContact());
        holder.hotelDetails.setText(hotel.getDetails());


        Glide.with(holder.itemView.getContext())
                .load(hotel.getImageUrl())
                .placeholder(R.drawable.add_image)
                .into(holder.hotelImage);
    }

    @Override
    public int getItemCount() {
        return houseRentList.size();
    }

    public static class HotelViewHolder extends RecyclerView.ViewHolder {
        TextView hotelName, hotelAddress, hotelContact, hotelDetails;
        ImageView hotelImage;

        public HotelViewHolder(@NonNull View itemView) {
            super(itemView);
            hotelName = itemView.findViewById(R.id.hotel_name_textView);
            hotelAddress = itemView.findViewById(R.id.hotel_address_textView);
            hotelContact = itemView.findViewById(R.id.hotel_contact_textView);
            hotelDetails = itemView.findViewById(R.id.hotel_details_textView);
            hotelImage = itemView.findViewById(R.id.hotel_image_view);
        }
    }
}
