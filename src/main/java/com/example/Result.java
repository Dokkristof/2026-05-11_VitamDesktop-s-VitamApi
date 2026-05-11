package com.example;

import java.util.ArrayList;
import java.util.List;

public class Result {
    private boolean success;
    private ArrayList<Vitamin> data;

    public Result() {
    }

    public Result(boolean success, ArrayList<Vitamin> data) {
        this.success = success;
        this.data = data;
    }

    public List<Vitamin> getData() {
        return data;
    }
}
