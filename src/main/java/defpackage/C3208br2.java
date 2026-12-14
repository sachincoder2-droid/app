package defpackage;

import java.io.Serializable;

/* JADX INFO: renamed from: br2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3208br2 implements InterfaceC2793aJ0, Serializable {
    public InterfaceC0035Ai0 O;
    public volatile Object P = C6536oI.m0;
    public final Object Q = this;

    public C3208br2(InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.O = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC2793aJ0
    public final Object getValue() {
        Object objA;
        Object obj = this.P;
        C6536oI c6536oI = C6536oI.m0;
        if (obj != c6536oI) {
            return obj;
        }
        synchronized (this.Q) {
            objA = this.P;
            if (objA == c6536oI) {
                objA = this.O.a();
                this.P = objA;
                this.O = null;
            }
        }
        return objA;
    }

    public final String toString() {
        return this.P != C6536oI.m0 ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
