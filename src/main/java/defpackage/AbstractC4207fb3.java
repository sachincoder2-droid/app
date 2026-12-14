package defpackage;

import android.content.Context;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: fb3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4207fb3 {
    /* JADX WARN: Code duplicated, block: B:56:0x0112  */
    public static final void a(boolean z, XZ0 xz0, KZ0 kz0, C7639sQ c7639sQ, int i) {
        int i2;
        boolean z2;
        int i3 = 0;
        c7639sQ.d0(-123780800);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(xz0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(kz0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context applicationContext = ((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
            InterfaceC6123mk1 interfaceC6123mk1B = T03.b(C1381Nh.U, c7639sQ);
            c7639sQ.b0(1760543561);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            H53 h53 = H53.Y;
            if (objQ == c6536oI) {
                objQ = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            Object objI = AbstractC9355yo2.i(1760545353, c7639sQ, false);
            if (objI == c6536oI) {
                objI = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(1760547145, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
            c7639sQ.r(false);
            c7639sQ.b0(1760548458);
            if (!z) {
                i(xz0, c7639sQ, (i2 >> 3) & 14);
                c7639sQ.r(false);
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C6375nh(z, xz0, kz0, i, 0);
                    return;
                }
                return;
            }
            c7639sQ.r(false);
            if (((Boolean) c7639sQ.l(AbstractC6877pa0.a)).booleanValue()) {
                BO1 bo1V2 = c7639sQ.v();
                if (bo1V2 != null) {
                    bo1V2.d = new C6375nh(z, xz0, kz0, i, 1);
                    return;
                }
                return;
            }
            if (((Number) interfaceC6123mk1B.getValue()).intValue() >= 0) {
                C0772Hk1 c0772Hk1 = WD1.a;
                if (WD1.e(applicationContext) != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            if (((Boolean) interfaceC6123mk3.getValue()).booleanValue()) {
                Object objG = AbstractC6494o8.g(1760561508, 1760562158, c7639sQ);
                if (objG == c6536oI) {
                    objG = new C6643oh(interfaceC6123mk3, interfaceC6123mk1, i3);
                    c7639sQ.l0(objG);
                }
                c7639sQ.r(false);
                h((InterfaceC0035Ai0) objG, c7639sQ, 6);
                c7639sQ.r(false);
            } else if (((Boolean) interfaceC6123mk2.getValue()).booleanValue() || !z2) {
                c7639sQ.b0(1760564655);
                if (((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
                    Object objG2 = AbstractC6494o8.g(-1257057583, 1760566144, c7639sQ);
                    if (objG2 == c6536oI) {
                        objG2 = new C6911ph(interfaceC6123mk2, interfaceC6123mk3, interfaceC6123mk1, 0);
                        c7639sQ.l0(objG2);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) objG2;
                    Object objI3 = AbstractC9355yo2.i(1760568348, c7639sQ, false);
                    if (objI3 == c6536oI) {
                        objI3 = new r(interfaceC6123mk2, 15);
                        c7639sQ.l0(objI3);
                    }
                    c7639sQ.r(false);
                    b(interfaceC0035Ai0, (InterfaceC0035Ai0) objI3, c7639sQ, 54);
                    c7639sQ.r(false);
                } else {
                    Object objG3 = AbstractC6494o8.g(1760569584, 1760570203, c7639sQ);
                    if (objG3 == c6536oI) {
                        objG3 = new r(interfaceC6123mk2, 16);
                        c7639sQ.l0(objG3);
                    }
                    c7639sQ.r(false);
                    c((InterfaceC0035Ai0) objG3, c7639sQ, 6);
                    c7639sQ.r(false);
                }
                c7639sQ.r(false);
            } else if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                c7639sQ.b0(1760579317);
                g(0, c7639sQ);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(-1256848581);
                String strI = AbstractC5952m63.i(R.string.settings_safety_applock_confirm_heading, c7639sQ);
                c7639sQ.b0(1760575710);
                Object objQ2 = c7639sQ.Q();
                if (objQ2 == c6536oI) {
                    objQ2 = new C7540s3(interfaceC6123mk1, 5);
                    c7639sQ.l0(objQ2);
                }
                c7639sQ.r(false);
                AbstractC3137bb3.a((InterfaceC0139Bi0) objQ2, null, strI, kz0, false, c7639sQ, 6 | ((i2 << 3) & 7168), 18);
                c7639sQ.r(false);
            }
        }
        BO1 bo1V3 = c7639sQ.v();
        if (bo1V3 != null) {
            bo1V3.d = new C6375nh(z, xz0, kz0, i, 2);
        }
    }

    public static final void b(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1528792694);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(interfaceC0035Ai0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai1) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            Context applicationContext = context.getApplicationContext();
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ).O;
            c7639sQ.b0(2094445706);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = C5303jh.b.m(applicationContext);
                c7639sQ.l0(objQ2);
            }
            C5303jh c5303jh = (C5303jh) objQ2;
            Object objI = AbstractC9355yo2.i(2094447430, c7639sQ, false);
            if (objI == c6536oI) {
                objI = R03.d(1);
                c7639sQ.l0(objI);
            }
            C8322uy1 c8322uy1 = (C8322uy1) objI;
            Object objI2 = AbstractC9355yo2.i(2094449031, c7639sQ, false);
            H53 h53 = H53.Y;
            if (objI2 == c6536oI) {
                objI2 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(2094450671, c7639sQ, false);
            if (objI3 == c6536oI) {
                objI3 = T03.h(null, h53);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(2094452550, c7639sQ, false);
            if (objI4 == c6536oI) {
                objI4 = R03.d(0);
                c7639sQ.l0(objI4);
            }
            C8322uy1 c8322uy2 = (C8322uy1) objI4;
            Object objI5 = AbstractC9355yo2.i(2094454436, c7639sQ, false);
            if (objI5 == c6536oI) {
                objI5 = T03.h(null, h53);
                c7639sQ.l0(objI5);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI5;
            Object objI6 = AbstractC9355yo2.i(2094457181, c7639sQ, false);
            if (objI6 == c6536oI) {
                objI6 = T03.h(null, h53);
                c7639sQ.l0(objI6);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI6;
            Object objI7 = AbstractC9355yo2.i(2094459751, c7639sQ, false);
            if (objI7 == c6536oI) {
                objI7 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI7);
            }
            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI7;
            Object objI8 = AbstractC9355yo2.i(2094461543, c7639sQ, false);
            if (objI8 == c6536oI) {
                objI8 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI8);
            }
            InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI8;
            Object objI9 = AbstractC9355yo2.i(2094463303, c7639sQ, false);
            if (objI9 == c6536oI) {
                objI9 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI9);
            }
            InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objI9;
            c7639sQ.r(false);
            A03.f(Integer.valueOf(c8322uy1.h()), Integer.valueOf(c8322uy2.h()), new C7446rh(c8322uy1, applicationContext, interfaceC6123mk3, interfaceC6123mk4, interfaceC6123mk5, interfaceC6123mk6, null), c7639sQ);
            I2 i3 = new I2(6);
            c7639sQ.b0(2094480559);
            Object objQ3 = c7639sQ.Q();
            if (objQ3 == c6536oI) {
                objQ3 = new C0030Ah(0, c8322uy2);
                c7639sQ.l0(objQ3);
            }
            c7639sQ.r(false);
            A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(-1065254164, c7639sQ, new C9590zh(c5303jh, interfaceC0035Ai1, c8322uy1, interfaceC6123mk1, (C3639dU) wu, applicationContext, context, interfaceC6123mk2, interfaceC6123mk3, interfaceC6123mk4, interfaceC6123mk5, interfaceC6123mk6, interfaceC6123mk7, c8322uy2, AbstractC7837t83.g(i3, (InterfaceC0139Bi0) objQ3, c7639sQ, 56), interfaceC0035Ai0)), c7639sQ, 196608, 31);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8076u3(interfaceC0035Ai0, interfaceC0035Ai1, i, 4);
        }
    }

    public static final void c(InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-960005832);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(interfaceC0035Ai0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(1976988930, c7639sQ, new C9416z3(2, interfaceC0035Ai0)), c7639sQ, 196608, 31);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new O4(i, 1, interfaceC0035Ai0);
        }
    }

    public static final void d(EnumC4104fC1 enumC4104fC1, EnumC6382ni1 enumC6382ni1, boolean z, C7639sQ c7639sQ, int i) {
        int i2;
        long j;
        int i3;
        c7639sQ.d0(-915486296);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(enumC4104fC1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(enumC6382ni1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
            i3 = i;
        } else {
            C9184yA0 c9184yA0C = AbstractC9048xf3.c(AbstractC9048xf3.h(0, c7639sQ, "bg"), 0.0f, 1.0f, Ea3.d(Ea3.h(9000, 0, null, 6), 2, 4), "drift", c7639sQ, 29112, 0);
            C5442kC1 c5442kC1D = AbstractC4743hb3.d(enumC4104fC1);
            EnumC4104fC1 enumC4104fC2 = EnumC4104fC1.MAYA;
            long jM = enumC4104fC1 == enumC4104fC2 ? m(enumC6382ni1) : c5442kC1D.d;
            EN0 en0A = c5442kC1D.a();
            FillElement fillElement = d.c;
            InterfaceC3170bi1 interfaceC3170bi1A = a.a(fillElement, en0A, null, 6);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A);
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
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            C8427vM c8427vM = new C8427vM(C8427vM.b(z ? 0.22f : 0.1f, jM));
            long j2 = C8427vM.g;
            AbstractC1837Rr.a(a.a(fillElement, C0675Gm0.Q(AbstractC6820pM.i(c8427vM, new C8427vM(j2)), R73.a((((Number) c9184yA0C.R.getValue()).floatValue() * 400.0f) + 300.0f, (((Number) c9184yA0C.R.getValue()).floatValue() * 300.0f) + 500.0f), 900.0f, 8), null, 6), c7639sQ, 0);
            if (enumC4104fC1 == enumC4104fC2) {
                C4506gi.a.a();
                j = C4506gi.c().l;
            } else {
                j = jM;
            }
            List listI = AbstractC6820pM.i(new C8427vM(C8427vM.b(0.13f, j)), new C8427vM(j2));
            C9126xy1 c9126xy1 = c9184yA0C.R;
            AbstractC1837Rr.a(a.a(fillElement, C0675Gm0.Q(listI, R73.a(900.0f - (((Number) c9126xy1.getValue()).floatValue() * 300.0f), 1400.0f - (((Number) c9126xy1.getValue()).floatValue() * 200.0f)), 800.0f, 8), null, 6), c7639sQ, 0);
            i3 = i;
            AbstractC5174jC1.b(enumC4104fC1, jM, z, c7639sQ, i2 & 910);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new BR(enumC4104fC1, enumC6382ni1, z, i3);
        }
    }

    public static final void e(EnumC4104fC1 enumC4104fC1, EnumC5004ia1 enumC5004ia1, EnumC6382ni1 enumC6382ni1, float f, long j, EnumC0400Dv1 enumC0400Dv1, EnumC1543Ov1 enumC1543Ov1, C3752du0 c3752du0, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1693537412);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(enumC4104fC1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(enumC5004ia1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.g(enumC6382ni1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.d(f) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= c7639sQ.f(j) ? 16384 : 8192;
        }
        if ((i & 458752) == 0) {
            i2 |= c7639sQ.g(enumC0400Dv1) ? 131072 : 65536;
        }
        if ((i & 3670016) == 0) {
            i2 |= c7639sQ.g(enumC1543Ov1) ? 1048576 : 524288;
        }
        if ((i & 29360128) == 0) {
            i2 |= c7639sQ.g(c3752du0) ? 8388608 : 4194304;
        }
        if ((i & 234881024) == 0) {
            i2 |= c7639sQ.h(z) ? 67108864 : 33554432;
        }
        if ((i & 1879048192) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 536870912 : 268435456;
        }
        if ((i2 & 1533916891) == 306783378 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C5442kC1 c5442kC1D = AbstractC4743hb3.d(enumC4104fC1);
            AbstractC5421k73.a(c5442kC1D.e, enumC5004ia1, f, enumC4104fC1 == EnumC4104fC1.MAYA ? m(enumC6382ni1) : j, c5442kC1D.d, enumC0400Dv1, enumC1543Ov1, c3752du0, z, d.c, interfaceC0035Ai0, c7639sQ, ((i2 >> 3) & 896) | (i2 & 112) | 805306368 | (458752 & i2) | (3670016 & i2) | (29360128 & i2) | (234881024 & i2), (i2 >> 27) & 14);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C4372gC1(enumC4104fC1, enumC5004ia1, enumC6382ni1, f, j, enumC0400Dv1, enumC1543Ov1, c3752du0, z, interfaceC0035Ai0, i);
        }
    }

    public static final void f(EnumC0627Ga0 enumC0627Ga0, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i) {
        int i2;
        C7639sQ c7639sQ2 = c7639sQ;
        c7639sQ2.d0(1874401636);
        if ((i & 14) == 0) {
            i2 = (c7639sQ2.g(enumC0627Ga0) ? 4 : 2) | i;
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
            C7184qi c7184qiG = AbstractC8255ui.g(10);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            MM mmA = KM.a(c7184qiG, C8289uq0.a0, c7639sQ2, 6);
            int i5 = c7639sQ2.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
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
            Ve3.g(c7639sQ2, C4962iQ.f, mmA);
            Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ2, i5, mp);
            }
            Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
            c7639sQ2.b0(-1986934965);
            Iterator it = AbstractC6820pM.i(new C5911ly1(EnumC0627Ga0.R, Integer.valueOf(R.string.settings_safety_applock_relock_every)), new C5911ly1(EnumC0627Ga0.S, Integer.valueOf(R.string.settings_safety_applock_relock_1m)), new C5911ly1(EnumC0627Ga0.T, Integer.valueOf(R.string.settings_safety_applock_relock_5m))).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C5911ly1 c5911ly1 = (C5911ly1) it.next();
                EnumC0627Ga0 enumC0627Ga1 = (EnumC0627Ga0) c5911ly1.O;
                String strI = AbstractC5952m63.i(((Number) c5911ly1.P).intValue(), c7639sQ2);
                boolean z = enumC0627Ga0 == enumC0627Ga1;
                c7639sQ2.b0(1960531147);
                boolean zG = ((i4 & 112) == i3) | c7639sQ2.g(enumC0627Ga1);
                Object objQ = c7639sQ.Q();
                if (zG || objQ == C6300nQ.a) {
                    objQ = new D1(8, interfaceC0139Bi0, enumC0627Ga1);
                    c7639sQ2.l0(objQ);
                }
                c7639sQ2.r(false);
                AbstractC2904ai3.e(strI, null, z, (InterfaceC0035Ai0) objQ, null, false, null, null, false, null, "app_lock.relock", c7639sQ, 48, 6, 1008);
                c7639sQ2 = c7639sQ;
                i3 = i3;
            }
            C7639sQ c7639sQ3 = c7639sQ2;
            c7639sQ3.r(false);
            String strI2 = AbstractC5952m63.i(R.string.settings_safety_applock_relock_note, c7639sQ3);
            ZA2 za2R = C6536oI.R();
            C4506gi.a.a();
            DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R, c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8602w1(enumC0627Ga0, interfaceC0139Bi0, i, 5);
        }
    }

    public static final void g(int i, C7639sQ c7639sQ) {
        c7639sQ.d0(432076323);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            Context applicationContext = context.getApplicationContext();
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ).O;
            c7639sQ.b0(-19156853);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = C5303jh.b.m(applicationContext);
                c7639sQ.l0(objQ2);
            }
            C5303jh c5303jh = (C5303jh) objQ2;
            Object objI = AbstractC9355yo2.i(-19155129, c7639sQ, false);
            if (objI == c6536oI) {
                objI = R03.d(0);
                c7639sQ.l0(objI);
            }
            C8322uy1 c8322uy1 = (C8322uy1) objI;
            Object objI2 = AbstractC9355yo2.i(-19153304, c7639sQ, false);
            H53 h53 = H53.Y;
            if (objI2 == c6536oI) {
                objI2 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(-19151672, c7639sQ, false);
            if (objI3 == c6536oI) {
                objI3 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(-19150032, c7639sQ, false);
            if (objI4 == c6536oI) {
                objI4 = T03.h(null, h53);
                c7639sQ.l0(objI4);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI4;
            Object objI5 = AbstractC9355yo2.i(-19147867, c7639sQ, false);
            if (objI5 == c6536oI) {
                objI5 = T03.h(null, h53);
                c7639sQ.l0(objI5);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI5;
            Object objI6 = AbstractC9355yo2.i(-19145122, c7639sQ, false);
            if (objI6 == c6536oI) {
                objI6 = T03.h(null, h53);
                c7639sQ.l0(objI6);
            }
            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI6;
            Object objI7 = AbstractC9355yo2.i(-19142552, c7639sQ, false);
            if (objI7 == c6536oI) {
                objI7 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI7);
            }
            InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI7;
            Object objI8 = AbstractC9355yo2.i(-19140760, c7639sQ, false);
            if (objI8 == c6536oI) {
                objI8 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI8);
            }
            InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objI8;
            Object objI9 = AbstractC9355yo2.i(-19139000, c7639sQ, false);
            if (objI9 == c6536oI) {
                objI9 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI9);
            }
            InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objI9;
            c7639sQ.r(false);
            A03.e(c7639sQ, new C0238Ch(applicationContext, interfaceC6123mk4, interfaceC6123mk5, interfaceC6123mk6, interfaceC6123mk7, null), Integer.valueOf(c8322uy1.h()));
            I2 i2 = new I2(6);
            c7639sQ.b0(-19123376);
            Object objQ3 = c7639sQ.Q();
            if (objQ3 == c6536oI) {
                objQ3 = new C0030Ah(1, c8322uy1);
                c7639sQ.l0(objQ3);
            }
            c7639sQ.r(false);
            BU0 bu0G = AbstractC7837t83.g(i2, (InterfaceC0139Bi0) objQ3, c7639sQ, 56);
            c7639sQ.b0(-19120065);
            if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(-411820408, c7639sQ, new C9148y3(interfaceC6123mk2, (C3639dU) wu, applicationContext, context, interfaceC6123mk1, interfaceC6123mk3, 1)), c7639sQ, 196608, 31);
                c7639sQ.r(false);
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C7524s(i, 7);
                    return;
                }
                return;
            }
            c7639sQ.r(false);
            A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(260247917, c7639sQ, new A3(c5303jh, c8322uy1, interfaceC6123mk3, interfaceC6123mk1, interfaceC6123mk4, interfaceC6123mk5, interfaceC6123mk6, interfaceC6123mk7, interfaceC6123mk8, bu0G, applicationContext, 1)), c7639sQ, 196608, 31);
        }
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new C7524s(i, 8);
        }
    }

    public static final void h(InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(564751567);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(interfaceC0035Ai0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(1223204377, c7639sQ, new C9416z3(4, interfaceC0035Ai0)), c7639sQ, 196608, 31);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new O4(i, 2, interfaceC0035Ai0);
        }
    }

    public static final void i(XZ0 xz0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1649563435);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(xz0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(-797039029, c7639sQ, new C9416z3(6, xz0)), c7639sQ, 196608, 31);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new O4(i, 3, xz0);
        }
    }

    public static final void j(EnumC0338Dg enumC0338Dg, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i) {
        int i2;
        C7639sQ c7639sQ2 = c7639sQ;
        c7639sQ2.d0(-228425568);
        if ((i & 14) == 0) {
            i2 = (c7639sQ2.g(enumC0338Dg) ? 4 : 2) | i;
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
            C7184qi c7184qiG = AbstractC8255ui.g(10);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            MM mmA = KM.a(c7184qiG, C8289uq0.a0, c7639sQ2, 6);
            int i5 = c7639sQ2.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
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
            Ve3.g(c7639sQ2, C4962iQ.f, mmA);
            Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ2, i5, mp);
            }
            Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
            c7639sQ2.b0(-1993421066);
            Iterator it = AbstractC6820pM.i(new C7866tF2(EnumC0338Dg.HELP_NOT_PRIVATE, Integer.valueOf(R.string.settings_safety_applock_vmode_a), Integer.valueOf(R.string.settings_safety_applock_vmode_a_note)), new C7866tF2(EnumC0338Dg.OWNER_ONLY, Integer.valueOf(R.string.settings_safety_applock_vmode_b), Integer.valueOf(R.string.settings_safety_applock_vmode_b_note)), new C7866tF2(EnumC0338Dg.WAKE_OFF, Integer.valueOf(R.string.settings_safety_applock_vmode_c), Integer.valueOf(R.string.settings_safety_applock_vmode_c_note))).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C7866tF2 c7866tF2 = (C7866tF2) it.next();
                EnumC0338Dg enumC0338Dg2 = (EnumC0338Dg) c7866tF2.O;
                int iIntValue = ((Number) c7866tF2.P).intValue();
                int iIntValue2 = ((Number) c7866tF2.Q).intValue();
                String strI = AbstractC5952m63.i(iIntValue, c7639sQ2);
                String strI2 = AbstractC5952m63.i(iIntValue2, c7639sQ2);
                boolean z = enumC0338Dg == enumC0338Dg2;
                c7639sQ2.b0(755015068);
                boolean zG = c7639sQ2.g(enumC0338Dg2) | ((i4 & 112) == i3);
                Object objQ = c7639sQ.Q();
                if (zG || objQ == C6300nQ.a) {
                    objQ = new D1(9, interfaceC0139Bi0, enumC0338Dg2);
                    c7639sQ2.l0(objQ);
                }
                c7639sQ2.r(false);
                AbstractC2904ai3.e(strI, strI2, z, (InterfaceC0035Ai0) objQ, null, false, null, null, false, null, "app_lock.voice_mode", c7639sQ, 0, 6, 1008);
                c7639sQ2 = c7639sQ;
                i3 = i3;
            }
            C7639sQ c7639sQ3 = c7639sQ2;
            c7639sQ3.r(false);
            c7639sQ3.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8602w1(enumC0338Dg, interfaceC0139Bi0, i, 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:102:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:104:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:106:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:107:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:108:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:115:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:119:0x0224  */
    /* JADX WARN: Code duplicated, block: B:125:0x024f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0259  */
    /* JADX WARN: Code duplicated, block: B:129:0x025e  */
    /* JADX WARN: Code duplicated, block: B:136:0x026e  */
    /* JADX WARN: Code duplicated, block: B:139:0x0290  */
    /* JADX WARN: Code duplicated, block: B:144:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:150:0x0351  */
    /* JADX WARN: Code duplicated, block: B:153:0x035b  */
    /* JADX WARN: Code duplicated, block: B:154:0x035f  */
    /* JADX WARN: Code duplicated, block: B:160:0x036d  */
    public static final void k(EnumC0431Ed0 enumC0431Ed0, CM2 cm2, boolean z, boolean z2, boolean z3, int i, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, InterfaceC0035Ai0 interfaceC0035Ai2, C7639sQ c7639sQ, int i2) {
        int i3;
        boolean z4;
        boolean z5;
        int i4;
        int i5;
        boolean z6;
        String str;
        boolean z7;
        int iP;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        int i6;
        boolean z12;
        c7639sQ.d0(-483530429);
        if ((i2 & 14) == 0) {
            i3 = (c7639sQ.g(enumC0431Ed0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= c7639sQ.g(cm2) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= c7639sQ.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= c7639sQ.h(z2) ? 2048 : 1024;
        }
        if ((57344 & i2) == 0) {
            i3 |= c7639sQ.h(z3) ? 16384 : 8192;
        }
        if ((458752 & i2) == 0) {
            i3 |= c7639sQ.e(i) ? 131072 : 65536;
        }
        if ((3670016 & i2) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? 1048576 : 524288;
        }
        if ((29360128 & i2) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai1) ? 8388608 : 4194304;
        }
        if ((234881024 & i2) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai2) ? 67108864 : 33554432;
        }
        int i7 = i3;
        if ((i7 & 191739611) == 38347922 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            Context applicationContext = context.getApplicationContext();
            c7639sQ.b0(85634380);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = C5303jh.b.m(applicationContext);
                c7639sQ.l0(objQ);
            }
            C5303jh c5303jh = (C5303jh) objQ;
            c7639sQ.r(false);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ2).O;
            c7639sQ.b0(85637617);
            Object objQ3 = c7639sQ.Q();
            if (objQ3 == c6536oI) {
                objQ3 = T03.h(null, H53.Y);
                c7639sQ.l0(objQ3);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ3;
            c7639sQ.r(false);
            String strI = AbstractC5952m63.i(R.string.settings_safety_applock_finger_title, c7639sQ);
            String strI2 = AbstractC5952m63.i(R.string.settings_safety_applock_finger_test_sub, c7639sQ);
            String strI3 = AbstractC5952m63.i(R.string.settings_safety_common_cancel, c7639sQ);
            C7184qi c7184qiG = AbstractC8255ui.g(0);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            MM mmA = KM.a(c7184qiG, C8289uq0.a0, c7639sQ, 6);
            int i8 = c7639sQ.P;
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i8))) {
                AbstractC6494o8.n(i8, c7639sQ, i8, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            if (i >= 0) {
                z4 = false;
                if (c5303jh.a.getBoolean("fingerprint", false)) {
                    z5 = true;
                }
                String strI4 = AbstractC5952m63.i(R.string.settings_safety_applock_m_finger_long, c7639sQ);
                if (enumC0431Ed0 == null) {
                    i4 = -1;
                } else {
                    i4 = AbstractC1070Kh.a[enumC0431Ed0.ordinal()];
                }
                if (i4 != 1) {
                    i5 = R.string.settings_safety_applock_finger_none;
                } else if (i4 != 2) {
                    i5 = R.string.settings_safety_applock_finger_ok;
                } else {
                    i5 = R.string.settings_safety_applock_finger_no_hw;
                }
                String strI5 = AbstractC5952m63.i(i5, c7639sQ);
                if (!z5 || enumC0431Ed0 == EnumC0431Ed0.O) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                AbstractC2904ai3.k(strI4, z5, new C2209Vg(c5303jh, interfaceC0035Ai0, (C3639dU) wu, interfaceC6123mk1, context, strI, strI2, strI3), strI5, null, z6, "", c7639sQ, 1572864, 16);
                str = (String) interfaceC6123mk1.getValue();
                c7639sQ.b0(-726728783);
                if (str != null) {
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
                    AbstractC2904ai3.a(str, null, EnumC4567gx.P, c7639sQ, 384, 2);
                }
                c7639sQ.r(false);
                AbstractC2904ai3.f(null, c7639sQ, 0);
                if (i >= 0 || !c5303jh.a.getBoolean("voice_unlock", false)) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                String strI6 = AbstractC5952m63.i(R.string.settings_safety_applock_m_voice_long, c7639sQ);
                if (cm2 != null) {
                    iP = AbstractC3137bb3.p(cm2);
                } else {
                    iP = R.string.settings_safety_applock_checking;
                }
                String strI7 = AbstractC5952m63.i(iP, c7639sQ);
                if (!z7 || cm2 == CM2.O) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                AbstractC2904ai3.k(strI6, z7, new C0758Hh(c5303jh, interfaceC0035Ai0, 0), strI7, null, z8, "", c7639sQ, 1572864, 16);
                c7639sQ.b0(-726705840);
                if (cm2 == CM2.P) {
                    IH.g(interfaceC0035Ai1, AbstractC9355yo2.f(c2527Yh1, 6, c7639sQ, c2527Yh1, 1.0f), false, null, null, null, null, null, null, TN.h, c7639sQ, ((i7 >> 21) & 14) | 805306416, 508);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-726696940);
                if (cm2 == CM2.S || !z) {
                    z9 = false;
                } else {
                    IH.g(interfaceC0035Ai2, AbstractC9355yo2.f(c2527Yh1, 6, c7639sQ, c2527Yh1, 1.0f), false, null, null, null, null, null, null, ZF2.m(-392423777, c7639sQ, new C0862Ih(z3, 0)), c7639sQ, ((i7 >> 24) & 14) | 805306416, 508);
                    z9 = false;
                }
                c7639sQ.r(z9);
                String strD = PU1.d(c2527Yh1, 6, c7639sQ, R.string.settings_safety_applock_voice_clone_note, c7639sQ);
                ZA2 za2R = C6536oI.R();
                C4506gi.a.a();
                z10 = z9;
                DA2.b(strD, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R, c7639sQ, 0, 0, 65530);
                AbstractC2904ai3.f(null, c7639sQ, z10 ? 1 : 0);
                if (i >= 0 || !c5303jh.a.getBoolean("face_unlock", z10)) {
                    z11 = z10 ? 1 : 0;
                } else {
                    z11 = true;
                }
                String strI8 = AbstractC5952m63.i(R.string.settings_safety_applock_m_face_long, c7639sQ);
                if (z2) {
                    i6 = R.string.settings_safety_applock_face_ok;
                } else {
                    i6 = R.string.settings_safety_applock_face_none;
                }
                String strI9 = AbstractC5952m63.i(i6, c7639sQ);
                if (!z11 || z2) {
                    z12 = true;
                } else {
                    z12 = z10 ? 1 : 0;
                }
                AbstractC2904ai3.k(strI8, z11, new C0758Hh(c5303jh, interfaceC0035Ai0, 1), strI9, null, z12, "", c7639sQ, 1572864, 16);
                c7639sQ.r(true);
            } else {
                z4 = false;
            }
            z5 = z4;
            String strI10 = AbstractC5952m63.i(R.string.settings_safety_applock_m_finger_long, c7639sQ);
            if (enumC0431Ed0 == null) {
                i4 = -1;
            } else {
                i4 = AbstractC1070Kh.a[enumC0431Ed0.ordinal()];
            }
            if (i4 != 1) {
                i5 = R.string.settings_safety_applock_finger_none;
            } else if (i4 != 2) {
                i5 = R.string.settings_safety_applock_finger_ok;
            } else {
                i5 = R.string.settings_safety_applock_finger_no_hw;
            }
            String strI11 = AbstractC5952m63.i(i5, c7639sQ);
            if (z5) {
                z6 = true;
            } else {
                z6 = true;
            }
            AbstractC2904ai3.k(strI10, z5, new C2209Vg(c5303jh, interfaceC0035Ai0, (C3639dU) wu, interfaceC6123mk1, context, strI, strI2, strI3), strI11, null, z6, "", c7639sQ, 1572864, 16);
            str = (String) interfaceC6123mk1.getValue();
            c7639sQ.b0(-726728783);
            if (str != null) {
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
                AbstractC2904ai3.a(str, null, EnumC4567gx.P, c7639sQ, 384, 2);
            }
            c7639sQ.r(false);
            AbstractC2904ai3.f(null, c7639sQ, 0);
            if (i >= 0) {
                z7 = false;
            } else {
                z7 = false;
            }
            String strI12 = AbstractC5952m63.i(R.string.settings_safety_applock_m_voice_long, c7639sQ);
            if (cm2 != null) {
                iP = AbstractC3137bb3.p(cm2);
            } else {
                iP = R.string.settings_safety_applock_checking;
            }
            String strI13 = AbstractC5952m63.i(iP, c7639sQ);
            if (z7) {
                z8 = true;
            } else {
                z8 = true;
            }
            AbstractC2904ai3.k(strI12, z7, new C0758Hh(c5303jh, interfaceC0035Ai0, 0), strI13, null, z8, "", c7639sQ, 1572864, 16);
            c7639sQ.b0(-726705840);
            if (cm2 == CM2.P) {
                IH.g(interfaceC0035Ai1, AbstractC9355yo2.f(c2527Yh1, 6, c7639sQ, c2527Yh1, 1.0f), false, null, null, null, null, null, null, TN.h, c7639sQ, ((i7 >> 21) & 14) | 805306416, 508);
            }
            c7639sQ.r(false);
            c7639sQ.b0(-726696940);
            if (cm2 == CM2.S) {
                z9 = false;
            } else {
                z9 = false;
            }
            c7639sQ.r(z9);
            String strD2 = PU1.d(c2527Yh1, 6, c7639sQ, R.string.settings_safety_applock_voice_clone_note, c7639sQ);
            ZA2 za2R2 = C6536oI.R();
            C4506gi.a.a();
            z10 = z9;
            DA2.b(strD2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R2, c7639sQ, 0, 0, 65530);
            AbstractC2904ai3.f(null, c7639sQ, z10 ? 1 : 0);
            if (i >= 0) {
                z11 = z10 ? 1 : 0;
            } else {
                z11 = z10 ? 1 : 0;
            }
            String strI14 = AbstractC5952m63.i(R.string.settings_safety_applock_m_face_long, c7639sQ);
            if (z2) {
                i6 = R.string.settings_safety_applock_face_ok;
            } else {
                i6 = R.string.settings_safety_applock_face_none;
            }
            String strI15 = AbstractC5952m63.i(i6, c7639sQ);
            if (z11) {
                z12 = true;
            } else {
                z12 = true;
            }
            AbstractC2904ai3.k(strI14, z11, new C0758Hh(c5303jh, interfaceC0035Ai0, 1), strI15, null, z12, "", c7639sQ, 1572864, 16);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0966Jh(enumC0431Ed0, cm2, z, z2, z3, i, interfaceC0035Ai0, interfaceC0035Ai1, interfaceC0035Ai2, i2);
        }
    }

    public static final void l(C8322uy1 c8322uy1) {
        AbstractC6494o8.o(1, c8322uy1);
        C1381Nh c1381Nh = C1381Nh.O;
        C2544Yl2 c2544Yl2 = C1381Nh.T;
        c2544Yl2.j(null, Integer.valueOf(((Number) c2544Yl2.getValue()).intValue() + 1));
    }

    public static final long m(EnumC6382ni1 enumC6382ni1) {
        int iOrdinal = enumC6382ni1.ordinal();
        if (iOrdinal == 0) {
            C4506gi.a.a();
            return C4506gi.c().l;
        }
        if (iOrdinal == 1) {
            C4506gi.a.a();
            return C4506gi.c().m;
        }
        if (iOrdinal == 2) {
            C4506gi.a.a();
            return C4506gi.c().o;
        }
        if (iOrdinal != 3) {
            throw new C6288nN();
        }
        C4506gi.a.a();
        return C4506gi.c().k;
    }

    public static Float n(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return null;
        }
        List listJ0 = AbstractC6552oM.j0(arrayList);
        return (Float) listJ0.get(AbstractC9316yf3.i((int) Math.ceil((AbstractC9316yf3.h(0.1f, 0.0f, 1.0f) * listJ0.size()) - 1.0E-4f), 1, listJ0.size()) - 1);
    }

    public static C8009tn0 o(float f) {
        return new C8009tn0(r(0.4f), Math.abs(f - 0.4f) < 0.005f);
    }

    public static Float p(ArrayList arrayList) {
        Float fN;
        if (arrayList.size() >= 6 && (fN = n(arrayList)) != null) {
            return Float.valueOf(AbstractC9316yf3.h(fN.floatValue() - 0.05f, 0.3f, 0.55f));
        }
        return null;
    }

    public static void q(String str, InterfaceC0035Ai0 interfaceC0035Ai0) {
        C7582sB2 c7582sB2 = new C7582sB2(interfaceC0035Ai0);
        c7582sB2.setDaemon(true);
        c7582sB2.setName(str);
        c7582sB2.start();
    }

    public static String r(float f) {
        int iRound = Math.round(f * 100.0f);
        return (iRound / 100) + "." + AbstractC5868ln2.U(String.valueOf(iRound % 100), 2, '0');
    }
}
