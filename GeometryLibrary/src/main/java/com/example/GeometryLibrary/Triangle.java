package com.example.GeometryLibrary;

public class Triangle implements Shape {
    private final double a;
    private final double b;
    private final double c;

    public Triangle(double a, double b, double c) {
        // Проверка существования треугольника
        if (a <= 0 || b <= 0 || c <= 0 || (a + b <= c) || (a + c <= b) || (b + c <= a)) {
            throw new IllegalArgumentException("Треугольник с такими сторонами не существует!");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double getArea() {
        // Вычисление площади по формуле Герона
        double p = getPerimeter() / 2; // Полупериметр
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    @Override
    public double getPerimeter() {
        return a + b + c;
    }

    @Override
    public String getName() {
        return "Треугольник (стороны: " + a + ", " + b + ", " + c + ")";
    }
}
