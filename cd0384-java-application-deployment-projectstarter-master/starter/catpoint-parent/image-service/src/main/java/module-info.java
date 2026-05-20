module security.service {

    requires com.google.gson;
    requires com.google.common;

    // GUI + AWT + Image
    requires java.desktop;

    // Preferences
    requires java.prefs;

    // Logging
    requires org.slf4j;

    // MigLayout (UI library)
    requires miglayout.swing;

    exports com.udacity.catpoint.data;
    exports com.udacity.catpoint.application;
    exports com.udacity.catpoint.service;
}