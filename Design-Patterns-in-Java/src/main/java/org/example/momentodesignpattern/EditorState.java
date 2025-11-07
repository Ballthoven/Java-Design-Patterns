package org.example.momentodesignpattern;


//We want to implement the Undo Mechanism using momento design pattern
public class EditorState {

    private final String content;
    public EditorState(String content){
        this.content = content;
    }
    public String getContent() {
        return content;
    }
}
