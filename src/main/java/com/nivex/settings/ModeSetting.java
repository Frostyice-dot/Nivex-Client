
package com.nivex.settings;

import java.util.List;

public class ModeSetting extends Setting<String> {

    private final List<String> modes;

    public ModeSetting(
            String name,
            String description,
            String defaultValue,
            List<String> modes
    ) {
        super(name, description, defaultValue);

        if (modes == null || modes.isEmpty()) {
            throw new IllegalArgumentException(
                "Modes cannot be empty"
            );
        }

        if (!modes.contains(defaultValue)) {
            throw new IllegalArgumentException(
                "Default value must be one of the available modes"
            );
        }

        this.modes = List.copyOf(modes);
    }

    public List<String> getModes() {
        return modes;
    }

    public void setNextMode() {
        int currentIndex = modes.indexOf(getValue());
        int nextIndex = (currentIndex + 1) % modes.size();

        setValue(modes.get(nextIndex));
    }

    public void setPreviousMode() {
        int currentIndex = modes.indexOf(getValue());
        int previousIndex =
            (currentIndex - 1 + modes.size()) % modes.size();

        setValue(modes.get(previousIndex));
    }

    @Override
    public void setValue(String value) {
        if (value == null || !modes.contains(value)) {
            throw new IllegalArgumentException(
                "Invalid mode: " + value
            );
        }

        super.setValue(value);
    }
}
