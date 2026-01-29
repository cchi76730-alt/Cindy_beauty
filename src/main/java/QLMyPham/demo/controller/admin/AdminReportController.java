package QLMyPham.demo.controller.admin;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/admin/reports")
@CrossOrigin
public class AdminReportController {

    @GetMapping
public ResponseEntity<?> getReports(
        @RequestParam(defaultValue = "week") String period
) {
    Map<String, Object> response = new HashMap<>();

    Map<String, Object> summary = new HashMap<>();
    summary.put("revenue", 125000000);
    summary.put("orders", 320);
    summary.put("products", 540);
    summary.put("avgOrder", 390000);

    List<Map<String, Object>> dailyReports = List.of(
            Map.of("date", "2026-01-01", "revenue", 12000000),
            Map.of("date", "2026-01-02", "revenue", 18000000),
            Map.of("date", "2026-01-03", "revenue", 15000000)
    );

    response.put("summary", summary);
    response.put("dailyReports", dailyReports);
    response.put("topProducts", List.of());

    return ResponseEntity.ok(response);
}

}
