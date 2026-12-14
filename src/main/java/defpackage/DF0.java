package defpackage;

import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class DF0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C7328rF0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DF0(C7328rF0 c7328rF0, int i) {
        super(2);
        this.P = i;
        this.Q = c7328rF0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        long j;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C6986pz0 c6986pz0D = AbstractC3707di3.d();
                    C7328rF0 c7328rF0 = this.Q;
                    String strC = c7328rF0.d() ? PU1.c(c7639sQ, 1250286669, R.string.shell_setup_hide_key, c7639sQ, false) : PU1.c(c7639sQ, 1250288941, R.string.shell_setup_show_key, c7639sQ, false);
                    if (c7328rF0.d()) {
                        C4506gi.a.a();
                        j = C4506gi.c().k;
                    } else {
                        C4506gi.a.a();
                        j = C4506gi.c().q;
                    }
                    AbstractC3760dw0.a(c6986pz0D, strC, null, j, c7639sQ, 0, 4);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    c7639sQ2.b0(152526945);
                    C7328rF0 c7328rF1 = this.Q;
                    boolean zG = c7639sQ2.g(c7328rF1);
                    Object objQ = c7639sQ2.Q();
                    if (zG || objQ == C6300nQ.a) {
                        objQ = new CF0(c7328rF1, 0);
                        c7639sQ2.l0(objQ);
                    }
                    c7639sQ2.r(false);
                    Ze3.a((InterfaceC0035Ai0) objQ, null, false, null, null, ZF2.m(-29396053, c7639sQ2, new DF0(c7328rF1, 0)), c7639sQ2, 196608, 30);
                }
                break;
        }
        return UG2.a;
    }
}
