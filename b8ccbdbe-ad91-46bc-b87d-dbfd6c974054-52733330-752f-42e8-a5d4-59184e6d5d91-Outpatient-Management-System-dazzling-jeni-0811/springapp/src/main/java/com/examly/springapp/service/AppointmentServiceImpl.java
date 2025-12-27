package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Appointment;
import com.examly.springapp.repository.AppointmentRepository;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository repo;

    public AppointmentServiceImpl(AppointmentRepository repo) {
        this.repo = repo;
    }

    public Appointment addAppointment(Appointment appointment) {
        return repo.save(appointment);
    }

    public Appointment getAppointmentById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Appointment updateAppointment(Long id, Appointment appointment) {
        appointment.setId(id);
        return repo.save(appointment);
    }

    public List<Appointment> getAppointmentsByStatus(String status) {
        return repo.findByStatus(status);
    }
}
