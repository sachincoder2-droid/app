package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: bU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3104bU {
    public static final KJ1 a = new KJ1(true, 14);
    public static final PT b;

    static {
        long j = C8427vM.d;
        long j2 = C8427vM.b;
        b = new PT(j, j2, j2, C8427vM.b(0.38f, j2), C8427vM.b(0.38f, j2));
    }

    public static final void a(PT pt, InterfaceC3170bi1 interfaceC3170bi1, JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-921259293);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.g(pt) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.i(jn) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 147) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            float f = WT.d;
            QW1 qw1B = RW1.b(WT.e);
            boolean z = Float.compare(f, (float) 0) > 0;
            long j = AbstractC1402Nm0.a;
            InterfaceC3170bi1 interfaceC3170bi1D = AbstractC9058xh3.d(a.o(a.r(androidx.compose.foundation.a.b(AbstractC5580ki3.c(interfaceC3170bi1, f, qw1B, z, j, j), pt.a, AbstractC5416k63.a)), 0.0f, WT.i, 1), AbstractC9058xh3.c(0, c7639sQ, 0, 1));
            int i3 = (i2 << 3) & 7168;
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            jn.i(NM.a, c7639sQ, Integer.valueOf(((i3 >> 6) & 112) | 6));
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new B1((Object) pt, (Object) interfaceC3170bi1, (Object) jn, i, 16);
        }
    }

    public static final void b(String str, boolean z, PT pt, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        boolean z2;
        c7639sQ.d0(791018367);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.g(pt) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c7639sQ.i(interfaceC0659Gi0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 131072 : 65536;
        }
        int i3 = i2;
        if ((74899 & i3) == 74898 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C1309Mp c1309Mp = WT.f;
            Ki3 ki3 = AbstractC8255ui.a;
            float f = WT.h;
            C7184qi c7184qiG = AbstractC8255ui.g(f);
            boolean z3 = ((i3 & 112) == 32) | ((458752 & i3) == 131072);
            Object objQ = c7639sQ.Q();
            if (z3 || objQ == C6300nQ.a) {
                objQ = new C0174Br(3, interfaceC0035Ai0, z);
                c7639sQ.l0(objQ);
            }
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(androidx.compose.foundation.a.e(interfaceC3170bi1, z, str, null, (InterfaceC0035Ai0) objQ, 4), 1.0f);
            float f2 = WT.a;
            float f3 = WT.b;
            float f4 = WT.c;
            InterfaceC3170bi1 interfaceC3170bi1O = a.o(d.n(interfaceC3170bi1D, f2, f4, f3, f4), f, 0.0f, 2);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(c7184qiG, c1309Mp, c7639sQ, 54);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z4 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z4) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, c3118bX1B);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            if (interfaceC0659Gi0 == null) {
                c7639sQ.b0(554568909);
                z2 = false;
            } else {
                c7639sQ.b0(554568910);
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                float f5 = WT.j;
                InterfaceC3170bi1 interfaceC3170bi1K = d.k(c2527Yh1, f5, 0.0f, f5, f5, 2);
                InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                int i5 = c7639sQ.P;
                AB1 ab1N2 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1K);
                if (!z4) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
                Ve3.g(c7639sQ, mp2, ab1N2);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                    AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                z2 = false;
                interfaceC0659Gi0.i(new C8427vM(z ? pt.c : pt.e), c7639sQ, 0);
                c7639sQ.r(true);
            }
            c7639sQ.r(z2);
            ZA2 za2 = new ZA2(z ? pt.b : pt.d, WT.k, WT.l, null, WT.n, null, WT.g, WT.m, null, 16613240);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            Cc3.b(str, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), za2, null, 0, false, 1, 0, null, c7639sQ, (i3 & 14) | 1572864, 440);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0798Hr(str, z, pt, interfaceC3170bi1, interfaceC0659Gi0, interfaceC0035Ai0, i);
        }
    }

    public static final void c(TT tt, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, PT pt, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1447189339);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.g(tt) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c7639sQ.g(pt) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c7639sQ.i(interfaceC0139Bi0) ? 16384 : 8192;
        }
        if ((i2 & 9363) == 9362 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC4208fc.a(tt, interfaceC0035Ai0, a, ZF2.m(795909757, c7639sQ, new U7(pt, interfaceC3170bi1, interfaceC0139Bi0, 5)), c7639sQ, (i2 & 14) | 3456 | (i2 & 112), 0);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1881Sc(tt, interfaceC0035Ai0, interfaceC3170bi1, pt, interfaceC0139Bi0, i);
        }
    }

    public static final void d(TT tt, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(712057293);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.g(tt) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c7639sQ.i(interfaceC0139Bi0) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            boolean zG = c7639sQ.g((Configuration) c7639sQ.l(AndroidCompositionLocals_androidKt.a)) | c7639sQ.g(context);
            Object objQ = c7639sQ.Q();
            if (zG || objQ == C6300nQ.a) {
                PT pt = b;
                long jB = pt.a;
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Widget.PopupMenu, new int[]{R.attr.colorBackground});
                int iN = Qh3.n(jB);
                int color = typedArrayObtainStyledAttributes.getColor(0, iN);
                typedArrayObtainStyledAttributes.recycle();
                if (color != iN) {
                    jB = Qh3.b(color);
                }
                long j = jB;
                TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(R.style.TextAppearance.Widget.PopupMenu.Large, new int[]{R.attr.textColorPrimary});
                ColorStateList colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(0);
                typedArrayObtainStyledAttributes2.recycle();
                long jB2 = pt.b;
                int iN2 = Qh3.n(jB2);
                Integer numValueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{R.attr.state_enabled}, iN2)) : null;
                if (numValueOf != null && numValueOf.intValue() != iN2) {
                    jB2 = Qh3.b(numValueOf.intValue());
                }
                long j2 = jB2;
                long jB3 = pt.d;
                int iN3 = Qh3.n(jB3);
                Integer numValueOf2 = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{-16842910}, iN3)) : null;
                if (numValueOf2 != null && numValueOf2.intValue() != iN3) {
                    jB3 = Qh3.b(numValueOf2.intValue());
                }
                long j3 = jB3;
                objQ = new PT(j, j2, j2, j3, j3);
                c7639sQ.l0(objQ);
            }
            c(tt, interfaceC0035Ai0, interfaceC3170bi1, (PT) objQ, interfaceC0139Bi0, c7639sQ, (i2 & 1022) | ((i2 << 3) & 57344));
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new T8(tt, interfaceC0035Ai0, interfaceC3170bi1, interfaceC0139Bi0, i);
        }
    }
}
