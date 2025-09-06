package com.fourwayitraffictrlsystem.model.bus.model;

import com.fourwayitraffictrlsystem.model.bus.EventModel;
import com.fourwayitraffictrlsystem.model.entity.Data;

public class EventUpdateLocation implements EventModel {

    private Data data;

    public EventUpdateLocation(Data data) {
        this.data = data;
    }

    public Data getData() {
        return data;
    }

}
