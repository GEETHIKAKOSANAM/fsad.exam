package com.klef.fsad.exam;

import org.springframework.stereotype.Service;

@Service
public class Service {

    private  ShipmentRepository sr;

    public Service(ShipmentRepository sr)
    {
        this.sr = sr;
    }

    public Shipment addshipment(Shipment shipment)
    {
        return sr.save(shipment);
    }

    public Shipment updateshipment(Shipment shipment)
    {
        return sr.save(shipment);
    }
}