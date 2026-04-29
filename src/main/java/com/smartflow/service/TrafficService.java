package com.smartflow.service;

import com.smartflow.model.TrafficData;
import com.smartflow.repository.TrafficRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrafficService {

    @Autowired
    private TrafficRepository repo;

    public TrafficData save(TrafficData data) {
        // Determine process type
        if (data.isEmergency()) {
            data.setProcess("Emergency");
        } else {
            data.setProcess("Normal");
        }
        return repo.save(data);
    }

    public List<TrafficData> getAll() {
        return repo.findAll();
    }

    public void deleteAll() {
        repo.deleteAll();
    }
}
