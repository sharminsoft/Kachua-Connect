package com.itstore.kachuaconnect.Adapters;

import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.itstore.kachuaconnect.ModelClasses.BloodSonggothonModel;
import com.itstore.kachuaconnect.R;

import java.util.List;

public class BloodSonggothonAdapter extends RecyclerView.Adapter<BloodSonggothonAdapter.ViewHolder> {

    private List<BloodSonggothonModel> bloodSonggothonList;

    public BloodSonggothonAdapter(List<BloodSonggothonModel> bloodSonggothonList) {
        this.bloodSonggothonList = bloodSonggothonList;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.blood_songgothon_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        BloodSonggothonModel model = bloodSonggothonList.get(position);
        holder.name.setText(model.getName());
        holder.area.setText(model.getArea());
        holder.contact1.setText(model.getContact1());
        holder.contact2.setText(model.getContact2());
        holder.contact3.setText(model.getContact3());

        holder.contact1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Create an Intent for dialing the phone number
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:" + holder.contact1.getText().toString())); // Add the phone number
                v.getContext().startActivity(intent); // Start the dialer app
            }
        });

        holder.contact2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Create an Intent for dialing the phone number
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:" + holder.contact2.getText().toString())); // Add the phone number
                v.getContext().startActivity(intent); // Start the dialer app
            }
        });

        holder.contact3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Create an Intent for dialing the phone number
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:" + holder.contact3.getText().toString())); // Add the phone number
                v.getContext().startActivity(intent); // Start the dialer app
            }
        });
    }

    @Override
    public int getItemCount() {
        return bloodSonggothonList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, area, contact1, contact2, contact3;

        public ViewHolder(View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.songgothon_name);
            area = itemView.findViewById(R.id.songgothon_area);
            contact1 = itemView.findViewById(R.id.songgothon_contact1);
            contact2 = itemView.findViewById(R.id.songgothon_contact2);
            contact3 = itemView.findViewById(R.id.songgothon_contact3);
        }
    }
}

