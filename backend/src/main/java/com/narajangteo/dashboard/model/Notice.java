package com.narajangteo.dashboard.model;

import java.time.LocalDate;

public class Notice {
    private Long id;
    private String title;
    private String agency;
    private LocalDate openDate;
    private LocalDate deadline;
    private int budget;

    public Notice(Long id, String title, String agency, LocalDate openDate, LocalDate deadline, int budget) {
        this.id = id;
        this.title = title;
        this.agency = agency;
        this.openDate = openDate;
        this.deadline = deadline;
        this.budget = budget;
    }

    public Long getId() { return id; }
    public String getTitle() { return title;}
    public String getAgency() { return agency;}
    public LocalDate getOpenDate() { return openDate;}
    public LocalDate getDeadline() { return deadline;}
    public int getBudget() { return budget;}

    @Override
    public String toString() {
        return "Notice{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", agency='" + agency + '\'' +
                ", openDate=" + openDate +
                ", deadline=" + deadline +
                ", budget=" + budget +
                '}';
    }
}