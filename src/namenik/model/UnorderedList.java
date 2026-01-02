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

/**
 * UnorderedList
 */
public class UnorderedList implements AutoCompleter {
    private final List<String> items;

    /**
     *Unordered list
     * @param items items
     * @throws IllegalArgumentException illegalargumentexception
     */
    public UnorderedList(List<String> items) {
        if(items==null) {
            throw new IllegalArgumentException();
        }

        List<String> unique = items.stream().distinct().toList();
        this.items = new ArrayList<>(unique);
    }

    @Override
    public boolean add(String str) throws IllegalArgumentException {
        if(str == null || str.isEmpty()) {
            throw new IllegalArgumentException();
        }
        if(items.contains(str)) {
            return false;
        }
        items.add(str);
        return true;
    }

    @Override
    public int size() {
        return items.size();
    }

    @Override
    public boolean exactMatch(String target) {
        boolean ret = false;
        if(target==null){
            return ret;
        }
        if(items.contains(target)){
            ret = true;
        }
        return ret;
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
