package defpackage;

import android.R;
import android.content.Context;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class WW {
    public static final int[] a = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};
    public static final int[] b = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};
    public static final int[] c = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};
    public static final int[] d = {R.attr.name, R.attr.pathData};

    public static final void a(String str, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1854927297);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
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
            c4506gi.a();
            long j = C4506gi.c().p;
            ZA2 za2P = C6536oI.P();
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(C2527Yh1.b, RW1.b(10));
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1B = a.b(interfaceC3170bi1A, C4506gi.c().i, AbstractC5416k63.a);
            c7639sQ.b0(-2101536943);
            boolean z = (i3 & 112) == 32;
            Object objQ = c7639sQ.Q();
            if (z || objQ == C6300nQ.a) {
                objQ = new K4(18, interfaceC0035Ai0);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            DA2.b(str, androidx.compose.foundation.layout.a.n(a.e(interfaceC3170bi1B, false, null, null, (InterfaceC0035Ai0) objQ, 7), 12, 7), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P, c7639sQ, i3 & 14, 0, 65528);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new MY0(str, interfaceC0035Ai0, i, 4);
        }
    }

    public static final void b(int i, C7639sQ c7639sQ) {
        c7639sQ.d0(2101441185);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(652627088);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = C5281jc2.g.p(context);
                c7639sQ.l0(objQ);
            }
            C5281jc2 c5281jc2 = (C5281jc2) objQ;
            c7639sQ.r(false);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ2).O;
            c7639sQ.b0(652630446);
            Object objQ3 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (objQ3 == c6536oI) {
                objQ3 = T03.h(c5281jc2.a(), h53);
                c7639sQ.l0(objQ3);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ3;
            Object objI = AbstractC9355yo2.i(652632355, c7639sQ, false);
            if (objI == c6536oI) {
                objI = T03.h(Q50.O, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(652634961, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = T03.h(null, h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(652637065, c7639sQ, false);
            if (objI3 == c6536oI) {
                objI3 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(652642353, c7639sQ, false);
            if (objI4 == c6536oI) {
                objI4 = T03.h(null, h53);
                c7639sQ.l0(objI4);
            }
            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI4;
            Object objI5 = AbstractC9355yo2.i(652644488, c7639sQ, false);
            if (objI5 == c6536oI) {
                objI5 = T03.h(Boolean.TRUE, h53);
                c7639sQ.l0(objI5);
            }
            InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI5;
            Object objI6 = AbstractC9355yo2.i(652646225, c7639sQ, false);
            if (objI6 == c6536oI) {
                objI6 = T03.h(null, h53);
                c7639sQ.l0(objI6);
            }
            c7639sQ.r(false);
            C3639dU c3639dU = (C3639dU) wu;
            A03.e(c7639sQ, new C6353nc2(c3639dU, interfaceC6123mk6, interfaceC6123mk3, c5281jc2, interfaceC6123mk2, interfaceC6123mk4, interfaceC6123mk1, null), UG2.a);
            A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(-2146404373, c7639sQ, new C7157qc2(interfaceC6123mk1, c5281jc2, interfaceC6123mk6, interfaceC6123mk4, interfaceC6123mk3, interfaceC6123mk2, (InterfaceC6123mk1) objI6, c3639dU, interfaceC6123mk5)), c7639sQ, 196608, 31);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6233n91(i, 14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:55:0x0103  */
    /* JADX WARN: Code duplicated, block: B:58:0x011d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0124  */
    /* JADX WARN: Code duplicated, block: B:61:0x0128  */
    /* JADX WARN: Code duplicated, block: B:66:0x0143  */
    /* JADX WARN: Code duplicated, block: B:69:0x0198  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:74:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:75:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:80:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:86:0x0320  */
    /* JADX WARN: Code duplicated, block: B:88:0x0324  */
    /* JADX WARN: Code duplicated, block: B:90:0x0328  */
    public static final void c(C2608Zb2 c2608Zb2, C0317Da2 c0317Da2, TW0 tw0, C7639sQ c7639sQ, int i) {
        int i2;
        int i3;
        MP mp;
        MM mmA;
        int i4;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C3118bX1 c3118bX1B;
        int i5;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        int i6;
        boolean z;
        int i7;
        int i8;
        boolean z2;
        Object objQ;
        c7639sQ.d0(-869222836);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c2608Zb2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(c0317Da2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(tw0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C1309Mp c1309Mp = C8289uq0.Y;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            Ki3 ki3 = AbstractC8255ui.a;
            C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ, 48);
            int i9 = c7639sQ.P;
            AB1 ab1N3 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z3 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z3) {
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
            Ve3.g(c7639sQ, mp2, c3118bX1B2);
            MP mp3 = C4962iQ.e;
            Ve3.g(c7639sQ, mp3, ab1N3);
            MP mp4 = C4962iQ.g;
            if (c7639sQ.O) {
                i3 = i2;
            } else {
                i3 = i2;
                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i9))) {
                }
                mp = C4962iQ.d;
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C3);
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                i4 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
                if (z3) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp2, mmA);
                Ve3.g(c7639sQ, mp3, ab1N);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp4);
                }
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
                c3118bX1B = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ, 48);
                i5 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                if (z3) {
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
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                    AbstractC6494o8.n(i5, c7639sQ, i5, mp4);
                }
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
                String str = c2608Zb2.a;
                C4506gi c4506gi = C4506gi.a;
                c4506gi.a();
                i6 = i3;
                DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ, 0, 0, 65530);
                float f = 8;
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
                if (AbstractC2894ag3.b(c2608Zb2.d, "store")) {
                    i7 = 1318268322;
                    i8 = com.getmaya.android.R.string.settings_safety_skills_badge_store;
                    z = false;
                } else {
                    z = false;
                    i7 = 1318271043;
                    i8 = com.getmaya.android.R.string.settings_safety_skills_badge_custom;
                }
                String strC = PU1.c(c7639sQ, i7, i8, c7639sQ, z);
                c4506gi.a();
                long j = C4506gi.c().q;
                ZA2 za2R = C6536oI.R();
                float f2 = 6;
                InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(c2527Yh1, RW1.b(f2));
                c4506gi.a();
                DA2.b(strC, androidx.compose.foundation.layout.a.n(a.b(interfaceC3170bi1A, C4506gi.c().i, AbstractC5416k63.a), f2, 2), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R, c7639sQ, 0, 0, 65528);
                c7639sQ.r(true);
                c4506gi.a();
                DA2.b(c2608Zb2.b, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                c7639sQ.r(true);
                c4506gi.a();
                IH.h(c2608Zb2.f, c0317Da2, null, null, false, AbstractC4887i73.c(0L, C4506gi.c().l, 0L, 0L, 0L, 0L, c7639sQ, 65533), null, c7639sQ, i6 & 112, 92);
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f2));
                c4506gi.a();
                long j2 = C4506gi.c().q;
                ZA2 za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
                InterfaceC3170bi1 interfaceC3170bi1A2 = AbstractC7183qh3.a(c2527Yh1, RW1.b(f));
                c7639sQ.b0(-188506665);
                if ((i6 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objQ = c7639sQ.Q();
                if (z2 || objQ == C6300nQ.a) {
                    objQ = new K4(17, tw0);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                DA2.b("", androidx.compose.foundation.layout.a.m(a.e(interfaceC3170bi1A2, false, null, null, (InterfaceC0035Ai0) objQ, 7), f2), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 6, 0, 65528);
                c7639sQ.r(true);
            }
            AbstractC6494o8.n(i9, c7639sQ, i9, mp4);
            mp = C4962iQ.d;
            Ve3.g(c7639sQ, mp, interfaceC3170bi1C3);
            if (1.0f > 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            i4 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, layoutWeightElement2);
            if (z3) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp2, mmA);
            Ve3.g(c7639sQ, mp3, ab1N);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp4);
            } else {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp4);
            }
            Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
            c3118bX1B = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ, 48);
            i5 = c7639sQ.P;
            ab1N2 = c7639sQ.n();
            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            if (z3) {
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
            if (c7639sQ.O) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp4);
            } else {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp4);
            }
            Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
            String str2 = c2608Zb2.a;
            C4506gi c4506gi2 = C4506gi.a;
            c4506gi2.a();
            i6 = i3;
            DA2.b(str2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ, 0, 0, 65530);
            float f3 = 8;
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f3));
            if (AbstractC2894ag3.b(c2608Zb2.d, "store")) {
                i7 = 1318268322;
                i8 = com.getmaya.android.R.string.settings_safety_skills_badge_store;
                z = false;
            } else {
                z = false;
                i7 = 1318271043;
                i8 = com.getmaya.android.R.string.settings_safety_skills_badge_custom;
            }
            String strC2 = PU1.c(c7639sQ, i7, i8, c7639sQ, z);
            c4506gi2.a();
            long j3 = C4506gi.c().q;
            ZA2 za2R2 = C6536oI.R();
            float f4 = 6;
            InterfaceC3170bi1 interfaceC3170bi1A3 = AbstractC7183qh3.a(c2527Yh1, RW1.b(f4));
            c4506gi2.a();
            DA2.b(strC2, androidx.compose.foundation.layout.a.n(a.b(interfaceC3170bi1A3, C4506gi.c().i, AbstractC5416k63.a), f4, 2), j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R2, c7639sQ, 0, 0, 65528);
            c7639sQ.r(true);
            c4506gi2.a();
            DA2.b(c2608Zb2.b, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
            c4506gi2.a();
            IH.h(c2608Zb2.f, c0317Da2, null, null, false, AbstractC4887i73.c(0L, C4506gi.c().l, 0L, 0L, 0L, 0L, c7639sQ, 65533), null, c7639sQ, i6 & 112, 92);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f4));
            c4506gi2.a();
            long j4 = C4506gi.c().q;
            ZA2 za2B1 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
            InterfaceC3170bi1 interfaceC3170bi1A4 = AbstractC7183qh3.a(c2527Yh1, RW1.b(f3));
            c7639sQ.b0(-188506665);
            if ((i6 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            objQ = c7639sQ.Q();
            if (z2) {
                objQ = new K4(17, tw0);
                c7639sQ.l0(objQ);
            } else {
                objQ = new K4(17, tw0);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            DA2.b("", androidx.compose.foundation.layout.a.m(a.e(interfaceC3170bi1A4, false, null, null, (InterfaceC0035Ai0) objQ, 7), f4), j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 6, 0, 65528);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7259r01(c2608Zb2, c0317Da2, tw0, i, 18);
        }
    }

    public static final void d(YC yc, EnumC0885Im2 enumC0885Im2, C6727p1 c6727p1, C7639sQ c7639sQ, int i) {
        int i2;
        boolean z;
        c7639sQ.d0(-64278055);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(yc) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(enumC0885Im2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(c6727p1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C1309Mp c1309Mp = C8289uq0.Y;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z2 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z2) {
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
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i5 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
            if (!z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, mmA);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(yc.a, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ, 0, 0, 65530);
            c4506gi.a();
            DA2.b(yc.b, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 8));
            int iOrdinal = enumC0885Im2.ordinal();
            if (iOrdinal == 0) {
                c7639sQ.b0(342547006);
                a(AbstractC5952m63.i(com.getmaya.android.R.string.settings_safety_skills_install, c7639sQ), c6727p1, c7639sQ, (i3 >> 3) & 112);
                c7639sQ.r(false);
            } else if (iOrdinal == 1) {
                c7639sQ.b0(342557448);
                c4506gi.a();
                DA2.b("", null, C4506gi.c().l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 6, 0, 65530);
                c7639sQ.r(false);
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    c7639sQ.b0(2029410034);
                    c7639sQ.r(false);
                    z = true;
                } else {
                    c7639sQ.b0(342554069);
                    c4506gi.a();
                    DA2.b("…", null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 6, 0, 65530);
                    c7639sQ.r(false);
                }
                c7639sQ.r(z);
            } else {
                c7639sQ.b0(342550589);
                a(AbstractC5952m63.i(com.getmaya.android.R.string.settings_safety_skills_update, c7639sQ), c6727p1, c7639sQ, (i3 >> 3) & 112);
                c7639sQ.r(false);
            }
            z = true;
            c7639sQ.r(z);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7259r01(yc, enumC0885Im2, c6727p1, i, 19);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0014, code lost:
    
        if (r6 == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int e(int r3, int r4, int r5, boolean r6) {
        /*
            r0 = 0
            if (r4 < r5) goto L9
            if (r6 == 0) goto L6
            goto L28
        L6:
            int r0 = r5 - r4
            goto L28
        L9:
            r1 = r6 ^ 1
            if (r1 == 0) goto L10
            if (r4 > r3) goto L1a
            goto L14
        L10:
            int r2 = r5 - r4
            if (r2 <= r3) goto L1a
        L14:
            if (r6 == 0) goto L17
            goto L18
        L17:
            int r3 = r3 - r4
        L18:
            r0 = r3
            goto L28
        L1a:
            if (r6 == 0) goto L1f
            if (r4 > r3) goto L26
            goto L23
        L1f:
            int r6 = r5 - r4
            if (r6 <= r3) goto L26
        L23:
            if (r1 == 0) goto L17
            goto L18
        L26:
            if (r1 == 0) goto L6
        L28:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.WW.e(int, int, int, boolean):int");
    }

    public static final String f(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static ArrayList g(long j, ArrayList arrayList) {
        HashSet hashSet = new HashSet();
        for (Object obj : arrayList) {
            if (((Number) obj).longValue() > 0) {
                hashSet.add(obj);
            }
        }
        HashSet hashSet2 = new HashSet(arrayList.size());
        if (j <= 0) {
            j = 1;
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            if (jLongValue <= 0 || !hashSet2.add(Long.valueOf(jLongValue))) {
                while (true) {
                    if (!hashSet.contains(Long.valueOf(j)) && !hashSet2.contains(Long.valueOf(j))) {
                        break;
                    }
                    j++;
                }
                hashSet2.add(Long.valueOf(j));
                jLongValue = j;
            }
            arrayList2.add(Long.valueOf(jLongValue));
        }
        return arrayList2;
    }

    public static final String h(InterfaceC4174fU interfaceC4174fU) {
        Object nu1;
        if (interfaceC4174fU instanceof C4313g00) {
            return interfaceC4174fU.toString();
        }
        try {
            nu1 = interfaceC4174fU + '@' + f(interfaceC4174fU);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (OU1.a(nu1) != null) {
            nu1 = interfaceC4174fU.getClass().getName() + '@' + f(interfaceC4174fU);
        }
        return (String) nu1;
    }
}
