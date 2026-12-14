package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: yU0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9264yU0 {
    public static volatile Handler a;
    public static final C2659Zo1 b = new C2659Zo1("NO_DECISION", 7);

    public static final void A(int i, int i2, int[] iArr) {
        AbstractC5255jW2.l(i2 >= 0);
        iArr[(i * 5) + 3] = i2;
    }

    public static final void B(int i, int i2, int[] iArr) {
        AbstractC5255jW2.l(i2 >= 0 && i2 < 67108863);
        int i3 = (i * 5) + 1;
        iArr[i3] = i2 | (iArr[i3] & (-67108864));
    }

    public static final int C(int i) {
        switch (i) {
            case 0:
                return 0;
            case 1:
            case 2:
            case 4:
                return 1;
            case 3:
            case 5:
            case 6:
                return 2;
            default:
                return 3;
        }
    }

    public static Handler D() {
        if (a != null) {
            return a;
        }
        synchronized (AbstractC9264yU0.class) {
            try {
                if (a == null) {
                    a = Ub3.d(Looper.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return a;
    }

    public static final int E(int i, int i2, ArrayList arrayList) {
        int size = arrayList.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            int i5 = ((C5695l9) arrayList.get(i4)).a;
            if (i5 < 0) {
                i5 += i2;
            }
            int iC = AbstractC2894ag3.c(i5, i);
            if (iC < 0) {
                i3 = i4 + 1;
            } else {
                if (iC <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static final String F(double d) {
        return NK.g(d >= 0.0d ? "+" : "", (Double.isNaN(d) || Double.isInfinite(d)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)), "%");
    }

    public static final void a(C3644dV0 c3644dV0, HV0 hv0, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-1180777596);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu = ((DQ) objQ).O;
        c7639sQ.b0(-1154411992);
        Object objQ2 = c7639sQ.Q();
        H53 h53 = H53.Y;
        if (objQ2 == c6536oI) {
            objQ2 = T03.h("", h53);
            c7639sQ.l0(objQ2);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
        Object objI = AbstractC9355yo2.i(-1154410430, c7639sQ, false);
        if (objI == c6536oI) {
            objI = T03.h(Q50.O, h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
        Object objI2 = AbstractC9355yo2.i(-1154407925, c7639sQ, false);
        if (objI2 == c6536oI) {
            objI2 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI2);
        }
        InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
        Object objI3 = AbstractC9355yo2.i(-1154406200, c7639sQ, false);
        if (objI3 == c6536oI) {
            objI3 = T03.h("", h53);
            c7639sQ.l0(objI3);
        }
        c7639sQ.r(false);
        AbstractC4743hb3.b(null, null, null, 0L, null, 0.0f, null, ZF2.m(-874528300, c7639sQ, new X4(interfaceC6123mk1, (C3639dU) wu, interfaceC6123mk3, (InterfaceC6123mk1) objI3, c3644dV0, (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b), interfaceC6123mk2, hv0)), c7639sQ, 12582912, 127);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8602w1(c3644dV0, hv0, i, 25);
        }
    }

    public static final void b(C6727p1 c6727p1, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(42957805);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(c6727p1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C4506gi c4506gi = C4506gi.a;
            F91 f91C = C4506gi.c();
            c4506gi.a();
            long j = C4506gi.c().m;
            c4506gi.a();
            long jL = Qh3.l(f91C.t ? 0.22f : 0.16f, C4506gi.c().h, j);
            c4506gi.a();
            Z93.a(interfaceC0035Ai0, new WZ(3), ZF2.m(-1080549962, c7639sQ, new C6316nU(0.82f * ((Configuration) c7639sQ.l(AndroidCompositionLocals_androidKt.a)).screenHeightDp, RW1.b(C4506gi.b().P * 24), jL, j, f91C, interfaceC0035Ai0, c6727p1)), c7639sQ, ((i3 >> 3) & 14) | 432, 0);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8076u3(c6727p1, interfaceC0035Ai0, i, 5);
        }
    }

    public static final void c(int i, C7639sQ c7639sQ) {
        c7639sQ.d0(-1421468044);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(1665349133);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = VV0.k.g(context);
                c7639sQ.l0(objQ);
            }
            VV0 vv0 = (VV0) objQ;
            Object objI = AbstractC9355yo2.i(1665351124, c7639sQ, false);
            if (objI == c6536oI) {
                objI = WD2.i.s(context);
                c7639sQ.l0(objI);
            }
            WD2 wd2 = (WD2) objI;
            Object objI2 = AbstractC9355yo2.i(1665353091, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = new C3644dV0();
                c7639sQ.l0(objI2);
            }
            C3644dV0 c3644dV0 = (C3644dV0) objI2;
            c7639sQ.r(false);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ2).O;
            InterfaceC6123mk1 interfaceC6123mk1F = I2.f(vv0.d, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F2 = I2.f(vv0.f, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F3 = I2.f(vv0.h, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F4 = I2.f(wd2.d, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F5 = I2.f(wd2.f, c7639sQ);
            c7639sQ.b0(1665366514);
            Object objQ3 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (objQ3 == c6536oI) {
                objQ3 = T03.h(EnumC9099xr2.WATCHLIST, h53);
                c7639sQ.l0(objQ3);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ3;
            Object objI3 = AbstractC9355yo2.i(1665368486, c7639sQ, false);
            R50 r50 = R50.O;
            if (objI3 == c6536oI) {
                objI3 = T03.h(r50, h53);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(1665371110, c7639sQ, false);
            if (objI4 == c6536oI) {
                objI4 = T03.h(r50, h53);
                c7639sQ.l0(objI4);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI4;
            Object objI5 = AbstractC9355yo2.i(1665373705, c7639sQ, false);
            if (objI5 == c6536oI) {
                objI5 = T03.h(Boolean.TRUE, h53);
                c7639sQ.l0(objI5);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI5;
            Object objI6 = AbstractC9355yo2.i(1665375527, c7639sQ, false);
            if (objI6 == c6536oI) {
                objI6 = T03.h(0L, h53);
                c7639sQ.l0(objI6);
            }
            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI6;
            c7639sQ.r(false);
            A03.f((List) interfaceC6123mk1F.getValue(), (List) interfaceC6123mk1F2.getValue(), new EV0(c3644dV0, interfaceC6123mk4, interfaceC6123mk1F, interfaceC6123mk1F2, interfaceC6123mk3, interfaceC6123mk2, interfaceC6123mk5, null), c7639sQ);
            A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(-1077285314, c7639sQ, new C2732a50(c3644dV0, interfaceC6123mk3, interfaceC6123mk5, interfaceC6123mk4, (C3639dU) wu, interfaceC6123mk1F, interfaceC6123mk1F2, interfaceC6123mk2, interfaceC6123mk1, interfaceC6123mk1F3, vv0, context, interfaceC6123mk1F4, interfaceC6123mk1F5)), c7639sQ, 196608, 31);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7524s(i, 25);
        }
    }

    public static final void d(C3495cw2 c3495cw2, C7639sQ c7639sQ, int i) {
        C7639sQ c7639sQ2 = c7639sQ;
        c7639sQ2.d0(-1442107438);
        if ((((i & 14) == 0 ? (c7639sQ2.g(c3495cw2) ? 4 : 2) | i : i) & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            String strI = AbstractC5952m63.i(R.string.toolsui_market_support, c7639sQ2);
            String strI2 = AbstractC5952m63.i(R.string.toolsui_market_resistance, c7639sQ2);
            String strI3 = AbstractC5952m63.i(R.string.toolsui_market_range52, c7639sQ2);
            String strI4 = AbstractC5952m63.i(R.string.toolsui_market_one_month, c7639sQ2);
            C3348cO0 c3348cO0 = new C3348cO0();
            boolean z = true;
            Double d = c3495cw2.e;
            String str = "?";
            if (d != null) {
                double dDoubleValue = d.doubleValue();
                c3348cO0.add(new C5911ly1("RSI(14)", (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1))));
            }
            Double d2 = c3495cw2.c;
            if (d2 != null) {
                double dDoubleValue2 = d2.doubleValue();
                c3348cO0.add(new C5911ly1("SMA50", (Double.isNaN(dDoubleValue2) || Double.isInfinite(dDoubleValue2)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue2)}, 1))));
            }
            Double d3 = c3495cw2.d;
            if (d3 != null) {
                double dDoubleValue3 = d3.doubleValue();
                c3348cO0.add(new C5911ly1("SMA200", (Double.isNaN(dDoubleValue3) || Double.isInfinite(dDoubleValue3)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue3)}, 1))));
            }
            Double d4 = c3495cw2.p;
            if (d4 != null) {
                double dDoubleValue4 = d4.doubleValue();
                c3348cO0.add(new C5911ly1(strI, (Double.isNaN(dDoubleValue4) || Double.isInfinite(dDoubleValue4)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue4)}, 1))));
            }
            Double d5 = c3495cw2.q;
            if (d5 != null) {
                double dDoubleValue5 = d5.doubleValue();
                c3348cO0.add(new C5911ly1(strI2, (Double.isNaN(dDoubleValue5) || Double.isInfinite(dDoubleValue5)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue5)}, 1))));
            }
            Double d6 = c3495cw2.l;
            if (d6 != null) {
                double dDoubleValue6 = d6.doubleValue();
                c3348cO0.add(new C5911ly1(strI3, ((Double.isNaN(dDoubleValue6) || Double.isInfinite(dDoubleValue6)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue6)}, 1))).concat("%")));
            }
            Double d7 = c3495cw2.n;
            if (d7 != null) {
                c3348cO0.add(new C5911ly1(strI4, F(d7.doubleValue())));
            }
            Double d8 = c3495cw2.i;
            if (d8 != null) {
                double dDoubleValue7 = d8.doubleValue();
                if (!Double.isNaN(dDoubleValue7) && !Double.isInfinite(dDoubleValue7)) {
                    str = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue7)}, 1));
                }
                c3348cO0.add(new C5911ly1("ATR", str.concat("%")));
            }
            C3348cO0 c3348cO0C = AbstractC6820pM.c(c3348cO0);
            Ki3 ki3 = AbstractC8255ui.a;
            C7184qi c7184qiG = AbstractC8255ui.g(AbstractC7156qc1.a);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C1206Lp c1206Lp = C8289uq0.a0;
            int i2 = 6;
            MM mmA = KM.a(c7184qiG, c1206Lp, c7639sQ2, 6);
            int i3 = c7639sQ2.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z2 = c7639sQ2.a instanceof InterfaceC5041ii;
            if (!z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ2, C4962iQ.f, mmA);
            Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ2, i3, mp);
            }
            Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
            c7639sQ2.b0(-1546636235);
            for (List<C5911ly1> list : AbstractC6552oM.u0(c3348cO0C, 2, 2, true)) {
                Ki3 ki4 = AbstractC8255ui.a;
                C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(AbstractC7156qc1.b), C8289uq0.X, c7639sQ2, i2);
                int i4 = c7639sQ2.P;
                AB1 ab1N2 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD1 = C4962iQ.b;
                if (!z2) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ2.O) {
                    c7639sQ2.m(c4643hD1);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ2, C4962iQ.f, c3118bX1B);
                Ve3.g(c7639sQ2, C4962iQ.e, ab1N2);
                MP mp2 = C4962iQ.g;
                if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                    AbstractC6494o8.n(i4, c7639sQ2, i4, mp2);
                }
                Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C2);
                c7639sQ2.b0(-1677053818);
                for (C5911ly1 c5911ly1 : list) {
                    String str2 = (String) c5911ly1.O;
                    String str3 = (String) c5911ly1.P;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), z);
                    MM mmA2 = KM.a(AbstractC8255ui.c, c1206Lp, c7639sQ2, 0);
                    int i5 = c7639sQ2.P;
                    AB1 ab1N3 = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ2, layoutWeightElement);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD2 = C4962iQ.b;
                    if (!z2) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD2);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ2, C4962iQ.f, mmA2);
                    Ve3.g(c7639sQ2, C4962iQ.e, ab1N3);
                    MP mp3 = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                        AbstractC6494o8.n(i5, c7639sQ2, i5, mp3);
                    }
                    Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C3);
                    ZA2 za2R = C6536oI.R();
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(str2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R, c7639sQ, 0, 0, 65530);
                    ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                    c4506gi.a();
                    DA2.b(str3, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                    c7639sQ.r(true);
                    z = true;
                    z2 = z2;
                    i2 = 6;
                    c1206Lp = c1206Lp;
                    c2527Yh1 = c2527Yh1;
                    c7639sQ2 = c7639sQ;
                }
                C7639sQ c7639sQ3 = c7639sQ2;
                boolean z3 = z2;
                int i6 = i2;
                C1206Lp c1206Lp2 = c1206Lp;
                boolean z4 = z;
                C2527Yh1 c2527Yh2 = c2527Yh1;
                c7639sQ3.r(false);
                c7639sQ3.b0(-1677043710);
                if (list.size() == z4) {
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    AbstractC4857i13.a(c7639sQ3, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), z4));
                }
                c7639sQ3.r(false);
                c7639sQ3.r(z4);
                z = z4;
                z2 = z3;
                i2 = i6;
                c1206Lp = c1206Lp2;
                c2527Yh1 = c2527Yh2;
                c7639sQ2 = c7639sQ3;
            }
            C7639sQ c7639sQ4 = c7639sQ2;
            c7639sQ4.r(false);
            c7639sQ4.r(z);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7550s5(c3495cw2, i, 13);
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:57:0x012d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0132  */
    /* JADX WARN: Code duplicated, block: B:63:0x013a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0143  */
    /* JADX WARN: Code duplicated, block: B:68:0x0147  */
    /* JADX WARN: Code duplicated, block: B:72:0x0195  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x0085, please report this as an issue */
    public static final void e(String str, InterfaceC0139Bi0 interfaceC0139Bi0, String str2, InterfaceC3170bi1 interfaceC3170bi1, boolean z, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        boolean z2;
        int i4;
        boolean z3;
        boolean z4;
        Object objQ;
        boolean z5;
        BO1 bo1V;
        c7639sQ.d0(1635537031);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= c7639sQ.i(interfaceC0139Bi0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= c7639sQ.g(str2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i3 |= c7639sQ.g(interfaceC3170bi1) ? 2048 : 1024;
        }
        int i5 = i2 & 16;
        if (i5 == 0) {
            if ((i & 57344) == 0) {
                z2 = z;
                i3 |= c7639sQ.h(z2) ? 16384 : 8192;
            }
            if ((46811 & i3) == 9362 || !c7639sQ.F()) {
                if (i5 != 0) {
                    z2 = true;
                }
                C4506gi c4506gi = C4506gi.a;
                c4506gi.a();
                QW1 qw1B = RW1.b(C4506gi.b().P * 14);
                ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                c4506gi.a();
                ZA2 za2B = ZA2.b(za2B0, C4506gi.c().p, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
                c4506gi.a();
                C0453Ei2 c0453Ei2 = new C0453Ei2(C4506gi.c().k);
                if (z2) {
                    i4 = 9;
                } else {
                    i4 = 1;
                }
                C9476zG0 c9476zG0 = new C9476zG0(0, null, i4, 0, 123);
                InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(interfaceC3170bi1, qw1B);
                c4506gi.a();
                InterfaceC3170bi1 interfaceC3170bi1B = a.b(interfaceC3170bi1A, C4506gi.c().i, AbstractC5416k63.a);
                c4506gi.a();
                InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(C4401gJ2.b(1, C4506gi.c().j, interfaceC3170bi1B, qw1B), AbstractC7156qc1.c, AbstractC7156qc1.b);
                c7639sQ.b0(-1350715802);
                if ((i3 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | ((57344 & i3) == 16384);
                objQ = c7639sQ.Q();
                if (z4 || objQ == C6300nQ.a) {
                    objQ = new NV0(interfaceC0139Bi0, z2);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                AbstractC7213qp.a(str, (InterfaceC0139Bi0) objQ, interfaceC3170bi1N, false, false, za2B, c9476zG0, null, true, 0, 0, null, null, null, c0453Ei2, ZF2.m(1792710205, c7639sQ, new C1306Mo0(str, 1, str2)), c7639sQ, (i3 & 14) | 100663296, 196608, 16024);
                z5 = z2;
            } else {
                c7639sQ.V();
                z5 = z2;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C0962Jg(str, interfaceC0139Bi0, str2, interfaceC3170bi1, z5, i, i2);
            }
        }
        i3 |= 24576;
        z2 = z;
        if ((46811 & i3) == 9362) {
            if (i5 != 0) {
                z2 = true;
            }
            C4506gi c4506gi2 = C4506gi.a;
            c4506gi2.a();
            QW1 qw1B2 = RW1.b(C4506gi.b().P * 14);
            ZA2 za2B1 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
            c4506gi2.a();
            ZA2 za2B2 = ZA2.b(za2B1, C4506gi.c().p, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
            c4506gi2.a();
            C0453Ei2 c0453Ei3 = new C0453Ei2(C4506gi.c().k);
            if (z2) {
                i4 = 9;
            } else {
                i4 = 1;
            }
            C9476zG0 c9476zG1 = new C9476zG0(0, null, i4, 0, 123);
            InterfaceC3170bi1 interfaceC3170bi1A2 = AbstractC7183qh3.a(interfaceC3170bi1, qw1B2);
            c4506gi2.a();
            InterfaceC3170bi1 interfaceC3170bi1B2 = a.b(interfaceC3170bi1A2, C4506gi.c().i, AbstractC5416k63.a);
            c4506gi2.a();
            InterfaceC3170bi1 interfaceC3170bi1N2 = androidx.compose.foundation.layout.a.n(C4401gJ2.b(1, C4506gi.c().j, interfaceC3170bi1B2, qw1B2), AbstractC7156qc1.c, AbstractC7156qc1.b);
            c7639sQ.b0(-1350715802);
            if ((i3 & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z3 | ((57344 & i3) == 16384);
            objQ = c7639sQ.Q();
            if (z4) {
                objQ = new NV0(interfaceC0139Bi0, z2);
                c7639sQ.l0(objQ);
            } else {
                objQ = new NV0(interfaceC0139Bi0, z2);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            AbstractC7213qp.a(str, (InterfaceC0139Bi0) objQ, interfaceC3170bi1N2, false, false, za2B2, c9476zG1, null, true, 0, 0, null, null, null, c0453Ei3, ZF2.m(1792710205, c7639sQ, new C1306Mo0(str, 1, str2)), c7639sQ, (i3 & 14) | 100663296, 196608, 16024);
            z5 = z2;
        } else {
            if (i5 != 0) {
                z2 = true;
            }
            C4506gi c4506gi3 = C4506gi.a;
            c4506gi3.a();
            QW1 qw1B3 = RW1.b(C4506gi.b().P * 14);
            ZA2 za2B3 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
            c4506gi3.a();
            ZA2 za2B4 = ZA2.b(za2B3, C4506gi.c().p, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
            c4506gi3.a();
            C0453Ei2 c0453Ei4 = new C0453Ei2(C4506gi.c().k);
            if (z2) {
                i4 = 9;
            } else {
                i4 = 1;
            }
            C9476zG0 c9476zG2 = new C9476zG0(0, null, i4, 0, 123);
            InterfaceC3170bi1 interfaceC3170bi1A3 = AbstractC7183qh3.a(interfaceC3170bi1, qw1B3);
            c4506gi3.a();
            InterfaceC3170bi1 interfaceC3170bi1B3 = a.b(interfaceC3170bi1A3, C4506gi.c().i, AbstractC5416k63.a);
            c4506gi3.a();
            InterfaceC3170bi1 interfaceC3170bi1N3 = androidx.compose.foundation.layout.a.n(C4401gJ2.b(1, C4506gi.c().j, interfaceC3170bi1B3, qw1B3), AbstractC7156qc1.c, AbstractC7156qc1.b);
            c7639sQ.b0(-1350715802);
            if ((i3 & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z3 | ((57344 & i3) == 16384);
            objQ = c7639sQ.Q();
            if (z4) {
                objQ = new NV0(interfaceC0139Bi0, z2);
                c7639sQ.l0(objQ);
            } else {
                objQ = new NV0(interfaceC0139Bi0, z2);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            AbstractC7213qp.a(str, (InterfaceC0139Bi0) objQ, interfaceC3170bi1N3, false, false, za2B4, c9476zG2, null, true, 0, 0, null, null, null, c0453Ei4, ZF2.m(1792710205, c7639sQ, new C1306Mo0(str, 1, str2)), c7639sQ, (i3 & 14) | 100663296, 196608, 16024);
            z5 = z2;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0962Jg(str, interfaceC0139Bi0, str2, interfaceC3170bi1, z5, i, i2);
        }
    }

    public static final void f(EnumC3849eF2 enumC3849eF2, C7639sQ c7639sQ, int i) {
        int i2;
        C5911ly1 c5911ly1;
        int i3;
        c7639sQ.d0(-997015886);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(enumC3849eF2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            int iOrdinal = enumC3849eF2.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                C6986pz0 c6986pz0B = AbstractC3409cc3.c;
                if (c6986pz0B == null) {
                    C6450nz0 c6450nz0 = new C6450nz0("Rounded.TrendingUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i4 = ZJ2.a;
                    C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
                    C0724Gy1 c0724Gy1D = NK.d(16.85f, 6.85f, 1.44f, 1.44f);
                    c0724Gy1D.h(-4.88f, 4.88f);
                    c0724Gy1D.h(-3.29f, -3.29f);
                    c0724Gy1D.d(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                    c0724Gy1D.h(-6.0f, 6.01f);
                    c0724Gy1D.d(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                    c0724Gy1D.d(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                    c0724Gy1D.g(9.41f, 12.0f);
                    c0724Gy1D.h(3.29f, 3.29f);
                    c0724Gy1D.d(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                    c0724Gy1D.h(5.59f, -5.58f);
                    c0724Gy1D.h(1.44f, 1.44f);
                    c0724Gy1D.d(0.31f, 0.31f, 0.85f, 0.09f, 0.85f, -0.35f);
                    c0724Gy1D.l(6.5f);
                    c0724Gy1D.d(0.01f, -0.28f, -0.21f, -0.5f, -0.49f, -0.5f);
                    c0724Gy1D.f(-4.29f);
                    c0724Gy1D.d(-0.45f, 0.0f, -0.67f, 0.54f, -0.36f, 0.85f);
                    c0724Gy1D.b();
                    C6450nz0.a(c6450nz0, c0724Gy1D.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                    c6986pz0B = c6450nz0.b();
                    AbstractC3409cc3.c = c6986pz0B;
                }
                C4506gi.a.a();
                c5911ly1 = new C5911ly1(c6986pz0B, new C8427vM(C4506gi.c().n));
            } else if (iOrdinal == 2) {
                C6986pz0 c6986pz0B2 = AbstractC2874ac3.a;
                if (c6986pz0B2 == null) {
                    C6450nz0 c6450nz1 = new C6450nz0("Rounded.TrendingFlat", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i5 = ZJ2.a;
                    C0453Ei2 c0453Ei3 = new C0453Ei2(C8427vM.b);
                    C0724Gy1 c0724Gy1D2 = NK.d(21.65f, 11.65f, -2.79f, -2.79f);
                    c0724Gy1D2.d(-0.32f, -0.32f, -0.86f, -0.1f, -0.86f, 0.35f);
                    c0724Gy1D2.l(11.0f);
                    c0724Gy1D2.e(4.0f);
                    c0724Gy1D2.d(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                    c0724Gy1D2.k(0.45f, 1.0f, 1.0f, 1.0f);
                    c0724Gy1D2.f(14.0f);
                    c0724Gy1D2.m(1.79f);
                    c0724Gy1D2.d(0.0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f);
                    c0724Gy1D2.h(2.79f, -2.79f);
                    c0724Gy1D2.d(0.2f, -0.19f, 0.2f, -0.51f, 0.01f, -0.7f);
                    c0724Gy1D2.b();
                    C6450nz0.a(c6450nz1, c0724Gy1D2.O, "", c0453Ei3, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                    c6986pz0B2 = c6450nz1.b();
                    AbstractC2874ac3.a = c6986pz0B2;
                }
                C4506gi.a.a();
                c5911ly1 = new C5911ly1(c6986pz0B2, new C8427vM(C4506gi.c().q));
            } else {
                if (iOrdinal != 3 && iOrdinal != 4) {
                    throw new C6288nN();
                }
                C6986pz0 c6986pz0B3 = Yb3.b;
                if (c6986pz0B3 == null) {
                    C6450nz0 c6450nz2 = new C6450nz0("Rounded.TrendingDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i6 = ZJ2.a;
                    C0453Ei2 c0453Ei4 = new C0453Ei2(C8427vM.b);
                    C0724Gy1 c0724Gy1D3 = NK.d(16.85f, 17.15f, 1.44f, -1.44f);
                    c0724Gy1D3.h(-4.88f, -4.88f);
                    c0724Gy1D3.h(-3.29f, 3.29f);
                    c0724Gy1D3.d(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
                    c0724Gy1D3.h(-6.0f, -6.01f);
                    c0724Gy1D3.d(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
                    c0724Gy1D3.d(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
                    c0724Gy1D3.g(9.41f, 12.0f);
                    c0724Gy1D3.h(3.29f, -3.29f);
                    c0724Gy1D3.d(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
                    c0724Gy1D3.h(5.59f, 5.58f);
                    c0724Gy1D3.h(1.44f, -1.44f);
                    c0724Gy1D3.d(0.31f, -0.31f, 0.85f, -0.09f, 0.85f, 0.35f);
                    c0724Gy1D3.m(4.29f);
                    c0724Gy1D3.d(0.0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f);
                    c0724Gy1D3.e(17.2f);
                    c0724Gy1D3.d(-0.44f, 0.01f, -0.66f, -0.53f, -0.35f, -0.84f);
                    c0724Gy1D3.b();
                    C6450nz0.a(c6450nz2, c0724Gy1D3.O, "", c0453Ei4, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                    c6986pz0B3 = c6450nz2.b();
                    Yb3.b = c6986pz0B3;
                }
                C4506gi.a.a();
                c5911ly1 = new C5911ly1(c6986pz0B3, new C8427vM(C4506gi.c().o));
            }
            C6986pz0 c6986pz0 = (C6986pz0) c5911ly1.O;
            long j = ((C8427vM) c5911ly1.P).a;
            QW1 qw1B = RW1.b(999);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1B = a.b(AbstractC7183qh3.a(c2527Yh1, qw1B), C8427vM.b(0.12f, j), AbstractC5416k63.a);
            float f = AbstractC7156qc1.c;
            float f2 = AbstractC7156qc1.a;
            InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(interfaceC3170bi1B, f, f2);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            int i7 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, 14), j, c7639sQ, 432, 0);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f2));
            int iOrdinal2 = enumC3849eF2.ordinal();
            if (iOrdinal2 == 0) {
                i3 = R.string.toolsui_market_trend_strong_up;
            } else if (iOrdinal2 == 1) {
                i3 = R.string.toolsui_market_trend_up;
            } else if (iOrdinal2 == 2) {
                i3 = R.string.toolsui_market_trend_sideways;
            } else if (iOrdinal2 == 3) {
                i3 = R.string.toolsui_market_trend_down;
            } else {
                if (iOrdinal2 != 4) {
                    throw new C6288nN();
                }
                i3 = R.string.toolsui_market_trend_strong_down;
            }
            DA2.b(AbstractC5952m63.i(i3, c7639sQ), null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7550s5(enumC3849eF2, i, 14);
        }
    }

    public static final void g(C5771lR2 c5771lR2, C0029Ag2 c0029Ag2, ArrayList arrayList, boolean z, C3644dV0 c3644dV0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, C7081qK0 c7081qK0, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-544190831);
        Double dA = c0029Ag2 != null ? c0029Ag2.a() : null;
        AbstractC4743hb3.b(null, interfaceC0035Ai0, null, 0L, null, 0.0f, null, ZF2.m(557721153, c7639sQ, new RV0(z, c0029Ag2, (dA != null ? dA.doubleValue() : 0.0d) >= 0.0d, c5771lR2, arrayList, dA, c3644dV0, interfaceC0035Ai1, c7081qK0)), c7639sQ, ((i >> 12) & 112) | 12582912, 125);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2105Ug(c5771lR2, c0029Ag2, arrayList, z, c3644dV0, interfaceC0035Ai0, interfaceC0035Ai1, c7081qK0, i);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r34v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r34v0 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r34v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r34v0 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$0(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r34v0 sQ, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    public static final void h(C4357g9 c4357g9, List list, boolean z, boolean z2, C7639sQ c7639sQ, int i) {
        C2527Yh1 c2527Yh1;
        c7639sQ.d0(888962539);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        c7639sQ.b0(904740472);
        Object objQ = c7639sQ.Q();
        Object obj = C6300nQ.a;
        H53 h53 = H53.Y;
        if (objQ == obj) {
            objQ = T03.h("", h53);
            c7639sQ.l0(objQ);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
        Object objI = AbstractC9355yo2.i(904742211, c7639sQ, false);
        if (objI == obj) {
            objI = T03.h(null, h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
        c7639sQ.r(false);
        c7639sQ.b0(904745017);
        C2527Yh1 c2527Yh2 = C2527Yh1.b;
        if (c4357g9 != null) {
            AbstractC4743hb3.b(null, null, null, 0L, null, 0.0f, null, ZF2.m(1072899702, c7639sQ, new CV0(c4357g9, 0)), c7639sQ, 12582912, 127);
            c2527Yh1 = c2527Yh2;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.d));
        } else {
            c2527Yh1 = c2527Yh2;
        }
        c7639sQ.r(r13);
        JN jnM = ZF2.m(-2110918245, c7639sQ, new C5456kG(interfaceC6123mk1, context, z, z2));
        C2527Yh1 c2527Yh3 = c2527Yh1;
        AbstractC4743hb3.b(null, null, null, 0L, null, 0.0f, null, jnM, c7639sQ, 12582912, 127);
        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh3, AbstractC7156qc1.d));
        if (list.isEmpty()) {
            c7639sQ.b0(-2014706642);
            AbstractC4743hb3.b(null, null, null, 0L, null, 0.0f, null, MO.f, c7639sQ, 12582912, 127);
            c7639sQ.r(false);
        } else {
            c7639sQ.b0(-2014562802);
            String strI = AbstractC5952m63.i(R.string.toolsui_market_recent_reports, c7639sQ);
            ZA2 za2P = C6536oI.P();
            C4506gi.a.a();
            DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P, c7639sQ, 0, 0, 65530);
            float f = AbstractC7156qc1.b;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh3, f));
            MM mmA = KM.a(AbstractC8255ui.g(f), C8289uq0.a0, c7639sQ, 6);
            int i2 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh3);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw 0;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, mmA);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            c7639sQ.b0(1614835062);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C4357g9 c4357g10 = (C4357g9) it.next();
                AbstractC4743hb3.b(null, new C1458Oa0(17, c4357g10, interfaceC6123mk2), null, 0L, null, 0.0f, null, ZF2.m(-1769457945, c7639sQ, new C4064f4(13, c4357g10, interfaceC6123mk2)), c7639sQ, 12582912, 125);
            }
            AbstractC9355yo2.l(c7639sQ, false, true, false);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new ES(c4357g9, list, z, z2, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void i(Map map, C7639sQ c7639sQ, int i) {
        String str;
        C7639sQ c7639sQ2 = c7639sQ;
        c7639sQ2.d0(-1415367510);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        int i2 = 0;
        int i3 = 1;
        InterfaceC3170bi1 interfaceC3170bi1B = AbstractC9058xh3.b(d.d(c2527Yh1, 1.0f), AbstractC9058xh3.c(0, c7639sQ2, 0, 1));
        Ki3 ki3 = AbstractC8255ui.a;
        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(AbstractC7156qc1.b), C8289uq0.X, c7639sQ2, 6);
        int i4 = c7639sQ2.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1B);
        InterfaceC5228jQ.g.getClass();
        C4643hD0 c4643hD0 = C4962iQ.b;
        boolean z = c7639sQ2.a instanceof InterfaceC5041ii;
        if (!z) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ2.O) {
            c7639sQ2.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ2, C4962iQ.f, c3118bX1B);
        Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
        MP mp = C4962iQ.g;
        if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
            AbstractC6494o8.n(i4, c7639sQ2, i4, mp);
        }
        Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
        c7639sQ2.b0(-1088360172);
        for (String str2 : C3644dV0.c) {
            C0029Ag2 c0029Ag2 = (C0029Ag2) map.get(str2);
            Double dA = c0029Ag2 != null ? c0029Ag2.a() : null;
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            QW1 qw1B = RW1.b(C4506gi.b().P * 14);
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(c2527Yh1, qw1B);
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1B2 = a.b(interfaceC3170bi1A, C4506gi.c().i, AbstractC5416k63.a);
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1P = d.p(androidx.compose.foundation.layout.a.n(C4401gJ2.b(i3, C4506gi.c().j, interfaceC3170bi1B2, qw1B), AbstractC7156qc1.c, AbstractC7156qc1.b), 104);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, i2);
            int i5 = c7639sQ2.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1P);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD1 = C4962iQ.b;
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD1);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ2, C4962iQ.f, mmA);
            Ve3.g(c7639sQ2, C4962iQ.e, ab1N2);
            MP mp2 = C4962iQ.g;
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ2, i5, mp2);
            }
            Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C2);
            String str3 = (String) C3644dV0.d.get(str2);
            if (str3 != null) {
                str2 = str3;
            }
            ZA2 za2R = C6536oI.R();
            c4506gi.a();
            boolean z2 = z;
            C2527Yh1 c2527Yh2 = c2527Yh1;
            DA2.b(str2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2R, c7639sQ, 0, 3072, 57338);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, 2));
            if (c0029Ag2 == null) {
                str = "—";
            } else {
                double d = c0029Ag2.d;
                str = (Double.isNaN(d) || Double.isInfinite(d)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
            }
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2B0, c7639sQ, 0, 3072, 57338);
            c7639sQ.b0(890726763);
            if (dA != null) {
                DA2.b(F(dA.doubleValue()), null, AbstractC7864tF0.i(dA.doubleValue() >= 0.0d), 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, C6536oI.R(), c7639sQ, 0, 3072, 57338);
            }
            c7639sQ.r(false);
            c7639sQ.r(true);
            i2 = 0;
            i3 = 1;
            c2527Yh1 = c2527Yh2;
            z = z2;
            c7639sQ2 = c7639sQ;
        }
        BO1 bo1G = AbstractC9355yo2.g(c7639sQ2, i2, i3);
        if (bo1G != null) {
            bo1G.d = new C7550s5(map, i, 12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object j(C3644dV0 c3644dV0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC4174fU interfaceC4174fU) {
        MV0 mv0;
        C3644dV0 c3644dV1;
        List list;
        InterfaceC6123mk1 interfaceC6123mk7;
        InterfaceC6123mk1 interfaceC6123mk8;
        InterfaceC6123mk1 interfaceC6123mk9;
        Map map;
        if (interfaceC4174fU instanceof MV0) {
            mv0 = (MV0) interfaceC4174fU;
            int i = mv0.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                mv0.Y = i - Integer.MIN_VALUE;
            } else {
                mv0 = new MV0(interfaceC4174fU);
            }
        } else {
            mv0 = new MV0(interfaceC4174fU);
        }
        Object objB = mv0.X;
        XU xu = XU.O;
        int i2 = mv0.Y;
        if (i2 != 0) {
            if (i2 == 1) {
                interfaceC6123mk4 = mv0.W;
                list = mv0.V;
                interfaceC6123mk6 = mv0.U;
                interfaceC6123mk5 = mv0.T;
                interfaceC6123mk1 = mv0.S;
                c3644dV1 = (C3644dV0) mv0.R;
                Gg3.i(objB);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC6123mk8 = mv0.T;
                interfaceC6123mk9 = mv0.S;
                interfaceC6123mk7 = (InterfaceC6123mk1) mv0.R;
                Gg3.i(objB);
            }
            interfaceC6123mk5 = interfaceC6123mk8;
            interfaceC6123mk6 = interfaceC6123mk9;
            interfaceC6123mk1 = interfaceC6123mk7;
            map = (Map) objB;
            interfaceC6123mk5.setValue(map);
            interfaceC6123mk6.setValue(Long.valueOf(System.currentTimeMillis()));
            interfaceC6123mk1.setValue(Boolean.FALSE);
            return UG2.a;
        }
        Gg3.i(objB);
        interfaceC6123mk1.setValue(Boolean.TRUE);
        List list2 = (List) interfaceC6123mk2.getValue();
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((C5771lR2) it.next()).a);
        }
        List list3 = (List) interfaceC6123mk3.getValue();
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(list3, 10));
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C2354Wq0) it2.next()).a);
        }
        List listC = AbstractC6552oM.C(AbstractC6552oM.c0(arrayList2, arrayList));
        List list4 = C3644dV0.c;
        mv0.R = c3644dV0;
        mv0.S = interfaceC6123mk1;
        mv0.T = interfaceC6123mk5;
        mv0.U = interfaceC6123mk6;
        mv0.V = listC;
        mv0.W = interfaceC6123mk4;
        mv0.Y = 1;
        objB = c3644dV0.b(list4, mv0);
        if (objB == xu) {
            return xu;
        }
        c3644dV1 = c3644dV0;
        list = listC;
        interfaceC6123mk4.setValue((Map) objB);
        if (list.isEmpty()) {
            map = R50.O;
        } else {
            mv0.R = interfaceC6123mk1;
            mv0.S = interfaceC6123mk6;
            mv0.T = interfaceC6123mk5;
            mv0.U = null;
            mv0.V = null;
            mv0.W = null;
            mv0.Y = 2;
            objB = c3644dV1.b(list, mv0);
            if (objB == xu) {
                return xu;
            }
            interfaceC6123mk7 = interfaceC6123mk1;
            interfaceC6123mk8 = interfaceC6123mk5;
            interfaceC6123mk9 = interfaceC6123mk6;
            interfaceC6123mk5 = interfaceC6123mk8;
            interfaceC6123mk6 = interfaceC6123mk9;
            interfaceC6123mk1 = interfaceC6123mk7;
            map = (Map) objB;
        }
        interfaceC6123mk5.setValue(map);
        interfaceC6123mk6.setValue(Long.valueOf(System.currentTimeMillis()));
        interfaceC6123mk1.setValue(Boolean.FALSE);
        return UG2.a;
    }

    public static final void k(List list, Map map, C7798t1 c7798t1, JV0 jv0, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(987982169);
        c7639sQ.b0(-1151007124);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        H53 h53 = H53.Y;
        if (objQ == c6536oI) {
            objQ = T03.h("", h53);
            c7639sQ.l0(objQ);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
        Object objI = AbstractC9355yo2.i(-1151005620, c7639sQ, false);
        if (objI == c6536oI) {
            objI = T03.h("", h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
        Object objI2 = AbstractC9355yo2.i(-1151004052, c7639sQ, false);
        if (objI2 == c6536oI) {
            objI2 = T03.h("", h53);
            c7639sQ.l0(objI2);
        }
        InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
        c7639sQ.r(false);
        boolean z = !list.isEmpty();
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        if (z) {
            c7639sQ.b0(-1321202482);
            Iterator it = list.iterator();
            double d = 0.0d;
            while (it.hasNext()) {
                C2354Wq0 c2354Wq0 = (C2354Wq0) it.next();
                d = (c2354Wq0.c * c2354Wq0.d) + d;
            }
            Iterator it2 = list.iterator();
            double dDoubleValue = 0.0d;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                C2354Wq0 c2354Wq1 = (C2354Wq0) it2.next();
                C0029Ag2 c0029Ag2 = (C0029Ag2) map.get(c2354Wq1.a);
                Double dValueOf = c0029Ag2 != null ? Double.valueOf(c0029Ag2.d) : null;
                dDoubleValue += (dValueOf != null ? dValueOf.doubleValue() : c2354Wq1.d) * c2354Wq1.c;
            }
            double d2 = dDoubleValue - d;
            AbstractC4743hb3.b(null, null, null, 0L, null, 0.0f, null, ZF2.m(1171919332, c7639sQ, new OV0(d, dDoubleValue, d2, d == 0.0d ? null : Double.valueOf((d2 / d) * 100.0d))), c7639sQ, 12582912, 127);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.c));
            Ki3 ki3 = AbstractC8255ui.a;
            MM mmA = KM.a(AbstractC8255ui.g(AbstractC7156qc1.b), C8289uq0.a0, c7639sQ, 6);
            int i2 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, mmA);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            c7639sQ.b0(145556110);
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                C2354Wq0 c2354Wq2 = (C2354Wq0) it3.next();
                C0029Ag2 c0029Ag3 = (C0029Ag2) map.get(c2354Wq2.a);
                double d3 = c2354Wq2.c;
                double d4 = d3 * c2354Wq2.d;
                Double dValueOf2 = c0029Ag3 != null ? Double.valueOf(d3 * c0029Ag3.d) : null;
                AbstractC4743hb3.b(null, null, null, 0L, null, 0.0f, null, ZF2.m(-631833274, c7639sQ, new PV0(jv0, c2354Wq2, c0029Ag3, dValueOf2 != null ? Double.valueOf(dValueOf2.doubleValue() - d4) : null, d4, dValueOf2)), c7639sQ, 12582912, 127);
            }
            c7639sQ.r(false);
            c7639sQ.r(true);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.d));
            c7639sQ.r(false);
        } else {
            c7639sQ.b0(-1317402285);
            AbstractC4743hb3.b(null, null, null, 0L, null, 0.0f, null, MO.e, c7639sQ, 12582912, 127);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.d));
            c7639sQ.r(false);
        }
        AbstractC4743hb3.b(null, null, null, 0L, null, 0.0f, null, ZF2.m(-2011898615, c7639sQ, new C8880x3(c7798t1, interfaceC6123mk1, interfaceC6123mk2, interfaceC6123mk3, 14)), c7639sQ, 12582912, 127);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new T8((Object) list, (Object) map, (Object) c7798t1, (InterfaceC0347Di0) jv0, i, 9);
        }
    }

    public static final void l(int i, C7639sQ c7639sQ, String str) {
        int i2;
        HE2 he2;
        C7639sQ c7639sQ2;
        boolean z;
        C2527Yh1 c2527Yh1;
        float f;
        float f2;
        float f3;
        C7639sQ c7639sQ3;
        boolean z2;
        C7639sQ c7639sQ4 = c7639sQ;
        c7639sQ4.d0(253548087);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ4.b0(227973825);
            float f4 = 18.0f;
            float f5 = 13.0f;
            float f6 = 0.0f;
            if (AbstractC8011tn2.o(str)) {
                String strI = AbstractC5952m63.i(R.string.toolsui_market_empty_report, c7639sQ4);
                ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                C4506gi.a.a();
                DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                c7639sQ.r(false);
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C7005q3(str, i, 5);
                    return;
                }
                return;
            }
            boolean z3 = false;
            c7639sQ4.r(false);
            Ki3 ki3 = AbstractC8255ui.a;
            C7184qi c7184qiG = AbstractC8255ui.g(AbstractC7156qc1.a);
            C2527Yh1 c2527Yh2 = C2527Yh1.b;
            MM mmA = KM.a(c7184qiG, C8289uq0.a0, c7639sQ4, 6);
            int i3 = c7639sQ4.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ4, c2527Yh2);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ4.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ4.O) {
                c7639sQ4.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ4, C4962iQ.f, mmA);
            Ve3.g(c7639sQ4, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ4.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ4, i3, mp);
            }
            Ve3.g(c7639sQ4, C4962iQ.d, interfaceC3170bi1C);
            c7639sQ4.b0(1263325422);
            HE2 he2R = AbstractC5868ln2.R(str);
            Iterator it = he2R.a.iterator();
            while (it.hasNext()) {
                String string = AbstractC5868ln2.s0((String) he2R.b.k(it.next())).toString();
                if (string.length() == 0 || string.equals("---")) {
                    c7639sQ4.b0(1827563224);
                    c7639sQ4.r(z3);
                    he2 = he2R;
                    c7639sQ2 = c7639sQ4;
                    z = z3;
                    c2527Yh1 = c2527Yh2;
                    f = f6;
                    f2 = f4;
                    f3 = f5;
                } else {
                    if (AbstractC8011tn2.u(string, "## ", z3)) {
                        c7639sQ4.b0(819938976);
                        String strX = AbstractC5868ln2.X("## ", string);
                        ZA2 za2B1 = C6536oI.b0(f5, f4, C1794Rg0.T, f6);
                        C4506gi.a.a();
                        he2 = he2R;
                        c2527Yh1 = c2527Yh2;
                        f2 = f4;
                        f3 = f5;
                        DA2.b(strX, androidx.compose.foundation.layout.a.q(c2527Yh2, 0.0f, AbstractC7156qc1.b, 0.0f, 0.0f, 13), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 48, 0, 65528);
                        c7639sQ3 = c7639sQ;
                        z2 = false;
                        c7639sQ3.r(false);
                    } else {
                        he2 = he2R;
                        c2527Yh1 = c2527Yh2;
                        f2 = f4;
                        f3 = f5;
                        if (AbstractC8011tn2.u(string, "# ", z3)) {
                            c7639sQ4.b0(820214566);
                            String strX2 = AbstractC5868ln2.X("# ", string);
                            ZA2 za2N = C6536oI.N();
                            C4506gi.a.a();
                            DA2.b(strX2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ, 0, 0, 65530);
                            c7639sQ3 = c7639sQ;
                            z2 = false;
                            c7639sQ3.r(false);
                        } else if (AbstractC8011tn2.u(string, "- ", z3)) {
                            c7639sQ4.b0(820423134);
                            String strConcat = "•  ".concat(AbstractC5868ln2.X("- ", string));
                            ZA2 za2B2 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                            C4506gi.a.a();
                            DA2.b(strConcat, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ, 0, 0, 65530);
                            c7639sQ3 = c7639sQ;
                            z2 = false;
                            c7639sQ3.r(false);
                        } else {
                            c7639sQ4.b0(820619240);
                            ZA2 za2B3 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                            C4506gi.a.a();
                            f = 0.0f;
                            DA2.b(string, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B3, c7639sQ, 0, 0, 65530);
                            c7639sQ2 = c7639sQ;
                            z = false;
                            c7639sQ2.r(false);
                        }
                    }
                    c7639sQ2 = c7639sQ3;
                    z = z2;
                    f = 0.0f;
                }
                c7639sQ4 = c7639sQ2;
                z3 = z;
                he2R = he2;
                c2527Yh2 = c2527Yh1;
                f6 = f;
                f4 = f2;
                f5 = f3;
            }
            C7639sQ c7639sQ5 = c7639sQ4;
            c7639sQ5.r(z3);
            c7639sQ5.r(true);
        }
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new C7005q3(str, i, 6);
        }
    }

    public static final void m(EnumC9099xr2 enumC9099xr2, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i) {
        int i2;
        long j;
        long j2;
        C7639sQ c7639sQ2 = c7639sQ;
        c7639sQ2.d0(150294238);
        if ((i & 14) == 0) {
            i2 = (c7639sQ2.g(enumC9099xr2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = 32;
        if ((i & 112) == 0) {
            i2 |= c7639sQ2.i(interfaceC0139Bi0) ? 32 : 16;
        }
        int i4 = i2;
        if ((i4 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            QW1 qw1B = RW1.b(999);
            float f = 1.0f;
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(d.d(C2527Yh1.b, 1.0f), qw1B);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            long j3 = C4506gi.c().i;
            GD0 gd0 = AbstractC5416k63.a;
            InterfaceC3170bi1 interfaceC3170bi1B = a.b(interfaceC3170bi1A, j3, gd0);
            boolean z = true;
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1M = androidx.compose.foundation.layout.a.m(C4401gJ2.b(1, C4506gi.c().j, interfaceC3170bi1B, qw1B), 3);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(2), C8289uq0.X, c7639sQ2, 6);
            int i5 = c7639sQ2.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1M);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ2, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ2, i5, mp);
            }
            Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
            c7639sQ2.b0(-1649229025);
            EnumC9099xr2[] enumC9099xr2ArrValues = EnumC9099xr2.values();
            int length = enumC9099xr2ArrValues.length;
            int i6 = 0;
            while (i6 < length) {
                EnumC9099xr2 enumC9099xr3 = enumC9099xr2ArrValues[i6];
                boolean z2 = enumC9099xr3 == enumC9099xr2 ? z : false;
                String strI = AbstractC5952m63.i(enumC9099xr3.O, c7639sQ2);
                ZA2 za2L = C6536oI.L();
                if (z2) {
                    j = C8427vM.d;
                } else {
                    C4506gi.a.a();
                    j = C4506gi.c().q;
                }
                if (f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                InterfaceC3170bi1 interfaceC3170bi1A2 = AbstractC7183qh3.a(new LayoutWeightElement(AbstractC9316yf3.e(f, Float.MAX_VALUE), z), qw1B);
                if (z2) {
                    C4506gi.a.a();
                    j2 = C4506gi.c().k;
                } else {
                    j2 = C8427vM.g;
                }
                InterfaceC3170bi1 interfaceC3170bi1B2 = a.b(interfaceC3170bi1A2, j2, gd0);
                c7639sQ2.b0(-1609768291);
                boolean zG = ((i4 & 112) == i3) | c7639sQ2.g(enumC9099xr3);
                Object objQ = c7639sQ.Q();
                if (zG || objQ == C6300nQ.a) {
                    objQ = new C1458Oa0(19, interfaceC0139Bi0, enumC9099xr3);
                    c7639sQ2.l0(objQ);
                }
                c7639sQ2.r(false);
                DA2.b(strI, androidx.compose.foundation.layout.a.o(a.e(interfaceC3170bi1B2, false, null, null, (InterfaceC0035Ai0) objQ, 7), 0.0f, AbstractC7156qc1.b, 1), j, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, za2L, c7639sQ, 0, 0, 65016);
                i6++;
                c7639sQ2 = c7639sQ;
                qw1B = qw1B;
                gd0 = gd0;
                f = 1.0f;
                i3 = i3;
                length = length;
                enumC9099xr2ArrValues = enumC9099xr2ArrValues;
                z = true;
            }
            C7639sQ c7639sQ3 = c7639sQ2;
            c7639sQ3.r(false);
            c7639sQ3.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8602w1(enumC9099xr2, interfaceC0139Bi0, i, 26);
        }
    }

    /* JADX WARN: Code duplicated, block: B:218:0x0776  */
    /* JADX WARN: Code duplicated, block: B:220:0x077d  */
    /* JADX WARN: Code duplicated, block: B:221:0x0781  */
    /* JADX WARN: Code duplicated, block: B:226:0x079c  */
    /* JADX WARN: Code duplicated, block: B:231:0x07bb  */
    /* JADX WARN: Code duplicated, block: B:232:0x07be  */
    /* JADX WARN: Code duplicated, block: B:235:0x07d8  */
    /* JADX WARN: Code duplicated, block: B:238:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:239:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:242:0x07ec A[PHI: r6 r18
  0x07ec: PHI (r6v32 qK0) = (r6v27 qK0), (r6v33 qK0) binds: [B:241:0x07ea, B:238:0x07e1] A[DONT_GENERATE, DONT_INLINE]
  0x07ec: PHI (r18v11 float) = (r18v7 float), (r18v13 float) binds: [B:241:0x07ea, B:238:0x07e1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:243:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:246:0x07fd  */
    /* JADX WARN: Code duplicated, block: B:248:0x0801  */
    /* JADX WARN: Code duplicated, block: B:251:0x086d  */
    /* JADX WARN: Code duplicated, block: B:253:0x0874  */
    /* JADX WARN: Code duplicated, block: B:254:0x0878  */
    /* JADX WARN: Code duplicated, block: B:257:0x0887  */
    /* JADX WARN: Code duplicated, block: B:259:0x0895  */
    /* JADX WARN: Code duplicated, block: B:262:0x093f  */
    /* JADX WARN: Code duplicated, block: B:264:0x0954  */
    /* JADX WARN: Code duplicated, block: B:266:0x0958  */
    /* JADX WARN: Code duplicated, block: B:281:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [boolean, int] */
    public static final void n(String str, C0029Ag2 c0029Ag2, C3644dV0 c3644dV0, InterfaceC0035Ai0 interfaceC0035Ai0, C7081qK0 c7081qK0, C7639sQ c7639sQ, int i) {
        double d;
        MP mp;
        MP mp2;
        String str2;
        float f;
        InterfaceC6123mk1 interfaceC6123mk1;
        Object obj;
        MP mp3;
        ?? r9;
        C7639sQ c7639sQ2;
        Object obj2;
        C3118bX1 c3118bX1B;
        int i2;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        MP mp4;
        boolean z;
        C7081qK0 c7081qK1;
        float f2;
        boolean z2;
        boolean zG;
        Object objQ;
        C3118bX1 c3118bX1B2;
        int i3;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        BO1 bo1V;
        long j;
        long j2;
        Object obj3;
        InterfaceC6123mk1 interfaceC6123mk2;
        InterfaceC6123mk1 interfaceC6123mk3;
        Double dA;
        c7639sQ.d0(-1215416000);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        c7639sQ.b0(-405917517);
        int i4 = (i & 14) ^ 6;
        boolean z3 = (i4 > 4 && c7639sQ.g(str)) || (i & 6) == 4;
        Object objQ2 = c7639sQ.Q();
        Object obj4 = C6300nQ.a;
        H53 h53 = H53.Y;
        if (z3 || objQ2 == obj4) {
            objQ2 = T03.h("3mo", h53);
            c7639sQ.l0(objQ2);
        }
        InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objQ2;
        c7639sQ.r(false);
        c7639sQ.b0(-405915513);
        boolean z4 = (i4 > 4 && c7639sQ.g(str)) || (i & 6) == 4;
        Object objQ3 = c7639sQ.Q();
        if (z4 || objQ3 == obj4) {
            objQ3 = T03.h(Q50.O, h53);
            c7639sQ.l0(objQ3);
        }
        InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objQ3;
        c7639sQ.r(false);
        c7639sQ.b0(-405912995);
        boolean z5 = (i4 > 4 && c7639sQ.g(str)) || (i & 6) == 4;
        Object objQ4 = c7639sQ.Q();
        if (z5 || objQ4 == obj4) {
            objQ4 = T03.h(null, h53);
            c7639sQ.l0(objQ4);
        }
        InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objQ4;
        Object objI = AbstractC9355yo2.i(-405910768, c7639sQ, false);
        if (objI == obj4) {
            objI = T03.h(null, h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objI;
        Object objI2 = AbstractC9355yo2.i(-405908981, c7639sQ, false);
        if (objI2 == obj4) {
            objI2 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI2);
        }
        InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objI2;
        c7639sQ.r(false);
        c7639sQ.b0(-405907152);
        boolean z6 = (i4 > 4 && c7639sQ.g(str)) || (i & 6) == 4;
        Object objQ5 = c7639sQ.Q();
        if (z6 || objQ5 == obj4) {
            objQ5 = T03.h("", h53);
            c7639sQ.l0(objQ5);
        }
        InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) objQ5;
        c7639sQ.r(false);
        c7639sQ.b0(-405905200);
        boolean z7 = (i4 > 4 && c7639sQ.g(str)) || (i & 6) == 4;
        Object objQ6 = c7639sQ.Q();
        if (z7 || objQ6 == obj4) {
            objQ6 = T03.h("", h53);
            c7639sQ.l0(objQ6);
        }
        InterfaceC6123mk1 interfaceC6123mk10 = (InterfaceC6123mk1) objQ6;
        c7639sQ.r(false);
        InterfaceC6123mk1 interfaceC6123mk11 = interfaceC6123mk4;
        A03.f(str, (String) interfaceC6123mk4.getValue(), new QV0(c3644dV0, str, interfaceC6123mk8, interfaceC6123mk4, interfaceC6123mk5, interfaceC6123mk6, c0029Ag2, null), c7639sQ);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        InterfaceC3170bi1 interfaceC3170bi1Q = androidx.compose.foundation.layout.a.q(c2527Yh1, 0.0f, AbstractC7156qc1.c, 0.0f, 0.0f, 13);
        MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
        int i5 = c7639sQ.P;
        AB1 ab1N3 = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q);
        InterfaceC5228jQ.g.getClass();
        C4643hD0 c4643hD0 = C4962iQ.b;
        InterfaceC5041ii interfaceC5041ii = c7639sQ.a;
        if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        MP mp5 = C4962iQ.f;
        Ve3.g(c7639sQ, mp5, mmA);
        MP mp6 = C4962iQ.e;
        Ve3.g(c7639sQ, mp6, ab1N3);
        MP mp7 = C4962iQ.g;
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
            AbstractC6494o8.n(i5, c7639sQ, i5, mp7);
        }
        MP mp8 = C4962iQ.d;
        Ve3.g(c7639sQ, mp8, interfaceC3170bi1C3);
        Integer num = (Integer) interfaceC6123mk7.getValue();
        C2597Yz c2597Yz = num != null ? (C2597Yz) AbstractC6552oM.L(num.intValue(), (List) interfaceC6123mk5.getValue()) : null;
        C3118bX1 c3118bX1B3 = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Z, c7639sQ, 48);
        int i6 = c7639sQ.P;
        AB1 ab1N4 = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
        if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ, mp5, c3118bX1B3);
        Ve3.g(c7639sQ, mp6, ab1N4);
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
            AbstractC6494o8.n(i6, c7639sQ, i6, mp7);
        }
        Ve3.g(c7639sQ, mp8, interfaceC3170bi1C4);
        String str3 = "?";
        if (c2597Yz != null) {
            double d2 = c2597Yz.e;
            if (!Double.isNaN(d2) && !Double.isInfinite(d2)) {
                str3 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1));
            }
        } else {
            if (c0029Ag2 != null) {
                d = c0029Ag2.d;
            } else {
                C2597Yz c2597Yz2 = (C2597Yz) AbstractC6552oM.S((List) interfaceC6123mk5.getValue());
                d = c2597Yz2 != null ? c2597Yz2.e : 0.0d;
            }
            if (!Double.isNaN(d) && !Double.isInfinite(d)) {
                str3 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
            }
        }
        String str4 = str3;
        ZA2 za2Q = C6536oI.Q();
        C4506gi c4506gi = C4506gi.a;
        c4506gi.a();
        DA2.b(str4, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2Q, c7639sQ, 0, 0, 65530);
        float f3 = AbstractC7156qc1.b;
        AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f3));
        if (c2597Yz != null) {
            mp = mp8;
            mp2 = mp7;
            str2 = new SimpleDateFormat("dd MMM HH:mm", Locale.getDefault()).format(new Date(c2597Yz.a * ((long) 1000)));
        } else {
            mp = mp8;
            mp2 = mp7;
            String str5 = c0029Ag2 != null ? c0029Ag2.c : null;
            str2 = str5 == null ? "" : str5;
        }
        ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
        c4506gi.a();
        MP mp9 = mp;
        MP mp10 = mp2;
        DA2.b(str2, androidx.compose.foundation.layout.a.q(c2527Yh1, 0.0f, 0.0f, 0.0f, 4, 7), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 48, 0, 65528);
        c7639sQ.r(true);
        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f3));
        if (((List) interfaceC6123mk5.getValue()).size() > 2) {
            c7639sQ.b0(1145523380);
            List list = (List) interfaceC6123mk5.getValue();
            boolean z8 = ((c0029Ag2 == null || (dA = c0029Ag2.a()) == null) ? 0.0d : dA.doubleValue()) >= 0.0d;
            Double d3 = (!AbstractC2894ag3.b((String) interfaceC6123mk11.getValue(), "1d") || c0029Ag2 == null) ? null : c0029Ag2.e;
            Integer num2 = (Integer) interfaceC6123mk7.getValue();
            InterfaceC3170bi1 interfaceC3170bi1F = d.f(d.d(c2527Yh1, 1.0f), 150);
            c7639sQ.b0(-1071418570);
            Object objQ7 = c7639sQ.Q();
            if (objQ7 == obj4) {
                interfaceC6123mk3 = interfaceC6123mk7;
                objQ7 = new C1770Ra0(interfaceC6123mk3, 24);
                c7639sQ.l0(objQ7);
            } else {
                interfaceC6123mk3 = interfaceC6123mk7;
            }
            c7639sQ.r(false);
            f = f3;
            interfaceC6123mk1 = interfaceC6123mk3;
            obj = obj4;
            AbstractC7864tF0.a(list, z8, interfaceC3170bi1F, d3, num2, (InterfaceC0139Bi0) objQ7, c7639sQ, 197000);
            C7639sQ c7639sQ3 = c7639sQ;
            c7639sQ3.r(false);
            mp3 = mp6;
            r9 = 0;
            c7639sQ2 = c7639sQ3;
        } else {
            C7639sQ c7639sQ4 = c7639sQ;
            f = f3;
            interfaceC6123mk1 = interfaceC6123mk7;
            obj = obj4;
            if (((Boolean) interfaceC6123mk8.getValue()).booleanValue()) {
                c7639sQ4.b0(1145892032);
                float f4 = AbstractC7156qc1.d;
                AbstractC4857i13.a(c7639sQ4, d.f(c2527Yh1, f4));
                c4506gi.a();
                mp3 = mp6;
                r9 = 0;
                AbstractC3341cM1.a(d.l(c2527Yh1, 18), C4506gi.c().q, 2, 0L, 0, c7639sQ, 390, 24);
                AbstractC4857i13.a(c7639sQ4, d.f(c2527Yh1, f4));
                c7639sQ4.r(false);
                c7639sQ2 = c7639sQ4;
            } else {
                mp3 = mp6;
                r9 = 0;
                c7639sQ4.b0(1146163034);
                c7639sQ4.r(false);
                c7639sQ2 = c7639sQ4;
            }
        }
        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f));
        C7184qi c7184qiG = AbstractC8255ui.g(AbstractC7156qc1.a);
        C1309Mp c1309Mp = C8289uq0.X;
        C3118bX1 c3118bX1B4 = AbstractC2850aX1.b(c7184qiG, c1309Mp, c7639sQ2, 6);
        int i7 = c7639sQ2.P;
        AB1 ab1N5 = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C5 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
        InterfaceC5041ii interfaceC5041ii2 = interfaceC5041ii;
        if (!(interfaceC5041ii2 instanceof InterfaceC5041ii)) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ2.O) {
            c7639sQ2.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ2, mp5, c3118bX1B4);
        Ve3.g(c7639sQ2, mp3, ab1N5);
        if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
            AbstractC6494o8.n(i7, c7639sQ2, i7, mp10);
        }
        Ve3.g(c7639sQ2, mp9, interfaceC3170bi1C5);
        c7639sQ2.b0(-1835654832);
        for (String str6 : C3644dV0.f) {
            boolean zB = AbstractC2894ag3.b(str6, (String) interfaceC6123mk11.getValue());
            ZA2 za2R = C6536oI.R();
            if (zB) {
                C4506gi.a.a();
                j = C4506gi.c().p;
            } else {
                C4506gi.a.a();
                j = C4506gi.c().q;
            }
            long j3 = j;
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(c2527Yh1, RW1.b(999));
            if (zB) {
                C4506gi.a.a();
                j2 = C4506gi.c().i;
            } else {
                j2 = C8427vM.g;
            }
            InterfaceC3170bi1 interfaceC3170bi1B = a.b(interfaceC3170bi1A, j2, AbstractC5416k63.a);
            c7639sQ2.b0(-1877165695);
            InterfaceC6123mk1 interfaceC6123mk12 = interfaceC6123mk11;
            boolean zG2 = c7639sQ2.g(interfaceC6123mk12) | c7639sQ2.g(str6);
            Object objQ8 = c7639sQ.Q();
            if (zG2) {
                obj3 = obj;
            } else {
                obj3 = obj;
                if (objQ8 != obj3) {
                    interfaceC6123mk2 = interfaceC6123mk1;
                }
                c7639sQ2.r(r9);
                DA2.b(str6, androidx.compose.foundation.layout.a.n(a.e(interfaceC3170bi1B, false, null, null, (InterfaceC0035Ai0) objQ8, 7), AbstractC7156qc1.b, AbstractC7156qc1.a), j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R, c7639sQ, 0, 0, 65528);
                interfaceC6123mk11 = interfaceC6123mk12;
                interfaceC6123mk1 = interfaceC6123mk2;
                obj = obj3;
                interfaceC5041ii2 = interfaceC5041ii2;
            }
            interfaceC6123mk2 = interfaceC6123mk1;
            objQ8 = new C4595h3(str6, interfaceC6123mk12, interfaceC6123mk2, 28);
            c7639sQ2.l0(objQ8);
            c7639sQ2.r(r9);
            DA2.b(str6, androidx.compose.foundation.layout.a.n(a.e(interfaceC3170bi1B, false, null, null, (InterfaceC0035Ai0) objQ8, 7), AbstractC7156qc1.b, AbstractC7156qc1.a), j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R, c7639sQ, 0, 0, 65528);
            interfaceC6123mk11 = interfaceC6123mk12;
            interfaceC6123mk1 = interfaceC6123mk2;
            obj = obj3;
            interfaceC5041ii2 = interfaceC5041ii2;
        }
        InterfaceC5041ii interfaceC5041ii3 = interfaceC5041ii2;
        Object obj5 = obj;
        c7639sQ2.r(r9);
        c7639sQ2.r(true);
        C3495cw2 c3495cw2 = (C3495cw2) interfaceC6123mk6.getValue();
        c7639sQ2.b0(-1071379975);
        if (c3495cw2 != null) {
            AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, AbstractC7156qc1.c));
            f(c3495cw2.s, c7639sQ2, r9);
            AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, AbstractC7156qc1.b));
            d(c3495cw2, c7639sQ2, r9);
        }
        c7639sQ2.r(r9);
        String strD = PU1.d(c2527Yh1, AbstractC7156qc1.c, c7639sQ2, R.string.toolsui_market_alert_me_at, c7639sQ2);
        ZA2 za2P = C6536oI.P();
        C4506gi c4506gi2 = C4506gi.a;
        c4506gi2.a();
        DA2.b(strD, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P, c7639sQ, 0, 0, 65530);
        float f5 = AbstractC7156qc1.a;
        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f5));
        C1309Mp c1309Mp2 = C8289uq0.Y;
        Ki3 ki3 = AbstractC8255ui.a;
        C3118bX1 c3118bX1B5 = AbstractC2850aX1.b(ki3, c1309Mp2, c7639sQ2, 48);
        int i8 = c7639sQ2.P;
        AB1 ab1N6 = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C6 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
        InterfaceC5228jQ.g.getClass();
        InterfaceC0035Ai0 interfaceC0035Ai1 = C4962iQ.b;
        if (!(interfaceC5041ii3 instanceof InterfaceC5041ii)) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ2.O) {
            c7639sQ2.m(interfaceC0035Ai1);
        } else {
            c7639sQ.o0();
        }
        MP mp11 = C4962iQ.f;
        Ve3.g(c7639sQ2, mp11, c3118bX1B5);
        MP mp12 = C4962iQ.e;
        Ve3.g(c7639sQ2, mp12, ab1N6);
        MP mp13 = C4962iQ.g;
        if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i8))) {
            AbstractC6494o8.n(i8, c7639sQ2, i8, mp13);
        }
        MP mp14 = C4962iQ.d;
        Ve3.g(c7639sQ2, mp14, interfaceC3170bi1C6);
        String str7 = (String) interfaceC6123mk9.getValue();
        c7639sQ2.b0(-1835617414);
        boolean zG3 = c7639sQ2.g(interfaceC6123mk9);
        Object objQ9 = c7639sQ.Q();
        if (zG3 || objQ9 == obj5) {
            objQ9 = new C1770Ra0(interfaceC6123mk9, 25);
            c7639sQ2.l0(objQ9);
        }
        c7639sQ2.r(false);
        C7639sQ c7639sQ5 = c7639sQ2;
        e(str7, (InterfaceC0139Bi0) objQ9, AbstractC5952m63.i(R.string.toolsui_market_price, c7639sQ2), d.p(c2527Yh1, 110), false, c7639sQ, 3072, 16);
        float f6 = AbstractC7156qc1.b;
        AbstractC4857i13.a(c7639sQ5, d.p(c2527Yh1, f6));
        String str8 = (String) interfaceC6123mk10.getValue();
        String strI = AbstractC5952m63.i(R.string.toolsui_market_note_opt, c7639sQ5);
        if (1.0f <= 0.0d) {
            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
        }
        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
        c7639sQ5.b0(-1835607847);
        boolean zG4 = c7639sQ5.g(interfaceC6123mk10);
        Object objQ10 = c7639sQ.Q();
        if (!zG4) {
            obj2 = obj5;
            if (objQ10 == obj2) {
            }
            c7639sQ5.r(false);
            Object obj6 = obj2;
            e(str8, (InterfaceC0139Bi0) objQ10, strI, layoutWeightElement, false, c7639sQ, 24576, 0);
            c7639sQ5.r(true);
            AbstractC4857i13.a(c7639sQ5, d.f(c2527Yh1, f6));
            c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(f6), c1309Mp, c7639sQ5, 6);
            i2 = c7639sQ5.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ5, c2527Yh1);
            if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ5.O) {
                c7639sQ5.m(interfaceC0035Ai1);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ5, mp11, c3118bX1B);
            Ve3.g(c7639sQ5, mp12, ab1N);
            if (c7639sQ5.O && AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                mp4 = mp13;
            } else {
                mp4 = mp13;
                AbstractC6494o8.n(i2, c7639sQ5, i2, mp4);
            }
            Ve3.g(c7639sQ5, mp14, interfaceC3170bi1C);
            String strI2 = AbstractC5952m63.i(R.string.toolsui_market_set_alert, c7639sQ5);
            if (AbstractC7475rn2.i((String) interfaceC6123mk9.getValue()) != null) {
                z = true;
            } else {
                z = false;
            }
            c7639sQ5.b0(-1835591130);
            boolean zG5 = c7639sQ5.g(interfaceC6123mk9);
            if (((57344 & i) ^ 24576) > 16384) {
                c7081qK1 = c7081qK0;
                if (!c7639sQ5.g(c7081qK1)) {
                    f2 = f6;
                }
                z2 = true;
                zG = z2 | zG5 | c7639sQ5.g(interfaceC6123mk10);
                objQ = c7639sQ.Q();
                if (zG || objQ == obj6) {
                    objQ = new C0486Er(interfaceC6123mk9, c7081qK1, interfaceC6123mk10);
                    c7639sQ5.l0(objQ);
                }
                c7639sQ5.r(false);
                AbstractC3248c11.a(strI2, (InterfaceC0035Ai0) objQ, null, null, z, 0L, c7639sQ, 0, 44);
                AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_market_analyse, c7639sQ5), new BF0(2, context, str), null, AbstractC6726p03.U(), false, 0L, c7639sQ, 0, 52);
                c7639sQ5.r(true);
                AbstractC4857i13.a(c7639sQ5, d.f(c2527Yh1, f2));
                c3118bX1B2 = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ5, 0);
                i3 = c7639sQ5.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ5, c2527Yh1);
                if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ5.O) {
                    c7639sQ5.m(interfaceC0035Ai1);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ5, mp11, c3118bX1B2);
                Ve3.g(c7639sQ5, mp12, ab1N2);
                if (c7639sQ5.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                    AbstractC6494o8.n(i3, c7639sQ5, i3, mp4);
                }
                Ve3.g(c7639sQ5, mp14, interfaceC3170bi1C2);
                String strI3 = AbstractC5952m63.i(R.string.toolsui_market_remove_watch, c7639sQ5);
                ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                c4506gi2.a();
                DA2.b(strI3, androidx.compose.foundation.layout.a.o(a.e(c2527Yh1, false, null, null, interfaceC0035Ai0, 7), 0.0f, f5, 1), C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 0, 0, 65528);
                c7639sQ5.r(true);
                AbstractC4857i13.a(c7639sQ5, d.f(c2527Yh1, f5));
                String strI4 = AbstractC5952m63.i(R.string.toolsui_market_disclaimer, c7639sQ5);
                ZA2 za2R2 = C6536oI.R();
                c4506gi2.a();
                DA2.b(strI4, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R2, c7639sQ, 0, 0, 65530);
                c7639sQ5.r(true);
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C1881Sc(str, c0029Ag2, c3644dV0, interfaceC0035Ai0, c7081qK0, i);
                }
            }
            c7081qK1 = c7081qK0;
            f2 = f6;
            if ((i & 24576) == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            zG = z2 | zG5 | c7639sQ5.g(interfaceC6123mk10);
            objQ = c7639sQ.Q();
            if (zG) {
                objQ = new C0486Er(interfaceC6123mk9, c7081qK1, interfaceC6123mk10);
                c7639sQ5.l0(objQ);
            } else {
                objQ = new C0486Er(interfaceC6123mk9, c7081qK1, interfaceC6123mk10);
                c7639sQ5.l0(objQ);
            }
            c7639sQ5.r(false);
            AbstractC3248c11.a(strI2, (InterfaceC0035Ai0) objQ, null, null, z, 0L, c7639sQ, 0, 44);
            AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_market_analyse, c7639sQ5), new BF0(2, context, str), null, AbstractC6726p03.U(), false, 0L, c7639sQ, 0, 52);
            c7639sQ5.r(true);
            AbstractC4857i13.a(c7639sQ5, d.f(c2527Yh1, f2));
            c3118bX1B2 = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ5, 0);
            i3 = c7639sQ5.P;
            ab1N2 = c7639sQ.n();
            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ5, c2527Yh1);
            if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ5.O) {
                c7639sQ5.m(interfaceC0035Ai1);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ5, mp11, c3118bX1B2);
            Ve3.g(c7639sQ5, mp12, ab1N2);
            if (c7639sQ5.O) {
                AbstractC6494o8.n(i3, c7639sQ5, i3, mp4);
            } else {
                AbstractC6494o8.n(i3, c7639sQ5, i3, mp4);
            }
            Ve3.g(c7639sQ5, mp14, interfaceC3170bi1C2);
            String strI5 = AbstractC5952m63.i(R.string.toolsui_market_remove_watch, c7639sQ5);
            ZA2 za2B2 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi2.a();
            DA2.b(strI5, androidx.compose.foundation.layout.a.o(a.e(c2527Yh1, false, null, null, interfaceC0035Ai0, 7), 0.0f, f5, 1), C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ, 0, 0, 65528);
            c7639sQ5.r(true);
            AbstractC4857i13.a(c7639sQ5, d.f(c2527Yh1, f5));
            String strI6 = AbstractC5952m63.i(R.string.toolsui_market_disclaimer, c7639sQ5);
            ZA2 za2R3 = C6536oI.R();
            c4506gi2.a();
            DA2.b(strI6, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R3, c7639sQ, 0, 0, 65530);
            c7639sQ5.r(true);
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C1881Sc(str, c0029Ag2, c3644dV0, interfaceC0035Ai0, c7081qK0, i);
            }
        }
        obj2 = obj5;
        objQ10 = new C1770Ra0(interfaceC6123mk10, 26);
        c7639sQ5.l0(objQ10);
        c7639sQ5.r(false);
        Object obj7 = obj2;
        e(str8, (InterfaceC0139Bi0) objQ10, strI, layoutWeightElement, false, c7639sQ, 24576, 0);
        c7639sQ5.r(true);
        AbstractC4857i13.a(c7639sQ5, d.f(c2527Yh1, f6));
        c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(f6), c1309Mp, c7639sQ5, 6);
        i2 = c7639sQ5.P;
        ab1N = c7639sQ.n();
        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ5, c2527Yh1);
        if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ5.O) {
            c7639sQ5.m(interfaceC0035Ai1);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ5, mp11, c3118bX1B);
        Ve3.g(c7639sQ5, mp12, ab1N);
        if (c7639sQ5.O) {
            mp4 = mp13;
            AbstractC6494o8.n(i2, c7639sQ5, i2, mp4);
        } else {
            mp4 = mp13;
            AbstractC6494o8.n(i2, c7639sQ5, i2, mp4);
        }
        Ve3.g(c7639sQ5, mp14, interfaceC3170bi1C);
        String strI7 = AbstractC5952m63.i(R.string.toolsui_market_set_alert, c7639sQ5);
        if (AbstractC7475rn2.i((String) interfaceC6123mk9.getValue()) != null) {
            z = true;
        } else {
            z = false;
        }
        c7639sQ5.b0(-1835591130);
        boolean zG6 = c7639sQ5.g(interfaceC6123mk9);
        if (((57344 & i) ^ 24576) > 16384) {
            c7081qK1 = c7081qK0;
            if (!c7639sQ5.g(c7081qK1)) {
                f2 = f6;
            }
            z2 = true;
            zG = z2 | zG6 | c7639sQ5.g(interfaceC6123mk10);
            objQ = c7639sQ.Q();
            if (zG) {
                objQ = new C0486Er(interfaceC6123mk9, c7081qK1, interfaceC6123mk10);
                c7639sQ5.l0(objQ);
            } else {
                objQ = new C0486Er(interfaceC6123mk9, c7081qK1, interfaceC6123mk10);
                c7639sQ5.l0(objQ);
            }
            c7639sQ5.r(false);
            AbstractC3248c11.a(strI7, (InterfaceC0035Ai0) objQ, null, null, z, 0L, c7639sQ, 0, 44);
            AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_market_analyse, c7639sQ5), new BF0(2, context, str), null, AbstractC6726p03.U(), false, 0L, c7639sQ, 0, 52);
            c7639sQ5.r(true);
            AbstractC4857i13.a(c7639sQ5, d.f(c2527Yh1, f2));
            c3118bX1B2 = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ5, 0);
            i3 = c7639sQ5.P;
            ab1N2 = c7639sQ.n();
            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ5, c2527Yh1);
            if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ5.O) {
                c7639sQ5.m(interfaceC0035Ai1);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ5, mp11, c3118bX1B2);
            Ve3.g(c7639sQ5, mp12, ab1N2);
            if (c7639sQ5.O) {
                AbstractC6494o8.n(i3, c7639sQ5, i3, mp4);
            } else {
                AbstractC6494o8.n(i3, c7639sQ5, i3, mp4);
            }
            Ve3.g(c7639sQ5, mp14, interfaceC3170bi1C2);
            String strI8 = AbstractC5952m63.i(R.string.toolsui_market_remove_watch, c7639sQ5);
            ZA2 za2B3 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi2.a();
            DA2.b(strI8, androidx.compose.foundation.layout.a.o(a.e(c2527Yh1, false, null, null, interfaceC0035Ai0, 7), 0.0f, f5, 1), C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B3, c7639sQ, 0, 0, 65528);
            c7639sQ5.r(true);
            AbstractC4857i13.a(c7639sQ5, d.f(c2527Yh1, f5));
            String strI9 = AbstractC5952m63.i(R.string.toolsui_market_disclaimer, c7639sQ5);
            ZA2 za2R4 = C6536oI.R();
            c4506gi2.a();
            DA2.b(strI9, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R4, c7639sQ, 0, 0, 65530);
            c7639sQ5.r(true);
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C1881Sc(str, c0029Ag2, c3644dV0, interfaceC0035Ai0, c7081qK0, i);
            }
        }
        c7081qK1 = c7081qK0;
        f2 = f6;
        if ((i & 24576) == 16384) {
            z2 = true;
        } else {
            z2 = false;
        }
        zG = z2 | zG6 | c7639sQ5.g(interfaceC6123mk10);
        objQ = c7639sQ.Q();
        if (zG) {
            objQ = new C0486Er(interfaceC6123mk9, c7081qK1, interfaceC6123mk10);
            c7639sQ5.l0(objQ);
        } else {
            objQ = new C0486Er(interfaceC6123mk9, c7081qK1, interfaceC6123mk10);
            c7639sQ5.l0(objQ);
        }
        c7639sQ5.r(false);
        AbstractC3248c11.a(strI7, (InterfaceC0035Ai0) objQ, null, null, z, 0L, c7639sQ, 0, 44);
        AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_market_analyse, c7639sQ5), new BF0(2, context, str), null, AbstractC6726p03.U(), false, 0L, c7639sQ, 0, 52);
        c7639sQ5.r(true);
        AbstractC4857i13.a(c7639sQ5, d.f(c2527Yh1, f2));
        c3118bX1B2 = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ5, 0);
        i3 = c7639sQ5.P;
        ab1N2 = c7639sQ.n();
        interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ5, c2527Yh1);
        if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ5.O) {
            c7639sQ5.m(interfaceC0035Ai1);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ5, mp11, c3118bX1B2);
        Ve3.g(c7639sQ5, mp12, ab1N2);
        if (c7639sQ5.O) {
            AbstractC6494o8.n(i3, c7639sQ5, i3, mp4);
        } else {
            AbstractC6494o8.n(i3, c7639sQ5, i3, mp4);
        }
        Ve3.g(c7639sQ5, mp14, interfaceC3170bi1C2);
        String strI10 = AbstractC5952m63.i(R.string.toolsui_market_remove_watch, c7639sQ5);
        ZA2 za2B4 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
        c4506gi2.a();
        DA2.b(strI10, androidx.compose.foundation.layout.a.o(a.e(c2527Yh1, false, null, null, interfaceC0035Ai0, 7), 0.0f, f5, 1), C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B4, c7639sQ, 0, 0, 65528);
        c7639sQ5.r(true);
        AbstractC4857i13.a(c7639sQ5, d.f(c2527Yh1, f5));
        String strI11 = AbstractC5952m63.i(R.string.toolsui_market_disclaimer, c7639sQ5);
        ZA2 za2R5 = C6536oI.R();
        c4506gi2.a();
        DA2.b(strI11, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R5, c7639sQ, 0, 0, 65530);
        c7639sQ5.r(true);
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1881Sc(str, c0029Ag2, c3644dV0, interfaceC0035Ai0, c7081qK0, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void o(List list, Map map, List list2, C3644dV0 c3644dV0, HV0 hv0, JV0 jv0, C8135uG c8135uG, C1562Pa0 c1562Pa0, C7639sQ c7639sQ, int i) {
        C2527Yh1 c2527Yh1;
        boolean z;
        String str;
        int i2 = 0;
        c7639sQ.d0(229665699);
        c7639sQ.b0(387831090);
        Object objQ = c7639sQ.Q();
        Object obj = C6300nQ.a;
        if (objQ == obj) {
            objQ = T03.h(null, H53.Y);
            c7639sQ.l0(objQ);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
        c7639sQ.r(false);
        a(c3644dV0, hv0, c7639sQ, ((i >> 9) & 112) | 8);
        C2527Yh1 c2527Yh2 = C2527Yh1.b;
        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, AbstractC7156qc1.d));
        if (list.isEmpty()) {
            c7639sQ.b0(-861975222);
            AbstractC4743hb3.b(null, null, null, 0L, null, 0.0f, null, MO.b, c7639sQ, 12582912, 127);
            c7639sQ.r(false);
            c2527Yh1 = c2527Yh2;
            z = true;
        } else {
            C2527Yh1 c2527Yh3 = c2527Yh2;
            c7639sQ.b0(-861829863);
            List<C5771lR2> listK0 = AbstractC6552oM.k0(list, new SV0(map, i2));
            Ki3 ki3 = AbstractC8255ui.a;
            MM mmA = KM.a(AbstractC8255ui.g(AbstractC7156qc1.b), C8289uq0.a0, c7639sQ, 6);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh3);
            InterfaceC5228jQ.g.getClass();
            InterfaceC0035Ai0 interfaceC0035Ai0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, mmA);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            c7639sQ.b0(-175874672);
            for (C5771lR2 c5771lR2 : listK0) {
                C0029Ag2 c0029Ag2 = (C0029Ag2) map.get(c5771lR2.a);
                ArrayList arrayList = new ArrayList();
                Iterator it = list2.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    str = c5771lR2.a;
                    if (!zHasNext) {
                        break;
                    }
                    Object next = it.next();
                    ZK1 zk1 = (ZK1) next;
                    if (AbstractC2894ag3.b(zk1.b, str) && zk1.b()) {
                        arrayList.add(next);
                    }
                }
                boolean zB = AbstractC2894ag3.b((String) interfaceC6123mk1.getValue(), str);
                c7639sQ.b0(533116167);
                boolean zG = c7639sQ.g(c5771lR2);
                Object objQ2 = c7639sQ.Q();
                if (zG || objQ2 == obj) {
                    objQ2 = new C1458Oa0(20, c5771lR2, interfaceC6123mk1);
                    c7639sQ.l0(objQ2);
                }
                InterfaceC0035Ai0 interfaceC0035Ai1 = (InterfaceC0035Ai0) objQ2;
                c7639sQ.r(false);
                c7639sQ.b0(533119263);
                boolean zG2 = ((((i & 458752) ^ 196608) > 131072 && c7639sQ.g(jv0)) || (i & 196608) == 131072) | c7639sQ.g(c5771lR2);
                Object objQ3 = c7639sQ.Q();
                if (zG2 || objQ3 == obj) {
                    objQ3 = new C1458Oa0(21, jv0, c5771lR2);
                    c7639sQ.l0(objQ3);
                }
                c7639sQ.r(false);
                g(c5771lR2, c0029Ag2, arrayList, zB, c3644dV0, interfaceC0035Ai1, (InterfaceC0035Ai0) objQ3, new C7081qK0(c8135uG, c5771lR2, map, 3), c7639sQ, 33344);
                c2527Yh3 = c2527Yh3;
                i2 = 0;
            }
            boolean z2 = i2;
            c2527Yh1 = c2527Yh3;
            z = true;
            AbstractC9355yo2.l(c7639sQ, z2, true, z2);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (((ZK1) obj2).b()) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list2) {
            if (!((ZK1) obj3).b()) {
                arrayList3.add(obj3);
            }
        }
        if ((arrayList2.isEmpty() ^ z) || (arrayList3.isEmpty() ^ z)) {
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.d));
            AbstractC4743hb3.b(null, null, null, 0L, null, 0.0f, null, ZF2.m(-602411355, c7639sQ, new C0858Ig(arrayList2, arrayList3, c1562Pa0, 13)), c7639sQ, 12582912, 127);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5129j3(list, map, list2, c3644dV0, hv0, jv0, c8135uG, c1562Pa0, i);
        }
    }

    public static final String p(ZK1 zk1, C7639sQ c7639sQ) {
        c7639sQ.b0(-112753330);
        StringBuilder sb = new StringBuilder();
        sb.append(zk1.b);
        sb.append(' ');
        sb.append(zk1.d ? "≥ " : "≤ ");
        double d = zk1.e;
        sb.append((Double.isNaN(d) || Double.isInfinite(d)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)));
        String str = zk1.f;
        if (!AbstractC8011tn2.o(str)) {
            sb.append(" — ");
            sb.append(str);
        }
        c7639sQ.b0(780414549);
        if (zk1.h != null && !zk1.i) {
            sb.append(' ');
            sb.append(AbstractC5952m63.i(R.string.toolsui_market_fired, c7639sQ));
        }
        c7639sQ.r(false);
        String string = sb.toString();
        c7639sQ.r(false);
        return string;
    }

    public static final boolean q(int i, int[] iArr) {
        return (iArr[(i * 5) + 1] & 67108864) != 0;
    }

    public static final int r(int i, int[] iArr) {
        return iArr[(i * 5) + 4];
    }

    public static final int s(int i, int[] iArr) {
        return iArr[(i * 5) + 3];
    }

    public static final boolean t(int i, int[] iArr) {
        return (iArr[(i * 5) + 1] & 268435456) != 0;
    }

    public static final boolean u(int i, int[] iArr) {
        return (iArr[(i * 5) + 1] & 536870912) != 0;
    }

    public static final boolean v(int i, int[] iArr) {
        return (iArr[(i * 5) + 1] & 1073741824) != 0;
    }

    public static final int w(int i, int i2, ArrayList arrayList) {
        int iE = E(i, i2, arrayList);
        return iE >= 0 ? iE : -(iE + 1);
    }

    public static final int x(int i, int[] iArr) {
        return iArr[(i * 5) + 1] & 67108863;
    }

    public static final int y(int i, int[] iArr) {
        return iArr[(i * 5) + 2];
    }

    public static final int z(int i, int[] iArr) {
        int i2 = i * 5;
        return C(iArr[i2 + 1] >> 28) + iArr[i2 + 4];
    }
}
