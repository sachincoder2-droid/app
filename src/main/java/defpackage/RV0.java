package defpackage;

import androidx.compose.animation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class RV0 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ C0029Ag2 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ C5771lR2 S;
    public final /* synthetic */ List T;
    public final /* synthetic */ Double U;
    public final /* synthetic */ C3644dV0 V;
    public final /* synthetic */ InterfaceC0035Ai0 W;
    public final /* synthetic */ InterfaceC0139Bi0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RV0(boolean z, C0029Ag2 c0029Ag2, boolean z2, C5771lR2 c5771lR2, ArrayList arrayList, Double d, C3644dV0 c3644dV0, InterfaceC0035Ai0 interfaceC0035Ai0, C7081qK0 c7081qK0) {
        super(3);
        this.P = z;
        this.Q = c0029Ag2;
        this.R = z2;
        this.S = c5771lR2;
        this.T = arrayList;
        this.U = d;
        this.V = c3644dV0;
        this.W = interfaceC0035Ai0;
        this.X = c7081qK0;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x028f  */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C2527Yh1 c2527Yh1;
        String str;
        C2527Yh1 c2527Yh2;
        String str2;
        C7639sQ c7639sQ;
        NM nm = (NM) obj;
        C7639sQ c7639sQ2 = (C7639sQ) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 14) == 0) {
            iIntValue |= c7639sQ2.g(nm) ? 4 : 2;
        }
        int i = iIntValue;
        if ((i & 91) == 18 && c7639sQ2.F()) {
            c7639sQ2.V();
        } else {
            C1309Mp c1309Mp = C8289uq0.Y;
            C2527Yh1 c2527Yh3 = C2527Yh1.b;
            Ki3 ki3 = AbstractC8255ui.a;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ2, 48);
            int i2 = c7639sQ2.P;
            AB1 ab1N = c7639sQ2.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, c2527Yh3);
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
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ2, i2, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
            int i3 = c7639sQ2.P;
            AB1 ab1N2 = c7639sQ2.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, layoutWeightElement);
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
            Ve3.g(c7639sQ2, mp, mmA);
            Ve3.g(c7639sQ2, mp2, ab1N2);
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ2, i3, mp3);
            }
            Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C2);
            C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ2, 48);
            int i4 = c7639sQ2.P;
            AB1 ab1N3 = c7639sQ2.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ2, c2527Yh3);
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
            Ve3.g(c7639sQ2, mp, c3118bX1B2);
            Ve3.g(c7639sQ2, mp2, ab1N3);
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ2, i4, mp3);
            }
            Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C3);
            C5771lR2 c5771lR2 = this.S;
            String str3 = c5771lR2.a;
            ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(str3, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2B0, c7639sQ2, 0, 3072, 57338);
            c7639sQ2.b0(1115722440);
            List list = this.T;
            if (!list.isEmpty()) {
                c2527Yh1 = c2527Yh3;
                AbstractC4857i13.a(c7639sQ2, d.p(c2527Yh1, AbstractC7156qc1.a));
                C6986pz0 c6986pz0H0 = AbstractC6726p03.h0();
                String strH = AbstractC5952m63.h(R.plurals.toolsui_market_alerts_armed, list.size(), new Object[]{String.valueOf(list.size())}, c7639sQ2);
                c4506gi.a();
                AbstractC3760dw0.a(c6986pz0H0, strH, d.l(c2527Yh1, 12), C4506gi.c().q, c7639sQ2, 384, 0);
            } else {
                c2527Yh1 = c2527Yh3;
            }
            c7639sQ2.r(false);
            c7639sQ2.r(true);
            C0029Ag2 c0029Ag2 = this.Q;
            if (c0029Ag2 == null || (str = c0029Ag2.b) == null) {
                str = c5771lR2.b;
            }
            ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            C2527Yh1 c2527Yh4 = c2527Yh1;
            DA2.b(str, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2B1, c7639sQ2, 0, 3072, 57338);
            c7639sQ2.r(true);
            c7639sQ2.b0(-1695947507);
            boolean z2 = this.R;
            if (c0029Ag2 != null) {
                List list2 = c0029Ag2.j;
                if (list2.size() > 2) {
                    ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Double.valueOf(((C2597Yz) it.next()).e));
                    }
                    c2527Yh2 = c2527Yh4;
                    AbstractC7864tF0.b(arrayList, z2, d.f(d.p(c2527Yh2, 72), 30), c7639sQ2, 392);
                    AbstractC4857i13.a(c7639sQ2, d.p(c2527Yh2, AbstractC7156qc1.c));
                } else {
                    c2527Yh2 = c2527Yh4;
                }
            } else {
                c2527Yh2 = c2527Yh4;
            }
            c7639sQ2.r(false);
            MM mmA2 = KM.a(AbstractC8255ui.c, C8289uq0.c0, c7639sQ2, 48);
            int i5 = c7639sQ2.P;
            AB1 ab1N4 = c7639sQ2.n();
            InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ2, c2527Yh2);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD1 = C4962iQ.b;
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ2.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD1);
            } else {
                c7639sQ2.o0();
            }
            Ve3.g(c7639sQ2, C4962iQ.f, mmA2);
            Ve3.g(c7639sQ2, C4962iQ.e, ab1N4);
            MP mp5 = C4962iQ.g;
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ2, i5, mp5);
            }
            Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C4);
            if (c0029Ag2 == null) {
                str2 = "—";
            } else {
                double d = c0029Ag2.d;
                str2 = (Double.isNaN(d) || Double.isInfinite(d)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
            }
            String str4 = str2;
            ZA2 za2B2 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
            C4506gi.a.a();
            DA2.b(str4, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ2, 0, 0, 65530);
            c7639sQ2.b0(-489251097);
            Double d2 = this.U;
            if (d2 != null) {
                DA2.b(AbstractC9264yU0.F(d2.doubleValue()), null, AbstractC7864tF0.i(z2), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ2, 0, 0, 65530);
                c7639sQ = c7639sQ2;
            } else {
                c7639sQ = c7639sQ2;
            }
            c7639sQ.r(false);
            c7639sQ.r(true);
            c7639sQ.r(true);
            a.b(nm, this.P, null, null, null, null, ZF2.m(1463956249, c7639sQ, new C3261c4(this.S, this.Q, this.V, this.W, (C7081qK0) this.X, 7)), c7639sQ, (i & 14) | 1572864);
        }
        return UG2.a;
    }
}
