package com.itstore.kachuaconnect.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.itstore.kachuaconnect.ModelClasses.HospitalModel;
import com.itstore.kachuaconnect.R;

import java.util.List;

public class HospitalAdapter extends RecyclerView.Adapter<HospitalAdapter.HospitalViewHolder> {

    private List<HospitalModel> hospitalList;

    public HospitalAdapter(List<HospitalModel> hospitalList) {
        this.hospitalList = hospitalList;
    }

    @NonNull
    @Override
    public HospitalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_hospital, parent, false);
        return new HospitalViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HospitalViewHolder holder, int position) {
        HospitalModel hospital = hospitalList.get(position);
        holder.nameTextView.setText(hospital.getHospitalName());
        holder.addressTextView.setText(hospital.getHospitalAddress());
        holder.aboutTextView.setText(hospital.getAboutHospital());
        holder.hospitalContactNumber.setText(hospital.getHospitalContactNumber());
        Glide.with(holder.itemView.getContext())
                .load(hospital.getHospitalImageUrl())
                .placeholder(R.drawable.add_image)
                .into(holder.hospitalImageView);
    }

    @Override
    public int getItemCount() {
        return hospitalList.size();
    }

    public static class HospitalViewHolder extends RecyclerView.ViewHolder {
        TextView nameTextView, addressTextView, aboutTextView, hospitalContactNumber;
        ImageView hospitalImageView;

        public HospitalViewHolder(@NonNull View itemView) {
            super(itemView);
            nameTextView = itemView.findViewById(R.id.textViewHospitalName);
            addressTextView = itemView.findViewById(R.id.textViewHospitalAddress);
            aboutTextView = itemView.findViewById(R.id.textViewAboutHospital);
            hospitalImageView = itemView.findViewById(R.id.imageViewHospital);
            hospitalContactNumber = itemView.findViewById(R.id.hospitalContactNumber);
        }
    }
}
