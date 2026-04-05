package tech.kwik.core.util;

/* JADX INFO: loaded from: classes5.dex */
public class ProgressivelyIncreasingRateLimiter implements RateLimiter {
    public final int FACTOR = 2;
    private volatile int nextOccasion = 1;
    private volatile int attempts = 0;

    @Override // tech.kwik.core.util.RateLimiter
    public void execute(Runnable runnable) {
        int i = this.attempts + 1;
        this.attempts = i;
        if (i == this.nextOccasion) {
            runnable.run();
            this.nextOccasion *= 2;
        }
    }
}
