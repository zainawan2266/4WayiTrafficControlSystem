package com.fourwayitraffictrlsystem.application;

import android.app.Application;

import com.fourwayitraffictrlsystem.di.components.ApplicationComponent;
import com.fourwayitraffictrlsystem.di.components.DaggerApplicationComponent;
import com.fourwayitraffictrlsystem.di.modules.ApplicationModule;


public class FourWayIntelliTrafficCtrlSystemApplication extends Application {

    private ApplicationComponent applicationComponent;


    @Override
    public void onCreate() {
        super.onCreate();
        iniAppComponent();
    }

    private void iniAppComponent() {
        applicationComponent = DaggerApplicationComponent.builder()
                .applicationModule(new ApplicationModule(this))
                .build();
    }

    public ApplicationComponent getApplicationComponent() {
        return applicationComponent;
    }
}
