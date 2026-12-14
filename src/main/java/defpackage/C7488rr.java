package defpackage;

import androidx.compose.foundation.layout.d;

/* JADX INFO: renamed from: rr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7488rr extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ float P;
    public final /* synthetic */ float Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7488rr(float f, float f2) {
        super(2);
        this.P = f;
        this.Q = f2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7639sQ c7639sQ = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC1837Rr.a(d.m(C2527Yh1.b, this.P, this.Q), c7639sQ, 0);
        }
        return UG2.a;
    }
}
