package com.itstore.kachuaconnect.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.itstore.kachuaconnect.ModelClasses.WorkerModel;
import com.itstore.kachuaconnect.R;

import java.util.List;

public class WorkerAdapter extends RecyclerView.Adapter<WorkerAdapter.WorkerViewHolder> {

    private final List<WorkerModel> workerList;

    public WorkerAdapter(List<WorkerModel> workerList) {
        this.workerList = workerList;
    }

    @Override
    public WorkerViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.worker_item_layout, parent, false);
        return new WorkerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(WorkerViewHolder holder, int position) {
        WorkerModel worker = workerList.get(position);
        holder.workerName.setText(worker.getWorkerName());
        holder.workerOccupation.setText(worker.getWorkerOccupation());
        holder.workerAddress.setText(worker.getWorkerAddress());
        holder.aboutWorker.setText(worker.getAboutWorker());
        holder.contactWorker.setText(worker.getContactWorker());
        // Load image using a library like Glide or Picasso
        Glide.with(holder.itemView.getContext())
                .load(worker.getWorkerImageUrl())
                .into(holder.workerImage);
    }

    @Override
    public int getItemCount() {
        return workerList.size();
    }

    public static class WorkerViewHolder extends RecyclerView.ViewHolder {
        TextView workerName, workerOccupation, workerAddress, aboutWorker, contactWorker;
        ImageView workerImage;

        public WorkerViewHolder(View itemView) {
            super(itemView);
            workerName = itemView.findViewById(R.id.workerName);
            workerOccupation = itemView.findViewById(R.id.workerOccupation);
            workerAddress = itemView.findViewById(R.id.workerAddress);
            aboutWorker = itemView.findViewById(R.id.aboutWorker);
            contactWorker = itemView.findViewById(R.id.contactWorker);
            workerImage = itemView.findViewById(R.id.workerImage);
        }
    }
}

