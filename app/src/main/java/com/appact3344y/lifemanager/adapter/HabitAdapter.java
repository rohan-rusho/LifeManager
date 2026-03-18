package com.appact3344y.lifemanager.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.appact3344y.lifemanager.R;
import com.appact3344y.lifemanager.model.HabitModel;

import java.util.ArrayList;
import java.util.List;

public class HabitAdapter extends RecyclerView.Adapter<HabitAdapter.HabitViewHolder> {

    private List<HabitModel> habits = new ArrayList<>();
    private OnHabitClickListener listener;

    public interface OnHabitClickListener {
        void onHabitComplete(HabitModel habit);
        void onHabitDelete(HabitModel habit);
        void onHabitEdit(HabitModel habit);
    }

    public void setOnHabitClickListener(OnHabitClickListener listener) {
        this.listener = listener;
    }

    public void setHabits(List<HabitModel> habits) {
        this.habits = habits;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public HabitViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_habit, parent, false);
        return new HabitViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HabitViewHolder holder, int position) {
        HabitModel currentHabit = habits.get(position);
        holder.tvName.setText(currentHabit.getName());
        holder.tvStreak.setText("Streak: " + currentHabit.getStreak() + " days");

        holder.btnComplete.setOnClickListener(v -> {
            if (listener != null) listener.onHabitComplete(currentHabit);
        });

        holder.itemView.setOnLongClickListener(v -> {
            if (listener != null) listener.onHabitDelete(currentHabit);
            return true;
        });

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onHabitEdit(currentHabit);
        });
    }

    @Override
    public int getItemCount() {
        return habits.size();
    }

    static class HabitViewHolder extends RecyclerView.ViewHolder {
        private TextView tvName, tvStreak;
        private Button btnComplete;

        public HabitViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvHabitName);
            tvStreak = itemView.findViewById(R.id.tvHabitStreak);
            btnComplete = itemView.findViewById(R.id.btnCompleteHabit);
        }
    }
}
