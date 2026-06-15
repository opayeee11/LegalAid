package com.legalaid.dao;

import com.legalaid.database.DBConnection;
import com.legalaid.model.LegalIssue;
import java.sql.*;
import java.util.*;

public class LegalIssueDAO {

    // keyword map — যেকোনো কিছু লিখলেও match করবে
    private static final Map<String, String[]> KEYWORD_MAP = new HashMap<>();

    static {
        // জমি সংক্রান্ত
        KEYWORD_MAP.put("জমি", new String[]{"জমি"});
        KEYWORD_MAP.put("land", new String[]{"জমি"});
        KEYWORD_MAP.put("jomi", new String[]{"জমি"});
        KEYWORD_MAP.put("property", new String[]{"জমি", "সম্পত্তি"});
        KEYWORD_MAP.put("দখল", new String[]{"দখল"});
        KEYWORD_MAP.put("dokhl", new String[]{"দখল"});
        KEYWORD_MAP.put("evict", new String[]{"উচ্ছেদ"});
        KEYWORD_MAP.put("উচ্ছেদ", new String[]{"উচ্ছেদ"});
        KEYWORD_MAP.put("uchched", new String[]{"উচ্ছেদ"});
        KEYWORD_MAP.put("border", new String[]{"সীমানা"});
        KEYWORD_MAP.put("সীমানা", new String[]{"সীমানা"});

        // পরিবার সংক্রান্ত
        KEYWORD_MAP.put("তালাক", new String[]{"তালাক"});
        KEYWORD_MAP.put("talak", new String[]{"তালাক"});
        KEYWORD_MAP.put("divorce", new String[]{"তালাক"});
        KEYWORD_MAP.put("ডিভোর্স", new String[]{"তালাক"});
        KEYWORD_MAP.put("বিবাহ", new String[]{"বিবাহ"});
        KEYWORD_MAP.put("bibaho", new String[]{"বিবাহ"});
        KEYWORD_MAP.put("marriage", new String[]{"বিবাহ"});
        KEYWORD_MAP.put("বিয়ে", new String[]{"বিবাহ"});
        KEYWORD_MAP.put("biye", new String[]{"বিবাহ"});
        KEYWORD_MAP.put("যৌতুক", new String[]{"যৌতুক"});
        KEYWORD_MAP.put("joutuk", new String[]{"যৌতুক"});
        KEYWORD_MAP.put("dowry", new String[]{"যৌতুক"});
        KEYWORD_MAP.put("খোরপোশ", new String[]{"খোরপোশ"});
        KEYWORD_MAP.put("alimony", new String[]{"খোরপোশ"});
        KEYWORD_MAP.put("সন্তান", new String[]{"সন্তান"});
        KEYWORD_MAP.put("child", new String[]{"সন্তান"});
        KEYWORD_MAP.put("custody", new String[]{"সন্তান"});
        KEYWORD_MAP.put("family", new String[]{"বিবাহ"});
        KEYWORD_MAP.put("পারিবারিক", new String[]{"বিবাহ"});

        // পুলিশ সংক্রান্ত
        KEYWORD_MAP.put("পুলিশ", new String[]{"পুলিশ"});
        KEYWORD_MAP.put("police", new String[]{"পুলিশ"});
        KEYWORD_MAP.put("গ্রেপ্তার", new String[]{"গ্রেপ্তার"});
        KEYWORD_MAP.put("arrest", new String[]{"গ্রেপ্তার"});
        KEYWORD_MAP.put("grepto", new String[]{"গ্রেপ্তার"});
        KEYWORD_MAP.put("হয়রানি", new String[]{"হয়রানি"});
        KEYWORD_MAP.put("harass", new String[]{"হয়রানি"});
        KEYWORD_MAP.put("harassment", new String[]{"হয়রানি"});
        KEYWORD_MAP.put("থানা", new String[]{"থানা"});
        KEYWORD_MAP.put("thana", new String[]{"থানা"});
        KEYWORD_MAP.put("মামলা", new String[]{"মিথ্যা মামলা"});
        KEYWORD_MAP.put("case", new String[]{"মিথ্যা মামলা"});
        KEYWORD_MAP.put("false case", new String[]{"মিথ্যা মামলা"});
        KEYWORD_MAP.put("মিথ্যা", new String[]{"মিথ্যা মামলা"});

        // শ্রম সংক্রান্ত
        KEYWORD_MAP.put("চাকরি", new String[]{"চাকরি"});
        KEYWORD_MAP.put("job", new String[]{"চাকরি"});
        KEYWORD_MAP.put("chakri", new String[]{"চাকরি"});
        KEYWORD_MAP.put("work", new String[]{"চাকরি"});
        KEYWORD_MAP.put("বেতন", new String[]{"বেতন"});
        KEYWORD_MAP.put("salary", new String[]{"বেতন"});
        KEYWORD_MAP.put("বেতন পাচ্ছি না", new String[]{"বেতন"});
        KEYWORD_MAP.put("ছাঁটাই", new String[]{"ছাঁটাই"});
        KEYWORD_MAP.put("fired", new String[]{"ছাঁটাই"});
        KEYWORD_MAP.put("layoff", new String[]{"ছাঁটাই"});
        KEYWORD_MAP.put("কারখানা", new String[]{"কারখানা"});
        KEYWORD_MAP.put("factory", new String[]{"কারখানা"});
        KEYWORD_MAP.put("মালিক", new String[]{"মালিক"});
        KEYWORD_MAP.put("owner", new String[]{"মালিক"});
        KEYWORD_MAP.put("boss", new String[]{"মালিক"});
        KEYWORD_MAP.put("labor", new String[]{"চাকরি"});
        KEYWORD_MAP.put("labour", new String[]{"চাকরি"});

        // সাইবার সংক্রান্ত
        KEYWORD_MAP.put("ফেসবুক", new String[]{"ফেসবুক"});
        KEYWORD_MAP.put("facebook", new String[]{"ফেসবুক"});
        KEYWORD_MAP.put("fb", new String[]{"ফেসবুক"});
        KEYWORD_MAP.put("হ্যাক", new String[]{"হ্যাক"});
        KEYWORD_MAP.put("hack", new String[]{"হ্যাক"});
        KEYWORD_MAP.put("hacked", new String[]{"হ্যাক"});
        KEYWORD_MAP.put("ব্ল্যাকমেইল", new String[]{"ব্ল্যাকমেইল"});
        KEYWORD_MAP.put("blackmail", new String[]{"ব্ল্যাকমেইল"});
        KEYWORD_MAP.put("threat", new String[]{"ব্ল্যাকমেইল"});
        KEYWORD_MAP.put("ছবি", new String[]{"ছবি"});
        KEYWORD_MAP.put("photo", new String[]{"ছবি"});
        KEYWORD_MAP.put("image", new String[]{"ছবি"});
        KEYWORD_MAP.put("cyber", new String[]{"সাইবার"});
        KEYWORD_MAP.put("সাইবার", new String[]{"সাইবার"});
        KEYWORD_MAP.put("internet", new String[]{"সাইবার"});
        KEYWORD_MAP.put("online", new String[]{"সাইবার"});
        KEYWORD_MAP.put("social media", new String[]{"ফেসবুক"});

        // ভোক্তা সংক্রান্ত
        KEYWORD_MAP.put("প্রতারণা", new String[]{"প্রতারণা"});
        KEYWORD_MAP.put("fraud", new String[]{"প্রতারণা"});
        KEYWORD_MAP.put("cheat", new String[]{"প্রতারণা"});
        KEYWORD_MAP.put("ভেজাল", new String[]{"ভেজাল"});
        KEYWORD_MAP.put("fake", new String[]{"ভেজাল"});
        KEYWORD_MAP.put("দোকান", new String[]{"দোকান"});
        KEYWORD_MAP.put("shop", new String[]{"দোকান"});
        KEYWORD_MAP.put("পণ্য", new String[]{"পণ্য"});
        KEYWORD_MAP.put("product", new String[]{"পণ্য"});
        KEYWORD_MAP.put("consumer", new String[]{"প্রতারণা"});
        KEYWORD_MAP.put("বাজার", new String[]{"বাজার"});
        KEYWORD_MAP.put("market", new String[]{"বাজার"});
    }

