package QLMyPham.demo.service.admin;

import QLMyPham.demo.dto.admin.StaffRequest;
import QLMyPham.demo.entity.User;
import QLMyPham.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminStaffService {

    @Autowired
    private UserRepository userRepository;

    // 1. Danh sách nhân viên
    public List<User> getAllStaff() {
    return userRepository.findByRoleIn(
        List.of("USER", "STAFF")
    );
}


    // 2. Thêm nhân viên
    public User createStaff(StaffRequest request) {
    User user = new User();
    user.setUsername(request.getUsername());
    user.setEmail(request.getEmail());
    user.setPassword(request.getPassword());
    user.setRole("STAFF");
    user.setActive(true);

    return userRepository.save(user);
}


    // 3. Cập nhật nhân viên
    public User updateStaff(Long id, StaffRequest request) {

        User user = userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Staff not found"));

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());

        if (request.getPassword() != null && !request.getPassword().isEmpty()) {
            user.setPassword(request.getPassword());
        }

        return userRepository.save(user);
    }

    // . Xóa nhân viên
public void deleteStaff(Long id) {
    User user = userRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Staff not found"));

    userRepository.delete(user);
}


    // 4. Khóa / mở khóa nhân viên
    public void toggleActive(Long id) {

        User user = userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Staff not found"));

        user.setActive(!user.getActive());
        userRepository.save(user);
    }
}
