package com.clubdeportivo.app.data.executor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Ejecutores reutilizables para operaciones que no deben bloquear la interfaz. */
public final class AppExecutors {
    private static final AppExecutors INSTANCE = new AppExecutors();
    private final ExecutorService diskIO = Executors.newSingleThreadExecutor();
    private AppExecutors() {}
    public static AppExecutors getInstance() { return INSTANCE; }
    public ExecutorService diskIO() { return diskIO; }
}
