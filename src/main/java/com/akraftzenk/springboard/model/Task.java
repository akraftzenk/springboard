package com.akraftzenk.springboard.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tasks")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Getter
    @Column(name = "board_id", nullable = false)
    private long boardId;

    @Setter
    @Getter
    @Column(name = "order", nullable = false)
    private int order;

    @Setter
    @Getter
    @Column(name = "title", nullable = false)
    private String title;

    @Setter
    @Getter
    @Column(name = "description", nullable = true)
    private String description;
}
