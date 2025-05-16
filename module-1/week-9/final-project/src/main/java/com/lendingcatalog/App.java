package com.lendingcatalog;

import com.lendingcatalog.util.SystemInOutConsole;

public class App {

    public static void main(String[] args) {
        SystemInOutConsole console = new SystemInOutConsole();
        CatalogView view = new CatalogView(console);
        CatalogController controller = new CatalogController(view);

        controller.run();
    }

}
