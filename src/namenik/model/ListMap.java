/*
 * Course: CSC1020
 * Spring 2024
 * Lab 13 - Auto-Completer with Trie
 * Name: korvan nameni
 * Created: 11/25/2025
 */
package namenik.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * ListMap
 * @param <K> key
 * @param <V> value
 */
public class ListMap<K, V> implements Map<K, V> {
    private static class Entry<K, V> implements Map.Entry<K, V> {

        private final K key;
        private V value;

        private Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }

        @Override
        public K getKey() {
            return key;
        }

        @Override
        public V getValue() {
            return value;
        }


        @Override
        public V setValue(V value) {
            this.value = value;
            return value;
        }
    }

    private final List<Entry<K, V>> entries = new ArrayList<>();

    /**
     * constructor
     */
    public ListMap() {
    }

    @Override
    public int size() {
        return entries.size();
    }

    @Override
    public boolean isEmpty() {
        return entries.isEmpty();
    }

    @Override
    public boolean containsKey(Object key) {
        if(key == null || key.equals("")) {
            return false;
        }
        for(Entry<K, V> e : entries) {
            if(e.key.equals(key)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean containsValue(Object value) {
        if(value == null || value.equals("")) {
            return false;
        }
        for(Entry<K, V> e : entries) {
            if(e.key.equals(value)) {
                return true;
            }
        }
        return false;
    }


    @Override
    public V get(Object key) throws IllegalArgumentException {
        if(key == null || key.equals("")) {
            throw new IllegalArgumentException();
        }
        for(Entry<K, V> e : entries) {
            if(e.key.equals(key)) {
                return e.value;
            }
        }
        return null;
    }

    @Override
    public V put(K key, V value) {
        if(key == null || key.equals("")) {
            throw new IllegalArgumentException();
        }
        for(Entry<K, V> e : entries) {
            if(e.key.equals(key)) {
                V ret = e.getValue();
                e.setValue(value);
                return ret;
            }
        }
        entries.add(new Entry<>(key, value));
        return null;
    }

    @Override
    public V remove(Object key) throws IllegalArgumentException {
        if (key == null || key.equals("")) {
            throw new IllegalArgumentException();
        }
        for (int i = 0; i < entries.size(); i++){
            if (this.entries.get(i).key.equals(key)) {
                V ret = entries.get(i).value;
                entries.remove(i);
                return ret;
            }
        }
        return null;
    }

    @Override
    public void clear() {
        entries.clear();
    }

    @Override
    public void putAll(Map<? extends K, ? extends V> m) {
        throw new UnsupportedOperationException();
    }



    @Override
    public Set<K> keySet() {
        Set<K> keys = new HashSet<>();
        for (Entry<K, V> p : entries) {
            keys.add(p.key);
        }
        return keys;
    }

    @Override
    public Collection<V> values() {
        throw new UnsupportedOperationException();
    }

    @Override
    public Set<Map.Entry<K, V>> entrySet() {
        throw new UnsupportedOperationException();
    }

}
