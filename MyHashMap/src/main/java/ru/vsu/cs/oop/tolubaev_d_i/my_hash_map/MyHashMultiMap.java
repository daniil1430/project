package ru.vsu.cs.oop.tolubaev_d_i.my_hash_map;

import java.util.ArrayList;
import java.util.List;

public class MyHashMultiMap<K, V> {

    private List<List<K>> keys = new ArrayList<>();
    private List<List<List<V>>> values = new ArrayList<>();
    private int size = 16;

    public MyHashMultiMap() {
        for (int i = 0; i < size; i++) {
            keys.add(new ArrayList<>());
            values.add(new ArrayList<>());
        }
    }

    private int hash(K key) {
        return Math.abs(key.hashCode() % size);
    }

    public void put(K key, V value) {
        int idx = hash(key);
        List<K> bucketKeys = keys.get(idx);
        List<List<V>> bucketValues = values.get(idx);

        int pos = bucketKeys.indexOf(key);
        if (pos >= 0) {
            bucketValues.get(pos).add(value);
        } else {
            bucketKeys.add(key);
            List<V> newList = new ArrayList<>();
            newList.add(value);
            bucketValues.add(newList);
        }
    }

    public List<V> get(K key) {
        int idx = hash(key);
        List<K> bucketKeys = keys.get(idx);
        List<List<V>> bucketValues = values.get(idx);

        int pos = bucketKeys.indexOf(key);
        if (pos >= 0) {
            return bucketValues.get(pos);
        }
        return null;
    }

    public boolean removeKey(K key) {
        int idx = hash(key);
        List<K> bucketKeys = keys.get(idx);
        List<List<V>> bucketValues = values.get(idx);

        int pos = bucketKeys.indexOf(key);
        if (pos >= 0) {
            bucketKeys.remove(pos);
            bucketValues.remove(pos);
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        String result = "{\n";
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < keys.get(i).size(); j++) {
                result += "  " + keys.get(i).get(j) + " -> " + values.get(i).get(j) + "\n";
            }
        }
        return result + "}";
    }
}