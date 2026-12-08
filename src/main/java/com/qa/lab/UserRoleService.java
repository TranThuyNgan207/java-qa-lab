package com.qa.lab;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class UserRoleService {

    // 1. Trả về danh sách quyền rỗng cho tài khoản mới tạo
    public List<String> getEmptyRoles() {
        return new ArrayList<>();
    }

    // 2. Giả lập API trả về danh sách quyền của User
    // Spec quy định: API KHÔNG cam kết thứ tự, và KHÔNG được trùng lặp.
    // (Gài sẵn bug: Dev đang code lỗi khiến quyền "USER" bị lặp lại 2 lần!)
    public List<String> getApiUserRoles() {
        return Arrays.asList("VIEW", "USER", "EDIT", "USER");
    }

    // 3. Trả về quy trình 3 bước chạy tuần tự
    // Spec quy định: Bắt buộc giữ đúng thứ tự từ 0 -> 2
    public List<String> getOrderedWorkflow() {
        List<String> steps = new ArrayList<>();
        steps.add("Step_1_Login");
        steps.add("Step_2_Verify");
        steps.add("Step_3_Logout");
        return steps;
    }
}