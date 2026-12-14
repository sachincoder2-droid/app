package defpackage;

import android.content.Context;
import android.os.Build;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class V93 {
    public static final void a(BZ0 bz0, TZ0 tz0, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        Object nu1;
        C6536oI c6536oI;
        InterfaceC6123mk1 interfaceC6123mk1;
        boolean z;
        String strJ;
        InterfaceC6123mk1 interfaceC6123mk2;
        int i3;
        int i4;
        c7639sQ.d0(-1193786970);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(bz0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(tz0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C5730lH1 c5730lH1O = AbstractC6622oc3.o(c7639sQ);
            AbstractC6622oc3.b(c5730lH1O, c7639sQ, 8);
            A03.e(c7639sQ, new C5845li0(c5730lH1O, null), UG2.a);
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI2 = C6300nQ.a;
            if (objQ == c6536oI2) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ).O;
            InterfaceC6123mk1 interfaceC6123mk1F = I2.f(c5730lH1O.c, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F2 = I2.f(c5730lH1O.e, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F3 = I2.f(c5730lH1O.g, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F4 = I2.f(c5730lH1O.i, c7639sQ);
            c7639sQ.b0(-1960275529);
            Object objQ2 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (objQ2 == c6536oI2) {
                try {
                    nu1 = Boolean.valueOf(context.getApplicationContext().getSharedPreferences("maya_play", 0).getBoolean("invites_on", true));
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                Object obj = Boolean.TRUE;
                if (nu1 instanceof NU1) {
                    nu1 = obj;
                }
                objQ2 = T03.h((Boolean) nu1, h53);
                c7639sQ.l0(objQ2);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objQ2;
            Object objI = AbstractC9355yo2.i(-1960273276, c7639sQ, false);
            if (objI == c6536oI2) {
                objI = T03.h(null, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(-1960270548, c7639sQ, false);
            if (objI2 == c6536oI2) {
                objI2 = T03.h(null, h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(-1960268444, c7639sQ, false);
            if (objI3 == c6536oI2) {
                objI3 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(-1960266694, c7639sQ, false);
            if (objI4 == c6536oI2) {
                objI4 = T03.h(null, h53);
                c7639sQ.l0(objI4);
            }
            InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objI4;
            c7639sQ.r(false);
            C3639dU c3639dU = (C3639dU) wu;
            AbstractC9564zb3.e(null, false, AbstractC8255ui.g(12), ZF2.m(2121897576, c7639sQ, new C8256ui0(interfaceC0035Ai0, tz0, bz0, interfaceC6123mk1F, c5730lH1O, interfaceC6123mk1F4, interfaceC6123mk1F2, interfaceC6123mk1F3, c3639dU, interfaceC6123mk4, context, interfaceC6123mk6, interfaceC6123mk3, interfaceC6123mk5, interfaceC6123mk7)), c7639sQ, 3456, 3);
            C3971ei0 c3971ei0 = (C3971ei0) interfaceC6123mk5.getValue();
            c7639sQ.b0(-1959979133);
            if (c3971ei0 == null) {
                c6536oI = c6536oI2;
                z = false;
            } else {
                String str = c3971ei0.b;
                if (AbstractC8011tn2.o(str)) {
                    str = c3971ei0.a;
                }
                String strJ2 = AbstractC5952m63.j(R.string.toolsui_play_pick_game, new Object[]{str}, c7639sQ);
                c7639sQ.b0(677619187);
                Object objQ3 = c7639sQ.Q();
                c6536oI = c6536oI2;
                if (objQ3 == c6536oI) {
                    interfaceC6123mk1 = interfaceC6123mk5;
                    objQ3 = new C1151Lb0(interfaceC6123mk1, 9);
                    c7639sQ.l0(objQ3);
                } else {
                    interfaceC6123mk1 = interfaceC6123mk5;
                }
                z = false;
                c7639sQ.r(false);
                AbstractC9564zb3.b(strJ2, (InterfaceC0035Ai0) objQ3, AbstractC5952m63.i(R.string.toolsui_play_cancel, c7639sQ), ZF2.m(2011934058, c7639sQ, new QZ(c3971ei0, interfaceC6123mk1, c5730lH1O, c3639dU, interfaceC6123mk4, 2)), null, null, false, c7639sQ, 3120, 112);
            }
            if (((Boolean) AbstractC6494o8.h(c7639sQ, z, -1959954256, interfaceC6123mk6)).booleanValue()) {
                c7639sQ.b0(-1959953834);
                Object objQ4 = c7639sQ.Q();
                if (objQ4 == c6536oI) {
                    XI1 xi1 = ((C5998mH1) interfaceC6123mk1F2.getValue()).a;
                    String str2 = xi1 != null ? xi1.b : null;
                    if (str2 == null) {
                        str2 = "";
                    }
                    objQ4 = T03.h(str2, h53);
                    c7639sQ.l0(objQ4);
                }
                InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objQ4;
                c7639sQ.r(z);
                String strI = AbstractC5952m63.i(R.string.toolsui_play_edit_name, c7639sQ);
                c7639sQ.b0(-1959948615);
                Object objQ5 = c7639sQ.Q();
                if (objQ5 == c6536oI) {
                    objQ5 = new C1151Lb0(interfaceC6123mk6, 10);
                    c7639sQ.l0(objQ5);
                }
                c7639sQ.r(z);
                AbstractC9564zb3.b(strI, (InterfaceC0035Ai0) objQ5, AbstractC5952m63.i(R.string.toolsui_play_cancel, c7639sQ), ZF2.m(-1060880404, c7639sQ, new C7808t3(interfaceC6123mk8, 19)), AbstractC5952m63.i(R.string.toolsui_play_save, c7639sQ), new C2397Xb(interfaceC6123mk6, interfaceC6123mk8, c5730lH1O, c3639dU, interfaceC6123mk4, 7), false, c7639sQ, 3120, 64);
            }
            c7639sQ.r(z);
            C5911ly1 c5911ly1 = (C5911ly1) interfaceC6123mk7.getValue();
            if (c5911ly1 != null) {
                String str3 = (String) c5911ly1.O;
                C3971ei0 c3971ei1 = (C3971ei0) c5911ly1.P;
                String str4 = c3971ei1.b;
                if (AbstractC8011tn2.o(str4)) {
                    str4 = c3971ei1.a;
                }
                if (AbstractC2894ag3.b(str3, "block")) {
                    c7639sQ.b0(677671667);
                    strJ = AbstractC5952m63.j(R.string.toolsui_play_block_q, new Object[]{str4}, c7639sQ);
                } else {
                    c7639sQ.b0(677673460);
                    strJ = AbstractC5952m63.j(R.string.toolsui_play_remove_q, new Object[]{str4}, c7639sQ);
                }
                c7639sQ.r(z);
                String str5 = strJ;
                c7639sQ.b0(677675891);
                Object objQ6 = c7639sQ.Q();
                if (objQ6 == c6536oI) {
                    interfaceC6123mk2 = interfaceC6123mk7;
                    objQ6 = new C1151Lb0(interfaceC6123mk2, 11);
                    c7639sQ.l0(objQ6);
                } else {
                    interfaceC6123mk2 = interfaceC6123mk7;
                }
                InterfaceC0035Ai0 interfaceC0035Ai1 = (InterfaceC0035Ai0) objQ6;
                c7639sQ.r(z);
                String strI2 = AbstractC5952m63.i(R.string.toolsui_play_cancel, c7639sQ);
                JN jnM = ZF2.m(2020083613, c7639sQ, new C2237Vn(str3, 3));
                if (AbstractC2894ag3.b(str3, "block")) {
                    i3 = 677689420;
                    i4 = R.string.toolsui_play_block;
                } else {
                    i3 = 677690989;
                    i4 = R.string.toolsui_play_remove;
                }
                AbstractC9564zb3.b(str5, interfaceC0035Ai1, strI2, jnM, PU1.c(c7639sQ, i3, i4, c7639sQ, z), new C8792wi0(c3971ei1, interfaceC6123mk2, str3, c5730lH1O, c3639dU, interfaceC6123mk4), false, c7639sQ, 3120, 64);
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1978Ta0(bz0, tz0, interfaceC0035Ai0, i);
        }
    }

    public static final void b(String str, InterfaceC0035Ai0 interfaceC0035Ai0, C4264fo0 c4264fo0, boolean z, C7639sQ c7639sQ, int i) {
        int i2;
        boolean z2;
        c7639sQ.d0(-937948192);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.g(c4264fo0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2 | 3072;
        if ((i3 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
            z2 = z;
        } else {
            float f = 14;
            float f2 = 8;
            Bb3.f(str, interfaceC0035Ai0, c4264fo0, d.h(C2527Yh1.b, AbstractC0039Aj0.k0, 0.0f, 2), true, false, new C2175Ux1(f, f2, f, f2), c7639sQ, (i3 & 14) | 1575936 | (i3 & 112) | (i3 & 896) | ((i3 << 3) & 57344), 32);
            z2 = true;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C9173y8(str, interfaceC0035Ai0, c4264fo0, z2, i);
        }
    }

    public static final void c(C3971ei0 c3971ei0, int i, ED0 ed0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, InterfaceC0035Ai0 interfaceC0035Ai2, InterfaceC0035Ai0 interfaceC0035Ai3, C7639sQ c7639sQ, int i2) {
        int i3;
        c7639sQ.d0(1036275732);
        if ((i2 & 14) == 0) {
            i3 = (c7639sQ.g(c3971ei0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= c7639sQ.e(i) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= c7639sQ.g(ed0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? 2048 : 1024;
        }
        if ((57344 & i2) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai1) ? 16384 : 8192;
        }
        if ((458752 & i2) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai2) ? 131072 : 65536;
        }
        if ((3670016 & i2) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai3) ? 1048576 : 524288;
        }
        if ((i3 & 2995931) == 599186 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Bb3.d(d.d(C2527Yh1.b, 1.0f), AbstractC0039Aj0.L, 0L, null, null, AbstractC8255ui.g(10), null, ZF2.m(1151764483, c7639sQ, new C5309ji0(ed0, c3971ei0, i, interfaceC0035Ai2, interfaceC0035Ai3, interfaceC0035Ai0, interfaceC0035Ai1)), c7639sQ, 12779574, 92);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5577ki0(c3971ei0, i, ed0, interfaceC0035Ai0, interfaceC0035Ai1, interfaceC0035Ai2, interfaceC0035Ai3, i2);
        }
    }

    public static final void d(WU wu, InterfaceC6123mk1 interfaceC6123mk1, String str, InterfaceC0139Bi0 interfaceC0139Bi0) {
        AbstractC5030if3.f(wu, null, 0, new C9060xi0(str, interfaceC0139Bi0, interfaceC6123mk1, null), 3);
    }

    public static final void e(InterfaceC6123mk1 interfaceC6123mk1, String str, C7639sQ c7639sQ) {
        c7639sQ.b0(394733780);
        C5911ly1 c5911ly1 = (C5911ly1) interfaceC6123mk1.getValue();
        if (c5911ly1 == null) {
            c7639sQ.r(false);
            return;
        }
        if (!AbstractC2894ag3.b(c5911ly1.O, str)) {
            c7639sQ.r(false);
            return;
        }
        String strP = AbstractC6622oc3.p((SF1) c5911ly1.P, c7639sQ);
        if (strP == null) {
            c7639sQ.r(false);
        } else {
            AbstractC9564zb3.d(strP, null, true, c7639sQ, 384, 2);
            c7639sQ.r(false);
        }
    }

    public static final void f(ED0 ed0, C2397Xb c2397Xb, C7720si0 c7720si0, C7720si0 c7720si1, C7988ti0 c7988ti0, TZ0 tz0, C7639sQ c7639sQ, int i) {
        int i2;
        String strJ;
        c7639sQ.d0(-751630380);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(ed0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(c2397Xb) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(c7720si0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.i(c7720si1) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= c7639sQ.i(c7988ti0) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= c7639sQ.i(tz0) ? 131072 : 65536;
        }
        int i3 = i2;
        if ((i3 & 374491) == 74898 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            boolean z = !ed0.f.P;
            QW1 qw1B = RW1.b(AbstractC0039Aj0.q);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
            boolean z2 = ed0.c;
            InterfaceC3170bi1 interfaceC3170bi1B = a.b(interfaceC3170bi1D, (!z || z2) ? C0247Cj0.b : C0247Cj0.f, qw1B);
            float f = 12;
            InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(interfaceC3170bi1B.k((!z || z2) ? C4401gJ2.b(1, C0247Cj0.g, c2527Yh1, qw1B) : C4401gJ2.b(AbstractC0039Aj0.r, C0247Cj0.n, c2527Yh1, qw1B)), 14, f);
            C7184qi c7184qiG = AbstractC8255ui.g(10);
            C1206Lp c1206Lp = C8289uq0.a0;
            MM mmA = KM.a(c7184qiG, c1206Lp, c7639sQ, 6);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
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
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, mmA);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            XI1 xi1 = ed0.d;
            String str = xi1.b;
            if (AbstractC8011tn2.o(str)) {
                String str2 = xi1.a;
                if (AbstractC8011tn2.o(str2)) {
                    str2 = ed0.a;
                }
                str = str2;
            }
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(f), C8289uq0.Y, c7639sQ, 54);
            int i5 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
            Ve3.g(c7639sQ, mp, c3118bX1B);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            String str3 = ed0.e;
            AbstractC6885pb3.d(str3, null, c7639sQ, 0);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            MM mmA2 = KM.a(AbstractC8255ui.c, c1206Lp, c7639sQ, 0);
            int i6 = c7639sQ.P;
            AB1 ab1N3 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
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
            Ve3.g(c7639sQ, mp, mmA2);
            Ve3.g(c7639sQ, mp2, ab1N3);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
            if (z2 != 0) {
                c7639sQ.b0(1135745109);
                strJ = AbstractC5952m63.j(R.string.toolsui_play_inv_to, new Object[]{str, AbstractC6622oc3.h(str3, c7639sQ)}, c7639sQ);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(1135748183);
                strJ = AbstractC5952m63.j(R.string.toolsui_play_inv_from, new Object[]{str, AbstractC6622oc3.h(str3, c7639sQ)}, c7639sQ);
                c7639sQ.r(false);
            }
            DA2.b(strJ, null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.t, c7639sQ, 0, 1572864, 65530);
            HD0 hd0 = ed0.f;
            DA2.b(AbstractC6622oc3.k(hd0, z2, ed0.j, c7639sQ), null, C0247Cj0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.M, c7639sQ, 0, 1572864, 65530);
            c7639sQ.r(true);
            c7639sQ.r(true);
            C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.g(8), C8289uq0.X, c7639sQ, 6);
            int i7 = c7639sQ.P;
            AB1 ab1N4 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
            Ve3.g(c7639sQ, mp, c3118bX1B2);
            Ve3.g(c7639sQ, mp2, ab1N4);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C4);
            if (!z2 && z) {
                c7639sQ.b0(115348202);
                b(AbstractC5952m63.i(R.string.toolsui_play_accept, c7639sQ), c2397Xb, AbstractC4532go0.j, false, c7639sQ, (i3 & 112) | 384);
                b(AbstractC5952m63.i(R.string.toolsui_play_decline, c7639sQ), c7720si0, AbstractC4532go0.m, false, c7639sQ, ((i3 >> 3) & 112) | 384);
                c7639sQ.r(false);
            } else if (z2 && z) {
                c7639sQ.b0(-1797385813);
                b(AbstractC5952m63.i(R.string.toolsui_play_cancel_invite, c7639sQ), c7720si1, AbstractC4532go0.m, false, c7639sQ, ((i3 >> 6) & 112) | 384);
                c7639sQ.r(false);
            } else if (hd0 == HD0.U) {
                c7639sQ.b0(115764873);
                b(AbstractC5952m63.i(R.string.toolsui_play_open_room, c7639sQ), tz0, AbstractC4532go0.l, false, c7639sQ, ((i3 >> 12) & 112) | 384);
                b(AbstractC5952m63.i(R.string.toolsui_play_close, c7639sQ), c7988ti0, AbstractC4532go0.m, false, c7639sQ, ((i3 >> 9) & 112) | 384);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(-1797372862);
                b(AbstractC5952m63.i(R.string.toolsui_play_close, c7639sQ), c7988ti0, AbstractC4532go0.m, false, c7639sQ, ((i3 >> 9) & 112) | 384);
                c7639sQ.r(false);
            }
            c7639sQ.r(true);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5665l3(ed0, c2397Xb, c7720si0, c7720si1, c7988ti0, tz0, i, 6);
        }
    }

    public static final void g(String str, String str2, String str3, long j, long j2, C7639sQ c7639sQ, int i) {
        int i2;
        int i3;
        long j3;
        String upperCase;
        long j4;
        c7639sQ.d0(-1513037830);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.g(str3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.f(j) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= 8192;
        }
        if ((46811 & i2) == 9362 && c7639sQ.F()) {
            c7639sQ.V();
            j4 = j2;
        } else {
            c7639sQ.X();
            if ((i & 1) == 0 || c7639sQ.D()) {
                i3 = i2 & (-57345);
                j3 = C0247Cj0.j;
            } else {
                c7639sQ.V();
                j3 = j2;
                i3 = i2 & (-57345);
            }
            c7639sQ.s();
            C1309Mp c1309Mp = C8289uq0.Y;
            C7184qi c7184qiG = AbstractC8255ui.g(12);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(c7184qiG, c1309Mp, c7639sQ, 54);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
            int iCharCount = 0;
            while (true) {
                if (iCharCount >= str2.length()) {
                    upperCase = "?";
                    break;
                }
                int iCodePointAt = str2.codePointAt(iCharCount);
                if (Character.isLetterOrDigit(iCodePointAt)) {
                    upperCase = new String(Character.toChars(iCodePointAt)).toUpperCase(Locale.ROOT);
                    break;
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            List list = C0247Cj0.H;
            int size = list.size();
            int i5 = i3 >> 3;
            AbstractC6349nb3.a(upperCase, ((C8427vM) list.get(size <= 0 ? 0 : Math.floorMod(str.hashCode(), size))).a, j, EnumC2550Yn0.S, null, null, c7639sQ, (i5 & 896) | 3072, 48);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i6 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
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
            Ve3.g(c7639sQ, mp, mmA);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            DA2.b(str2, null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, AbstractC0143Bj0.t, c7639sQ, i5 & 14, 1575984, 55290);
            DA2.b(str3, null, j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, AbstractC0143Bj0.M, c7639sQ, (i3 >> 6) & 910, 1575936, 57338);
            c7639sQ.r(true);
            c7639sQ.r(true);
            j4 = j3;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C9328yi0(str, str2, str3, j, j4, i);
        }
    }

    public static final boolean h(C6477o42 c6477o42) {
        return !c6477o42.i().O.containsKey(C7548s42.i);
    }

    public static final boolean i(C6477o42 c6477o42) {
        return c6477o42.c.g0 == EnumC8144uI0.P;
    }

    public static final boolean j(C0950Jd c0950Jd) {
        int length = c0950Jd.O.length();
        List list = c0950Jd.R;
        if (list == null) {
            return false;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C0846Id c0846Id = (C0846Id) list.get(i);
            if ((c0846Id.a instanceof NN0) && AbstractC1054Kd.c(0, length, c0846Id.b, c0846Id.c)) {
                return true;
            }
        }
        return false;
    }

    public static final AbstractC0296Cv1 k(EnumC0400Dv1 enumC0400Dv1, boolean z) {
        Object nu1;
        switch (enumC0400Dv1) {
            case HUD_RED:
                return new C4288fu0(z);
            case MAYA_2047:
                return new C7940tY0();
            case NOVA_HUD:
                C4537gp1 c4537gp1 = new C4537gp1(EnumC0400Dv1.NOVA_HUD);
                c4537gp1.e = -1.0f;
                c4537gp1.f = Float.NaN;
                c4537gp1.g = Float.NaN;
                c4537gp1.o = -1;
                return c4537gp1;
            case NEURAL_CORE:
                return new C6671on1();
            case SHARD:
                return new J92();
            case LIQUID_CORE:
                return new C3081bO0(0);
            case PULSE_REACTOR:
                return new C3081bO0(1);
            case PARTICLE_SWARM:
                return new C0308Cy1();
            case FRIDAY:
                return new C3704di0();
            case NOVA_3D:
            case JARVIS_3D:
            case ULTRON_3D:
                if (Build.VERSION.SDK_INT >= 33) {
                    try {
                        nu1 = new C8310uv1(enumC0400Dv1);
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    C8310uv1 c8310uv1 = (C8310uv1) (nu1 instanceof NU1 ? null : nu1);
                    if (c8310uv1 != null) {
                        return c8310uv1;
                    }
                    enumC0400Dv1.a();
                    OU1.a(nu1);
                    break;
                }
                return k(enumC0400Dv1.a(), false);
            default:
                throw new C6288nN();
        }
    }
}
