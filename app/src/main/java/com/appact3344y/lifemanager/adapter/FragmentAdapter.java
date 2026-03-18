package com.appact3344y.lifemanager.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.appact3344y.lifemanager.fragments.DashboardFragment;
import com.appact3344y.lifemanager.fragments.HabitsFragment;
import com.appact3344y.lifemanager.fragments.NotesFragment;
import com.appact3344y.lifemanager.fragments.SettingsFragment;
import com.appact3344y.lifemanager.fragments.TasksFragment;

public class FragmentAdapter extends FragmentStateAdapter {

    public FragmentAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0: return new DashboardFragment();
            case 1: return new TasksFragment();
            case 2: return new HabitsFragment();
            case 3: return new NotesFragment();
            case 4: return new SettingsFragment();
            default: return new DashboardFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 5;
    }
}
