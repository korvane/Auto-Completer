/*
 * Course: CSC-1120 - 131
 * Lab 8 - Auto Complete
 * TestSuite
 * Name: korvan nameni
 * Last Updated: 12/1/25
 */

package namenik.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * OrderedList
 */
public class OrderedList implements AutoCompleter {
    private final List<String> items;
    /**
     *Unordered list
     * @param items items
     * @throws IllegalArgumentException illegalargumentexception
     */
    public OrderedList(List<String> items) {
        if(items==null) {
            throw new IllegalArgumentException();
        }
        List<String> unique = items.stream().distinct().toList();
        this.items = new ArrayList<>(unique);
        this.items.sort(null);

    }

    @Override
    public boolean add(String str) {

        if(str == null || str.isEmpty()) {
            throw new IllegalArgumentException("String is null or empty.");
        }
        if(items.contains(str)){
            return false;
        }
        int index = Collections.binarySearch(items, str);
        items.add(index*-1-1, str);
        return true;
    }

    @Override
    public int size() {
        return items.size();
    }

    @Override
    public boolean exactMatch(String target) {
        return target != null && Collections.binarySearch(items, target) > -1;
    }

    @Override
    public String[] allMatches(String prefix) {
        if(prefix == null){
            return new String[0];
        }
        List<String> ret = new ArrayList<>();
        int a = Collections.binarySearch(items, prefix);
        if(a < 0){
            a *= -1;
            a--;
        }
        int b = a;


        while(a < items.size() && items.get(a).indexOf(prefix) == 0) {
            ret.add(items.get(a));
            a++;
        }
        a = b-1;
        while(a >= 0 && items.get(a).indexOf(prefix) == 0) {
            ret.add(items.get(a));
            a--;
        }
        return ret.toArray(new String[0]);
    }

    @Override
    public String getBackingClass() {
        return items.getClass().getName();
    }

}