    public List<LegalIssue> searchByKeyword(String input) {
        Set<String> dbKeywords = new LinkedHashSet<>();
        String lower = input.toLowerCase().trim();

        // ১. Direct map check
        for (Map.Entry<String, String[]> entry : KEYWORD_MAP.entrySet()) {
            if (lower.contains(entry.getKey().toLowerCase())) {
                dbKeywords.addAll(Arrays.asList(entry.getValue()));
            }
        }

        // ২. যদি map এ না পাওয়া যায় তাহলে raw input দিয়ে search
        if (dbKeywords.isEmpty()) {
            dbKeywords.add(lower);
        }

        // ৩. Database query
        List<LegalIssue> list = new ArrayList<>();
        Set<Integer> addedIds = new HashSet<>();

        for (String kw : dbKeywords) {
            String sql = "SELECT * FROM legal_issues WHERE issue_keyword LIKE ? OR issue_type LIKE ?";
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                String k = "%" + kw + "%";
                ps.setString(1, k);
                ps.setString(2, k);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    int id = rs.getInt("id");
                    if (!addedIds.contains(id)) {
                        addedIds.add(id);
                        list.add(new LegalIssue(
                            id,
                            rs.getString("issue_type"),
                            rs.getString("issue_keyword"),
                            rs.getString("suggestion"),
                            rs.getString("relevant_law"),
                            rs.getString("contact_authority")));
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return list;
    }
}