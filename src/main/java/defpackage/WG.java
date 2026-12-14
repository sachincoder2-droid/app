package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class WG extends VD0 {
    public final C2181Uz S;

    public WG(C2181Uz c2181Uz) {
        this.S = c2181Uz;
    }

    @Override // defpackage.InterfaceC7584sC0
    public final void b(Throwable th) {
        C5181jE0 c5181jE0 = this.R;
        if (c5181jE0 == null) {
            c5181jE0 = null;
        }
        C2181Uz c2181Uz = this.S;
        Throwable thS = c2181Uz.s(c5181jE0);
        if (c2181Uz.A()) {
            C4313g00 c4313g00 = (C4313g00) c2181Uz.R;
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C4313g00.V;
                Object obj = atomicReferenceFieldUpdater.get(c4313g00);
                C2659Zo1 c2659Zo1 = AbstractC7797t03.b;
                if (AbstractC2894ag3.b(obj, c2659Zo1)) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(c4313g00, c2659Zo1, thS)) {
                        if (atomicReferenceFieldUpdater.get(c4313g00) != c2659Zo1) {
                        }
                    }
                    return;
                } else {
                    if (obj instanceof Throwable) {
                        return;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(c4313g00, obj, null)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(c4313g00) == obj);
                }
            }
        }
        c2181Uz.o(thS);
        if (c2181Uz.A()) {
            return;
        }
        c2181Uz.q();
    }
}
