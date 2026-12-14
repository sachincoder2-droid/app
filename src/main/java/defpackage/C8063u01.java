package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: renamed from: u01, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8063u01 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ float P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ C4665hI2 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8063u01(float f, String str, C4665hI2 c4665hI2) {
        super(3);
        this.P = f;
        this.Q = str;
        this.R = c4665hI2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C2527Yh1 c2527Yh1;
        C7639sQ c7639sQ;
        C7639sQ c7639sQ2 = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
            c7639sQ2.V();
        } else {
            C2527Yh1 c2527Yh2 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1H = d.h(d.d(c2527Yh2, 1.0f), 0.0f, this.P, 1);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ2, 48);
            int i = c7639sQ2.P;
            AB1 ab1N = c7639sQ2.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1H);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ2.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD0);
            } else {
                c7639sQ2.o0();
            }
            Ve3.g(c7639sQ2, C4962iQ.f, mmA);
            Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ2, i, mp);
            }
            Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
            C6986pz0 c6986pz0B = AbstractC6726p03.b("update");
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            AbstractC3760dw0.a(c6986pz0B, null, d.l(c2527Yh2, 44), C4506gi.c().m, c7639sQ2, 432, 0);
            String strH = AbstractC7896tN0.h(c2527Yh2, 14, c7639sQ2, R.string.shell_app_update_required_title, c7639sQ2);
            c4506gi.a();
            DA2.b(strH, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.N(), c7639sQ2, 0, 0, 65530);
            AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, 10));
            c7639sQ2.b0(-865341533);
            String strJ = this.Q;
            boolean zO = AbstractC8011tn2.o(strJ);
            C4665hI2 c4665hI2 = this.R;
            if (zO) {
                String str = c4665hI2 != null ? c4665hI2.b : null;
                if (str == null) {
                    str = "";
                }
                c7639sQ2.b0(-865338641);
                strJ = AbstractC8011tn2.o(str) ^ true ? AbstractC5952m63.j(R.string.shell_app_update_required_body, new Object[]{str}, c7639sQ2) : "Maya ka naya version aa gaya hai. Update karke chalu ho jayegi — tumhara data, memories aur license sab waise ka waisa rahega.";
                c7639sQ2.r(false);
            }
            c7639sQ2.r(false);
            c4506gi.a();
            DA2.b(strJ, null, C4506gi.c().q, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ2, 0, 0, 65018);
            String str2 = c4665hI2 != null ? c4665hI2.c : null;
            String str3 = str2 == null ? "" : str2;
            c7639sQ2.b0(-865320816);
            if (!AbstractC8011tn2.o(str3)) {
                AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, 12));
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                InterfaceC3170bi1 interfaceC3170bi1D = AbstractC9058xh3.d(d.d(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), false), 1.0f), AbstractC9058xh3.c(0, c7639sQ2, 0, 1));
                c4506gi.a();
                c2527Yh1 = c2527Yh2;
                DA2.b(str3, interfaceC3170bi1D, C4506gi.c().q, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ2, 0, 0, 65016);
                c7639sQ = c7639sQ2;
            } else {
                c2527Yh1 = c2527Yh2;
                c7639sQ = c7639sQ2;
            }
            c7639sQ.r(false);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 18));
            c4506gi.a();
            Ue3.a(c4665hI2, C4506gi.c().k, null, false, c7639sQ, 0, 12);
            c7639sQ.r(true);
        }
        return UG2.a;
    }
}
