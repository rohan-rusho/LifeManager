package com.appact3344y.lifemanager;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.appact3344y.lifemanager.adapter.FragmentAdapter;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        viewPager = findViewById(R.id.viewPager);
        bottomNavigationView = findViewById(R.id.bottomNavigation);

        FragmentAdapter adapter = new FragmentAdapter(this);
        viewPager.setAdapter(adapter);
        
        // Ensure horizontal orientation for left/right sliding
        viewPager.setOrientation(ViewPager2.ORIENTATION_HORIZONTAL);
        
        // Use default transformer for standard slide effect
        viewPager.setPageTransformer(null);

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                switch (position) {
                    case 0: bottomNavigationView.setSelectedItemId(R.id.nav_dashboard); break;
                    case 1: bottomNavigationView.setSelectedItemId(R.id.nav_tasks); break;
                    case 2: bottomNavigationView.setSelectedItemId(R.id.nav_habits); break;
                    case 3: bottomNavigationView.setSelectedItemId(R.id.nav_notes); break;
                    case 4: bottomNavigationView.setSelectedItemId(R.id.nav_settings); break;
                }
            }
        });

        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_dashboard) {
                viewPager.setCurrentItem(0, true);
                return true;
            } else if (itemId == R.id.nav_tasks) {
                viewPager.setCurrentItem(1, true);
                return true;
            } else if (itemId == R.id.nav_habits) {
                viewPager.setCurrentItem(2, true);
                return true;
            } else if (itemId == R.id.nav_notes) {
                viewPager.setCurrentItem(3, true);
                return true;
            } else if (itemId == R.id.nav_settings) {
                viewPager.setCurrentItem(4, true);
                return true;
            }
            return false;
        });
    }
}
