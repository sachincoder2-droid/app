package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: renamed from: dK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3599dK extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C8322uy1 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3599dK(int i, InterfaceC6123mk1 interfaceC6123mk1, C8322uy1 c8322uy1) {
        super(2);
        this.P = i;
        this.Q = c8322uy1;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C8322uy1 c8322uy1;
        C8322uy1 c8322uy2;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C8322uy1 c8322uy3 = this.Q;
                    boolean z = c8322uy3.h() == 0;
                    c7639sQ.b0(1576744171);
                    Object objQ = c7639sQ.Q();
                    C6536oI c6536oI = C6300nQ.a;
                    if (objQ == c6536oI) {
                        objQ = new C8250uh(10, c8322uy3);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    AbstractC0385Dr2.b(z, (InterfaceC0035Ai0) objQ, null, false, AbstractC5220jO.a, null, 0L, 0L, null, c7639sQ, 24624);
                    boolean z2 = c8322uy3.h() == 1;
                    c7639sQ.b0(1576750987);
                    Object objQ2 = c7639sQ.Q();
                    if (objQ2 == c6536oI) {
                        c8322uy1 = c8322uy3;
                        objQ2 = new C8250uh(11, c8322uy1);
                        c7639sQ.l0(objQ2);
                    } else {
                        c8322uy1 = c8322uy3;
                    }
                    c7639sQ.r(false);
                    C8322uy1 c8322uy4 = c8322uy1;
                    AbstractC0385Dr2.b(z2, (InterfaceC0035Ai0) objQ2, null, false, ZF2.m(-991523380, c7639sQ, new C7808t3(this.R, 7)), null, 0L, 0L, null, c7639sQ, 24624);
                    boolean z3 = c8322uy4.h() == 2;
                    c7639sQ.b0(1576783115);
                    Object objQ3 = c7639sQ.Q();
                    if (objQ3 == c6536oI) {
                        c8322uy2 = c8322uy4;
                        objQ3 = new C8250uh(12, c8322uy2);
                        c7639sQ.l0(objQ3);
                    } else {
                        c8322uy2 = c8322uy4;
                    }
                    c7639sQ.r(false);
                    C8322uy1 c8322uy5 = c8322uy2;
                    AbstractC0385Dr2.b(z3, (InterfaceC0035Ai0) objQ3, null, false, AbstractC5220jO.b, null, 0L, 0L, null, c7639sQ, 24624);
                    boolean z4 = c8322uy5.h() == 3;
                    c7639sQ.b0(1576799787);
                    Object objQ4 = c7639sQ.Q();
                    if (objQ4 == c6536oI) {
                        objQ4 = new C8250uh(13, c8322uy5);
                        c7639sQ.l0(objQ4);
                    }
                    c7639sQ.r(false);
                    AbstractC0385Dr2.b(z4, (InterfaceC0035Ai0) objQ4, null, false, AbstractC5220jO.c, null, 0L, 0L, null, c7639sQ, 24624);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    String strI = AbstractC5952m63.i(R.string.toolsui_sites_list_failed, c7639sQ2);
                    C4506gi.a.a();
                    DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ2, 0, 0, 65530);
                    AbstractC4857i13.a(c7639sQ2, d.f(C2527Yh1.b, 10));
                    c7639sQ2.b0(-646083950);
                    Object objQ5 = c7639sQ2.Q();
                    if (objQ5 == C6300nQ.a) {
                        objQ5 = new C8250uh(27, this.Q);
                        c7639sQ2.l0(objQ5);
                    }
                    c7639sQ2.r(false);
                    IH.g((InterfaceC0035Ai0) objQ5, null, !((Boolean) this.R.getValue()).booleanValue(), null, null, null, null, null, null, AbstractC8171uP.i, c7639sQ2, 805306374, 506);
                }
                break;
        }
        return UG2.a;
    }
}
