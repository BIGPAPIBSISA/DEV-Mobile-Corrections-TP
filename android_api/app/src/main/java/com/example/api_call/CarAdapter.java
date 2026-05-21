package com.example.api_call;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.api_call.ImageClass.ImageLoader;

import java.util.List;

public class CarAdapter extends RecyclerView.Adapter<CarAdapter.CarViewHolder> {
    private final List<CarListing> carList;

    public CarAdapter(List<CarListing> carList) {
        this.carList = carList;
    }

    @NonNull
    @Override
    public CarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_car, parent, false);
        return new CarViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CarViewHolder holder, int position) {
        CarListing car = carList.get(position);
        holder.carTitle.setText(String.format("%d %s %s", car.getYear(), car.getMake(), car.getModel()));
        holder.carPrice.setText(car.getPrice());

        // Load image without Glide
        if (car.getPrimaryPhotoUrl() != null && !car.getPrimaryPhotoUrl().isEmpty()) {
            ImageLoader.loadImage(car.getPrimaryPhotoUrl(), holder.carImage);
        }
    }

    @Override
    public int getItemCount() {
        return carList.size();
    }

    public static class CarViewHolder extends RecyclerView.ViewHolder {
        ImageView carImage;
        TextView carTitle, carPrice, carLocation;

        public CarViewHolder(@NonNull View itemView) {
            super(itemView);
            carImage = itemView.findViewById(R.id.carImage);
            carTitle = itemView.findViewById(R.id.carTitle);
            carPrice = itemView.findViewById(R.id.carPrice);

        }
    }
}