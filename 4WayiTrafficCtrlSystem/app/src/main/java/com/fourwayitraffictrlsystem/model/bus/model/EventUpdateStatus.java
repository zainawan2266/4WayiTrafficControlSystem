package com.fourwayitraffictrlsystem.model.bus.model;

import com.fourwayitraffictrlsystem.model.bus.EventModel;
import com.fourwayitraffictrlsystem.model.entity.GpsStatusEntity;

public class EventUpdateStatus implements EventModel {

    private GpsStatusEntity status;

    public EventUpdateStatus(GpsStatusEntity status) {
        this.status = status;
    }

    public GpsStatusEntity getStatus() {
        return status;
    }

}

