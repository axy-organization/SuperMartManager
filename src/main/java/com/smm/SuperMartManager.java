package com.smm;

import com.smm.model.Model;
import com.smm.storage.Storage;
import com.smm.ui.Ui;

import java.util.Scanner;

public class SuperMartManager {
    /**
     * Main entry-point for the java.duke.Duke application.
     */
    public static void main(String[] args) {
        Ui ui = new Ui();
        Model smmModel = new Model();
        Storage storage = new Storage();
        ui.showWelcomeScreen();


    }

    private static void runSuperMartManager() {

    }
}
