package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: lb3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5813lb3 {
    public static final void a(EnumC3872eL1 enumC3872eL1, String str, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        InterfaceC3170bi1 interfaceC3170bi2;
        c7639sQ.d0(-1235575677);
        if ((i & 14) == 0) {
            i2 = i | (c7639sQ.g(enumC3872eL1) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i3 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            if (c(enumC3872eL1, c7639sQ)) {
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new HB2(enumC3872eL1, str, c2527Yh1, i, 0);
                    return;
                }
                return;
            }
            GB2 gb2G = g(c7639sQ);
            GB2 gb2C = CC2.c(enumC3872eL1);
            c7639sQ.b0(634985047);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = T03.h(Boolean.FALSE, H53.Y);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            c7639sQ.r(false);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(c2527Yh1, RW1.b(C4506gi.b().P * 18));
            c7639sQ.b0(634989924);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = new C5372jx2(interfaceC6123mk1, 3);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            float f = 4;
            InterfaceC3170bi1 interfaceC3170bi1O = a.o(androidx.compose.foundation.a.e(interfaceC3170bi1A, false, null, null, (InterfaceC0035Ai0) objQ2, 7), 0.0f, f, 1);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            String strE = e(gb2C, c7639sQ);
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            long j = C4506gi.c().q;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            DA2.b(strE, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), false), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65528);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
            C6986pz0 c6986pz0T = AbstractC6726p03.t();
            c4506gi.a();
            AbstractC3760dw0.a(c6986pz0T, null, d.l(c2527Yh1, 14), C4506gi.c().k, c7639sQ, 432, 0);
            c7639sQ.r(true);
            if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                c7639sQ.b0(635018053);
                Object objQ3 = c7639sQ.Q();
                if (objQ3 == c6536oI) {
                    objQ3 = new C5372jx2(interfaceC6123mk1, 4);
                    c7639sQ.l0(objQ3);
                }
                c7639sQ.r(false);
                Ye3.b(str, gb2C, gb2G, (InterfaceC0035Ai0) objQ3, c7639sQ, ((i3 >> 3) & 14) | 3072);
            }
            interfaceC3170bi2 = c2527Yh1;
        }
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new HB2(enumC3872eL1, str, interfaceC3170bi2, i, 1);
        }
    }

    public static final void b(String str, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        C5911ly1 c5911ly1;
        InterfaceC3170bi1 interfaceC3170bi2;
        c7639sQ.d0(-1090740045);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (((i2 | 48) & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            GB2 gb2B = CC2.b(str);
            c7639sQ.b0(25707272);
            if (gb2B == GB2.O) {
                String strI = AbstractC5952m63.i(R.string.settings_voice_tier_free, c7639sQ);
                C4506gi.a.a();
                c5911ly1 = new C5911ly1(strI, new C8427vM(C4506gi.c().n));
            } else if (gb2B == GB2.P) {
                C4506gi.a.a();
                c5911ly1 = new C5911ly1("PRO", new C8427vM(C4506gi.c().k));
            } else {
                if (gb2B != GB2.Q) {
                    throw new C6288nN();
                }
                C4506gi.a.a();
                c5911ly1 = new C5911ly1("PRO MAX", new C8427vM(C4506gi.c().m));
            }
            c7639sQ.r(false);
            String str2 = (String) c5911ly1.O;
            long j = ((C8427vM) c5911ly1.P).a;
            ZA2 za2R = C6536oI.R();
            float f = 18;
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1B = androidx.compose.foundation.a.b(AbstractC7183qh3.a(c2527Yh1, RW1.b(C4506gi.b().P * f)), C8427vM.b(0.13f, j), AbstractC5416k63.a);
            long jB = C8427vM.b(0.35f, j);
            c4506gi.a();
            DA2.b(str2, a.n(C4401gJ2.b(1, jB, interfaceC3170bi1B, RW1.b(C4506gi.b().P * f)), 7, 2), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R, c7639sQ, 0, 0, 65528);
            interfaceC3170bi2 = c2527Yh1;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3728do0(i, 6, interfaceC3170bi2, str);
        }
    }

    public static final boolean c(EnumC3872eL1 enumC3872eL1, C7639sQ c7639sQ) {
        c7639sQ.b0(1819779851);
        Set set = CC2.a;
        boolean zA = CC2.a(g(c7639sQ), enumC3872eL1);
        c7639sQ.r(false);
        return zA;
    }

    public static final void d(int i, int i2) {
        if (i > i2) {
            throw new IndexOutOfBoundsException(AbstractC1329Mu.e(i, i2, "toIndex (", ") is greater than size (", ")."));
        }
    }

    public static final String e(GB2 gb2, C7639sQ c7639sQ) {
        String strA;
        c7639sQ.b0(-339778008);
        CG2 cg2H = h(c7639sQ);
        int iOrdinal = gb2.ordinal();
        if (iOrdinal == 0) {
            strA = "";
        } else if (iOrdinal == 1) {
            strA = cg2H.a(new Object[0], R.string.settings_voice_upsell_lock_licensed);
        } else {
            if (iOrdinal != 2) {
                throw new C6288nN();
            }
            strA = cg2H.a(new Object[0], R.string.settings_voice_upsell_lock_promax);
        }
        c7639sQ.r(false);
        return strA;
    }

    public static String f(String str, List list) {
        String strQ;
        String str2;
        if (list.isEmpty()) {
            return AbstractC6079mb1.e("'", str, "' naam ka koi contact nahi mila (milte-julte spelling bhi nahi). Kuch NAHI hua. User se ek line me poochho: \"Contact me naam kaise save hai? Ya number bol do.\"");
        }
        String strQ2 = AbstractC6552oM.Q(list, "; ", null, null, C3836eC1.T, 30);
        if (list.size() == 1) {
            strQ = ((FS) list.get(0)).a;
            str2 = " ko?\"";
        } else {
            strQ = AbstractC6552oM.Q(list, " ya ", null, null, C3836eC1.S, 30);
            str2 = "?\"";
        }
        return NK.h(AbstractC0094Ax.n("'", str, "' naam ka koi contact pakka nahi mila. Kuch NAHI hua. Sabse milte-julte saved naam: ", strQ2, ". User se ek line me poochho: "), AbstractC6079mb1.e("\"", strQ, str2), " Wo jis naam pe haan bole, usi exact naam se dobara bulao; kisi pe haan na bole to poochho: \"Contact me naam kaise save hai? Ya number bol do.\"");
    }

    public static final GB2 g(C7639sQ c7639sQ) {
        c7639sQ.b0(457241315);
        GB2 gb2 = (GB2) T03.b(WM0.w.v((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b)).p, c7639sQ).getValue();
        c7639sQ.r(false);
        return gb2;
    }

    public static final CG2 h(C7639sQ c7639sQ) {
        c7639sQ.b0(-1319583084);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        c7639sQ.b0(-1101832652);
        boolean zG = c7639sQ.g(context);
        Object objQ = c7639sQ.Q();
        if (zG || objQ == C6300nQ.a) {
            objQ = new CG2(context);
            c7639sQ.l0(objQ);
        }
        CG2 cg2 = (CG2) objQ;
        c7639sQ.r(false);
        c7639sQ.r(false);
        return cg2;
    }
}
