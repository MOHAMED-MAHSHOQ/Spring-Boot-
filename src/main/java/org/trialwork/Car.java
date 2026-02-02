package org.trialwork;

public class Car {

    private Engine engine;//here engine is null we need to create object and pass to setEngine();

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    void engineType(){
        engine.engine();
    }
}
