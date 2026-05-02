package com.klef.fsad.exam.service;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.exam.model.Shipment;
import com.klef.fsad.exam.repository.ShipmentRepository;

@Service
public class ShipmentService {

    @Autowired
    private ShipmentRepository repo;

    // POST → Add Shipment
    public Shipment addShipment(Shipment shipment) {
        return repo.save(shipment);
    }

    // PUT → Update Shipment
    public Shipment updateShipment(int id, Shipment shipment) {
        Optional<Shipment> existing = repo.findById(id);

        if(existing.isPresent()) {
            Shipment s = existing.get();
            s.setName(shipment.getName());
            s.setDate(shipment.getDate());
            s.setStatus(shipment.getStatus());
            s.setWeight(shipment.getWeight());
            s.setDestination(shipment.getDestination());
            return repo.save(s);
        }
        return null;
    }
}