/*
 * Course: CSC-1120 - 131
 * Lab 8 - Auto Complete
 * TestSuite
 * Name: korvan nameni
 * Last Updated: 12/1/25
 */
package namenik.model;


import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

/**
 * BinarySearchTree
 */
public class BinarySearchTree implements AutoCompleter {
    private final TreeSet<String> items;

    /**
     *BinarySearchTree constructor
     * @param items items
     * @throws IllegalArgumentException illegalargumentexception
     */
    public BinarySearchTree(TreeSet<String> items) {
        if(items==null) {
            throw new IllegalArgumentException();
        }
        this.items = items;
    }
    @Override
    public boolean add(String str) throws IllegalArgumentException{

        if(str == null || str.isEmpty()) {
            throw new IllegalArgumentException();
        }
        int len = items.size();
        items.add(str);
        return items.size() != len;
    }

    @Override
    public int size() {
        return items.size();
    }

    @Override
    public boolean exactMatch(String target) {
        if(target == null){
            return false;
        }
        return items.contains(target);
    }

    @Override
    public String[] allMatches(String prefix) {
        if(prefix == null){
            return new String[0];
        }
        List<String> ret = new ArrayList<>();
        for (String item : items) {
            if (item.indexOf(prefix) == 0) {
                ret.add(item);
            }
        }
        return ret.toArray(new String[0]);
    }

    @Override
    public String getBackingClass() {
        return items.getClass().getName();
    }
}
