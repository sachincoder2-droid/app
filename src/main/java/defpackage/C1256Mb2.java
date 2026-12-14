package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: renamed from: Mb2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1256Mb2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC5276jb2 Q;
    public final /* synthetic */ C8322uy1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1256Mb2(InterfaceC5276jb2 interfaceC5276jb2, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(2);
        this.P = i;
        this.Q = interfaceC5276jb2;
        this.R = c8322uy1;
        this.S = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    String strI = AbstractC5952m63.i(R.string.toolsui_sites_could_not_check, c7639sQ);
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ, 0, 0, 65530);
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 4));
                    String str = ((C3938eb2) this.Q).a;
                    c4506gi.a();
                    DA2.b(str, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 10));
                    c7639sQ.b0(-646128782);
                    Object objQ = c7639sQ.Q();
                    if (objQ == C6300nQ.a) {
                        objQ = new C8250uh(29, this.R);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    IH.g((InterfaceC0035Ai0) objQ, null, !((Boolean) this.S.getValue()).booleanValue(), null, null, null, null, null, null, AbstractC8171uP.g, c7639sQ, 805306374, 506);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    String strI2 = AbstractC5952m63.i(R.string.toolsui_sites_server_no, c7639sQ2);
                    C4506gi c4506gi2 = C4506gi.a;
                    c4506gi2.a();
                    DA2.b(strI2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ2, 0, 0, 65530);
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, 4));
                    String str2 = ((C5010ib2) this.Q).a;
                    c4506gi2.a();
                    DA2.b(str2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ2, 0, 0, 65530);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, 10));
                    c7639sQ2.b0(-646113166);
                    Object objQ2 = c7639sQ2.Q();
                    if (objQ2 == C6300nQ.a) {
                        objQ2 = new C1360Nb2(0, this.R);
                        c7639sQ2.l0(objQ2);
                    }
                    c7639sQ2.r(false);
                    IH.g((InterfaceC0035Ai0) objQ2, null, !((Boolean) this.S.getValue()).booleanValue(), null, null, null, null, null, null, AbstractC8171uP.h, c7639sQ2, 805306374, 506);
                }
                break;
        }
        return UG2.a;
    }
}
