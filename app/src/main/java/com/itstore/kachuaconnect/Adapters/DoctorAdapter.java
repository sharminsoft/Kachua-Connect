package com.itstore.kachuaconnect.Adapters;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.itstore.kachuaconnect.ModelClasses.DoctorModel;
import com.itstore.kachuaconnect.R;

import java.util.ArrayList;

public class DoctorAdapter extends RecyclerView.Adapter<DoctorAdapter.DoctorViewHolder> {

    private Context context;
    private ArrayList<DoctorModel> doctorList;

    public DoctorAdapter(Context context, ArrayList<DoctorModel> doctorList) {
        this.context = context;
        this.doctorList = doctorList;
    }

    @NonNull
    @Override
    public DoctorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_doctor, parent, false);
        return new DoctorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DoctorViewHolder holder, int position) {
        DoctorModel doctor = doctorList.get(position);
        holder.doctorNameTextView.setText(doctor.getDoctorName());
        holder.specialistTextView.setText(doctor.getSpecialist());
        holder.workplaceTextView.setText(doctor.getWorkplace());
        holder.treatmentTextView.setText(doctor.getTreatment());
        holder.doctorContactNumber.setText(doctor.getContactNumber());
        Glide.with(context).load(doctor.getImage()).into(holder.doctorImageView);

        // Display chambers list
        holder.chambersTextView.setText(TextUtils.join(", ", doctor.getChambers()));
    }

    @Override
    public int getItemCount() {
        return doctorList.size();
    }

    static class DoctorViewHolder extends RecyclerView.ViewHolder {
        TextView doctorNameTextView, specialistTextView, workplaceTextView, treatmentTextView, chambersTextView, doctorContactNumber;
        ImageView doctorImageView;

        public DoctorViewHolder(@NonNull View itemView) {
            super(itemView);
            doctorNameTextView = itemView.findViewById(R.id.doctorNameTextView);
            specialistTextView = itemView.findViewById(R.id.specialistTextView);
            workplaceTextView = itemView.findViewById(R.id.workplaceTextView);
            treatmentTextView = itemView.findViewById(R.id.treatmentTextView);
            chambersTextView = itemView.findViewById(R.id.chambersTextView);
            doctorImageView = itemView.findViewById(R.id.doctorImageView);
            doctorContactNumber = itemView.findViewById(R.id.doctorContactNumber);
        }
    }
}

