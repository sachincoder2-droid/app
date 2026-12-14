package defpackage;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: rY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class ScheduledFutureC7403rY extends AbstractC8061u0 implements ScheduledFuture {
    public final ScheduledFuture V;

    public ScheduledFutureC7403rY(InterfaceC7136qY interfaceC7136qY) {
        this.V = interfaceC7136qY.a(new LW1(this, 20));
    }

    @Override // defpackage.AbstractC8061u0
    public final void c() {
        ScheduledFuture scheduledFuture = this.V;
        Object obj = this.O;
        scheduledFuture.cancel((obj instanceof C6454o0) && ((C6454o0) obj).a);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.V.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.V.getDelay(timeUnit);
    }
}
