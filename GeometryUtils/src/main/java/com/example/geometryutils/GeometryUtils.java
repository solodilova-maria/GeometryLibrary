package com.example.geometryutils;

import com.example.geometrycore.Shape;
public class GeometryUtils {

        // 1. Преобразование единиц: из кв. см (предположим, у нас всё в см) в кв. мм
        public static double convertToSquareMillimeters(double areaInSqCm) {
            return areaInSqCm * 100.0;
        }

        // 2. Сравнение фигур по площади
        public static int compareByArea(Shape s1, Shape s2) {
            return Double.compare(s1.getArea(), s2.getArea());
        }
}
