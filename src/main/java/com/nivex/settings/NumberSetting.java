
package com.nivex.settings;

public class NumberSetting extends Setting<Double> {

    private final double minimum;
    private final double maximum;
    private final double increment;

    public NumberSetting(
            String name,
            String description,
            double defaultValue,
            double minimum,
            double maximum,
            double increment
    ) {
        super(name, description, defaultValue);

        if (minimum > maximum) {
            throw new IllegalArgumentException(
                "Minimum cannot be greater than maximum"
            );
        }

        if (increment <= 0) {
            throw new IllegalArgumentException(
                "Increment must be greater than zero"
            );
        }

        this.minimum = minimum;
        this.maximum = maximum;
        this.increment = increment;

        setValue(defaultValue);
    }

    @Override
    public void setValue(Double value) {
        if (value == null) {
            throw new IllegalArgumentException("Value cannot be null");
        }

        double clamped = Math.max(minimum, Math.min(maximum, value));
        double stepped = Math.round(clamped / increment) * increment;

        super.setValue(
            Math.max(minimum, Math.min(maximum, stepped))
        );
    }

    public double getMinimum() {
        return minimum;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getIncrement() {
        return increment;
    }
}
