package dev.stablefps;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Thread-safe per-tick particle admission counter.
 *
 * <p>A budget of zero or less means unlimited particles. For a positive
 * budget, successful reservations never exceed that budget.</p>
 */
public final class ParticleBudget {
    private final AtomicInteger acceptedThisTick = new AtomicInteger();

    /** Resets the budget for a new client tick. */
    public void reset() {
        acceptedThisTick.set(0);
    }

    /**
     * Attempts to reserve one particle slot.
     *
     * @param limit maximum accepted particle additions for this tick; zero or
     *              a negative value disables the limit
     * @return true when the particle may be added
     */
    public boolean tryAcquire(int limit) {
        if (limit <= 0) {
            return true;
        }

        while (true) {
            int accepted = acceptedThisTick.get();
            if (accepted >= limit) {
                return false;
            }
            if (acceptedThisTick.compareAndSet(accepted, accepted + 1)) {
                return true;
            }
        }
    }

    /** Returns the number of slots reserved since the last reset. */
    public int getAcceptedThisTick() {
        return acceptedThisTick.get();
    }
}
