package org.example;

import org.example.model.Observation;
import org.example.model.ObservationList;
import org.example.service.RandomObservation;
import org.example.service.XmlFileWriter;
import org.example.service.XsdFileGenerator;

public class Main {
    public static void main(String[] args) {
        System.out.println("Start…");

        boolean xsdOk = XsdFileGenerator.generate(Observation.class, ObservationList.class);
        System.out.println("XSD generated: " + xsdOk);

        Observation observation = RandomObservation.generate();
        System.out.println("observation.xml -> " +
                XmlFileWriter.write(observation, "observation.xml"));

        ObservationList observationList = new ObservationList();
        for (int i = 0; i < 1000; i++) {
            observationList.addObservation(RandomObservation.generate());
        }
        System.out.println("observations.xml -> " +
                XmlFileWriter.write(observationList, "observations.xml"));

        System.out.println("Working dir: " + new java.io.File(".").getAbsolutePath());
        System.out.println("Done.");
    }
}
