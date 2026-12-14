package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class UT extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ UT(int i, Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        super(3);
        this.P = i;
        this.R = obj;
        this.Q = z;
        this.S = obj2;
        this.T = obj3;
        this.U = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x03f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:107:0x044a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0459  */
    /* JADX WARN: Code duplicated, block: B:112:0x045e  */
    /* JADX WARN: Code duplicated, block: B:148:0x0550  */
    /* JADX WARN: Code duplicated, block: B:46:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:49:0x0216  */
    /* JADX WARN: Code duplicated, block: B:51:0x023c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0243  */
    /* JADX WARN: Code duplicated, block: B:54:0x0247  */
    /* JADX WARN: Code duplicated, block: B:59:0x0262  */
    /* JADX WARN: Code duplicated, block: B:70:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:72:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:73:0x02bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:75:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:77:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:78:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:80:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:81:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:89:0x0328  */
    /* JADX WARN: Code duplicated, block: B:98:0x03a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x03a3  */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        boolean z;
        UG2 ug2;
        MP mp;
        C3632dS0 c3632dS0;
        FT0 ft0;
        int i;
        ZR0 zr0C;
        int i2;
        boolean z2;
        MM mmA;
        int i3;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        List list;
        int i4;
        boolean z3;
        int i5;
        String strJ;
        long j;
        C8720wS0 c8720wS0;
        boolean z4;
        boolean z5;
        boolean z6 = this.Q;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        UG2 ug3 = UG2.a;
        Object obj4 = this.T;
        Object obj5 = this.S;
        Object obj6 = this.R;
        Object obj7 = this.U;
        switch (this.P) {
            case 0:
                PT pt = (PT) obj;
                C7639sQ c7639sQ = (C7639sQ) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= c7639sQ.g(pt) ? 4 : 2;
                }
                if ((iIntValue & 19) == 18 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    String str = (String) ((InterfaceC0555Fi0) obj6).j(c7639sQ, 0);
                    if (!(!AbstractC8011tn2.o(str))) {
                        throw new IllegalStateException("Label must not be blank".toString());
                    }
                    AbstractC3104bU.b(str, this.Q, pt, (InterfaceC3170bi1) obj5, (InterfaceC0659Gi0) obj4, (InterfaceC0035Ai0) obj7, c7639sQ, (iIntValue << 6) & 896);
                }
                return ug3;
            case 1:
                int iIntValue2 = ((Number) obj).intValue();
                int iIntValue3 = ((Number) obj2).intValue();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                InterfaceC2247Vp1 interfaceC2247Vp1 = (InterfaceC2247Vp1) obj6;
                if (!zBooleanValue) {
                    iIntValue2 = interfaceC2247Vp1.c(iIntValue2);
                }
                if (!zBooleanValue) {
                    iIntValue3 = interfaceC2247Vp1.c(iIntValue3);
                }
                if (z6) {
                    C6775pA2 c6775pA2 = (C6775pA2) obj5;
                    long j2 = c6775pA2.b;
                    int i6 = SA2.c;
                    if (iIntValue2 == ((int) (j2 >> 32)) && iIntValue3 == ((int) (j2 & 4294967295L))) {
                        z = false;
                    } else {
                        int iMin = Math.min(iIntValue2, iIntValue3);
                        EnumC6410np0 enumC6410np0 = EnumC6410np0.O;
                        C4901iA2 c4901iA2 = (C4901iA2) obj4;
                        if (iMin >= 0) {
                            int iMax = Math.max(iIntValue2, iIntValue3);
                            C0950Jd c0950Jd = c6775pA2.a;
                            if (iMax <= c0950Jd.O.length()) {
                                if (zBooleanValue || iIntValue2 == iIntValue3) {
                                    c4901iA2.u(false);
                                    c4901iA2.r(enumC6410np0);
                                } else {
                                    c4901iA2.h(true);
                                }
                                ((C3875eM0) obj7).t.k(new C6775pA2(c0950Jd, Pa3.b(iIntValue2, iIntValue3), (SA2) null));
                                z = true;
                            }
                        }
                        c4901iA2.u(false);
                        c4901iA2.r(enumC6410np0);
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                NM nm = (NM) obj;
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                int iIntValue4 = ((Number) obj3).intValue();
                if ((iIntValue4 & 14) == 0) {
                    iIntValue4 |= c7639sQ2.g(nm) ? 4 : 2;
                }
                if ((iIntValue4 & 91) == 18 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC3760dw0.a((C6986pz0) obj6, null, d.l(c2527Yh1, AbstractC0039Aj0.w1), z6 ? C0247Cj0.n : C0247Cj0.j, c7639sQ2, 432, 0);
                    DA2.b((String) obj5, null, z6 ? C0247Cj0.n : C0247Cj0.i, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, AbstractC0143Bj0.h, c7639sQ2, 0, 1572864, 65018);
                    AbstractC7956tb3.h((String) obj7, null, false, false, null, null, c7639sQ2, 0, 62);
                    ((InterfaceC0659Gi0) obj4).i(nm, c7639sQ2, Integer.valueOf(14 & iIntValue4));
                }
                return ug3;
            case 3:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                    return ug3;
                }
                InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ3, 48);
                int i7 = c7639sQ3.P;
                AB1 ab1N2 = c7639sQ3.n();
                InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ3, interfaceC3170bi1D);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD0 = C4962iQ.b;
                boolean z7 = c7639sQ3.a instanceof InterfaceC5041ii;
                if (!z7) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ3.f0();
                if (c7639sQ3.O) {
                    c7639sQ3.m(c4643hD0);
                } else {
                    c7639sQ3.o0();
                }
                MP mp2 = C4962iQ.f;
                Ve3.g(c7639sQ3, mp2, c3118bX1B);
                MP mp3 = C4962iQ.e;
                Ve3.g(c7639sQ3, mp3, ab1N2);
                MP mp4 = C4962iQ.g;
                if (!c7639sQ3.O) {
                    ug2 = ug3;
                    if (!AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i7))) {
                    }
                    mp = C4962iQ.d;
                    Ve3.g(c7639sQ3, mp, interfaceC3170bi1C2);
                    c3632dS0 = (C3632dS0) obj6;
                    int i8 = c3632dS0.e;
                    ft0 = (FT0) obj5;
                    int i9 = ft0.a;
                    i = c3632dS0.f;
                    if (i >= 0 || i >= i9) {
                        zr0C = null;
                    } else {
                        zr0C = ft0.c(i);
                    }
                    i2 = c3632dS0.e;
                    String strJ2 = AbstractC5952m63.j(R.string.toolsui_ludo_dice_desc, new Object[]{String.valueOf(i2)}, c7639sQ3);
                    JB jb = new JB((C3639dU) ((WU) obj4), 10);
                    long j3 = c3632dS0.g;
                    z2 = this.Q;
                    XR0.b(i8, j3, zr0C, z2, strJ2, 0.0f, jb, c7639sQ3, 0);
                    AbstractC4857i13.a(c7639sQ3, d.p(c2527Yh1, 14));
                    if (1.0f > 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                    mmA = KM.a(AbstractC8255ui.g(2), C8289uq0.a0, c7639sQ3, 6);
                    i3 = c7639sQ3.P;
                    ab1N = c7639sQ3.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ3, layoutWeightElement);
                    if (z7) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ3.f0();
                    if (c7639sQ3.O) {
                        c7639sQ3.m(c4643hD0);
                    } else {
                        c7639sQ3.o0();
                    }
                    Ve3.g(c7639sQ3, mp2, mmA);
                    Ve3.g(c7639sQ3, mp3, ab1N);
                    if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i3))) {
                        AbstractC6494o8.n(i3, c7639sQ3, i3, mp4);
                    }
                    Ve3.g(c7639sQ3, mp, interfaceC3170bi1C);
                    list = (List) obj7;
                    i4 = c3632dS0.d;
                    z3 = c3632dS0.c;
                    int i10 = ft0.e;
                    if (z3 && ft0.e()) {
                        c7639sQ3.b0(-304021391);
                        if (i10 == i4) {
                            strJ = AbstractC7896tN0.g(c7639sQ3, -304020682, R.string.toolsui_ludo_won, c7639sQ3, false);
                            z5 = false;
                        } else {
                            c7639sQ3.b0(-304019159);
                            strJ = AbstractC5952m63.j(R.string.toolsui_ludo_lost, new Object[]{AbstractC0762Hi.f((ArrayList) list, i10)}, c7639sQ3);
                            z5 = false;
                            c7639sQ3.r(false);
                        }
                        c7639sQ3.r(z5);
                    } else if (!z3) {
                        strJ = AbstractC7896tN0.g(c7639sQ3, -304016169, R.string.toolsui_ludo_left, c7639sQ3, false);
                    } else if (z2) {
                        strJ = AbstractC7896tN0.g(c7639sQ3, -304013797, R.string.toolsui_ludo_roll_now, c7639sQ3, false);
                    } else if (c3632dS0.h) {
                        c7639sQ3.b0(-304011056);
                        strJ = AbstractC5952m63.j(R.string.toolsui_ludo_pick_token, new Object[]{String.valueOf(i2)}, c7639sQ3);
                        c7639sQ3.r(false);
                    } else {
                        i5 = ft0.c;
                        if (i5 == i4) {
                            strJ = AbstractC7896tN0.g(c7639sQ3, -304007591, R.string.toolsui_ludo_moving, c7639sQ3, false);
                        } else {
                            c7639sQ3.b0(-304005237);
                            strJ = AbstractC5952m63.j(R.string.toolsui_ludo_her_turn, new Object[]{AbstractC0762Hi.f((ArrayList) list, i5)}, c7639sQ3);
                            c7639sQ3.r(false);
                        }
                    }
                    String str2 = strJ;
                    ZA2 za2 = AbstractC0143Bj0.t;
                    if (z3 && ft0.e() && i10 == i4) {
                        j = C0247Cj0.n;
                    } else {
                        j = C0247Cj0.i;
                    }
                    DA2.b(str2, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2, c7639sQ3, 0, 1572864, 65530);
                    c8720wS0 = c3632dS0.j;
                    if (c8720wS0 == null && c8720wS0.b.c && c8720wS0.h) {
                        c7639sQ3.b0(-833911274);
                        DA2.b(AbstractC5952m63.i(R.string.toolsui_ludo_third_six, c7639sQ3), null, C0247Cj0.z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.J, c7639sQ3, 0, 1572864, 65530);
                        c7639sQ3.r(false);
                    } else if (c8720wS0 == null && c8720wS0.b.c) {
                        c7639sQ3.b0(-833759095);
                        DA2.b(AbstractC5952m63.j(R.string.toolsui_ludo_passed, new Object[]{AbstractC0762Hi.f((ArrayList) list, c8720wS0.a)}, c7639sQ3), null, C0247Cj0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.J, c7639sQ3, 0, 1572864, 65530);
                        c7639sQ3.r(false);
                    } else {
                        if (c8720wS0 == null && (!c8720wS0.e.isEmpty())) {
                            c7639sQ3.b0(-833582488);
                            DA2.b(AbstractC5952m63.j(R.string.toolsui_ludo_captured, new Object[]{AbstractC0762Hi.f((ArrayList) list, c8720wS0.a)}, c7639sQ3), null, C0247Cj0.q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.J, c7639sQ3, 0, 1572864, 65530);
                            z4 = false;
                        } else {
                            z4 = false;
                            c7639sQ3.b0(-833477739);
                        }
                        c7639sQ3.r(z4);
                    }
                    c7639sQ3.r(true);
                    c7639sQ3.r(true);
                    return ug2;
                }
                ug2 = ug3;
                AbstractC6494o8.n(i7, c7639sQ3, i7, mp4);
                mp = C4962iQ.d;
                Ve3.g(c7639sQ3, mp, interfaceC3170bi1C2);
                c3632dS0 = (C3632dS0) obj6;
                int i11 = c3632dS0.e;
                ft0 = (FT0) obj5;
                int i12 = ft0.a;
                i = c3632dS0.f;
                if (i >= 0) {
                    zr0C = null;
                } else {
                    zr0C = null;
                }
                i2 = c3632dS0.e;
                String strJ3 = AbstractC5952m63.j(R.string.toolsui_ludo_dice_desc, new Object[]{String.valueOf(i2)}, c7639sQ3);
                JB jb2 = new JB((C3639dU) ((WU) obj4), 10);
                long j4 = c3632dS0.g;
                z2 = this.Q;
                XR0.b(i11, j4, zr0C, z2, strJ3, 0.0f, jb2, c7639sQ3, 0);
                AbstractC4857i13.a(c7639sQ3, d.p(c2527Yh1, 14));
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                mmA = KM.a(AbstractC8255ui.g(2), C8289uq0.a0, c7639sQ3, 6);
                i3 = c7639sQ3.P;
                ab1N = c7639sQ3.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ3, layoutWeightElement2);
                if (z7) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ3.f0();
                if (c7639sQ3.O) {
                    c7639sQ3.m(c4643hD0);
                } else {
                    c7639sQ3.o0();
                }
                Ve3.g(c7639sQ3, mp2, mmA);
                Ve3.g(c7639sQ3, mp3, ab1N);
                if (c7639sQ3.O) {
                    AbstractC6494o8.n(i3, c7639sQ3, i3, mp4);
                } else {
                    AbstractC6494o8.n(i3, c7639sQ3, i3, mp4);
                }
                Ve3.g(c7639sQ3, mp, interfaceC3170bi1C);
                list = (List) obj7;
                i4 = c3632dS0.d;
                z3 = c3632dS0.c;
                int i13 = ft0.e;
                if (z3) {
                    if (!z3) {
                        strJ = AbstractC7896tN0.g(c7639sQ3, -304016169, R.string.toolsui_ludo_left, c7639sQ3, false);
                    } else if (z2) {
                        strJ = AbstractC7896tN0.g(c7639sQ3, -304013797, R.string.toolsui_ludo_roll_now, c7639sQ3, false);
                    } else if (c3632dS0.h) {
                        c7639sQ3.b0(-304011056);
                        strJ = AbstractC5952m63.j(R.string.toolsui_ludo_pick_token, new Object[]{String.valueOf(i2)}, c7639sQ3);
                        c7639sQ3.r(false);
                    } else {
                        i5 = ft0.c;
                        if (i5 == i4) {
                            strJ = AbstractC7896tN0.g(c7639sQ3, -304007591, R.string.toolsui_ludo_moving, c7639sQ3, false);
                        } else {
                            c7639sQ3.b0(-304005237);
                            strJ = AbstractC5952m63.j(R.string.toolsui_ludo_her_turn, new Object[]{AbstractC0762Hi.f((ArrayList) list, i5)}, c7639sQ3);
                            c7639sQ3.r(false);
                        }
                    }
                } else if (!z3) {
                    strJ = AbstractC7896tN0.g(c7639sQ3, -304016169, R.string.toolsui_ludo_left, c7639sQ3, false);
                } else if (z2) {
                    strJ = AbstractC7896tN0.g(c7639sQ3, -304013797, R.string.toolsui_ludo_roll_now, c7639sQ3, false);
                } else if (c3632dS0.h) {
                    c7639sQ3.b0(-304011056);
                    strJ = AbstractC5952m63.j(R.string.toolsui_ludo_pick_token, new Object[]{String.valueOf(i2)}, c7639sQ3);
                    c7639sQ3.r(false);
                } else {
                    i5 = ft0.c;
                    if (i5 == i4) {
                        strJ = AbstractC7896tN0.g(c7639sQ3, -304007591, R.string.toolsui_ludo_moving, c7639sQ3, false);
                    } else {
                        c7639sQ3.b0(-304005237);
                        strJ = AbstractC5952m63.j(R.string.toolsui_ludo_her_turn, new Object[]{AbstractC0762Hi.f((ArrayList) list, i5)}, c7639sQ3);
                        c7639sQ3.r(false);
                    }
                }
                String str3 = strJ;
                ZA2 za3 = AbstractC0143Bj0.t;
                if (z3) {
                    j = C0247Cj0.i;
                } else {
                    j = C0247Cj0.i;
                }
                DA2.b(str3, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za3, c7639sQ3, 0, 1572864, 65530);
                c8720wS0 = c3632dS0.j;
                if (c8720wS0 == null) {
                    if (c8720wS0 == null) {
                        if (c8720wS0 == null) {
                            z4 = false;
                            c7639sQ3.b0(-833477739);
                        } else {
                            z4 = false;
                            c7639sQ3.b0(-833477739);
                        }
                        c7639sQ3.r(z4);
                    } else {
                        if (c8720wS0 == null) {
                            z4 = false;
                            c7639sQ3.b0(-833477739);
                        } else {
                            z4 = false;
                            c7639sQ3.b0(-833477739);
                        }
                        c7639sQ3.r(z4);
                    }
                } else if (c8720wS0 == null) {
                    if (c8720wS0 == null) {
                        z4 = false;
                        c7639sQ3.b0(-833477739);
                    } else {
                        z4 = false;
                        c7639sQ3.b0(-833477739);
                    }
                    c7639sQ3.r(z4);
                } else {
                    if (c8720wS0 == null) {
                        z4 = false;
                        c7639sQ3.b0(-833477739);
                    } else {
                        z4 = false;
                        c7639sQ3.b0(-833477739);
                    }
                    c7639sQ3.r(z4);
                }
                c7639sQ3.r(true);
                c7639sQ3.r(true);
                return ug2;
            default:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    List list2 = (List) obj6;
                    if (list2.isEmpty()) {
                        c7639sQ4.b0(-1367542913);
                        AbstractC4624h83.a(AbstractC5952m63.i(R.string.shell_common_continue, c7639sQ4), (InterfaceC0035Ai0) obj7, d.d(c2527Yh1, 1.0f), false, false, AbstractC6726p03.J(), c7639sQ4, 384, 24);
                        c7639sQ4.r(false);
                    } else {
                        c7639sQ4.b0(-1367231146);
                        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) obj5;
                        AbstractC4624h83.a(((Boolean) interfaceC6123mk1.getValue()).booleanValue() ? PU1.c(c7639sQ4, -1568123881, R.string.shell_setup_asking, c7639sQ4, false) : PU1.c(c7639sQ4, -1568121670, R.string.shell_setup_allow_all, c7639sQ4, false), new C7038q92(1, (ArrayList) list2, (InterfaceC6123mk1) obj4), d.d(c2527Yh1, 1.0f), !((Boolean) interfaceC6123mk1.getValue()).booleanValue(), false, AbstractC6726p03.n(), c7639sQ4, 384, 16);
                        AbstractC4624h83.a(PU1.d(c2527Yh1, 10, c7639sQ4, R.string.shell_common_continue, c7639sQ4), (InterfaceC0035Ai0) obj7, d.d(c2527Yh1, 1.0f), this.Q, false, AbstractC6726p03.J(), c7639sQ4, 24960, 0);
                        if (!z6) {
                            DA2.b(AbstractC5952m63.i(R.string.shell_setup_continue_needs_mic, c7639sQ4), a.q(d.d(c2527Yh1, 1.0f), 0.0f, 6, 0.0f, 0.0f, 13), AbstractC7766st1.i, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, AbstractC7766st1.u, c7639sQ4, 432, 1572864, 65016);
                        }
                        c7639sQ4.r(false);
                    }
                }
                return ug3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UT(C3632dS0 c3632dS0, FT0 ft0, boolean z, C3639dU c3639dU, ArrayList arrayList) {
        super(3);
        this.P = 3;
        this.R = c3632dS0;
        this.S = ft0;
        this.Q = z;
        this.T = c3639dU;
        this.U = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UT(ArrayList arrayList, C1591Ph1 c1591Ph1, boolean z, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2) {
        super(3);
        this.P = 4;
        this.R = arrayList;
        this.U = c1591Ph1;
        this.Q = z;
        this.S = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UT(boolean z, C6986pz0 c6986pz0, String str, String str2, InterfaceC0659Gi0 interfaceC0659Gi0) {
        super(3);
        this.P = 2;
        this.Q = z;
        this.R = c6986pz0;
        this.S = str;
        this.U = str2;
        this.T = interfaceC0659Gi0;
    }
}
