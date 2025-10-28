package com.bank.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Graph {
    private Map<String, List<String>> adjList = new HashMap<>();
    public void addVertex(String accountNumber) { adjList.putIfAbsent(accountNumber, new ArrayList<>()); }
    public void addEdge(String from, String to) {
        adjList.putIfAbsent(from, new ArrayList<>());
        adjList.putIfAbsent(to, new ArrayList<>());
        adjList.get(from).add(to);
    }
    public List<String> getNeighbors(String accountNumber) { return adjList.getOrDefault(accountNumber, new ArrayList<>()); }
}
