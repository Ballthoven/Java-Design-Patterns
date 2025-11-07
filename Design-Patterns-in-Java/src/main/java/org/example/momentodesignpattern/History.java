package org.example.momentodesignpattern;

import java.util.ArrayList;
import java.util.List;

public class History {
    private List<EditorState> stateList = new ArrayList();

  public void push(EditorState state) {
        stateList.add(state);
    }

    //To get the index of the last item
    public EditorState pop() {
        int lastIndex = stateList.size() - 1;
        EditorState lastState = stateList.get(lastIndex);
        stateList.remove(lastIndex);
        return lastState;
    }
}
