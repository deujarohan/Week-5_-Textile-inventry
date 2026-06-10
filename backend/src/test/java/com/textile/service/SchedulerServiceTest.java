package com.textile.service;

import com.textile.domain.ProductionJob;
import com.textile.domain.Worker;
import com.textile.repository.ProductionJobRepository;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.*;

class SchedulerServiceTest {
    @Test void sptOrdersJobsAndAssignsRoundRobin() {
        ProductionJobRepository jobs = mock(ProductionJobRepository.class);
        WorkerService workers = mock(WorkerService.class);
        Worker first = new Worker(); Worker second = new Worker();
        when(workers.available()).thenReturn(List.of(first, second));
        ProductionJob longJob = job(90, 2L); ProductionJob shortJob = job(20, 1L);
        when(jobs.findByStatusIn(anyList())).thenReturn(new ArrayList<>(List.of(longJob, shortJob)));
        when(jobs.saveAll(anyList())).thenAnswer(invocation -> invocation.getArgument(0));
        var service = new ProductionService(jobs, mock(OrderService.class), workers);
        var result = service.scheduleSpt();
        assertThat(result).extracting(ProductionJob::getEstimatedMinutes).containsExactly(20, 90);
        assertThat(result.get(0).getAssignedWorker()).isSameAs(first);
        assertThat(result.get(1).getAssignedWorker()).isSameAs(second);
    }
    private ProductionJob job(int minutes, long id) {
        ProductionJob job = new ProductionJob(); job.setEstimatedMinutes(minutes);
        job.setDueDate(LocalDate.now()); job.setStatus(ProductionJob.Status.QUEUED); job.setId(id); return job;
    }
}
