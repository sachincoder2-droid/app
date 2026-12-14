package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: renamed from: q4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7010q4 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC2232Vl2 Q;
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7010q4(int i, InterfaceC6123mk1 interfaceC6123mk1, Context context) {
        super(3);
        this.P = i;
        this.Q = interfaceC6123mk1;
        this.R = context;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        int i;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC2904ai3.k(AbstractC5952m63.i(R.string.settings_core_adv_name_only_label, c7639sQ), ((Boolean) this.Q.getValue()).booleanValue(), new C6742p4(this.R, 0), AbstractC5952m63.i(R.string.settings_core_adv_name_only_summary, c7639sQ), null, false, "behaviour.name_only", c7639sQ, 1572864, 48);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    String strI = AbstractC5952m63.i(R.string.settings_safety_faces_model_title, c7639sQ2);
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.N(), c7639sQ2, 0, 0, 65530);
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    float f = 6;
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f));
                    InterfaceC5008ib0 interfaceC5008ib0 = (InterfaceC5008ib0) this.Q.getValue();
                    if (interfaceC5008ib0 instanceof C3936eb0) {
                        c7639sQ2.b0(-1607891111);
                        C3936eb0 c3936eb0 = (C3936eb0) interfaceC5008ib0;
                        long j = 1000000;
                        String strJ = AbstractC5952m63.j(R.string.settings_safety_faces_model_downloading, new Object[]{String.valueOf(c3936eb0.a / j), String.valueOf(c3936eb0.b / j)}, c7639sQ2);
                        c4506gi.a();
                        DA2.b(strJ, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ2, 0, 0, 65530);
                        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f));
                        I90 i90 = new I90((C3936eb0) interfaceC5008ib0, 1);
                        InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                        c4506gi.a();
                        AbstractC3341cM1.b(i90, interfaceC3170bi1D, C4506gi.c().k, 0L, 0, 0.0f, null, c7639sQ2, 48, 120);
                        AbstractC6905pf3.c(BQ.t0, null, false, null, null, null, null, null, null, AO.b, c7639sQ2, 805306374, 510);
                        c7639sQ2.r(false);
                    } else {
                        boolean z = interfaceC5008ib0 instanceof C4204fb0;
                        Context context = this.R;
                        if (z) {
                            c7639sQ2.b0(-1606967125);
                            int iC = AbstractC0094Ax.C(((C4204fb0) interfaceC5008ib0).a);
                            if (iC == 0) {
                                i = R.string.settings_safety_faces_fail_unreachable;
                            } else if (iC == 1) {
                                i = R.string.settings_safety_faces_fail_server;
                            } else if (iC == 2) {
                                i = R.string.settings_safety_faces_fail_no_space;
                            } else if (iC == 3) {
                                i = R.string.settings_safety_faces_fail_corrupt;
                            } else if (iC == 4) {
                                i = R.string.settings_safety_faces_fail_not_allowed;
                            } else {
                                if (iC != 5) {
                                    throw new C6288nN();
                                }
                                i = R.string.settings_safety_faces_fail_cancelled;
                            }
                            String strI2 = AbstractC5952m63.i(i, c7639sQ2);
                            c4506gi.a();
                            DA2.b(strI2, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ2, 0, 0, 65530);
                            AbstractC6905pf3.c(new E0(context, 23), null, false, null, null, null, null, null, null, AO.c, c7639sQ2, 805306368, 510);
                            c7639sQ2.r(false);
                        } else {
                            c7639sQ2.b0(-1606569271);
                            String strJ2 = AbstractC5952m63.j(R.string.settings_safety_faces_model_once, new Object[]{String.valueOf(AbstractC6078mb0.d / ((long) 1000000))}, c7639sQ2);
                            c4506gi.a();
                            DA2.b(strJ2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ2, 0, 0, 65530);
                            AbstractC6905pf3.c(new E0(context, 24), null, false, null, null, null, null, null, null, AO.d, c7639sQ2, 805306368, 510);
                            c7639sQ2.r(false);
                        }
                    }
                }
                return UG2.a;
        }
    }
}
