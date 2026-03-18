package com.appact3344y.lifemanager.fragments;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.appact3344y.lifemanager.R;
import com.appact3344y.lifemanager.database.LifeDatabase;
import com.appact3344y.lifemanager.repository.LifeRepository;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.utils.ColorTemplate;

import java.util.ArrayList;
import java.util.List;

public class SettingsFragment extends Fragment {

    private PieChart pieChart;
    private BarChart barChart;
    private LifeRepository repository;
    private Button btnReset;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_settings, container, false);

        pieChart = view.findViewById(R.id.pieChart);
        barChart = view.findViewById(R.id.barChart);
        btnReset = view.findViewById(R.id.btnResetData);

        repository = new LifeRepository(requireActivity().getApplication());

        setupCharts();
        observeData();

        btnReset.setOnClickListener(v -> {
            LifeDatabase.databaseWriteExecutor.execute(() -> {
                LifeDatabase.getDatabase(getContext()).clearAllTables();
                requireActivity().runOnUiThread(() -> 
                    Toast.makeText(getContext(), "All data cleared", Toast.LENGTH_SHORT).show()
                );
            });
        });

        return view;
    }

    private void setupCharts() {
        // Pie Chart Config
        pieChart.setUsePercentValues(true);
        pieChart.getDescription().setEnabled(false);
        pieChart.setExtraOffsets(5, 10, 5, 5);
        pieChart.setDragDecelerationFrictionCoef(0.95f);
        pieChart.setDrawHoleEnabled(true);
        pieChart.setHoleColor(Color.WHITE);
        pieChart.setTransparentCircleRadius(61f);

        // Bar Chart Config
        barChart.getDescription().setEnabled(false);
        barChart.setDrawGridBackground(false);
        barChart.animateY(1000);
    }

    private void observeData() {
        repository.getAllTasks().observe(getViewLifecycleOwner(), tasks -> {
            if (tasks != null) {
                int completed = 0;
                for (com.appact3344y.lifemanager.model.TaskModel task : tasks) {
                    if (task.isCompleted()) completed++;
                }
                int pending = tasks.size() - completed;
                updatePieChart(completed, pending);
            }
        });

        // Mock data for weekly productivity as we don't have historical data in Room yet
        updateBarChart();
    }

    private void updatePieChart(int completed, int pending) {
        ArrayList<PieEntry> entries = new ArrayList<>();
        entries.add(new PieEntry(completed, "Completed"));
        entries.add(new PieEntry(pending, "Pending"));

        PieDataSet dataSet = new PieDataSet(entries, "Task Status");
        dataSet.setSliceSpace(3f);
        dataSet.setSelectionShift(5f);
        dataSet.setColors(new int[]{Color.parseColor("#2EC4B6"), Color.parseColor("#FF5252")});

        PieData data = new PieData(dataSet);
        data.setValueTextSize(10f);
        data.setValueTextColor(Color.WHITE);

        pieChart.setData(data);
        pieChart.invalidate();
    }

    private void updateBarChart() {
        List<BarEntry> entries = new ArrayList<>();
        entries.add(new BarEntry(0, 4));
        entries.add(new BarEntry(1, 7));
        entries.add(new BarEntry(2, 5));
        entries.add(new BarEntry(3, 8));
        entries.add(new BarEntry(4, 6));
        entries.add(new BarEntry(5, 9));
        entries.add(new BarEntry(6, 7));

        BarDataSet dataSet = new BarDataSet(entries, "Tasks Completed");
        dataSet.setColor(Color.parseColor("#2EC4B6"));
        
        BarData data = new BarData(dataSet);
        barChart.setData(data);
        barChart.invalidate();
    }
}
