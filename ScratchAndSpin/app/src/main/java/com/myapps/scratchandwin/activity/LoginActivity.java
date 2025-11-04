package com.myapps.scratchandwin.activity;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.myapps.scratchandwin.R;
import com.myapps.scratchandwin.fragments.selectLaungaugeFragment;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        getSupportFragmentManager().beginTransaction().add(R.id.frame_layout_Login, selectLaungaugeFragment.newInstance()).commit();

    }
}