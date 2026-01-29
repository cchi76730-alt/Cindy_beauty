package QLMyPham.demo.controller.admin;

import QLMyPham.demo.dto.admin.StaffRequest;
import QLMyPham.demo.entity.User;
import QLMyPham.demo.service.admin.AdminStaffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/staff")
@CrossOrigin
public class AdminStaffController {

    @Autowired
    private AdminStaffService staffService;

    // 1. Danh sách nhân viên
    @GetMapping
    public List<User> getAllStaff() {
        return staffService.getAllStaff();
    }

    // 2. Thêm nhân viên
    @PostMapping
    public User createStaff(@RequestBody StaffRequest request) {
        System.out.println(">>> CREATE STAFF API CALLED");
        return staffService.createStaff(request);
    }

    // 3. Sửa nhân viên
    @PutMapping("/{id}")
    public User updateStaff(
            @PathVariable Long id,
            @RequestBody StaffRequest request
    ) {
        return staffService.updateStaff(id, request);
    }

    @DeleteMapping("/{id}")
public ResponseEntity<?> deleteStaff(@PathVariable Long id) {

    System.out.println("🔥 DELETE STAFF BACKEND ID = " + id);

    staffService.deleteStaff(id);
    return ResponseEntity.ok("Deleted");
}


    // 4. Khóa / mở khóa
    @PutMapping("/{id}/toggle")
    public void toggleStaff(@PathVariable Long id) {
        staffService.toggleActive(id);
    }
}
