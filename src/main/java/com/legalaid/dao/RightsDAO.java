package com.legalaid.dao;

import com.legalaid.database.DBConnection;
import com.legalaid.model.ConstitutionalRight;
import java.sql.*;
import java.util.*;

public class RightsDAO {

    private static final Map<String, String[]> KEYWORD_MAP = new HashMap<>();

    static {
        // সমতা / বৈষম্য
        KEYWORD_MAP.put("equal", new String[]{"সমান", "সমতা"});
        KEYWORD_MAP.put("equality", new String[]{"সমান", "সমতা"});
        KEYWORD_MAP.put("সমান", new String[]{"সমান"});
        KEYWORD_MAP.put("সমতা", new String[]{"সমতা"});
        KEYWORD_MAP.put("discrimination", new String[]{"বৈষম্য"});
        KEYWORD_MAP.put("বৈষম্য", new String[]{"বৈষম্য"});
        KEYWORD_MAP.put("bias", new String[]{"বৈষম্য"});

        // ধর্ম
        KEYWORD_MAP.put("religion", new String[]{"ধর্ম"});
        KEYWORD_MAP.put("religious", new String[]{"ধর্ম"});
        KEYWORD_MAP.put("ধর্ম", new String[]{"ধর্ম"});
        KEYWORD_MAP.put("islam", new String[]{"ইসলাম"});
        KEYWORD_MAP.put("hindu", new String[]{"হিন্দু"});
        KEYWORD_MAP.put("christian", new String[]{"খ্রিস্টান"});
        KEYWORD_MAP.put("buddhist", new String[]{"বৌদ্ধ"});

        // জীবন / স্বাধীনতা
        KEYWORD_MAP.put("life", new String[]{"জীবন"});
        KEYWORD_MAP.put("জীবন", new String[]{"জীবন"});
        KEYWORD_MAP.put("liberty", new String[]{"স্বাধীনতা"});
        KEYWORD_MAP.put("freedom", new String[]{"স্বাধীনতা", "বাক"});
        KEYWORD_MAP.put("স্বাধীনতা", new String[]{"স্বাধীনতা"});

        // গ্রেপ্তার
        KEYWORD_MAP.put("arrest", new String[]{"গ্রেপ্তার"});
        KEYWORD_MAP.put("গ্রেপ্তার", new String[]{"গ্রেপ্তার"});
        KEYWORD_MAP.put("detained", new String[]{"আটক"});
        KEYWORD_MAP.put("detention", new String[]{"আটক"});
        KEYWORD_MAP.put("আটক", new String[]{"আটক"});
        KEYWORD_MAP.put("police", new String[]{"পুলিশ"});
        KEYWORD_MAP.put("পুলিশ", new String[]{"পুলিশ"});
        KEYWORD_MAP.put("custody", new String[]{"আটক"});
        KEYWORD_MAP.put("jail", new String[]{"আটক"});

        // শ্রম
        KEYWORD_MAP.put("labor", new String[]{"শ্রম"});
        KEYWORD_MAP.put("labour", new String[]{"শ্রম"});
        KEYWORD_MAP.put("শ্রম", new String[]{"শ্রম"});
        KEYWORD_MAP.put("forced", new String[]{"জবরদস্তি"});
        KEYWORD_MAP.put("জবরদস্তি", new String[]{"জবরদস্তি"});
        KEYWORD_MAP.put("child labor", new String[]{"শিশু শ্রম"});
        KEYWORD_MAP.put("শিশু", new String[]{"শিশু শ্রম"});

        // বাক স্বাধীনতা
        KEYWORD_MAP.put("speech", new String[]{"বাক"});
        KEYWORD_MAP.put("বাক", new String[]{"বাক"});
        KEYWORD_MAP.put("press", new String[]{"সংবাদ"});
        KEYWORD_MAP.put("media", new String[]{"সংবাদ"});
        KEYWORD_MAP.put("opinion", new String[]{"মত"});
        KEYWORD_MAP.put("মত", new String[]{"মত"});
        KEYWORD_MAP.put("expression", new String[]{"প্রকাশ"});

        // পেশা
        KEYWORD_MAP.put("profession", new String[]{"পেশা"});
        KEYWORD_MAP.put("পেশা", new String[]{"পেশা"});
        KEYWORD_MAP.put("business", new String[]{"ব্যবসা"});
        KEYWORD_MAP.put("ব্যবসা", new String[]{"ব্যবসা"});
        KEYWORD_MAP.put("job", new String[]{"চাকরি"});
        KEYWORD_MAP.put("চাকরি", new String[]{"চাকরি"});
        KEYWORD_MAP.put("occupation", new String[]{"পেশা"});
        KEYWORD_MAP.put("trade", new String[]{"বৃত্তি"});

        // সম্পত্তি
        KEYWORD_MAP.put("property", new String[]{"সম্পত্তি"});
        KEYWORD_MAP.put("সম্পত্তি", new String[]{"সম্পত্তি"});
        KEYWORD_MAP.put("land", new String[]{"জমি"});
        KEYWORD_MAP.put("জমি", new String[]{"জমি"});
        KEYWORD_MAP.put("house", new String[]{"বাড়ি"});
        KEYWORD_MAP.put("বাড়ি", new String[]{"বাড়ি"});
        KEYWORD_MAP.put("asset", new String[]{"সম্পত্তি"});
        KEYWORD_MAP.put("inheritance", new String[]{"সম্পত্তি"});
    }

    public List<ConstitutionalRight> searchByKeyword(String input) {
        Set<String> dbKeywords = new LinkedHashSet<>();
        String lower = input.toLowerCase().trim();

        for (Map.Entry<String, String[]> entry : KEYWORD_MAP.entrySet()) {
            if (lower.contains(entry.getKey().toLowerCase())) {
                dbKeywords.addAll(Arrays.asList(entry.getValue()));
            }
        }

        if (dbKeywords.isEmpty()) {
            dbKeywords.add(lower);
        }

        List<ConstitutionalRight> list = new ArrayList<>();
        Set<Integer> addedIds = new HashSet<>();

        for (String kw : dbKeywords) {
            String sql = "SELECT * FROM constitutional_rights WHERE " +
                         "keywords LIKE ? OR title LIKE ? OR description LIKE ? OR article_number LIKE ?";
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                String k = "%" + kw + "%";
                ps.setString(1, k); ps.setString(2, k);
                ps.setString(3, k); ps.setString(4, k);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    int id = rs.getInt("id");
                    if (!addedIds.contains(id)) {
                        addedIds.add(id);
                        list.add(new ConstitutionalRight(
                            id,
                            rs.getString("article_number"),
                            rs.getString("title"),
                            rs.getString("description"),
                            rs.getString("category"),
                            rs.getString("keywords")));
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return list;
    }

    public List<ConstitutionalRight> getAll() {
        List<ConstitutionalRight> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM constitutional_rights")) {
            while (rs.next()) {
                list.add(new ConstitutionalRight(
                    rs.getInt("id"),
                    rs.getString("article_number"),
                    rs.getString("title"),
                    rs.getString("description"),
                    rs.getString("category"),
                    rs.getString("keywords")));
            }
        } catch (SQLException e) {
            e.printStackTrace(); }
        return list;
    }
}