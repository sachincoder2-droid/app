package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public class SQ0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(SQ0.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile = new UQ0(8, false);

    public final boolean a(Object obj) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            UQ0 uq0 = (UQ0) atomicReferenceFieldUpdater.get(this);
            int iA = uq0.a(obj);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                UQ0 uq0C = uq0.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, uq0, uq0C) && atomicReferenceFieldUpdater.get(this) == uq0) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            UQ0 uq0 = (UQ0) atomicReferenceFieldUpdater.get(this);
            if (uq0.b()) {
                return;
            }
            UQ0 uq0C = uq0.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, uq0, uq0C) && atomicReferenceFieldUpdater.get(this) == uq0) {
            }
        }
    }

    public final int c() {
        UQ0 uq0 = (UQ0) a.get(this);
        uq0.getClass();
        long j = UQ0.f.get(uq0);
        return (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j))) & 1073741823;
    }

    public final Object d() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            UQ0 uq0 = (UQ0) atomicReferenceFieldUpdater.get(this);
            Object objD = uq0.d();
            if (objD != UQ0.g) {
                return objD;
            }
            UQ0 uq0C = uq0.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, uq0, uq0C) && atomicReferenceFieldUpdater.get(this) == uq0) {
            }
        }
    }
}
