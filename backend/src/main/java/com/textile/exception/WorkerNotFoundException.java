package com.textile.exception;

public class WorkerNotFoundException extends ResourceNotFoundException {
    public WorkerNotFoundException(Long id) { super("Worker", id); }
}
