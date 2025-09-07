package com.itstore.kachuaconnect.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.itstore.kachuaconnect.ModelClasses.HomeSliderModel;
import com.itstore.kachuaconnect.R;

import java.util.List;

public class HomeSliderAdapter extends RecyclerView.Adapter<HomeSliderAdapter.ViewHolder> {

    private Context context;
    private List<HomeSliderModel> featureImages;

    public HomeSliderAdapter(Context context, List<HomeSliderModel> featureImages) {
        this.context = context;
        this.featureImages = featureImages;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_slider, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        HomeSliderModel model = featureImages.get(position);
        Glide.with(context).load(model.getImage_link()).into(holder.sliderImage);

    }

    @Override
    public int getItemCount() {
        return featureImages.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView sliderImage;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            sliderImage = itemView.findViewById(R.id.slider_image);
        }
    }
}
