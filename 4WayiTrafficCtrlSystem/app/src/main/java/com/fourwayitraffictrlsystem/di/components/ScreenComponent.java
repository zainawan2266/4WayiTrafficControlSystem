package com.fourwayitraffictrlsystem.di.components;

import com.fourwayitraffictrlsystem.di.scopes.ScreenScope;
import com.fourwayitraffictrlsystem.ui.activities.DetectorActivity;

import dagger.Component;

@ScreenScope
@Component(dependencies = ApplicationComponent.class)
public interface ScreenComponent {


    void inject(DetectorActivity detectorActivity);
}
