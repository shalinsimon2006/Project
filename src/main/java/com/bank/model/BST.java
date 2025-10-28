package com.bank.model;

public class BST {

    public static class Node {
        public Account account;
        public Node left, right;
        public Node(Account account) { this.account = account; left = right = null; }
    }

    private Node root;

    public BST() { root = null; }

    public void insert(Account account) { root = insertRec(root, account); }

    private Node insertRec(Node root, Account account) {
        if (root == null) return new Node(account);
        if (account.getAccountNumber().compareTo(root.account.getAccountNumber()) < 0)
            root.left = insertRec(root.left, account);
        else
            root.right = insertRec(root.right, account);
        return root;
    }

    public Account search(String accountNumber) {
        Node node = searchRec(root, accountNumber);
        return node != null ? node.account : null;
    }

    private Node searchRec(Node root, String accountNumber) {
        if (root == null || root.account.getAccountNumber().equals(accountNumber))
            return root;
        if (accountNumber.compareTo(root.account.getAccountNumber()) < 0)
            return searchRec(root.left, accountNumber);
        return searchRec(root.right, accountNumber);
    }
}
