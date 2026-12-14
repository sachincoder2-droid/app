package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class D22 {
    public static final A22 a = new A22(new byte[0], 0, 0, false, false);
    public static final int b;
    public static final AtomicReference[] c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        c = atomicReferenceArr;
    }

    public static final void a(A22 a22) {
        if (a22.f != null || a22.g != null) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (a22.d) {
            return;
        }
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        A22 a23 = a;
        A22 a24 = (A22) atomicReference.getAndSet(a23);
        if (a24 == a23) {
            return;
        }
        int i = a24 != null ? a24.c : 0;
        if (i >= 65536) {
            atomicReference.set(a24);
            return;
        }
        a22.f = a24;
        a22.b = 0;
        a22.c = i + 8192;
        atomicReference.set(a22);
    }

    public static final A22 b() {
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        A22 a22 = a;
        A22 a23 = (A22) atomicReference.getAndSet(a22);
        if (a23 == a22) {
            return new A22();
        }
        if (a23 == null) {
            atomicReference.set(null);
            return new A22();
        }
        atomicReference.set(a23.f);
        a23.f = null;
        a23.c = 0;
        return a23;
    }
}
