package org.example.API;

import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Supplier;

public class AsyncApiRunner implements AutoCloseable {
    private final ExecutorService executorService;
    public AsyncApiRunner(int maxThreads) {
        this.executorService = Executors.newFixedThreadPool(Math.max(1 , maxThreads));
    }
    public <T> CompletableFuture<T> run(Supplier<T> task) {
        Objects.requireNonNull(task , "Task cannot be null");
        return CompletableFuture.supplyAsync(task, executorService);
    }

    @Override
    public void close() throws Exception {
        executorService.shutdown();
    }
}
