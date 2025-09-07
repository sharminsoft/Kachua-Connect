package com.itstore.kachuaconnect.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.itstore.kachuaconnect.ModelClasses.AmbulanceDriverModel;
import com.itstore.kachuaconnect.R;

import java.util.List;

public class AmbulanceAdapter extends RecyclerView.Adapter<AmbulanceAdapter.AmbulanceViewHolder> {
    private List<AmbulanceDriverModel> ambulanceList;

    public AmbulanceAdapter(List<AmbulanceDriverModel> ambulanceList) {
        this.ambulanceList = ambulanceList;
    }

    @Override
    public AmbulanceViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_ambulance, parent, false);
        return new AmbulanceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(AmbulanceViewHolder holder, int position) {
        AmbulanceDriverModel ambulanceDriver = ambulanceList.get(position);

        // Bind data to the views
        holder.driverName.setText(ambulanceDriver.getDriverName());
        holder.driverAddress.setText(ambulanceDriver.getAddress());
        holder.contact1.setText(ambulanceDriver.getContact1());
        holder.contact2.setText(ambulanceDriver.getContact2());
    }

    @Override
    public int getItemCount() {
        return ambulanceList.size();
    }

    public class AmbulanceViewHolder extends RecyclerView.ViewHolder {
        TextView driverName, driverAddress, contact1, contact2;

        public AmbulanceViewHolder(View itemView) {
            super(itemView);
            driverName = itemView.findViewById(R.id.driver_name_text_view);
            driverAddress = itemView.findViewById(R.id.address_text_view);
            contact1 = itemView.findViewById(R.id.contact1_text_view);
            contact2 = itemView.findViewById(R.id.contact2_text_view);
        }
    }
}
