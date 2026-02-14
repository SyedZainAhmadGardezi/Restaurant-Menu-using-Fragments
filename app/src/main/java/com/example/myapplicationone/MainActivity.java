package com.example.myapplicationone;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, new MenuFragment())
                .commit();
    }


    public void openSummaryFragment(String name, String orderType, String address,
                                    String paymentMethod, ArrayList<MenuItem> items,
                                    double totalPrice) {
        SummaryFragment fragment = SummaryFragment.newInstance(name, orderType, address, paymentMethod, items, totalPrice);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .addToBackStack(null)
                .commit();
    }
}
