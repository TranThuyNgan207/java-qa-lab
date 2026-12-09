package com.qa.lab;

import java.util.*;

public class TestDataUtil {

    // 1. Giả lập gói JSON trả về từ API (dưới dạng Map<String, Object>)
    public static Map<String, Object> createSampleMemberJson() {
        Map<String, Object> jsonMap = new HashMap<>();
        jsonMap.put("id", 101);
        jsonMap.put("username", "ngan_qa");
        jsonMap.put("age", 20);
        jsonMap.put("phone", null); // Trường có tồn tại nhưng giá trị là null
        return jsonMap;
    }

    // 2. Tạo danh sách Member có chứa 2 đối tượng trùng nhau (cùng id = 1 và email)
    public static List<Member> createMembersWithDuplicate() {
        Member m1 = new Member(1, "An", "an@gmail.com");
        Member m2 = new Member(2, "Bình", "binh@gmail.com");
        Member m3 = new Member(1, "An (Bản sao)", "an@gmail.com"); // Trùng id và email với m1
        return Arrays.asList(m1, m2, m3);
    }
}