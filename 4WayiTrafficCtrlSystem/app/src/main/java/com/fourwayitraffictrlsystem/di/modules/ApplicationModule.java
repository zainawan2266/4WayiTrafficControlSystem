package com.fourwayitraffictrlsystem.di.modules;

import android.content.Context;

import com.fourwayitraffictrlsystem.application.FourWayIntelliTrafficCtrlSystemApplication;

import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;

@Module
public class ApplicationModule {

    private FourWayIntelliTrafficCtrlSystemApplication context;

    public ApplicationModule(FourWayIntelliTrafficCtrlSystemApplication context) {
        this.context = context;
    }

    @Provides
    @Singleton
    Context provideApplicationContext(){
        return context;
    }

}
