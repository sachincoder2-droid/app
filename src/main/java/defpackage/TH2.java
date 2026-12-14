package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class TH2 implements InterfaceC2793aJ0, Serializable {
    public InterfaceC0035Ai0 O;
    public Object P;

    @Override // defpackage.InterfaceC2793aJ0
    public final Object getValue() {
        if (this.P == C6536oI.m0) {
            this.P = this.O.a();
            this.O = null;
        }
        return this.P;
    }

    public final String toString() {
        return this.P != C6536oI.m0 ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
