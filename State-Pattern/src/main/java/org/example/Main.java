package org.example;

public class Main {

    public static void main(String[] args) {

        Canvas canvas = new Canvas();
        //We can pass different instances of the Selection, Brush or the Eraser class
        canvas.setCurrentTool(new Highlighter());
        canvas.mouseDown();
        canvas.mouseUp();
    }
}