package com.space.engine.core.graphics.ui;

import java.util.ArrayList;

public class VBox extends UiElement {

    private final ArrayList<UiElement> children = new ArrayList<>();

    protected VBox(int x, int y, int width, int height) {
        super(x, y, width, height);
    }

    public void add(UiElement element) {
        children.add(element);
    }

    public int size() {
        return children.size();
    }

    @Override
    public void update(double deltaTime) {

    }
}
