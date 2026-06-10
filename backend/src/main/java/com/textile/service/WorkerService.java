package com.textile.service;

import com.textile.api.dto.ApiDtos.WorkerRequest;
import com.textile.domain.Worker;
import com.textile.exception.WorkerNotFoundException;
import com.textile.repository.WorkerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class WorkerService {
    private final WorkerRepository repository;
    @Transactional(readOnly = true) public List<Worker> findAll() { return repository.findAll(); }
    @Transactional(readOnly = true) public List<Worker> available() { return repository.findByStatusOrderByName(Worker.Status.AVAILABLE); }
    public Worker create(WorkerRequest r) { return repository.save(apply(new Worker(), r)); }
    public Worker update(Long id, WorkerRequest r) { return repository.save(apply(get(id), r)); }
    public void delete(Long id) { repository.delete(get(id)); }
    @Transactional(readOnly = true) public Worker get(Long id) {
        return repository.findById(id).orElseThrow(() -> new WorkerNotFoundException(id));
    }
    private Worker apply(Worker worker, WorkerRequest r) {
        worker.setEmployeeCode(r.employeeCode()); worker.setName(r.name()); worker.setSkill(r.skill());
        worker.setCapacityMinutesPerDay(r.capacityMinutesPerDay()); worker.setStatus(r.status()); return worker;
    }
}
