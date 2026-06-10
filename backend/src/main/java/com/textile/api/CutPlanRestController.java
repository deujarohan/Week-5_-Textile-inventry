package com.textile.api;

import com.textile.api.dto.ApiDtos.CutPlanResponse;
import com.textile.api.dto.ApiDtos.CutRequest;
import com.textile.service.FabricCutOptimizer;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cut-plans")
@RequiredArgsConstructor
public class CutPlanRestController {
    private final FabricCutOptimizer optimizer;
    @PostMapping("/optimize") public CutPlanResponse optimize(@Valid @RequestBody CutRequest request) {
        return optimizer.optimize(request);
    }
}
