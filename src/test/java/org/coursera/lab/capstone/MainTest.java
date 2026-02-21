package org.coursera.lab.capstone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.coursera.lab.capstone.Main;
import org.junit.jupiter.api.Test;

public class MainTest {

    // use this for your own testing or to try what the autograder will perform

    // @Test
    // public void commandTest() {
    //     assertTrue(true);
    // }

    // this is the autograding code looking for a valid
    // simulation object after a run
    
    @Test
    public void capstoneTest() {
    Simulation s = new Simulation();
    s.run();
    assertTrue(s instanceof Simulation);
    }
     
}
