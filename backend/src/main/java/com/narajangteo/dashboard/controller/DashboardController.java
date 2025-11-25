package com.narajangteo.dashboard.controller;

import com.narajangteo.dashboard.model.Notice;
import com.narajangteo.dashboard.service.DashboardService;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;
import java.lang.Throwable;

public class DashboardController {
    private final DashboardService service;
    private final Scanner scanner;

    public DashboardController() {
        this.service = new DashboardService();
        this.scanner = new Scanner(System.in);
    }

    public void run() {
        while(true) {
            System.out.println("\n=== 나라장터 대시보드 ===");
            System.out.println("1. 전체 공고 조회");
            System.out.println("2. 제목으로 검색");
            System.out.println("3. 발주기관으로 필터");
            System.out.println("4. 예산 오름차순 정렬");
            System.out.println("5. 예산 내림차순 정렬");
            System.out.println("0. 종료");
            System.out.print("선택: ");

            String input = scanner.nextLine();

            switch(input) {
                case "1":
                    try {
                        printNotices(service.getAllNotices());
                    } catch (IOException | InterruptedException e) {
                        System.out.println("데이터를 가져오는 중 오류가 발생했습니다.");
                        e.printStackTrace();
                    }
                    break;
                case "2":
                    System.out.print("검색 키워드 입력: ");
                    String keyword = scanner.nextLine();
                    try {
                        printNotices(service.searchByTitle(keyword));
                    } catch (IOException | InterruptedException e) {
                        System.out.println("검색 중 오류가 발생했습니다.");
                        e.printStackTrace();
                    }
                    break;
                case "0":
                    System.out.println("프로그램 종료");
                    return;
                default:
                    System.out.println("잘못된 입력입니다.");
            }
        }
    }

    public void printNotices(List<Notice> notices) {
        if (notices.isEmpty()) {
            System.out.println("조회된 공고가 없습니다.");
        } else {
            for (Notice n : notices) {
                System.out.println(n);
            }
        }
    }
}
