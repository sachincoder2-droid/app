package defpackage;

import androidx.compose.foundation.layout.a;

/* JADX INFO: renamed from: t92, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7841t92 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7841t92(int i, int i2, boolean z) {
        super(2);
        this.P = z;
        this.Q = i;
        this.R = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7639sQ c7639sQ = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else if (!this.P) {
            AbstractC4624h83.l(this.Q, this.R, a.q(C2527Yh1.b, 0.0f, 12, 0.0f, 0.0f, 13), c7639sQ, 384, 0);
        }
        return UG2.a;
    }
}
