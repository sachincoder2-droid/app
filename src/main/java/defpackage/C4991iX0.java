package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: renamed from: iX0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4991iX0 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ C4385gF2 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ WU T;
    public final /* synthetic */ C5991mF2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4991iX0(C4385gF2 c4385gF2, boolean z, int i, Context context, C3639dU c3639dU, C5991mF2 c5991mF2) {
        super(3);
        this.P = c4385gF2;
        this.Q = z;
        this.R = i;
        this.S = context;
        this.T = c3639dU;
        this.U = c5991mF2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String strH;
        long j;
        C7639sQ c7639sQ;
        C7639sQ c7639sQ2 = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
            c7639sQ2.V();
        } else {
            C1309Mp c1309Mp = C8289uq0.Y;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ2, 48);
            int i = c7639sQ2.P;
            AB1 ab1N = c7639sQ2.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z = c7639sQ2.a instanceof InterfaceC5041ii;
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ2.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD0);
            } else {
                c7639sQ2.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ2, mp, c3118bX1B);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ2, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ2, i, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C);
            SimpleDateFormat simpleDateFormat = AbstractC5257jX0.b;
            C4385gF2 c4385gF2 = this.P;
            String str = simpleDateFormat.format(new Date(c4385gF2.h));
            c7639sQ2.b0(1491958080);
            boolean z2 = this.Q;
            if (z2) {
                int i2 = this.R;
                strH = AbstractC1329Mu.h(" · ", AbstractC5952m63.h(R.plurals.toolsui_mkt_days_old, i2, new Object[]{String.valueOf(i2)}, c7639sQ2));
            } else {
                strH = "";
            }
            c7639sQ2.r(false);
            String str2 = c4385gF2.f;
            String strG = NK.g(str, strH, AbstractC8011tn2.o(str2) ? "" : " · ".concat(str2));
            ZA2 za2P = C6536oI.P();
            if (z2) {
                C4506gi.a.a();
                j = C4506gi.c().m;
            } else {
                C4506gi.a.a();
                j = C4506gi.c().q;
            }
            long j2 = j;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            DA2.b(strG, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P, c7639sQ2, 0, 0, 65528);
            String strI = AbstractC5952m63.i(R.string.toolsui_mkt_ai_tag, c7639sQ2);
            ZA2 za2P2 = C6536oI.P();
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P2, c7639sQ2, 0, 0, 65530);
            c7639sQ2.r(true);
            float f = AbstractC7156qc1.a;
            AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f));
            ZA2 za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
            c4506gi.a();
            DA2.b(c4385gF2.c, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ2, 0, 0, 65530);
            C7639sQ c7639sQ3 = c7639sQ2;
            c7639sQ3.b0(-1221389730);
            if (!AbstractC8011tn2.o(c4385gF2.d)) {
                ZA2 za2B1 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                c4506gi.a();
                DA2.b(c4385gF2.d, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ3, 0, 0, 65530);
                c7639sQ3 = c7639sQ3;
            }
            c7639sQ3.r(false);
            String strJ = AbstractC5952m63.j(R.string.toolsui_mkt_hook_line, new Object[]{c4385gF2.e}, c7639sQ3);
            ZA2 za2B2 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
            c4506gi.a();
            C7639sQ c7639sQ4 = c7639sQ3;
            DA2.b(strJ, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ4, 0, 0, 65530);
            c7639sQ4.b0(-1221381553);
            String str3 = c4385gF2.g;
            if (!AbstractC8011tn2.o(str3)) {
                String strJ2 = AbstractC5952m63.j(R.string.toolsui_common_source_line, new Object[]{str3}, c7639sQ4);
                ZA2 za2B3 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                c4506gi.a();
                DA2.b(strJ2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, za2B3, c7639sQ4, 0, 3120, 55290);
                c7639sQ = c7639sQ4;
            } else {
                c7639sQ = c7639sQ4;
            }
            c7639sQ.r(false);
            C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.g(f), C8289uq0.X, c7639sQ, 6);
            int i3 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, c3118bX1B2);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            C7639sQ c7639sQ5 = c7639sQ;
            AbstractC6905pf3.c(new C1458Oa0(27, c4385gF2, this.S), null, false, null, null, null, null, null, null, OO.q, c7639sQ5, 805306368, 510);
            AbstractC6905pf3.c(new TW0((C3639dU) this.T, this.U, c4385gF2, 1), null, false, null, null, null, null, null, null, OO.r, c7639sQ5, 805306368, 510);
            c7639sQ.r(true);
        }
        return UG2.a;
    }
}
