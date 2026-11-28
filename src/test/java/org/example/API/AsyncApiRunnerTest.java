package org.example.API;

import org.junit.jupiter.api.Test;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

import static org.junit.jupiter.api.Assertions.*;

class AsyncApiRunnerTest {
     @Test
    void shouldRunTaskAsynchronously() throws Exception {
         try (AsyncApiRunner asyncApiRunner = new AsyncApiRunner(5)){
             CompletableFuture<String> future = asyncApiRunner.run(()-> "XAU-PRICE-READY");
             assertEquals("XAU-PRICE-READY" ,  future.join());
         }
     }
    @Test
    void shouldPropagateExceptionWhenSupplierFails() throws Exception {
        try (AsyncApiRunner runner = new AsyncApiRunner(2)) {
            CompletableFuture<String> future = runner.run(() -> {
                throw new IllegalStateException("Simulated API failure");
            });

            CompletionException thrown = assertThrows(CompletionException.class, future::join);
            assertInstanceOf(IllegalStateException.class, thrown.getCause());
            assertEquals("Simulated API failure", thrown.getCause().getMessage());
        }
    }

    @Test
    void shouldCloseRunnerCleanlyWithoutThrowing() {
        AsyncApiRunner runner = new AsyncApiRunner(1);
        CompletableFuture<Integer> future = runner.run(() -> 100 + 50);

        assertEquals(150, future.join());
        assertDoesNotThrow(runner::close);
    }

}