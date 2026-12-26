package com.example.ass2_amaallahbassam_youtubesearch;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.core.text.HtmlCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.ass2_amaallahbassam_youtubesearch.databinding.ItemVideoBinding;

import java.util.List;

public class VideoListAdapter extends RecyclerView.Adapter<VideoListAdapter.ViewHolder> {

    private final List<Video> videoList;

    public VideoListAdapter(List<Video> videoList) {
        this.videoList = videoList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemVideoBinding binding = ItemVideoBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Video v = videoList.get(position);

        holder.binding.videoTitle.setText(
                HtmlCompat.fromHtml(v.getTitle(), HtmlCompat.FROM_HTML_MODE_LEGACY));
        holder.binding.videoDescription.setText(v.getDescription());
        holder.binding.channelTitle.setText(v.getChannelTitle());
        holder.binding.publishTime.setText(
                v.getPublishedAt().replace("T", "  ").replace("Z", ""));

        Glide.with(holder.itemView.getContext())
                .load(v.getThumbnailUrl())
                .placeholder(android.R.drawable.ic_media_play)
                .into(holder.binding.videoThumbnail);
    }

    @Override
    public int getItemCount() {
        return videoList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ItemVideoBinding binding;

        public ViewHolder(ItemVideoBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}