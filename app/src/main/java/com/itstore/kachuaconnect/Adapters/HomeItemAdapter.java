package com.itstore.kachuaconnect.Adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.itstore.kachuaconnect.Activitys.CourierServiceActivity;
import com.itstore.kachuaconnect.Activitys.DoctorsActivity;
import com.itstore.kachuaconnect.Activitys.DocumentWriterActivity;
import com.itstore.kachuaconnect.Activitys.EducationalInstitutionsActivity;
import com.itstore.kachuaconnect.Activitys.EmargencyContactDetailsActivity;
import com.itstore.kachuaconnect.Activitys.HospitalsActivity;
import com.itstore.kachuaconnect.Activitys.HotelAndRestHouseActivity;
import com.itstore.kachuaconnect.Activitys.HouseRentActivity;
import com.itstore.kachuaconnect.Activitys.JournalistActivity;
import com.itstore.kachuaconnect.Activitys.LawyerActivity;
import com.itstore.kachuaconnect.Activitys.LocalTransportActivity;
import com.itstore.kachuaconnect.Activitys.LongDistanceTransportActivity;
import com.itstore.kachuaconnect.Activitys.NewspaperActivity;
import com.itstore.kachuaconnect.Activitys.NurseActivity;
import com.itstore.kachuaconnect.Activitys.OccupationActivity;
import com.itstore.kachuaconnect.Activitys.OnlineMediaActivity;
import com.itstore.kachuaconnect.Activitys.ParlorActivity;
import com.itstore.kachuaconnect.Activitys.TvChannelActivity;
import com.itstore.kachuaconnect.ModelClasses.HomeItemModel;
import com.itstore.kachuaconnect.R;

import java.util.List;

public class HomeItemAdapter extends RecyclerView.Adapter<HomeItemAdapter.ItemViewHolder> {

    private Context context;
    private List<HomeItemModel> itemList;

    // Constructor


    public HomeItemAdapter(Context context, List<HomeItemModel> itemList) {
        this.context = context;
        this.itemList = itemList;
    }

    @NonNull
    @Override
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.home_item_layout, parent, false);
        return new ItemViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {
        HomeItemModel item = itemList.get(position);
        holder.itemName.setText(item.getItemName());

        // Load Icon with Glide
        Glide.with(context)
                .load(item.getItemIconLink())
                .into(holder.itemIcon);

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (item.getItemName().equals("Police Station")) {

                    Intent intent = new Intent(context, EmargencyContactDetailsActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);

                } else if (item.getItemName().equals("Fire Service")) {

                    Intent intent = new Intent(context, EmargencyContactDetailsActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);

                }else if (item.getItemName().equals("Ambulance Service")) {

                    Intent intent = new Intent(context, EmargencyContactDetailsActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);

                }else if (item.getItemName().equals("Electric Office")) {

                    Intent intent = new Intent(context, EmargencyContactDetailsActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);

                }else if (item.getItemName().equals("Blood")) {

                    Intent intent = new Intent(context, EmargencyContactDetailsActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);

                }else if (item.getItemName().equals("Human Rights")) {

                    Intent intent = new Intent(context, EmargencyContactDetailsActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);

                } else if (item.getItemName().equals("Courses")) {


                } else if (item.getItemName().equals("Institutions")) {


                } else if (item.getItemName().equals("Quiz")) {


                } else if (item.getItemName().equals("Tutor")) {


                }else if (item.getItemName().equals("ডাক্তার")) {
                    Intent intent = new Intent(context, DoctorsActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);


                }else if (item.getItemName().equals("স্বাস্থ্য টিপস")) {


                }else if (item.getItemName().equals("Medicine")) {


                }else if (item.getItemName().equals("নার্স")) {

                    Intent intent = new Intent(context, NurseActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);


                }else if (item.getItemName().equals("পার্লার ")) {

                    Intent intent = new Intent(context, ParlorActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);


                }else if (item.getItemName().equals("হাসপাতাল")) {

                    Intent intent = new Intent(context, HospitalsActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);


                }

                else if (item.getItemName().equals("দলিল লেখক")) {

                    Intent intent = new Intent(context, DocumentWriterActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);


                }else if (item.getItemName().equals("উকিল")) {

                    Intent intent = new Intent(context, LawyerActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);


                }else if (item.getItemName().equals("কুরিয়ার সার্ভিস")) {

                    Intent intent = new Intent(context, CourierServiceActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);


                }else if (item.getItemName().equals("বাড়ি ভাড়া")) {

                    Intent intent = new Intent(context, HouseRentActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);


                }else if (item.getItemName().equals("স্থানীয় পরিবহন")) {

                    Intent intent = new Intent(context, LocalTransportActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);
                }else if (item.getItemName().equals("দীর্ঘ পরিবহন")) {

                    Intent intent = new Intent(context, LongDistanceTransportActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);
                }else if (item.getItemName().equals("রেস্ট হাউস এবং হোটেল")) {

                    Intent intent = new Intent(context, HotelAndRestHouseActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);
                }else if (item.getItemName().equals("সাংবাদিক")) {

                    Intent intent = new Intent(context, JournalistActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);
                }else if (item.getItemName().equals("সংবাদপত্র")) {

                    Intent intent = new Intent(context, NewspaperActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);
                }else if (item.getItemName().equals("টিভি চ্যানেল")) {

                    Intent intent = new Intent(context, TvChannelActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);
                }else if (item.getItemName().equals("অনলাইন মিডিয়া")) {

                    Intent intent = new Intent(context, OnlineMediaActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);
                }else if (item.getItemName().equals("রাজমিস্ত্রি")) {

                    Intent intent = new Intent(context, OccupationActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);
                }else if (item.getItemName().equals("ইলেক্ট্রিশিয়ান")) {

                    Intent intent = new Intent(context, OccupationActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);
                }else if (item.getItemName().equals("জেনারেল ওয়ার্কার")) {

                    Intent intent = new Intent(context, OccupationActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);
                }else if (item.getItemName().equals("মোটরসাইকেল মেকানিক")) {

                    Intent intent = new Intent(context, OccupationActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);
                }else if (item.getItemName().equals("প্লাম্বার")) {

                    Intent intent = new Intent(context, OccupationActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);
                }else if (item.getItemName().equals("গাড়ি মেকানিক")) {

                    Intent intent = new Intent(context, OccupationActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);
                }else if (item.getItemName().equals("মাদ্রাসা")) {

                    Intent intent = new Intent(context, EducationalInstitutionsActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);
                }else if (item.getItemName().equals("স্কুল-কলেজ")) {

                    Intent intent = new Intent(context, EducationalInstitutionsActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);
                }else if (item.getItemName().equals("")) {

                    Intent intent = new Intent(context, OccupationActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);
                }else if (item.getItemName().equals("")) {

                    Intent intent = new Intent(context, OccupationActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);
                }else if (item.getItemName().equals("")) {

                    Intent intent = new Intent(context, OccupationActivity.class);
                    intent.putExtra("itemName", item.getItemName());
                    context.startActivity(intent);
                }

            }
        });


    }//--------

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public static class ItemViewHolder extends RecyclerView.ViewHolder {
        TextView itemName;
        ImageView itemIcon;

        public ItemViewHolder(@NonNull View itemView) {
            super(itemView);
            itemName = itemView.findViewById(R.id.item_name);
            itemIcon = itemView.findViewById(R.id.item_icon);
        }
    }
}

