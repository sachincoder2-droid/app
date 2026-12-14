package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: bv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3222bv0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ InterfaceC6123mk1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3222bv0(int i, InterfaceC6123mk1 interfaceC6123mk1, Context context) {
        super(2);
        this.P = i;
        this.Q = context;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    int i = 5;
                    AbstractC6905pf3.c(new C1833Rq(i, this.R, this.Q), null, false, null, null, null, null, null, null, EO.a, c7639sQ, 805306368, 510);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    int i2 = 6;
                    AbstractC6905pf3.c(new C1833Rq(i2, this.R, this.Q), null, false, null, null, null, null, null, null, EO.b, c7639sQ2, 805306368, 510);
                }
                break;
        }
        return UG2.a;
    }
}
