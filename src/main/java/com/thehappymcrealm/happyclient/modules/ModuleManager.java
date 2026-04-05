package com.thehappymcrealm.happyclient.modules;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {

    private static final List<Module> modules = new ArrayList<>();

    public static void init() {
        // Register modules here
        // Example: modules.add(new PerformanceModule());
    }

    public static List<Module> getModules() {
        return modules;
    }

    public static Module getModule(String name) {
        return modules.stream().filter(m -> m.getName().equals(name)).findFirst().orElse(null);
    }
}