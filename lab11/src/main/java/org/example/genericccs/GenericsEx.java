package org.example.genericccs;

public class GenericsEx <T> {
    T anyData;

    void set(T anyData) {
        this.anyData = anyData;
    }

    T get() {
        return anyData;
    }
}
