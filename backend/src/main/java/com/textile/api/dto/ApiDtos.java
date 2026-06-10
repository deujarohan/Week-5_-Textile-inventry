package com.textile.api.dto;

import com.textile.domain.CustomerOrder;
import com.textile.domain.ProductionJob;
import com.textile.domain.Worker;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public final class ApiDtos {
    private ApiDtos() {}

    public record LoginRequest(@Email @NotBlank String email, @NotBlank String password) {}
    public record LoginResponse(String token, String tokenType, long expiresInSeconds) {}

    public record OrderRequest(
            @NotBlank @Size(max = 40) String orderNumber,
            @NotBlank @Size(max = 160) String customerName,
            @NotNull LocalDate dueDate,
            @NotNull @Positive BigDecimal totalAmount,
            @NotNull CustomerOrder.Status status,
            @Size(max = 1000) String notes) {}

    public record InventoryRequest(
            @NotBlank @Size(max = 50) String sku,
            @NotBlank @Size(max = 160) String name,
            @NotBlank @Size(max = 80) String color,
            @NotBlank @Size(max = 80) String material,
            @NotNull @Positive BigDecimal quantityMeters,
            @NotNull @Positive BigDecimal reorderLevel,
            @NotNull @Positive BigDecimal unitCost) {}

    public record WorkerRequest(
            @NotBlank @Size(max = 40) String employeeCode,
            @NotBlank @Size(max = 160) String name,
            @NotBlank @Size(max = 100) String skill,
            @Positive int capacityMinutesPerDay,
            @NotNull Worker.Status status) {}

    public record JobRequest(
            @NotBlank @Size(max = 40) String jobNumber,
            @NotNull Long orderId,
            @Positive int estimatedMinutes,
            @NotNull LocalDate dueDate,
            @NotNull ProductionJob.Status status) {}

    public record CutRequest(@NotNull @Positive BigDecimal rollLength, @NotNull List<@Positive BigDecimal> cuts) {}
    public record CutPlanResponse(String planNumber, BigDecimal rollLength, List<List<BigDecimal>> rolls,
                                  BigDecimal usedLength, BigDecimal wastePercentage) {}
    public record DashboardSummary(long totalOrders, long lowStockItems, long activeJobs, long availableWorkers) {}
}
