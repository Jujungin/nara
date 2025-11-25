package com.narajangteo.dashboard.service;

import com.narajangteo.dashboard.model.Notice;
import com.narajangteo.dashboard.repository.NoticeRepository;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

public class DashboardService {
    private final NoticeRepository repository;

    public DashboardService() {
        this.repository = new NoticeRepository();
    }

    public List<Notice> getAllNotices() throws IOException, InterruptedException {
        return repository.findAll();
    }

    public List<Notice> searchByTitle(String keyword) throws IOException, InterruptedException {
        return repository.findAll().stream()
                .filter(n -> n.getTitle().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Notice> filterByAgency(String agency) throws IOException, InterruptedException {
        return repository.findAll().stream()
                .filter(n -> n.getAgency().equalsIgnoreCase(agency))
                .collect(Collectors.toList());
    }

    public List<Notice> sortByBudgetAsc() throws IOException, InterruptedException {
        return repository.findAll().stream()
                .sorted((n1, n2) -> Integer.compare(n1.getBudget(), n2.getBudget()))
                .collect(Collectors.toList());
    }

    public List<Notice> sortByBudgetDesc() throws IOException, InterruptedException {
        return repository.findAll().stream()
                .sorted((n1, n2) -> Integer.compare(n2.getBudget(), n1.getBudget()))
                .collect(Collectors.toList());
    }
}