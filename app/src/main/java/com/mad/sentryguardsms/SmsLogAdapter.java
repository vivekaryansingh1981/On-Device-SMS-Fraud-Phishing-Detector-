package com.mad.sentryguardsms;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SmsLogAdapter extends RecyclerView.Adapter<SmsLogAdapter.LogViewHolder> {

    private List<SmsLog> logList;

    public SmsLogAdapter(List<SmsLog> logList) {
        this.logList = logList;
    }

    @NonNull
    @Override
    public LogViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_threat_log, parent, false);
        return new LogViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LogViewHolder holder, int position) {
        SmsLog log = logList.get(position);

        holder.textSender.setText(log.sender);
        holder.textMessageSnippet.setText(log.messageBody);

        if (log.isThreat) {
            holder.textThreatTag.setVisibility(View.VISIBLE);
            holder.textThreatTag.setText(log.threatType);
        } else {
            holder.textThreatTag.setVisibility(View.GONE);
        }

        // --- NEW: Open Detail Screen on Click ---
        holder.itemView.setOnClickListener(v -> {
            android.content.Intent intent = new android.content.Intent(v.getContext(), ThreatDetailActivity.class);
            // Pass the data to the detail screen
            intent.putExtra("sender", log.sender);
            intent.putExtra("body", log.messageBody);
            intent.putExtra("isThreat", log.isThreat);
            intent.putExtra("type", log.threatType);
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return logList == null ? 0 : logList.size();
    }

    // ViewHolder class holds the views for a single item
    static class LogViewHolder extends RecyclerView.ViewHolder {
        TextView textSender, textMessageSnippet, textThreatTag;

        public LogViewHolder(@NonNull View itemView) {
            super(itemView);
            textSender = itemView.findViewById(R.id.textSender);
            textMessageSnippet = itemView.findViewById(R.id.textMessageSnippet);
            textThreatTag = itemView.findViewById(R.id.textThreatTag);
        }
    }
}