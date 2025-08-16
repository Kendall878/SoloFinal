package com.kendall.dsa.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class TreeRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 4096)
    private String inputNumbers;

    @Lob
    private String treeJson;

    private Boolean balanced;

    private LocalDateTime createdAt = LocalDateTime.now();

    public TreeRecord() {}

    public TreeRecord(String inputNumbers, String treeJson, Boolean balanced) {
        this.inputNumbers = inputNumbers;
        this.treeJson = treeJson;
        this.balanced = balanced;
    }

    public Long getId() { return id; }
    public String getInputNumbers() { return inputNumbers; }
    public String getTreeJson() { return treeJson; }
    public Boolean getBalanced() { return balanced; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setId(Long id) { this.id = id; }
    public void setInputNumbers(String inputNumbers) { this.inputNumbers = inputNumbers; }
    public void setTreeJson(String treeJson) { this.treeJson = treeJson; }
    public void setBalanced(Boolean balanced) { this.balanced = balanced; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
