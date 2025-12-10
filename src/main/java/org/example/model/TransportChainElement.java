package org.example.model;

public abstract class TransportChainElement {
    private final String type;

    protected TransportChainElement(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
}
