package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: h00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4581h00 extends KZ1 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater S = AtomicIntegerFieldUpdater.newUpdater(C4581h00.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    @Override // defpackage.KZ1, defpackage.C5181jE0
    public final void x(Object obj) {
        z(obj);
    }

    @Override // defpackage.KZ1, defpackage.C5181jE0
    public final void z(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = S;
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("Already resumed".toString());
                }
                AbstractC7797t03.h(AbstractC3162bg3.d(this.R), Yh3.a(obj), null);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
