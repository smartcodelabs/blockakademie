package de.smartcodelabs.blockakademie.modules.schule.model;

import java.util.List;

public class AufgabeMath {
    private final String id;
    private final String frage;
    private final String richtigeAntwort;
    private final List<String> antworten;

    public AufgabeMath(String id, String frage, String richtigeAntwort, List<String> antworten) {
        this.id = id;
        this.frage = frage;
        this.richtigeAntwort = richtigeAntwort;
        this.antworten = antworten;
    }

    public String getId() { return id; }
    public String getFrage() { return frage; }
    public String getRichtigeAntwort() { return richtigeAntwort; }
    public List<String> getAntworten() { return antworten; }
}
