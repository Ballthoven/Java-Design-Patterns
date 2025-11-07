package org.example;

import java.awt.event.MouseEvent;

public class Canvas {

    private Tool currentTool; //Encapsulation



   public void mouseDown() {
     currentTool.mouseDown();
    }
    public void mouseUp() {
     currentTool.mouseUp();
    }

    public Tool getCurrentTool() {
        return currentTool;
    }

    public void setCurrentTool(Tool currentTool) {
        this.currentTool = currentTool;
    }
}
