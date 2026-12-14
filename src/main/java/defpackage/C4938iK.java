package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;

/* JADX INFO: renamed from: iK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4938iK extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ C3064bK P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ InterfaceC0035Ai0 S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ InterfaceC0035Ai0 U;
    public final /* synthetic */ InterfaceC0035Ai0 V;
    public final /* synthetic */ InterfaceC0035Ai0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4938iK(C3064bK c3064bK, int i, D1 d1, C6727p1 c6727p1, boolean z, C3866eK c3866eK, C2397Xb c2397Xb, C3866eK c3866eK2) {
        super(3);
        this.P = c3064bK;
        this.Q = i;
        this.R = d1;
        this.S = c6727p1;
        this.T = z;
        this.U = c3866eK;
        this.V = c2397Xb;
        this.W = c3866eK2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        MP mp;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = 8;
            InterfaceC3170bi1 interfaceC3170bi1P = a.p(c2527Yh1, 16, 12, f, f);
            C6536oI c6536oI = AbstractC8255ui.c;
            C1206Lp c1206Lp = C8289uq0.a0;
            MM mmA = KM.a(c6536oI, c1206Lp, c7639sQ, 0);
            int i = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1P);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z = c7639sQ.a instanceof InterfaceC5041ii;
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
            MP mp2 = C4962iQ.f;
            Ve3.g(c7639sQ, mp2, mmA);
            MP mp3 = C4962iQ.e;
            Ve3.g(c7639sQ, mp3, ab1N);
            MP mp4 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ, i, mp4);
            }
            MP mp5 = C4962iQ.d;
            Ve3.g(c7639sQ, mp5, interfaceC3170bi1C);
            C1309Mp c1309Mp = C8289uq0.Y;
            Ki3 ki3 = AbstractC8255ui.a;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ, 48);
            int i2 = c7639sQ.P;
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
            Ve3.g(c7639sQ, mp2, c3118bX1B);
            Ve3.g(c7639sQ, mp3, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp4);
            }
            Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
            C6986pz0 c6986pz0W = AbstractC6726p03.w();
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            AbstractC3760dw0.a(c6986pz0W, null, d.l(c2527Yh1, 18), C4506gi.c().q, c7639sQ, 432, 0);
            AbstractC4857i13.a(c7639sQ, d.l(c2527Yh1, 10));
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            MM mmA2 = KM.a(c6536oI, c1206Lp, c7639sQ, 0);
            int i3 = c7639sQ.P;
            AB1 ab1N3 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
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
            Ve3.g(c7639sQ, mp2, mmA2);
            Ve3.g(c7639sQ, mp3, ab1N3);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                mp = mp4;
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            } else {
                mp = mp4;
            }
            Ve3.g(c7639sQ, mp5, interfaceC3170bi1C3);
            C3064bK c3064bK = this.P;
            String str = c3064bK.b;
            c4506gi.a();
            MP mp6 = mp;
            DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ, 0, 0, 65530);
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            int i4 = this.Q;
            String strH = AbstractC5952m63.h(R.plurals.toolsui_code_file_count, i4, new Object[]{String.valueOf(i4)}, c7639sQ);
            String strG = Jh3.g(c3064bK.g, context);
            StringBuilder sb = new StringBuilder();
            AbstractC0707Gu0.p(sb, c3064bK.d, " · ", strH, " · ");
            sb.append(strG);
            String string = sb.toString();
            c4506gi.a();
            DA2.b(string, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
            c7639sQ.r(true);
            float f2 = 6;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
            C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ, 48);
            int i5 = c7639sQ.P;
            AB1 ab1N4 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
            Ve3.g(c7639sQ, mp2, c3118bX1B2);
            Ve3.g(c7639sQ, mp3, ab1N4);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp6);
            }
            Ve3.g(c7639sQ, mp5, interfaceC3170bi1C4);
            IH.g(this.R, null, false, null, null, null, null, null, null, AbstractC5220jO.m, c7639sQ, 805306368, 510);
            AbstractC4857i13.a(c7639sQ, d.l(c2527Yh1, f2));
            IH.g(this.S, null, !this.T, null, null, null, null, null, null, AbstractC5220jO.n, c7639sQ, 805306368, 506);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC4857i13.a(c7639sQ, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true));
            float f3 = 36;
            Ze3.a(this.U, d.l(c2527Yh1, f3), false, null, null, AbstractC5220jO.o, c7639sQ, 196656, 28);
            Ze3.a(this.V, d.l(c2527Yh1, f3), false, null, null, AbstractC5220jO.p, c7639sQ, 196656, 28);
            Ze3.a(this.W, d.l(c2527Yh1, f3), false, null, null, AbstractC5220jO.q, c7639sQ, 196656, 28);
            c7639sQ.r(true);
            c7639sQ.r(true);
        }
        return UG2.a;
    }
}
