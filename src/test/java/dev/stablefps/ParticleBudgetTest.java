package dev.stablefps;

import org.junit.jupiter.api.Test;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

class ParticleBudgetTest {
    @Test
    void acceptsExactlyTheConfiguredLimit() {
        ParticleBudget budget = new ParticleBudget();

        assertTrue(budget.tryAcquire(3));
        assertTrue(budget.tryAcquire(3));
        assertTrue(budget.tryAcquire(3));
        assertFalse(budget.tryAcquire(3));
        assertEquals(3, budget.getAcceptedThisTick());
    }

    @Test
    void zeroAndNegativeLimitsAreUnlimited() {
        ParticleBudget budget = new ParticleBudget();

        assertTrue(budget.tryAcquire(0));
        assertTrue(budget.tryAcquire(-1));
        assertEquals(0, budget.getAcceptedThisTick());
    }

    @Test
    void resetStartsANewTick() {
        ParticleBudget budget = new ParticleBudget();

        assertTrue(budget.tryAcquire(1));
        assertFalse(budget.tryAcquire(1));

        budget.reset();

        assertEquals(0, budget.getAcceptedThisTick());
        assertTrue(budget.tryAcquire(1));
    }

    @Test
    void concurrentRequestsNeverExceedTheLimit() throws InterruptedException {
        ParticleBudget budget = new ParticleBudget();
        int workers = 12;
        int requestsPerWorker = 200;
        int limit = 137;
        CountDownLatch ready = new CountDownLatch(workers);
        CountDownLatch start = new CountDownLatch(1);
        CountDownLatch finished = new CountDownLatch(workers);
        AtomicInteger accepted = new AtomicInteger();

        for (int i = 0; i < workers; i++) {
            Thread thread = new Thread(() -> {
                ready.countDown();
                try {
                    start.await();
                    for (int j = 0; j < requestsPerWorker; j++) {
                        if (budget.tryAcquire(limit)) {
                            accepted.incrementAndGet();
                        }
                    }
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                } finally {
                    finished.countDown();
                }
            });
            thread.start();
        }

        ready.await();
        start.countDown();
        finished.await();

        assertEquals(limit, accepted.get());
        assertEquals(limit, budget.getAcceptedThisTick());
    }
}
