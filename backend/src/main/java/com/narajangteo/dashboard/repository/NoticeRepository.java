package com.narajangteo.dashboard.repository;

import com.narajangteo.dashboard.model.Notice;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class NoticeRepository {
    /*
    //테스트 용
    private final List<Notice> notices = new ArrayList<>();

    public NoticeRepository() {
        notices.add(new Notice(1L, "소프트웨어 개발 용역", "OO시청", LocalDate.of(2025,11,1), LocalDate.of(2025,11,10), 50000000));
        notices.add(new Notice(2L, "도로포장 공사", "XX군청", LocalDate.of(2025,11,2), LocalDate.of(2025,11,12), 120000000));
        notices.add(new Notice(3L, "학교 시설 개선", "YY교육청", LocalDate.of(2025,11,3), LocalDate.of(2025,11,15), 75000000));
        notices.add(new Notice(4L, "공원 조경 공사", "ZZ시청", LocalDate.of(2025,11,4), LocalDate.of(2025,11,14), 65000000));
        notices.add(new Notice(5L, "도서관 리모델링", "AA교육청", LocalDate.of(2025,11,5), LocalDate.of(2025,11,16), 80000000));
        notices.add(new Notice(6L, "IT 인프라 구축", "BB시청", LocalDate.of(2025,11,6), LocalDate.of(2025,11,17), 95000000));
        notices.add(new Notice(7L, "체육관 보수공사", "CC교육청", LocalDate.of(2025,11,7), LocalDate.of(2025,11,18), 70000000));
        notices.add(new Notice(8L, "도로 안전 표지판 설치", "DD군청", LocalDate.of(2025,11,8), LocalDate.of(2025,11,19), 30000000));
        notices.add(new Notice(9L, "문화센터 증축", "EE시청", LocalDate.of(2025,11,9), LocalDate.of(2025,11,20), 110000000));
        notices.add(new Notice(10L, "학교 전자도서관 구축", "FF교육청", LocalDate.of(2025,11,10), LocalDate.of(2025,11,21), 60000000));
    }

    public List<Notice> findAll() {
        return notices;
    }

    public Notice findById(Long id) {
        return notices.stream()
                .filter(n -> n.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
    */

    private final String apiUrl = "https://api.odcloud.kr/api/ntis/NoticeList"; // 예시 URL
    private final String apiKey = System.getenv("G2B_API_KEY"); // 환경변수에서 가져오기
    private final Gson gson = new Gson();

    public List<Notice> findAll() throws IOException, InterruptedException {
        if(apiKey == null || apiKey.isEmpty()) {
            throw new RuntimeException("G2B_API_KEY 환경변수가 설정되지 않았습니다.");
        }

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(apiUrl + "?page=1&perPage=10&serviceKey=" + apiKey))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        List<Notice> notices = new ArrayList<>();
        JsonObject jsonResponse = gson.fromJson(response.body(), JsonObject.class);

        // API 구조에 맞게 파싱 (예: response -> data 배열)
        JsonArray dataArray = jsonResponse.getAsJsonArray("data");
        for(int i=0; i<dataArray.size(); i++){
            JsonObject item = dataArray.get(i).getAsJsonObject();

            Long id = item.get("noticeNo").getAsLong(); // API 필드 예시
            String title = item.get("noticeTitle").getAsString();
            String agency = item.get("agencyName").getAsString();
            LocalDate openDate = LocalDate.parse(item.get("openDate").getAsString());
            LocalDate deadline = LocalDate.parse(item.get("closeDate").getAsString());
            int budget = item.get("budget").getAsInt();

            Notice notice = new Notice(id, title, agency, openDate, deadline, budget);
            notices.add(notice);
        }

        return notices;
    }
}