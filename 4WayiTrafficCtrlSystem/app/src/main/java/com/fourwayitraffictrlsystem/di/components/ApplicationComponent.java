package com.fourwayitraffictrlsystem.di.components;

import android.content.Context;

import com.fourwayitraffictrlsystem.di.modules.ApplicationModule;
import com.fourwayitraffictrlsystem.managers.SharedPreferencesManager;

import javax.inject.Singleton;

import dagger.Component;

@Singleton
@Component(modules = {ApplicationModule.class})
public interface ApplicationComponent {

    // объекты из модулей, которые будут доступны дочерним компонентам:
    Context context();
    SharedPreferencesManager sharedPreferences();

}
