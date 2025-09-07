package com.itstore.kachuaconnect.Adapters;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.itstore.kachuaconnect.ModelClasses.ParlorModel;
import com.itstore.kachuaconnect.R;

import java.util.List;

public class ParlorAdapter extends RecyclerView.Adapter<ParlorAdapter.ParlorViewHolder> {
    private Context context;
    private List<ParlorModel> parlorList;

    public ParlorAdapter(Context context, List<ParlorModel> parlorList) {
        this.context = context;
        this.parlorList = parlorList;
    }

    @NonNull
    @Override
    public ParlorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.parlor_item_layout, parent, false);
        return new ParlorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ParlorViewHolder holder, int position) {
        ParlorModel parlor = parlorList.get(position);
        holder.parlorName.setText(parlor.getParlorName());
        holder.address.setText(parlor.getParlorAddress());
        holder.services.setText(parlor.getParlorServices());
        holder.contact.setText(parlor.getParlorContact());

        holder.contact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:" + parlor.getParlorContact()));
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return parlorList.size();
    }

    public static class ParlorViewHolder extends RecyclerView.ViewHolder {
        TextView parlorName, address, services, contact;

        public ParlorViewHolder(@NonNull View itemView) {
            super(itemView);
            parlorName = itemView.findViewById(R.id.parlorName);
            address = itemView.findViewById(R.id.parlorAddress);
            services = itemView.findViewById(R.id.parlorServices);
            contact = itemView.findViewById(R.id.parlorcCntact);
        }
    }
}

