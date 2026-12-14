package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class FX1 implements InterfaceC2793aJ0, Serializable {
    public static final AtomicReferenceFieldUpdater Q = AtomicReferenceFieldUpdater.newUpdater(FX1.class, Object.class, "P");
    public volatile InterfaceC0035Ai0 O;
    public volatile Object P;

    @Override // defpackage.InterfaceC2793aJ0
    public final Object getValue() {
        Object obj = this.P;
        C6536oI c6536oI = C6536oI.m0;
        if (obj != c6536oI) {
            return obj;
        }
        InterfaceC0035Ai0 interfaceC0035Ai0 = this.O;
        if (interfaceC0035Ai0 != null) {
            Object objA = interfaceC0035Ai0.a();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Q;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, c6536oI, objA)) {
                if (atomicReferenceFieldUpdater.get(this) != c6536oI) {
                }
            }
            this.O = null;
            return objA;
        }
        return this.P;
    }

    public final String toString() {
        return this.P != C6536oI.m0 ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
