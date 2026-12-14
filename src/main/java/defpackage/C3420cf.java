package defpackage;

import androidx.compose.foundation.layout.d;

/* JADX INFO: renamed from: cf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3420cf extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ UU2 P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ OC2 R;
    public final /* synthetic */ InterfaceC0555Fi0 S;
    public final /* synthetic */ ZA2 T;
    public final /* synthetic */ boolean U = true;
    public final /* synthetic */ InterfaceC0555Fi0 V;
    public final /* synthetic */ InterfaceC0555Fi0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3420cf(UU2 uu2, float f, OC2 oc2, JN jn, ZA2 za2, InterfaceC0555Fi0 interfaceC0555Fi0, JN jn2) {
        super(2);
        this.P = uu2;
        this.Q = f;
        this.R = oc2;
        this.S = jn;
        this.T = za2;
        this.V = interfaceC0555Fi0;
        this.W = jn2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7639sQ c7639sQ = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC3170bi1 interfaceC3170bi1H = d.h(AbstractC7183qh3.b(AbstractC8198uV2.a(C2527Yh1.b, this.P)), 0.0f, this.Q, 1);
            boolean zG = c7639sQ.g(null);
            Object objQ = c7639sQ.Q();
            if (zG || objQ == C6300nQ.a) {
                objQ = new C2485Xx();
                c7639sQ.l0(objQ);
            }
            C2485Xx c2485Xx = (C2485Xx) objQ;
            OC2 oc2 = this.R;
            long j = oc2.c;
            C6648oi c6648oi = AbstractC8255ui.e;
            Cif.c(interfaceC3170bi1H, c2485Xx, j, oc2.d, oc2.e, (JN) this.S, this.T, c6648oi, this.U ? c6648oi : AbstractC8255ui.a, this.V, (JN) this.W, c7639sQ, 113246208, 3126);
        }
        return UG2.a;
    }
}
