package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: mc3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6086mc3 {
    public static C6986pz0 a;

    public static final void a(C0390Dt c0390Dt, long j, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(271037685);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c0390Dt) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.f(j) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            long j2 = j - c0390Dt.d;
            float fH = j2 >= 3600 ? AbstractC9316yf3.h((4500 - j2) / 900, 0.0f, 1.0f) : 1.0f;
            QW1 qw1B = RW1.b(AbstractC0039Aj0.P0);
            InterfaceC3170bi1 interfaceC3170bi1B = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(d.q(O93.a(a.o(interfaceC3170bi1B, 0.0f, 2, 1), fH), 220), qw1B);
            boolean z = c0390Dt.c;
            InterfaceC3170bi1 interfaceC3170bi1B2 = androidx.compose.foundation.a.b(interfaceC3170bi1A, z ? C0247Cj0.q : C0247Cj0.c, AbstractC5416k63.a);
            if (!z) {
                interfaceC3170bi1B = C4401gJ2.b(1, C0247Cj0.h, interfaceC3170bi1B, qw1B);
            }
            InterfaceC3170bi1 interfaceC3170bi1N = a.n(interfaceC3170bi1B2.k(interfaceC3170bi1B), 10, 6);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
            int i3 = c7639sQ.P;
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
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            DA2.b(c0390Dt.b, null, z ? C0247Cj0.s : C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, XD.a.contains(c0390Dt.b) ? ZA2.b(AbstractC0143Bj0.W, 0L, Xa3.m(26), null, null, null, null, 0L, null, 0, 0L, null, null, 16777213) : AbstractC0143Bj0.C, c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0579Fo0(c0390Dt, j, i);
        }
    }

    public static final void b(FW1 fw1, C5730lH1 c5730lH1, String str, String str2, String str3, boolean z, boolean z2, List list, Map map, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(179339674);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu = ((DQ) objQ).O;
        c7639sQ.b0(1136451239);
        Object objQ2 = c7639sQ.Q();
        H53 h53 = H53.Y;
        if (objQ2 == c6536oI) {
            objQ2 = T03.h("", h53);
            c7639sQ.l0(objQ2);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
        Object objI = AbstractC9355yo2.i(1136452874, c7639sQ, false);
        if (objI == c6536oI) {
            objI = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
        Object objI2 = AbstractC9355yo2.i(1136454556, c7639sQ, false);
        if (objI2 == c6536oI) {
            objI2 = T03.h(null, h53);
            c7639sQ.l0(objI2);
        }
        InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
        Object objI3 = AbstractC9355yo2.i(1136460490, c7639sQ, false);
        if (objI3 == c6536oI) {
            objI3 = R03.d(-1);
            c7639sQ.l0(objI3);
        }
        c7639sQ.r(false);
        A03.e(c7639sQ, new PH1(null, (C8322uy1) objI3, str, str2, list), Integer.valueOf(list.size()));
        AbstractC1383Nh1.a(interfaceC0035Ai0, null, AbstractC1383Nh1.f(6, 2, c7639sQ, true), 0.0f, null, C0247Cj0.b, 0L, 0.0f, 0L, AbstractC4422gP.c, null, null, ZF2.m(-711463715, c7639sQ, new XH1(fw1, z2, z, (C3639dU) wu, c5730lH1, interfaceC6123mk3, map, list, str, str2, str3, interfaceC6123mk1, interfaceC6123mk2)), c7639sQ, ((i >> 27) & 14) | 805306368, 384, 3546);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C4399gJ0(fw1, c5730lH1, str, str2, str3, z, z2, list, map, interfaceC0035Ai0, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(C3315cG c3315cG, C7639sQ c7639sQ, int i) throws Throwable {
        Throwable th;
        C2527Yh1 c2527Yh1;
        C7639sQ c7639sQ2 = c7639sQ;
        c7639sQ2.d0(-1864147243);
        c7639sQ2.b0(-2132605542);
        List list = c3315cG.j;
        if (list.isEmpty()) {
            AbstractC7956tb3.h(AbstractC5952m63.i(R.string.toolsui_proom_moves_empty, c7639sQ2), null, false, false, null, null, c7639sQ, 0, 62);
            c7639sQ2.r(false);
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C4932iI1(c3315cG, i, 0);
                return;
            }
            return;
        }
        c7639sQ2.r(false);
        int i2 = 1;
        X02 x02C = AbstractC9058xh3.c(0, c7639sQ2, 0, 1);
        Integer numValueOf = Integer.valueOf(list.size());
        c7639sQ2.b0(-2132599691);
        boolean zG = c7639sQ2.g(x02C);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (zG || objQ == c6536oI) {
            objQ = new C5198jI1(x02C, null);
            c7639sQ2.l0(objQ);
        }
        c7639sQ2.r(false);
        A03.e(c7639sQ2, (InterfaceC0555Fi0) objQ, numValueOf);
        String strI = AbstractC5952m63.i(R.string.toolsui_proom_by_maya, c7639sQ2);
        C2527Yh1 c2527Yh2 = C2527Yh1.b;
        InterfaceC3170bi1 interfaceC3170bi1B = AbstractC9058xh3.b(d.d(c2527Yh2, 1.0f), x02C);
        C1309Mp c1309Mp = C8289uq0.Y;
        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ2, 48);
        int i3 = c7639sQ2.P;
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
        if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
            AbstractC6494o8.n(i3, c7639sQ2, i3, mp);
        }
        Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
        c7639sQ2.b0(1790312484);
        int i4 = 0;
        for (Object obj : list) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            C7933tW1 c7933tW1 = (C7933tW1) obj;
            c7639sQ2.b0(1790312800);
            if (c7933tW1.a.e == 0) {
                th = null;
                DA2.b(AbstractC0094Ax.e((i4 / 2) + i2, "."), a.q(c2527Yh2, 6, 0.0f, 2, 0.0f, 10), C0247Cj0.k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.M, c7639sQ, 48, 1572864, 65528);
            } else {
                th = null;
            }
            c7639sQ.r(false);
            boolean z2 = i4 == list.size() - 1;
            C2527Yh1 c2527Yh3 = c2527Yh2;
            InterfaceC3170bi1 interfaceC3170bi1N = a.n(androidx.compose.foundation.a.b(AbstractC7183qh3.a(c2527Yh3, RW1.b(AbstractC0039Aj0.p)), z2 ? C0247Cj0.c : C8427vM.g, AbstractC5416k63.a), 6, 3);
            c7639sQ.b0(150569385);
            String str = strI;
            boolean zG2 = c7639sQ.g(c7933tW1) | c7639sQ.g(str);
            Object objQ2 = c7639sQ.Q();
            C6536oI c6536oI2 = c6536oI;
            if (zG2 || objQ2 == c6536oI2) {
                objQ2 = new C5891lt1(6, c7933tW1, str);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1B2 = AbstractC5673l42.b(interfaceC3170bi1N, false, (InterfaceC0139Bi0) objQ2);
            C1309Mp c1309Mp2 = c1309Mp;
            C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp2, c7639sQ, 48);
            int i6 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B2);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD1 = C4962iQ.b;
            if (z == 0) {
                AbstractC2904ai3.m();
                throw th;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD1);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B2);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N2);
            MP mp2 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp2);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C2);
            DA2.b(c7933tW1.a.b, null, z2 ? C0247Cj0.q : C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.G, c7639sQ, 0, 1572864, 65530);
            c7639sQ.b0(1665341692);
            if (c7933tW1.d) {
                c2527Yh1 = c2527Yh3;
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 2));
                AbstractC3760dw0.a(AbstractC3409cc3.c(), str, d.l(c2527Yh1, 12), C0247Cj0.q, c7639sQ, 384, 0);
            } else {
                c2527Yh1 = c2527Yh3;
            }
            c7639sQ.r(false);
            c7639sQ.r(true);
            i2 = 1;
            c7639sQ2 = c7639sQ;
            c2527Yh2 = c2527Yh1;
            i4 = i5;
            list = list;
            c1309Mp = c1309Mp2;
            c6536oI = c6536oI2;
            strI = str;
            z = z;
        }
        BO1 bo1G = AbstractC9355yo2.g(c7639sQ2, false, i2);
        if (bo1G != null) {
            bo1G.d = new C4932iI1(c3315cG, i, 1);
        }
    }

    public static final void d(TZ0 tz0, C7639sQ c7639sQ, int i) {
        int i2;
        String strH;
        c7639sQ.d0(-1142083921);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(tz0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C5730lH1 c5730lH1O = AbstractC6622oc3.o(c7639sQ);
            AbstractC6622oc3.b(c5730lH1O, c7639sQ, 8);
            String str = null;
            A03.e(c7639sQ, new C5466kI1((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b), null), UG2.a);
            InterfaceC6123mk1 interfaceC6123mk1F = I2.f(c5730lH1O.c, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F2 = I2.f(c5730lH1O.i, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F3 = I2.f(c5730lH1O.X, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F4 = I2.f(c5730lH1O.e, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F5 = I2.f(XF.k, c7639sQ);
            FW1 fw1 = (FW1) interfaceC6123mk1F2.getValue();
            c7639sQ.b0(1817835806);
            if (fw1 != null) {
                GW1 gw1 = GW1.LOBBY;
                GW1 gw2 = fw1.h;
                String str2 = fw1.b;
                if (gw2 == gw1) {
                    c7639sQ.b0(923756794);
                    strH = AbstractC5952m63.j(R.string.toolsui_plobby_title, new Object[]{AbstractC6622oc3.h(str2, c7639sQ)}, c7639sQ);
                } else {
                    c7639sQ.b0(923759019);
                    strH = AbstractC6622oc3.h(str2, c7639sQ);
                }
                c7639sQ.r(false);
                str = strH;
            }
            c7639sQ.r(false);
            c7639sQ.b0(1817835684);
            String strI = str == null ? AbstractC5952m63.i(R.string.toolsui_play_room_title, c7639sQ) : str;
            c7639sQ.r(false);
            AbstractC7956tb3.f(strI, tz0, AbstractC5952m63.i(R.string.toolsui_gz_back, c7639sQ), null, false, AbstractC8255ui.g(10), AbstractC4422gP.a, ZF2.m(-2048504185, c7639sQ, new C7530s1(c5730lH1O, interfaceC6123mk1F, interfaceC6123mk1F2, interfaceC6123mk1F5, interfaceC6123mk1F4, tz0, interfaceC6123mk1F3, 12)), c7639sQ, ((i2 << 3) & 112) | 14352384, 24);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new O4(i, 13, tz0);
        }
    }

    public static final void e(String str, int i, boolean z, boolean z2, C7639sQ c7639sQ, int i2) {
        int i3;
        String upperCase;
        c7639sQ.d0(1081732855);
        if ((i2 & 14) == 0) {
            i3 = (c7639sQ.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= c7639sQ.e(i) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= c7639sQ.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= c7639sQ.h(z2) ? 2048 : 1024;
        }
        if ((i3 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            int iCharCount = 0;
            while (true) {
                if (iCharCount >= str.length()) {
                    upperCase = "?";
                    break;
                }
                int iCodePointAt = str.codePointAt(iCharCount);
                if (Character.isLetterOrDigit(iCodePointAt)) {
                    upperCase = new String(Character.toChars(iCodePointAt)).toUpperCase(Locale.ROOT);
                    break;
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            List list = C0247Cj0.H;
            int size = list.size();
            int i4 = i3 << 3;
            AbstractC7956tb3.j(upperCase, str, ((C8427vM) list.get(size > 0 ? Math.floorMod(str.hashCode(), size) : 0)).a, z, null, ZF2.m(-996957975, c7639sQ, new CG(i, z2)), null, c7639sQ, (i4 & 112) | 196608 | (i4 & 7168), 80);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6002mI1(i, i2, str, z, z2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code duplicated, block: B:23:0x0065  */
    /* JADX WARN: Code duplicated, block: B:26:0x0094  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    public static final void f(C3315cG c3315cG, C3048bG c3048bG, String str, JB jb, C7639sQ c7639sQ, int i) {
        int i2;
        int i3;
        String strC;
        boolean z;
        BO1 bo1V;
        c7639sQ.d0(-2131620779);
        int i4 = c3048bG.a;
        int iC = AbstractC0094Ax.C(i4);
        if (iC != 0) {
            if (iC == 1) {
                c7639sQ.b0(237026851);
                strC = AbstractC5952m63.j(R.string.toolsui_proom_result_lost, new Object[]{str}, c7639sQ);
                c7639sQ.r(false);
            } else if (iC == 2) {
                i2 = 237029758;
                i3 = R.string.toolsui_proom_result_draw;
            } else if (iC == 3) {
                i2 = 237032609;
                i3 = R.string.toolsui_proom_result_aborted;
            } else {
                if (iC != 4) {
                    throw AbstractC3708dj.f(236302156, c7639sQ, false);
                }
                i2 = 237035487;
                i3 = R.string.toolsui_proom_result_ended;
            }
            String str2 = strC;
            C6986pz0 c6986pz0S = AbstractC6726p03.s();
            if (i4 == 1) {
                z = true;
            } else {
                z = false;
            }
            AbstractC7956tb3.d(str2, c6986pz0S, z, null, w(c3048bG.b, c7639sQ), ZF2.m(384066291, c7639sQ, new C8880x3((Object) c3048bG, (Object) c3315cG, str, (HH0) jb, 17)), c7639sQ, 196608, 8);
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new T8((Object) c3315cG, (Object) c3048bG, (Serializable) str, (InterfaceC0035Ai0) jb, i, 13);
            }
        }
        i2 = 237024125;
        i3 = R.string.toolsui_proom_result_won;
        strC = PU1.c(c7639sQ, i2, i3, c7639sQ, false);
        String str3 = strC;
        C6986pz0 c6986pz0S2 = AbstractC6726p03.s();
        if (i4 == 1) {
            z = true;
        } else {
            z = false;
        }
        AbstractC7956tb3.d(str3, c6986pz0S2, z, null, w(c3048bG.b, c7639sQ), ZF2.m(384066291, c7639sQ, new C8880x3((Object) c3048bG, (Object) c3315cG, str, (HH0) jb, 17)), c7639sQ, 196608, 8);
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new T8((Object) c3315cG, (Object) c3048bG, (Serializable) str, (InterfaceC0035Ai0) jb, i, 13);
        }
    }

    public static final void g(C3315cG c3315cG, IF r13, String str, C7639sQ c7639sQ, int i) {
        String strJ;
        c7639sQ.d0(834015206);
        boolean zA = c3315cG.a();
        boolean z = c3315cG.i;
        if (!zA) {
            c7639sQ.b0(73071327);
            c7639sQ.r(false);
            strJ = null;
        } else if (r13.b) {
            strJ = PU1.c(c7639sQ, -1660209907, R.string.toolsui_proom_thinking, c7639sQ, false);
        } else if (r13.a) {
            strJ = PU1.c(c7639sQ, -1660207668, R.string.toolsui_proom_sending, c7639sQ, false);
        } else {
            boolean z2 = c3315cG.l;
            if (z && z2) {
                c7639sQ.b0(-1660205053);
                strJ = AbstractC5952m63.i(R.string.toolsui_proom_check, c7639sQ) + " " + AbstractC5952m63.i(R.string.toolsui_proom_turn_mine, c7639sQ);
                c7639sQ.r(false);
            } else if (z2) {
                strJ = PU1.c(c7639sQ, -1660201202, R.string.toolsui_proom_turn_mine, c7639sQ, false);
            } else {
                c7639sQ.b0(-1660199115);
                strJ = AbstractC5952m63.j(R.string.toolsui_proom_turn_theirs, new Object[]{str}, c7639sQ);
                c7639sQ.r(false);
            }
        }
        if (strJ == null) {
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C6270nI1(c3315cG, r13, str, i, 1);
                return;
            }
            return;
        }
        AbstractC7956tb3.h(strJ, null, false, false, AbstractC0143Bj0.t, new C8427vM(z ? FG.d : C0247Cj0.i), c7639sQ, 24576, 14);
        C7933tW1 c7933tW1 = (C7933tW1) AbstractC6552oM.S(c3315cG.j);
        if (c7933tW1 != null && c7933tW1.d && !AbstractC2894ag3.b(c7933tW1.c, c3315cG.c)) {
            AbstractC7956tb3.h(AbstractC5952m63.j(R.string.toolsui_proom_last_by_maya, new Object[]{str}, c7639sQ), null, false, false, AbstractC0143Bj0.M, new C8427vM(C0247Cj0.q), c7639sQ, 24576, 14);
        }
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new C6270nI1(c3315cG, r13, str, i, 0);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r0v52 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v52 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v52 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v52 ??, new type: int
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
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v52 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public static final void h(defpackage.C3315cG r51, defpackage.FW1 r52, defpackage.C5730lH1 r53, java.lang.String r54, boolean r55, boolean r56, defpackage.C7639sQ r57, int r58) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2480
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC6086mc3.h(cG, FW1, lH1, java.lang.String, boolean, boolean, sQ, int):void");
    }

    public static final void i(int i, C7639sQ c7639sQ, String str) {
        int i2;
        c7639sQ.d0(599106350);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Bb3.d(d.d(C2527Yh1.b, 1.0f), 0.0f, 0L, null, null, null, null, ZF2.m(315843741, c7639sQ, new C8752wa0(str, 7)), c7639sQ, 12582918, 126);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7005q3(str, i, 10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:34:0x006f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0075  */
    /* JADX WARN: Code duplicated, block: B:37:0x0079  */
    /* JADX WARN: Code duplicated, block: B:39:0x007f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:42:0x008a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0098  */
    /* JADX WARN: Code duplicated, block: B:46:0x009a  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cc  */
    public static final boolean j(C6298nP1 c6298nP1, C6298nP1 c6298nP2, C6298nP1 c6298nP3, int i) {
        float f;
        float fMax;
        float f2;
        if (!k(i, c6298nP3, c6298nP1) && k(i, c6298nP2, c6298nP1)) {
            boolean zA = C6366nf0.a(i, 3);
            float f3 = c6298nP3.b;
            float f4 = c6298nP3.d;
            float f5 = c6298nP3.a;
            float f6 = c6298nP3.c;
            float f7 = c6298nP1.d;
            float f8 = c6298nP1.b;
            float f9 = c6298nP1.c;
            float f10 = c6298nP1.a;
            if (zA) {
                if (f10 >= f6) {
                    if (!C6366nf0.a(i, 3) && !C6366nf0.a(i, 4)) {
                        if (C6366nf0.a(i, 3)) {
                            f = f10 - c6298nP2.c;
                        } else if (C6366nf0.a(i, 4)) {
                            f = c6298nP2.a - f9;
                        } else if (C6366nf0.a(i, 5)) {
                            f = f8 - c6298nP2.d;
                        } else {
                            if (C6366nf0.a(i, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f = c6298nP2.b - f7;
                        }
                        fMax = Math.max(0.0f, f);
                        if (C6366nf0.a(i, 3)) {
                            f2 = f10 - f5;
                        } else if (C6366nf0.a(i, 4)) {
                            f2 = f6 - f9;
                        } else if (C6366nf0.a(i, 5)) {
                            f2 = f8 - f3;
                        } else {
                            if (C6366nf0.a(i, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f2 = f4 - f7;
                        }
                        if (fMax < Math.max(1.0f, f2)) {
                        }
                    }
                }
            } else if (C6366nf0.a(i, 4)) {
                if (f9 <= f5) {
                    if (!C6366nf0.a(i, 3)) {
                        if (C6366nf0.a(i, 3)) {
                            f = f10 - c6298nP2.c;
                        } else if (C6366nf0.a(i, 4)) {
                            f = c6298nP2.a - f9;
                        } else if (C6366nf0.a(i, 5)) {
                            f = f8 - c6298nP2.d;
                        } else {
                            if (C6366nf0.a(i, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f = c6298nP2.b - f7;
                        }
                        fMax = Math.max(0.0f, f);
                        if (C6366nf0.a(i, 3)) {
                            f2 = f10 - f5;
                        } else if (C6366nf0.a(i, 4)) {
                            f2 = f6 - f9;
                        } else if (C6366nf0.a(i, 5)) {
                            f2 = f8 - f3;
                        } else {
                            if (C6366nf0.a(i, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f2 = f4 - f7;
                        }
                        if (fMax < Math.max(1.0f, f2)) {
                        }
                    }
                }
            } else if (C6366nf0.a(i, 5)) {
                if (f8 >= f4) {
                    if (!C6366nf0.a(i, 3)) {
                        if (C6366nf0.a(i, 3)) {
                            f = f10 - c6298nP2.c;
                        } else if (C6366nf0.a(i, 4)) {
                            f = c6298nP2.a - f9;
                        } else if (C6366nf0.a(i, 5)) {
                            f = f8 - c6298nP2.d;
                        } else {
                            if (C6366nf0.a(i, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f = c6298nP2.b - f7;
                        }
                        fMax = Math.max(0.0f, f);
                        if (C6366nf0.a(i, 3)) {
                            f2 = f10 - f5;
                        } else if (C6366nf0.a(i, 4)) {
                            f2 = f6 - f9;
                        } else if (C6366nf0.a(i, 5)) {
                            f2 = f8 - f3;
                        } else {
                            if (C6366nf0.a(i, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f2 = f4 - f7;
                        }
                        if (fMax < Math.max(1.0f, f2)) {
                        }
                    }
                }
            } else {
                if (!C6366nf0.a(i, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                }
                if (f7 <= f3) {
                    if (!C6366nf0.a(i, 3)) {
                        if (C6366nf0.a(i, 3)) {
                            f = f10 - c6298nP2.c;
                        } else if (C6366nf0.a(i, 4)) {
                            f = c6298nP2.a - f9;
                        } else if (C6366nf0.a(i, 5)) {
                            f = f8 - c6298nP2.d;
                        } else {
                            if (C6366nf0.a(i, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f = c6298nP2.b - f7;
                        }
                        fMax = Math.max(0.0f, f);
                        if (C6366nf0.a(i, 3)) {
                            f2 = f10 - f5;
                        } else if (C6366nf0.a(i, 4)) {
                            f2 = f6 - f9;
                        } else if (C6366nf0.a(i, 5)) {
                            f2 = f8 - f3;
                        } else {
                            if (C6366nf0.a(i, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f2 = f4 - f7;
                        }
                        if (fMax < Math.max(1.0f, f2)) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final boolean k(int i, C6298nP1 c6298nP1, C6298nP1 c6298nP2) {
        if (C6366nf0.a(i, 3) ? true : C6366nf0.a(i, 4)) {
            if (c6298nP1.d > c6298nP2.b && c6298nP1.b < c6298nP2.d) {
                return true;
            }
        } else {
            if (!(C6366nf0.a(i, 5) ? true : C6366nf0.a(i, 6))) {
                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            }
            if (c6298nP1.c > c6298nP2.a && c6298nP1.a < c6298nP2.c) {
                return true;
            }
        }
        return false;
    }

    public static final void l(InterfaceC4458gY interfaceC4458gY, C8266uk1 c8266uk1) {
        AbstractC2902ai1 abstractC2902ai1 = ((AbstractC2902ai1) interfaceC4458gY).O;
        if (!abstractC2902ai1.a0) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        C8266uk1 c8266uk2 = new C8266uk1(new AbstractC2902ai1[16]);
        AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.T;
        if (abstractC2902ai2 == null) {
            S03.a(c8266uk2, abstractC2902ai1);
        } else {
            c8266uk2.c(abstractC2902ai2);
        }
        while (c8266uk2.m()) {
            AbstractC2902ai1 abstractC2902ai1B = (AbstractC2902ai1) c8266uk2.o(c8266uk2.Q - 1);
            if ((abstractC2902ai1B.R & 1024) == 0) {
                S03.a(c8266uk2, abstractC2902ai1B);
            } else {
                while (abstractC2902ai1B != null) {
                    if ((abstractC2902ai1B.Q & 1024) != 0) {
                        C8266uk1 c8266uk3 = null;
                        while (abstractC2902ai1B != null) {
                            if (abstractC2902ai1B instanceof C0751Hf0) {
                                C0751Hf0 c0751Hf0 = (C0751Hf0) abstractC2902ai1B;
                                if (c0751Hf0.a0 && !S03.h(c0751Hf0).u0) {
                                    if (c0751Hf0.Q0().a) {
                                        c8266uk1.c(c0751Hf0);
                                    } else {
                                        l(c0751Hf0, c8266uk1);
                                    }
                                }
                            } else if ((abstractC2902ai1B.Q & 1024) != 0 && (abstractC2902ai1B instanceof AbstractC5260jY)) {
                                int i = 0;
                                for (AbstractC2902ai1 abstractC2902ai3 = ((AbstractC5260jY) abstractC2902ai1B).c0; abstractC2902ai3 != null; abstractC2902ai3 = abstractC2902ai3.T) {
                                    if ((abstractC2902ai3.Q & 1024) != 0) {
                                        i++;
                                        if (i == 1) {
                                            abstractC2902ai1B = abstractC2902ai3;
                                        } else {
                                            if (c8266uk3 == null) {
                                                c8266uk3 = new C8266uk1(new AbstractC2902ai1[16]);
                                            }
                                            if (abstractC2902ai1B != null) {
                                                c8266uk3.c(abstractC2902ai1B);
                                                abstractC2902ai1B = null;
                                            }
                                            c8266uk3.c(abstractC2902ai3);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            abstractC2902ai1B = S03.b(c8266uk3);
                        }
                        break;
                    }
                    abstractC2902ai1B = abstractC2902ai1B.T;
                }
            }
        }
    }

    public static final C0751Hf0 m(C8266uk1 c8266uk1, C6298nP1 c6298nP1, int i) {
        C6298nP1 c6298nP1K;
        if (C6366nf0.a(i, 3)) {
            c6298nP1K = c6298nP1.k(c6298nP1.g() + 1, 0.0f);
        } else if (C6366nf0.a(i, 4)) {
            c6298nP1K = c6298nP1.k(-(c6298nP1.g() + 1), 0.0f);
        } else if (C6366nf0.a(i, 5)) {
            c6298nP1K = c6298nP1.k(0.0f, c6298nP1.d() + 1);
        } else {
            if (!C6366nf0.a(i, 6)) {
                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            }
            c6298nP1K = c6298nP1.k(0.0f, -(c6298nP1.d() + 1));
        }
        int i2 = c8266uk1.Q;
        C0751Hf0 c0751Hf0 = null;
        if (i2 > 0) {
            Object[] objArr = c8266uk1.O;
            int i3 = 0;
            do {
                C0751Hf0 c0751Hf1 = (C0751Hf0) objArr[i3];
                if (W83.m(c0751Hf1)) {
                    C6298nP1 c6298nP1I = W83.i(c0751Hf1);
                    if (q(i, c6298nP1I, c6298nP1) && (!q(i, c6298nP1K, c6298nP1) || j(c6298nP1, c6298nP1I, c6298nP1K, i) || (!j(c6298nP1, c6298nP1K, c6298nP1I, i) && r(i, c6298nP1, c6298nP1I) < r(i, c6298nP1, c6298nP1K)))) {
                        c0751Hf0 = c0751Hf1;
                        c6298nP1K = c6298nP1I;
                    }
                }
                i3++;
            } while (i3 < i2);
        }
        return c0751Hf0;
    }

    public static final boolean n(C0751Hf0 c0751Hf0, int i, InterfaceC0139Bi0 interfaceC0139Bi0) {
        C6298nP1 c6298nP1;
        C8266uk1 c8266uk1 = new C8266uk1(new C0751Hf0[16]);
        l(c0751Hf0, c8266uk1);
        if (c8266uk1.Q <= 1) {
            C0751Hf0 c0751Hf1 = (C0751Hf0) (c8266uk1.l() ? null : c8266uk1.O[0]);
            if (c0751Hf1 != null) {
                return ((Boolean) interfaceC0139Bi0.k(c0751Hf1)).booleanValue();
            }
            return false;
        }
        if (C6366nf0.a(i, 7)) {
            i = 4;
        }
        if (C6366nf0.a(i, 4) ? true : C6366nf0.a(i, 6)) {
            C6298nP1 c6298nP1I = W83.i(c0751Hf0);
            float f = c6298nP1I.b;
            float f2 = c6298nP1I.a;
            c6298nP1 = new C6298nP1(f2, f, f2, f);
        } else {
            if (!(C6366nf0.a(i, 3) ? true : C6366nf0.a(i, 5))) {
                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            }
            C6298nP1 c6298nP1I2 = W83.i(c0751Hf0);
            float f3 = c6298nP1I2.d;
            float f4 = c6298nP1I2.c;
            c6298nP1 = new C6298nP1(f4, f3, f4, f3);
        }
        C0751Hf0 c0751Hf0M = m(c8266uk1, c6298nP1, i);
        if (c0751Hf0M != null) {
            return ((Boolean) interfaceC0139Bi0.k(c0751Hf0M)).booleanValue();
        }
        return false;
    }

    public static final boolean o(int i, A1 a1, C0751Hf0 c0751Hf0, C6298nP1 c6298nP1) {
        if (x(i, a1, c0751Hf0, c6298nP1)) {
            return true;
        }
        Boolean bool = (Boolean) Ue3.g(c0751Hf0, i, new QY(i, 5, a1, c0751Hf0, c6298nP1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final C6986pz0 p() {
        C6986pz0 c6986pz0 = a;
        if (c6986pz0 != null) {
            return c6986pz0;
        }
        C6450nz0 c6450nz0 = new C6450nz0("Rounded.Headphones", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = ZJ2.a;
        C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
        C0724Gy1 c0724Gy1 = new C0724Gy1();
        c0724Gy1.i(3.0f, 12.0f);
        c0724Gy1.m(7.0f);
        c0724Gy1.d(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        c0724Gy1.f(2.0f);
        c0724Gy1.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        c0724Gy1.m(-4.0f);
        c0724Gy1.d(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        c0724Gy1.e(5.0f);
        c0724Gy1.m(-1.0f);
        c0724Gy1.d(0.0f, -3.87f, 3.13f, -7.0f, 7.0f, -7.0f);
        c0724Gy1.k(7.0f, 3.13f, 7.0f, 7.0f);
        c0724Gy1.m(1.0f);
        c0724Gy1.f(-2.0f);
        c0724Gy1.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        c0724Gy1.m(4.0f);
        c0724Gy1.d(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        c0724Gy1.f(2.0f);
        c0724Gy1.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        c0724Gy1.m(-7.0f);
        c0724Gy1.d(0.0f, -4.97f, -4.03f, -9.0f, -9.0f, -9.0f);
        c0724Gy1.j(3.0f, 7.03f, 3.0f, 12.0f);
        c0724Gy1.b();
        C6450nz0.a(c6450nz0, c0724Gy1.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C6986pz0 c6986pz0B = c6450nz0.b();
        a = c6986pz0B;
        return c6986pz0B;
    }

    public static final boolean q(int i, C6298nP1 c6298nP1, C6298nP1 c6298nP2) {
        boolean zA = C6366nf0.a(i, 3);
        float f = c6298nP1.a;
        float f2 = c6298nP1.c;
        if (zA) {
            float f3 = c6298nP2.c;
            float f4 = c6298nP2.a;
            if ((f3 <= f2 && f4 < f2) || f4 <= f) {
                return false;
            }
        } else if (C6366nf0.a(i, 4)) {
            float f5 = c6298nP2.a;
            float f6 = c6298nP2.c;
            if ((f5 >= f && f6 > f) || f6 >= f2) {
                return false;
            }
        } else {
            boolean zA2 = C6366nf0.a(i, 5);
            float f7 = c6298nP1.b;
            float f8 = c6298nP1.d;
            if (zA2) {
                float f9 = c6298nP2.d;
                float f10 = c6298nP2.b;
                if ((f9 <= f8 && f10 < f8) || f10 <= f7) {
                    return false;
                }
            } else {
                if (!C6366nf0.a(i, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                }
                float f11 = c6298nP2.b;
                float f12 = c6298nP2.d;
                if ((f11 >= f7 && f12 > f7) || f12 >= f8) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code duplicated, block: B:31:0x008b  */
    public static final long r(int i, C6298nP1 c6298nP1, C6298nP1 c6298nP2) {
        float f;
        float f2;
        float f3;
        boolean zA;
        float fG;
        float fG2;
        boolean zA2 = C6366nf0.a(i, 3);
        float f4 = c6298nP2.b;
        float f5 = c6298nP2.a;
        if (!zA2) {
            if (C6366nf0.a(i, 4)) {
                f = f5 - c6298nP1.c;
            } else if (C6366nf0.a(i, 5)) {
                f2 = c6298nP1.b;
                f3 = c6298nP2.d;
            } else {
                if (!C6366nf0.a(i, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                }
                f = f4 - c6298nP1.d;
            }
            long jAbs = (long) Math.abs(Math.max(0.0f, f));
            if (C6366nf0.a(i, 3)) {
                zA = true;
            } else {
                zA = C6366nf0.a(i, 4);
            }
            if (zA) {
                float f6 = 2;
                fG = (c6298nP1.d() / f6) + c6298nP1.b;
                fG2 = (c6298nP2.d() / f6) + f4;
            } else {
                if (C6366nf0.a(i, 5) ? true : C6366nf0.a(i, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                }
                float f7 = 2;
                fG = (c6298nP1.g() / f7) + c6298nP1.a;
                fG2 = (c6298nP2.g() / f7) + f5;
            }
            long jAbs2 = (long) Math.abs(fG - fG2);
            return (jAbs2 * jAbs2) + (((long) 13) * jAbs * jAbs);
        }
        f2 = c6298nP1.a;
        f3 = c6298nP2.c;
        f = f2 - f3;
        long jAbs3 = (long) Math.abs(Math.max(0.0f, f));
        if (C6366nf0.a(i, 3)) {
            zA = true;
        } else {
            zA = C6366nf0.a(i, 4);
        }
        if (zA) {
            float f8 = 2;
            fG = (c6298nP1.d() / f8) + c6298nP1.b;
            fG2 = (c6298nP2.d() / f8) + f4;
        } else {
            if (C6366nf0.a(i, 5) ? true : C6366nf0.a(i, 6)) {
                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            }
            float f9 = 2;
            fG = (c6298nP1.g() / f9) + c6298nP1.a;
            fG2 = (c6298nP2.g() / f9) + f5;
        }
        long jAbs4 = (long) Math.abs(fG - fG2);
        return (jAbs4 * jAbs4) + (((long) 13) * jAbs3 * jAbs3);
    }

    public static final boolean s(C7130qW1 c7130qW1, String str, String str2) {
        String str3 = c7130qW1.c;
        return AbstractC2894ag3.b(str3, str) || (str2 != null && AbstractC2894ag3.b(str3, str2));
    }

    public static final String t(C7130qW1 c7130qW1, Map map) {
        int iC = AbstractC0094Ax.C(c7130qW1.b);
        String str = c7130qW1.d;
        if (iC == 0) {
            if (XD.a.contains(str)) {
                return str;
            }
            return null;
        }
        if (iC == 1) {
            return (String) map.get(str);
        }
        if (iC == 2) {
            return str;
        }
        throw new C6288nN();
    }

    public static C8819wo2 u(String str) {
        HashMap map = new HashMap();
        int iCharCount = 0;
        while (iCharCount < str.length()) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (AbstractC6133mn.l0.contains(Integer.valueOf(iCodePointAt)) && !map.containsKey(Integer.valueOf(iCodePointAt))) {
                map.put(Integer.valueOf(iCodePointAt), Integer.valueOf(iCharCount));
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        C5911ly1 c5911ly1L = AbstractC6133mn.l(str);
        return new C8819wo2((List) c5911ly1L.O, (int[]) c5911ly1L.P, AbstractC5868ln2.K(str, '!', 0, false, 6) >= 0, AbstractC5868ln2.K(str, '?', 0, false, 6) >= 0 || AbstractC5868ln2.K(str, (char) 1567, 0, false, 6) >= 0, map);
    }

    public static final Map v(C7639sQ c7639sQ) {
        c7639sQ.b0(-1843071080);
        Map mapG = PU0.g(new C5911ly1("good_move", AbstractC5952m63.i(R.string.toolsui_proom_q_good_move, c7639sQ)), new C5911ly1("nice_try", AbstractC5952m63.i(R.string.toolsui_proom_q_nice_try, c7639sQ)), new C5911ly1("oops", AbstractC5952m63.i(R.string.toolsui_proom_q_oops, c7639sQ)), new C5911ly1("your_turn", AbstractC5952m63.i(R.string.toolsui_proom_q_your_turn, c7639sQ)), new C5911ly1("thinking", AbstractC5952m63.i(R.string.toolsui_proom_q_thinking, c7639sQ)), new C5911ly1("hurry_up", AbstractC5952m63.i(R.string.toolsui_proom_q_hurry_up, c7639sQ)), new C5911ly1("well_played", AbstractC5952m63.i(R.string.toolsui_proom_q_well_played, c7639sQ)), new C5911ly1("good_game", AbstractC5952m63.i(R.string.toolsui_proom_q_good_game, c7639sQ)), new C5911ly1("rematch", AbstractC5952m63.i(R.string.toolsui_proom_q_rematch, c7639sQ)), new C5911ly1("thanks", AbstractC5952m63.i(R.string.toolsui_proom_q_thanks, c7639sQ)), new C5911ly1("sorry", AbstractC5952m63.i(R.string.toolsui_proom_q_sorry, c7639sQ)), new C5911ly1("hello", AbstractC5952m63.i(R.string.toolsui_proom_q_hello, c7639sQ)));
        c7639sQ.r(false);
        return mapG;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:48:0x00c3  */
    public static final String w(String str, C7639sQ c7639sQ) {
        String strC;
        int i;
        int i2;
        c7639sQ.b0(1157370299);
        switch (str) {
            case "draw_agreed":
                i = -970665431;
                i2 = R.string.toolsui_proom_reason_draw_agreed;
                strC = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                break;
            case "abandoned":
                i = -970662969;
                i2 = R.string.toolsui_proom_reason_abandoned;
                strC = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                break;
            case "insufficient_material":
                i = -970670074;
                i2 = R.string.toolsui_proom_reason_material;
                strC = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                break;
            case "resign":
                i = -970667804;
                i2 = R.string.toolsui_proom_reason_resign;
                strC = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                break;
            case "gone":
                i = -970656382;
                i2 = R.string.toolsui_proom_reason_gone;
                strC = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                break;
            case "idle":
                i = -970658462;
                i2 = R.string.toolsui_proom_reason_idle;
                strC = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                break;
            case "checkmate":
                i = -970680057;
                i2 = R.string.toolsui_proom_reason_checkmate;
                strC = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                break;
            case "fifty_moves":
                i = -970672733;
                i2 = R.string.toolsui_proom_reason_fifty;
                strC = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                break;
            case "dispute":
                i = -970660635;
                i2 = R.string.toolsui_proom_reason_dispute;
                strC = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                break;
            case "repetition":
                i = -970675224;
                i2 = R.string.toolsui_proom_reason_repetition;
                strC = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                break;
            case "stalemate":
                i = -970677657;
                i2 = R.string.toolsui_proom_reason_stalemate;
                strC = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                break;
            default:
                c7639sQ.b0(-25515699);
                c7639sQ.r(false);
                strC = null;
                break;
        }
        c7639sQ.r(false);
        return strC;
    }

    public static final boolean x(int i, A1 a1, C0751Hf0 c0751Hf0, C6298nP1 c6298nP1) {
        C0751Hf0 c0751Hf0M;
        C8266uk1 c8266uk1 = new C8266uk1(new C0751Hf0[16]);
        AbstractC2902ai1 abstractC2902ai1 = c0751Hf0.O;
        if (!abstractC2902ai1.a0) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        C8266uk1 c8266uk2 = new C8266uk1(new AbstractC2902ai1[16]);
        AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.T;
        if (abstractC2902ai2 == null) {
            S03.a(c8266uk2, abstractC2902ai1);
        } else {
            c8266uk2.c(abstractC2902ai2);
        }
        while (c8266uk2.m()) {
            AbstractC2902ai1 abstractC2902ai1B = (AbstractC2902ai1) c8266uk2.o(c8266uk2.Q - 1);
            if ((abstractC2902ai1B.R & 1024) == 0) {
                S03.a(c8266uk2, abstractC2902ai1B);
            } else {
                while (abstractC2902ai1B != null) {
                    if ((abstractC2902ai1B.Q & 1024) != 0) {
                        C8266uk1 c8266uk3 = null;
                        while (abstractC2902ai1B != null) {
                            if (abstractC2902ai1B instanceof C0751Hf0) {
                                C0751Hf0 c0751Hf1 = (C0751Hf0) abstractC2902ai1B;
                                if (c0751Hf1.a0) {
                                    c8266uk1.c(c0751Hf1);
                                }
                            } else if ((abstractC2902ai1B.Q & 1024) != 0 && (abstractC2902ai1B instanceof AbstractC5260jY)) {
                                int i2 = 0;
                                for (AbstractC2902ai1 abstractC2902ai3 = ((AbstractC5260jY) abstractC2902ai1B).c0; abstractC2902ai3 != null; abstractC2902ai3 = abstractC2902ai3.T) {
                                    if ((abstractC2902ai3.Q & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            abstractC2902ai1B = abstractC2902ai3;
                                        } else {
                                            if (c8266uk3 == null) {
                                                c8266uk3 = new C8266uk1(new AbstractC2902ai1[16]);
                                            }
                                            if (abstractC2902ai1B != null) {
                                                c8266uk3.c(abstractC2902ai1B);
                                                abstractC2902ai1B = null;
                                            }
                                            c8266uk3.c(abstractC2902ai3);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            abstractC2902ai1B = S03.b(c8266uk3);
                        }
                        break;
                    }
                    abstractC2902ai1B = abstractC2902ai1B.T;
                }
            }
        }
        while (c8266uk1.m() && (c0751Hf0M = m(c8266uk1, c6298nP1, i)) != null) {
            if (c0751Hf0M.Q0().a) {
                return ((Boolean) a1.k(c0751Hf0M)).booleanValue();
            }
            if (o(i, a1, c0751Hf0M, c6298nP1)) {
                return true;
            }
            c8266uk1.n(c0751Hf0M);
        }
        return false;
    }

    public static final Boolean y(int i, A1 a1, C0751Hf0 c0751Hf0, C6298nP1 c6298nP1) {
        int iOrdinal = c0751Hf0.R0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                C0751Hf0 c0751Hf0L = W83.l(c0751Hf0);
                if (c0751Hf0L == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                }
                int iOrdinal2 = c0751Hf0L.R0().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        Boolean boolY = y(i, a1, c0751Hf0L, c6298nP1);
                        if (!AbstractC2894ag3.b(boolY, Boolean.FALSE)) {
                            return boolY;
                        }
                        if (c6298nP1 == null) {
                            if (c0751Hf0L.R0() != EnumC0647Gf0.P) {
                                throw new IllegalStateException("Searching for active node in inactive hierarchy".toString());
                            }
                            C0751Hf0 c0751Hf0H = W83.h(c0751Hf0L);
                            if (c0751Hf0H == null) {
                                throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                            }
                            c6298nP1 = W83.i(c0751Hf0H);
                        }
                        return Boolean.valueOf(o(i, a1, c0751Hf0, c6298nP1));
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            throw new C6288nN();
                        }
                        throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                    }
                }
                if (c6298nP1 == null) {
                    c6298nP1 = W83.i(c0751Hf0L);
                }
                return Boolean.valueOf(o(i, a1, c0751Hf0, c6298nP1));
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new C6288nN();
                }
                if (c0751Hf0.Q0().a) {
                    return (Boolean) a1.k(c0751Hf0);
                }
                return c6298nP1 == null ? Boolean.valueOf(n(c0751Hf0, i, a1)) : Boolean.valueOf(x(i, a1, c0751Hf0, c6298nP1));
            }
        }
        return Boolean.valueOf(n(c0751Hf0, i, a1));
    }
}
