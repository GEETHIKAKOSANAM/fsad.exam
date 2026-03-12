package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/shipment")
public class Controller {

    @Autowired
    private Service service;

    @PostMapping("/add")
    public Shipment addshipment(@RequestBody Shipment shipment)
    {
        return service.addshipment(shipment);
    }

    @PutMapping("/update")
    public Shipment updateshipment(@RequestBody Shipment shipment)
    {
        return service.updateshipment(shipment);
    }
}
