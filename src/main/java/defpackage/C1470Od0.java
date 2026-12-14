package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Od0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1470Od0 implements InterfaceC7209qo {
    public static final AtomicReference a = new AtomicReference();

    @Override // defpackage.InterfaceC7209qo
    public final void a(boolean z) {
        synchronized (C1678Qd0.j) {
            try {
                for (C1678Qd0 c1678Qd0 : new ArrayList(C1678Qd0.k.values())) {
                    if (c1678Qd0.e.get()) {
                        Iterator it = c1678Qd0.i.iterator();
                        while (it.hasNext()) {
                            C1678Qd0 c1678Qd1 = ((C1366Nd0) it.next()).a;
                            if (z) {
                                c1678Qd1.getClass();
                            } else {
                                ((C7399rX) c1678Qd1.h.get()).b();
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
