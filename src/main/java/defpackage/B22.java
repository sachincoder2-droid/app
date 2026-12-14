package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public abstract class B22 extends JQ implements InterfaceC2655Zn1 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater R = AtomicIntegerFieldUpdater.newUpdater(B22.class, "cleanedAndPointers$volatile");
    public final long Q;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public B22(long j, B22 b22, int i) {
        super(b22);
        this.Q = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // defpackage.JQ
    public final boolean d() {
        return R.get(this) == g() && c() != null;
    }

    public final boolean f() {
        return R.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, PU pu);

    public final void i() {
        if (R.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        do {
            atomicIntegerFieldUpdater = R;
            i = atomicIntegerFieldUpdater.get(this);
            if (i == g() && c() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 65536 + i));
        return true;
    }
}
