/*
 * Course: CSC1020
 * Spring 2024
 * Lab 13 - Auto-Completer with Trie
 * Name: korvan nameni
 * Created: 11/25/2025
 */
package namenik.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Trie data structure
 */
public class Trie implements AutoCompleter {
    private boolean endsWord;
    private Map<Character, Trie> edges;

    /**
     * default constructor
     */
    public Trie() {
        this.endsWord = false;
        this.edges = new ListMap<>();
    }

    /**
     * constructor
     * @param lm ListMap
     */
    public Trie(List<String> lm) {
        endsWord = false;
        edges = new ListMap<>();
        for(int i = 0; i < lm.size(); i++) {
            add(lm.get(i));
        }
    }
    @Override
    public boolean add(String word) throws IllegalArgumentException {
        if(word == null || word.isEmpty()) {
            throw new IllegalArgumentException();
        }
        Trie cur = this;
        for(int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);

            Trie next = cur.edges.get(c);
            if(next == null) {
                next = new Trie();
                cur.edges.put(c, next);
            }
            cur = next;
        }
        boolean ret = cur.endsWord;
        cur.endsWord = true;
        return ret;
    }

    @Override
    public int size() {
        return 0;
    }

    @Override
    public boolean exactMatch(String target) {
        if(target == null || target.isEmpty()) {
            return false;
        }
        Trie cur = this;
        for(int i = 0; i < target.length(); i++) {
            char c = target.charAt(i);
            Trie next = cur.edges.get(c);
            if(next == null) {
                return false;
            }
            cur = next;
        }
        return cur.endsWord;
    }

    @Override
    public String[] allMatches(String prefix) {
        Trie cur = this;
        Trie next = new Trie();
        for(int i = 0; i < prefix.length(); i++) {
            char c = prefix.charAt(i);
            next = cur.edges.get(c);
            if(next == null) {
                return new String[0];
            }
            cur = next;
        }

        return collect(new ArrayList<>(), next, prefix);
    }

    private String[] collect(ArrayList<String> col, Trie trie, String pref) {
        if(trie.endsWord) {
            col.add(pref);
        }

        for(Character c : trie.edges.keySet()) {
            collect(col, trie.edges.get(c), pref + c);
        }

        return col.toArray(new String[0]);
    }

    @Override
    public String getBackingClass() {
        return edges.getClass().getName();
    }
}
