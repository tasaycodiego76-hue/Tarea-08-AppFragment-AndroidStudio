package com.example.appfragment.adapters;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.appfragment.fragments.DivisionFragments;
import com.example.appfragment.fragments.MultiplicacionFragments;
import com.example.appfragment.fragments.RestaFragments;
import com.example.appfragment.fragments.SumaFragments;

public class DashboardPagerAdapter extends FragmentStateAdapter {
    public DashboardPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        //En este punto se hace necesario el BACKEND (JAVA) de cada fragmento
        switch (position){
            case 0: return new DivisionFragments();
            case 1: return new MultiplicacionFragments();
            case 2: return new RestaFragments();
            default : return new SumaFragments();
        }
    }

    @Override
    public int getItemCount() {
        return 4;
    }
}
