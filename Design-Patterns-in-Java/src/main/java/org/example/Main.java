package org.example;

import org.example.momentodesignpattern.Editor;
import org.example.momentodesignpattern.History;

public class Main {
    public static void main(String[] args) {
        Editor editor = new Editor();
        History history = new History();

        editor.setContent("a");
        history.push(editor.createState());
        editor.setContent("b");
        history.push(editor.createState());
        editor.setContent("c");
        editor.restore(history.pop());//To undo to b
        editor.restore(history.pop());//To undo to a

        System.out.println(editor.getContent());
        }
    }
