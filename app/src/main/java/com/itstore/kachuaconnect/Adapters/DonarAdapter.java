package com.itstore.kachuaconnect.Adapters;

import static androidx.core.content.ContextCompat.startActivity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.itstore.kachuaconnect.ModelClasses.DonarModel;
import com.itstore.kachuaconnect.R;

import java.util.List;

public class DonarAdapter extends RecyclerView.Adapter<DonarAdapter.DonarViewHolder> {

    private Context context;
    private List<DonarModel> donarList;

    public DonarAdapter(Context context, List<DonarModel> donarList) {
        this.context = context;
        this.donarList = donarList;
    }

    @NonNull
    @Override
    public DonarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.donar_item_layout, parent, false);
        return new DonarViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DonarViewHolder holder, int position) {
        DonarModel donar = donarList.get(position);
        holder.donarName.setText(donar.getDonarName());
        holder.bloodGroup.setText(donar.getBloodGroup());
        holder.address.setText(donar.getAddress());
        holder.contactNumber1.setText(donar.getContactNumber1());
        holder.contactNumber2.setText(donar.getContactNumber2());

        holder.contactNumber1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Create an Intent for dialing the phone number
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:" + holder.contactNumber1.getText().toString())); // Add the phone number
                context.startActivity(intent); // Start the dialer app
            }
        });
        holder.contactNumber2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Create an Intent for dialing the phone number
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:" + holder.contactNumber2.getText().toString())); // Add the phone number
                context.startActivity(intent); // Start the dialer app
            }
        });
    }

    @Override
    public int getItemCount() {
        return donarList.size();
    }

    public static class DonarViewHolder extends RecyclerView.ViewHolder {
        TextView donarName, bloodGroup, address, contactNumber1, contactNumber2;

        public DonarViewHolder(@NonNull View itemView) {
            super(itemView);
            donarName = itemView.findViewById(R.id.donar_name);
            bloodGroup = itemView.findViewById(R.id.blood_groupv);
            address = itemView.findViewById(R.id.address);
            contactNumber1 = itemView.findViewById(R.id.contactNumber1);
            contactNumber2 = itemView.findViewById(R.id.contact_number2);
        }
    }
}

