package com.example.practice6;

import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class ImageAdapter extends RecyclerView.Adapter<ImageAdapter.ImageHolder> {

    int[] images;

    // constructor — just saves the images array
    ImageAdapter(int[] images) {
        this.images = images;
    }

    // JOB 1 — build empty full screen ImageView
    @NonNull
    @Override
    public ImageHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ImageView imageView = new ImageView(parent.getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT));
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        return new ImageHolder(imageView);
    }

    // JOB 2 — put the right image into the frame
    @Override
    public void onBindViewHolder(@NonNull ImageHolder holder, int position) {
        holder.imageView.setImageResource(images[position]);
    }

    // JOB 3 — how many images total
    @Override
    public int getItemCount() {
        return images.length;
    }

    // the box that carries ImageView — never changes
    static class ImageHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        ImageHolder(ImageView imageView) {
            super(imageView);
            this.imageView = imageView;
        }
    }
}