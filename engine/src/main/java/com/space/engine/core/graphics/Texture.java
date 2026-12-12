package com.space.engine.core.graphics;

import lombok.Getter;

import java.util.Arrays;

public class Texture {
    @Getter
    private final int size; //always a rect

    @Getter
    private final int[] colorBuffer;

    public Texture(int size) {
        this.size = size;
        colorBuffer = new int[size * size]; //store as packed color RGB into int 8-bit per color
    }

    public int sample(int x, int y){
        return colorBuffer[(x + y * size)];
    }

    public void set(int x, int y, int color){
        colorBuffer[(x + y * size)] = color;
    }

    public void set(int[] colors){
        System.arraycopy(colors, 0, colorBuffer, 0, colors.length);
    }

    public void set(int color){
        Arrays.fill(colorBuffer, color);
    }

    public static Texture fromColor(Color color){
        Texture texture = new Texture(256);
        Arrays.fill(texture.colorBuffer, color.pack());
        return texture;
    }
}
