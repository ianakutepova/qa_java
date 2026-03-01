package com.example;

import java.util.List;

public class Lion {
    private final boolean hasMane;
    private final Feline feline;
    private final String sex;

    public Lion(String sex, Feline feline) throws Exception {
        this.feline = feline;
        this.sex = sex;
        if ("Самец".equals(sex)) {
            hasMane = true;
        } else if ("Самка".equals(sex)) {
            hasMane = false;
        } else {
            throw new Exception("Используйте допустимые значения пола животного - самец или самка");
        }
    }

    public int getKittens() {
        return feline.getKittens();
    }

    public boolean hasMane() {
        return hasMane;
    }

    public List<String> getFood() throws Exception {
        return feline.getFood("Хищник");
    }

    public String getSex() {
        return sex;
    }
}
