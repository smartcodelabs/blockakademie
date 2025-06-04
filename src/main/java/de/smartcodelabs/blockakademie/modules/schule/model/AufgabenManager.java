package de.smartcodelabs.blockakademie.modules.schule.model;

import java.util.HashMap;
import java.util.Map;

public class AufgabenManager {
    private final Map<String, AufgabeMath> aufgaben = new HashMap<>();

    public void addAufgabe(AufgabeMath aufgabe) {
        aufgaben.put(aufgabe.getId(), aufgabe);
    }

    public AufgabeMath getAufgabe(String id) {
        return aufgaben.get(id);
    }
}
