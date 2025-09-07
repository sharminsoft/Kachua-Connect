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

import com.itstore.kachuaconnect.ModelClasses.LawyerModel;
import com.itstore.kachuaconnect.R;

import java.util.List;

public class LawyerAdapter extends RecyclerView.Adapter<LawyerAdapter.LawyerViewHolder> {

    private Context context;
    private List<LawyerModel> lawyerList;

    public LawyerAdapter(Context context, List<LawyerModel> lawyerList) {
        this.context = context;
        this.lawyerList = lawyerList;
    }

    @NonNull
    @Override
    public LawyerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_lawyer, parent, false);
        return new LawyerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LawyerViewHolder holder, int position) {
        LawyerModel lawyer = lawyerList.get(position);

        holder.nameTextView.setText(lawyer.getName());
        holder.workplaceTextView.setText(lawyer.getWorkplace());
        holder.addressTextView.setText(lawyer.getAddress());
        holder.phoneTextView.setText(lawyer.getPhone());
        holder.descriptionTextView.setText(lawyer.getDescription());

        Glide.with(context).load(lawyer.getImageUrl()).into(holder.lawyerImageView);
    }

    @Override
    public int getItemCount() {
        return lawyerList.size();
    }

    public static class LawyerViewHolder extends RecyclerView.ViewHolder {
        TextView nameTextView, workplaceTextView, addressTextView, phoneTextView, descriptionTextView;
        ImageView lawyerImageView;

        public LawyerViewHolder(@NonNull View itemView) {
            super(itemView);

            nameTextView = itemView.findViewById(R.id.lawyer_name);
            workplaceTextView = itemView.findViewById(R.id.lawyer_workplace);
            addressTextView = itemView.findViewById(R.id.lawyer_address);
            phoneTextView = itemView.findViewById(R.id.lawyer_phone);
            descriptionTextView = itemView.findViewById(R.id.lawyer_description);
            lawyerImageView = itemView.findViewById(R.id.lawyer_image);
        }
    }
}
