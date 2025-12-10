package org.example.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TransportChain {
    private final List<TransportChainElement> elements = new ArrayList<>();

    public void addElement(TransportChainElement element) {
        elements.add(element);
    }

    public List<TransportChainElement> getElements() {
        return Collections.unmodifiableList(elements);
    }
}
