package org.example;

public class Highlighter implements Tool {
    @Override
    public void mouseDown() {
        System.out.println("Highlighter icon");
    }
    @Override
    public void mouseUp() {
        System.out.println("Highlight Text or Section");
    }
}
