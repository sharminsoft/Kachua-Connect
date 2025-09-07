package com.itstore.kachuaconnect.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.itstore.kachuaconnect.ModelClasses.EducationalInstitutionModel;
import com.itstore.kachuaconnect.R;

import java.util.List;

public class EducationalInstitutionAdapter extends RecyclerView.Adapter<EducationalInstitutionAdapter.EducationalInstitutionViewHolder> {

    private final List<EducationalInstitutionModel> institutionList;

    public EducationalInstitutionAdapter(List<EducationalInstitutionModel> institutionList) {
        this.institutionList = institutionList;
    }

    @NonNull
    @Override
    public EducationalInstitutionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_educational_institution, parent, false);
        return new EducationalInstitutionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EducationalInstitutionViewHolder holder, int position) {
        EducationalInstitutionModel institution = institutionList.get(position);

        holder.nameTextView.setText(institution.getName());
        holder.descriptionTextView.setText(institution.getDescription());
        holder.contactTextView.setText(institution.getContact());

        // Load Image
        Glide.with(holder.itemView.getContext())
                .load(institution.getImageUrl())
                .placeholder(R.drawable.person)
                .into(holder.institutionImageView);
    }

    @Override
    public int getItemCount() {
        return institutionList.size();
    }

    public static class EducationalInstitutionViewHolder extends RecyclerView.ViewHolder {
        TextView nameTextView, descriptionTextView, contactTextView;
        ImageView institutionImageView;

        public EducationalInstitutionViewHolder(@NonNull View itemView) {
            super(itemView);
            nameTextView = itemView.findViewById(R.id.institution_name);
            descriptionTextView = itemView.findViewById(R.id.institution_description);
            contactTextView = itemView.findViewById(R.id.institution_contact);
            institutionImageView = itemView.findViewById(R.id.institution_image);
        }
    }
}
