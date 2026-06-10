package com.textile.service;

import com.textile.api.dto.ApiDtos.WorkerRequest;
import com.textile.domain.Worker;
import com.textile.repository.WorkerRepository;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class WorkerServiceTest {
    @Test void createsWorker() {
        WorkerRepository repository = mock(WorkerRepository.class);
        when(repository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        Worker worker = new WorkerService(repository).create(
                new WorkerRequest("EMP-1", "Asha", "Cutting", 480, Worker.Status.AVAILABLE));
        assertThat(worker.getCapacityMinutesPerDay()).isEqualTo(480);
    }
}
