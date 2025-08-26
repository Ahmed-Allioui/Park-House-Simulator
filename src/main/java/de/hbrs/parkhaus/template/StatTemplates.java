package de.hbrs.parkhaus.template;

import de.hbrs.parkhaus.dto.Car;

import java.util.stream.Stream;

public enum StatTemplates implements StatTemplate {

    SUM_PRICE {
        @Override
        public double onStream(Stream<Car> stream) {
            return stream
                    .map(Car::price)
                    .reduce(Double::sum)
                    .orElse(0.0d);
        }
    },

    MIN_PRICE {
        @Override
        public double onStream(Stream<Car> stream) {
            return stream
                    .map(Car::price)
                    .reduce(Double::min)
                    .orElse(0.0d);
        }
    },

    MAX_PRICE {
        @Override
        public double onStream(Stream<Car> stream) {
            return stream
                    .map(Car::price)
                    .reduce(Double::max)
                    .orElse(0.0d);
        }
    },

    AVG_PRICE {
        @Override
        public double onStream(Stream<Car> stream) {
            return stream
                    .mapToDouble(Car::price)
                    .average()
                    .orElse(0.0d);
        }
    },

    AVG_TIME {
        @Override
        public double onStream(Stream<Car> stream) {
            return stream
                    .mapToDouble(Car::duration)
                    .average()
                    .orElse(0.0d);
        }
    }
}
