package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: tW2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C7934tW2 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(C7934tW2.class, Object.class, "lastScheduledTask$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(C7934tW2.class, "producerIndex$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(C7934tW2.class, "consumerIndex$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(C7934tW2.class, "blockingTasksInBuffer$volatile");
    public final AtomicReferenceArray a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    public final AbstractRunnableC2168Uv2 a(AbstractRunnableC2168Uv2 abstractRunnableC2168Uv2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = c;
        if (atomicIntegerFieldUpdater.get(this) - d.get(this) == 127) {
            return abstractRunnableC2168Uv2;
        }
        if (abstractRunnableC2168Uv2.P.O == 1) {
            e.incrementAndGet(this);
        }
        int i = atomicIntegerFieldUpdater.get(this) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.a;
            if (atomicReferenceArray.get(i) == null) {
                atomicReferenceArray.lazySet(i, abstractRunnableC2168Uv2);
                atomicIntegerFieldUpdater.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    public final AbstractRunnableC2168Uv2 b() {
        AbstractRunnableC2168Uv2 abstractRunnableC2168Uv2;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = d;
            int i = atomicIntegerFieldUpdater.get(this);
            if (i - c.get(this) == 0) {
                return null;
            }
            int i2 = i & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i, i + 1) && (abstractRunnableC2168Uv2 = (AbstractRunnableC2168Uv2) this.a.getAndSet(i2, null)) != null) {
                if (abstractRunnableC2168Uv2.P.O == 1) {
                    e.decrementAndGet(this);
                }
                return abstractRunnableC2168Uv2;
            }
        }
    }

    public final AbstractRunnableC2168Uv2 c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        AbstractRunnableC2168Uv2 abstractRunnableC2168Uv2 = (AbstractRunnableC2168Uv2) atomicReferenceArray.get(i2);
        if (abstractRunnableC2168Uv2 != null) {
            if ((abstractRunnableC2168Uv2.P.O == 1) == z) {
                while (!atomicReferenceArray.compareAndSet(i2, abstractRunnableC2168Uv2, null)) {
                    if (atomicReferenceArray.get(i2) != abstractRunnableC2168Uv2) {
                    }
                }
                if (z) {
                    e.decrementAndGet(this);
                }
                return abstractRunnableC2168Uv2;
            }
        }
        return null;
    }
}
