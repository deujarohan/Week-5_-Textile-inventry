package com.textile.service;

import com.textile.api.dto.ApiDtos.JobRequest;
import com.textile.domain.ProductionJob;
import com.textile.domain.Worker;
import com.textile.exception.ResourceNotFoundException;
import com.textile.repository.ProductionJobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.function.Function;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductionService {
    private final ProductionJobRepository repository;
    private final OrderService orderService;
    private final WorkerService workerService;

    @Transactional(readOnly = true) public List<ProductionJob> findAll() { return repository.findAll(); }
    public ProductionJob create(JobRequest r) {
        ProductionJob job = new ProductionJob();
        job.setJobNumber(r.jobNumber()); job.setOrder(orderService.get(r.orderId()));
        job.setEstimatedMinutes(r.estimatedMinutes()); job.setDueDate(r.dueDate()); job.setStatus(r.status());
        return repository.save(job);
    }
    public ProductionJob updateStatus(Long id, ProductionJob.Status status) {
        ProductionJob job = get(id); job.setStatus(status); return repository.save(job);
    }
    public List<ProductionJob> scheduleSpt() { return schedule(Comparator.comparingInt(ProductionJob::getEstimatedMinutes)); }
    public List<ProductionJob> scheduleEdd() { return schedule(Comparator.comparing(ProductionJob::getDueDate)); }

    private List<ProductionJob> schedule(Comparator<ProductionJob> comparator) {
        List<ProductionJob> jobs = repository.findByStatusIn(List.of(ProductionJob.Status.QUEUED, ProductionJob.Status.SCHEDULED));
        List<Worker> workers = workerService.available();
        if (workers.isEmpty()) throw new IllegalArgumentException("At least one available worker is required");
        jobs.sort(comparator.thenComparing(ProductionJob::getId));
        for (int i = 0; i < jobs.size(); i++) {
            jobs.get(i).setAssignedWorker(workers.get(i % workers.size()));
            jobs.get(i).setScheduleSequence(i + 1);
            jobs.get(i).setStatus(ProductionJob.Status.SCHEDULED);
        }
        return repository.saveAll(jobs);
    }
    private ProductionJob get(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Production job", id));
    }
}
