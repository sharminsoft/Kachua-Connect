package com.itstore.kachuaconnect.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.itstore.kachuaconnect.ModelClasses.EmargencyContactModel;
import com.itstore.kachuaconnect.R;

import java.util.List;

public class PoliceContactAdapter extends RecyclerView.Adapter<PoliceContactAdapter.ViewHolder> {

    Context context;
    List<EmargencyContactModel> emargencyContactModelList;

    public PoliceContactAdapter(Context context, List<EmargencyContactModel> emargencyContactModelList) {
        this.context = context;
        this.emargencyContactModelList = emargencyContactModelList;
    }

    @NonNull
    @Override
    public PoliceContactAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context).inflate(R.layout.police_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PoliceContactAdapter.ViewHolder holder, int position) {

        EmargencyContactModel emargencyContactModel = emargencyContactModelList.get(position);
        holder.officerName.setText(emargencyContactModel.getOfficerName());
        holder.officerDesignation.setText(emargencyContactModel.getOfficerDesignation());
        holder.officerEmail.setText(emargencyContactModel.getEmail());
        holder.officerNumber.setText(emargencyContactModel.getContactNumber());
        Glide.with(context).load(emargencyContactModel.getOfficerImage()).placeholder(R.drawable.person).into(holder.officerImage);

    }

    @Override
    public int getItemCount() {
        return emargencyContactModelList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView officerImage;
        TextView officerName, officerDesignation, officerEmail, officerNumber;
        Button callNowButton;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            officerImage = itemView.findViewById(R.id.officerImage);
            officerName = itemView.findViewById(R.id.officerName);
            officerDesignation = itemView.findViewById(R.id.officerDesignation);
            officerEmail = itemView.findViewById(R.id.officerEmail);
            officerNumber = itemView.findViewById(R.id.officerNumber);
            callNowButton = itemView.findViewById(R.id.callNowButton);
        }
    }
}
