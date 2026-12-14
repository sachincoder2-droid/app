package defpackage;

import com.getmaya.android.R;

/* JADX INFO: renamed from: r3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7272r3 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0035Ai0 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7272r3(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(2);
        this.P = i;
        this.Q = interfaceC0035Ai0;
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
                    AbstractC6905pf3.c(this.Q, null, ((Boolean) this.R.getValue()).booleanValue(), null, null, null, null, null, null, MN.o, c7639sQ, 805306368, 506);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    String strI = AbstractC5952m63.i(R.string.settings_safety_flset_what_face, c7639sQ2);
                    String strI2 = AbstractC5952m63.i(R.string.settings_safety_flset_confirm_heading, c7639sQ2);
                    c7639sQ2.b0(801977798);
                    InterfaceC0035Ai0 interfaceC0035Ai0 = this.Q;
                    boolean zG = c7639sQ2.g(interfaceC0035Ai0);
                    Object objQ = c7639sQ2.Q();
                    C6536oI c6536oI = C6300nQ.a;
                    InterfaceC6123mk1 interfaceC6123mk1 = this.R;
                    if (zG || objQ == c6536oI) {
                        objQ = new C6216n6(interfaceC0035Ai0, interfaceC6123mk1, 4);
                        c7639sQ2.l0(objQ);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai1 = (InterfaceC0035Ai0) objQ;
                    Object objI = AbstractC9355yo2.i(801979646, c7639sQ2, false);
                    if (objI == c6536oI) {
                        objI = new C7879tJ(interfaceC6123mk1, 23);
                        c7639sQ2.l0(objI);
                    }
                    c7639sQ2.r(false);
                    AbstractC0419Ea0.a(strI, "settings", interfaceC0035Ai1, (InterfaceC0035Ai0) objI, null, strI2, null, null, c7639sQ2, 3120, 208);
                }
                break;
        }
        return UG2.a;
    }
}
