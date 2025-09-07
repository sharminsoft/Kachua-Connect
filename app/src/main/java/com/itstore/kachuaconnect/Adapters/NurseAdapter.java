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
import com.itstore.kachuaconnect.ModelClasses.NurseModel;
import com.itstore.kachuaconnect.R;

import java.util.List;

public class NurseAdapter extends RecyclerView.Adapter<NurseAdapter.NurseViewHolder> {
    private Context context;
    private List<NurseModel> nurseList;

    public NurseAdapter(Context context, List<NurseModel> nurseList) {
        this.context = context;
        this.nurseList = nurseList;
    }

    @NonNull
    @Override
    public NurseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.nurse_item_layout, parent, false);
        return new NurseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NurseViewHolder holder, int position) {
        NurseModel nurse = nurseList.get(position);
        holder.nurseName.setText(nurse.getNurseName());
        holder.workplace.setText(nurse.getWorkplace());
        holder.address.setText(nurse.getAddress());
        holder.about.setText(nurse.getAbout());
        holder.contactNumber.setText(nurse.getContactNumber());

        // Load image using Glide or Picasso
        Glide.with(context).load(nurse.getImageUrl()).into(holder.nurseImage);
    }

    @Override
    public int getItemCount() {
        return nurseList.size();
    }

    public static class NurseViewHolder extends RecyclerView.ViewHolder {
        TextView nurseName, workplace, address, about, contactNumber;
        ImageView nurseImage;

        public NurseViewHolder(@NonNull View itemView) {
            super(itemView);
            nurseName = itemView.findViewById(R.id.nurseName);
            workplace = itemView.findViewById(R.id.nurseWorkplace);
            address = itemView.findViewById(R.id.nurseAddress);
            about = itemView.findViewById(R.id.nurseAbout);
            nurseImage = itemView.findViewById(R.id.nurseImage);
            contactNumber = itemView.findViewById(R.id.nurseContactNumber);}
    }
}

