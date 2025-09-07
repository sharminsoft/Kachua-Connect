package com.itstore.kachuaconnect.Adapters;

import android.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.itstore.kachuaconnect.ModelClasses.LongTransportModel;
import com.itstore.kachuaconnect.R;

import java.util.List;

public class BusAdapter extends RecyclerView.Adapter<BusAdapter.BusViewHolder> {

    private List<LongTransportModel> busList;

    public BusAdapter(List<LongTransportModel> busList) {
        this.busList = busList;
    }

    @NonNull
    @Override
    public BusViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_bus, parent, false);
        return new BusViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BusViewHolder holder, int position) {
        LongTransportModel bus = busList.get(position);

        holder.busName.setText(bus.getTransportName());
        holder.busInfo.setText(bus.getTransportInfo());

        holder.busDetail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                AlertDialog.Builder builder = new AlertDialog.Builder(holder.itemView.getContext());
                builder.setMessage(bus.getTransportInfo());
                builder.setPositiveButton("OK", (dialog, which) -> dialog.dismiss());
                builder.show();

            }
        });


    }

    @Override
    public int getItemCount() {
        return busList.size();
    }

    public static class BusViewHolder extends RecyclerView.ViewHolder {
        TextView busName, busInfo;
        Button busDetail;


        public BusViewHolder(@NonNull View itemView) {
            super(itemView);
            busName = itemView.findViewById(R.id.busName);
            busInfo = itemView.findViewById(R.id.busInfo);
            busDetail = itemView.findViewById(R.id.busDetail);

        }
    }
}
