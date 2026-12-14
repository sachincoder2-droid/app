package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class T52 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T52(InterfaceC0035Ai0 interfaceC0035Ai0, boolean z, JN jn, C6986pz0 c6986pz0, long j, String str, String str2) {
        super(3);
        this.P = 0;
        this.S = interfaceC0035Ai0;
        this.R = z;
        this.T = jn;
        this.U = c6986pz0;
        this.Q = j;
        this.V = str;
        this.W = str2;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0360  */
    /* JADX WARN: Code duplicated, block: B:167:0x0484 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:168:0x0486  */
    /* JADX WARN: Code duplicated, block: B:169:0x0491  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:75:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:85:0x02a5  */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ;
        C2527Yh1 c2527Yh1;
        int iIntValue;
        String string;
        MP mp;
        C2893ag2 c2893ag2;
        C7739sm2 c7739sm2;
        int i;
        String strG;
        boolean z;
        C2893ag2 c2893ag3;
        C7739sm2 c7739sm3;
        boolean z2;
        boolean z3;
        boolean z4;
        String strJ;
        Integer num;
        String string2;
        boolean z5;
        C7739sm2 c7739sm4;
        String strG2;
        String str;
        boolean z6;
        C7739sm2 c7739sm5;
        boolean z7;
        boolean z8;
        switch (this.P) {
            case 0:
                NM nm = (NM) obj;
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                if ((iIntValue2 & 14) == 0) {
                    iIntValue2 |= c7639sQ2.g(nm) ? 4 : 2;
                }
                int i2 = iIntValue2;
                if ((i2 & 91) == 18 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C1309Mp c1309Mp = C8289uq0.Y;
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.S;
                    InterfaceC3170bi1 interfaceC3170bi1E = interfaceC0035Ai0 != null ? a.e(c2527Yh2, false, null, null, interfaceC0035Ai0, 7) : c2527Yh2;
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ2, 48);
                    int i3 = c7639sQ2.P;
                    AB1 ab1N = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1E);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    boolean z9 = c7639sQ2.a instanceof InterfaceC5041ii;
                    if (!z9) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD0);
                    } else {
                        c7639sQ2.o0();
                    }
                    MP mp2 = C4962iQ.f;
                    Ve3.g(c7639sQ2, mp2, c3118bX1B);
                    MP mp3 = C4962iQ.e;
                    Ve3.g(c7639sQ2, mp3, ab1N);
                    MP mp4 = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i3))) {
                        AbstractC6494o8.n(i3, c7639sQ2, i3, mp4);
                    }
                    MP mp5 = C4962iQ.d;
                    Ve3.g(c7639sQ2, mp5, interfaceC3170bi1C);
                    AbstractC2904ai3.c((C6986pz0) this.U, this.Q, 34, c7639sQ2, 384, 0);
                    AbstractC4857i13.a(c7639sQ2, d.p(c2527Yh2, AbstractC7156qc1.c));
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
                    int i4 = c7639sQ2.P;
                    AB1 ab1N2 = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, layoutWeightElement);
                    if (!z9) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD0);
                    } else {
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, mp2, mmA);
                    Ve3.g(c7639sQ2, mp3, ab1N2);
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i4))) {
                        AbstractC6494o8.n(i4, c7639sQ2, i4, mp4);
                    }
                    Ve3.g(c7639sQ2, mp5, interfaceC3170bi1C2);
                    ZA2 za2N = C6536oI.N();
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b((String) this.V, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ2, 0, 0, 65530);
                    c7639sQ2.b0(-1207241618);
                    String str2 = (String) this.W;
                    if (str2 != null) {
                        ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        c4506gi.a();
                        DA2.b(str2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ2, 0, 0, 65530);
                        c7639sQ = c7639sQ2;
                    } else {
                        c7639sQ = c7639sQ2;
                    }
                    c7639sQ.r(false);
                    c7639sQ.r(true);
                    c7639sQ.b0(-966379044);
                    boolean z10 = this.R;
                    if (interfaceC0035Ai0 != null) {
                        C6986pz0 c6986pz0F = z10 ? AbstractC6726p03.F() : AbstractC6726p03.G();
                        c4506gi.a();
                        c2527Yh1 = c2527Yh2;
                        AbstractC3760dw0.a(c6986pz0F, null, d.l(c2527Yh1, 22), C4506gi.c().q, c7639sQ, 432, 0);
                    } else {
                        c2527Yh1 = c2527Yh2;
                    }
                    c7639sQ.r(false);
                    c7639sQ.r(true);
                    if (z10) {
                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.d));
                        ((InterfaceC0659Gi0) this.T).i(nm, c7639sQ, Integer.valueOf(i2 & 14));
                    }
                }
                return UG2.a;
            case 1:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    C2527Yh1 c2527Yh3 = C2527Yh1.b;
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh3, 1.0f);
                    C1309Mp c1309Mp2 = C8289uq0.Y;
                    C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp2, c7639sQ3, 48);
                    int i5 = c7639sQ3.P;
                    AB1 ab1N3 = c7639sQ3.n();
                    InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ3, interfaceC3170bi1D);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD1 = C4962iQ.b;
                    boolean z11 = c7639sQ3.a instanceof InterfaceC5041ii;
                    if (!z11) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ3.f0();
                    if (c7639sQ3.O) {
                        c7639sQ3.m(c4643hD1);
                    } else {
                        c7639sQ3.o0();
                    }
                    MP mp6 = C4962iQ.f;
                    Ve3.g(c7639sQ3, mp6, c3118bX1B2);
                    MP mp7 = C4962iQ.e;
                    Ve3.g(c7639sQ3, mp7, ab1N3);
                    MP mp8 = C4962iQ.g;
                    if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i5))) {
                        AbstractC6494o8.n(i5, c7639sQ3, i5, mp8);
                    }
                    MP mp9 = C4962iQ.d;
                    Ve3.g(c7639sQ3, mp9, interfaceC3170bi1C3);
                    C7739sm2 c7739sm6 = (C7739sm2) this.S;
                    Integer numValueOf = c7739sm6 != null ? Integer.valueOf(c7739sm6.b) : null;
                    boolean z12 = this.R;
                    C2893ag2 c2893ag4 = (C2893ag2) this.T;
                    if (z12) {
                        Integer num2 = c2893ag4.d;
                        if (num2 != null) {
                            iIntValue = num2.intValue();
                        } else {
                            iIntValue = 0;
                        }
                    } else if (c7739sm6 != null) {
                        iIntValue = c7739sm6.a;
                    } else {
                        iIntValue = 0;
                    }
                    if (c7739sm6 == null || (string = Integer.valueOf(c7739sm6.b).toString()) == null) {
                        string = "-";
                    }
                    AbstractC3156bf2.b(numValueOf, this.Q, iIntValue, z12, AbstractC5952m63.j(R.string.toolsui_snakes_dice_desc, new Object[]{string}, c7639sQ3), 0.0f, K52.f0, c7639sQ3, 1572864);
                    AbstractC4857i13.a(c7639sQ3, d.p(c2527Yh3, 14));
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                    MM mmA2 = KM.a(AbstractC8255ui.g(2), C8289uq0.a0, c7639sQ3, 6);
                    int i6 = c7639sQ3.P;
                    AB1 ab1N4 = c7639sQ3.n();
                    InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ3, layoutWeightElement2);
                    if (!z11) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ3.f0();
                    if (c7639sQ3.O) {
                        c7639sQ3.m(c4643hD1);
                    } else {
                        c7639sQ3.o0();
                    }
                    Ve3.g(c7639sQ3, mp6, mmA2);
                    Ve3.g(c7639sQ3, mp7, ab1N4);
                    if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i6))) {
                        mp = mp8;
                        AbstractC6494o8.n(i6, c7639sQ3, i6, mp);
                    } else {
                        mp = mp8;
                    }
                    Ve3.g(c7639sQ3, mp9, interfaceC3170bi1C4);
                    boolean zB = c2893ag4.b();
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.V;
                    InterfaceC2232Vl2 interfaceC2232Vl2 = (InterfaceC2232Vl2) this.W;
                    if (!zB || AbstractC7529s03.f(interfaceC6123mk1) || c2893ag4.a()) {
                        c2893ag2 = c2893ag4;
                        c7739sm2 = c7739sm6;
                        c7639sQ3.b0(2126174695);
                        c7639sQ3.r(false);
                        i = 6;
                        strG = null;
                    } else if (((C0129Bf2) interfaceC2232Vl2.getValue()).a) {
                        c2893ag2 = c2893ag4;
                        strG = AbstractC7896tN0.g(c7639sQ3, 1731155562, R.string.toolsui_snakes_room_rolling, c7639sQ3, false);
                        i = 6;
                        c7739sm2 = c7739sm6;
                    } else {
                        c2893ag2 = c2893ag4;
                        boolean z13 = c2893ag2.i;
                        c7739sm2 = c7739sm6;
                        if (!z13 || c7739sm2 == null || !c7739sm2.h || (num = c2893ag2.d) == null) {
                            if (z13) {
                                strJ = AbstractC7896tN0.g(c7639sQ3, 1731162311, R.string.toolsui_snakes_turn_mine, c7639sQ3, false);
                            } else {
                                c7639sQ3.b0(1731164838);
                                strJ = AbstractC5952m63.j(R.string.toolsui_snakes_room_turn_friend, new Object[]{c2893ag2.c(c2893ag2.f.c)}, c7639sQ3);
                                c7639sQ3.r(false);
                            }
                        } else if (c7739sm2.a == num.intValue()) {
                            strJ = AbstractC7896tN0.g(c7639sQ3, 1731159811, R.string.toolsui_snakes_again, c7639sQ3, false);
                        } else if (z13) {
                            strJ = AbstractC7896tN0.g(c7639sQ3, 1731162311, R.string.toolsui_snakes_turn_mine, c7639sQ3, false);
                        } else {
                            c7639sQ3.b0(1731164838);
                            strJ = AbstractC5952m63.j(R.string.toolsui_snakes_room_turn_friend, new Object[]{c2893ag2.c(c2893ag2.f.c)}, c7639sQ3);
                            c7639sQ3.r(false);
                        }
                        strG = strJ;
                        i = 6;
                    }
                    C3118bX1 c3118bX1B3 = AbstractC2850aX1.b(AbstractC8255ui.g(i), c1309Mp2, c7639sQ3, 54);
                    int i7 = c7639sQ3.P;
                    AB1 ab1N5 = c7639sQ3.n();
                    InterfaceC3170bi1 interfaceC3170bi1C5 = AbstractC3172bi3.c(c7639sQ3, c2527Yh3);
                    if (!z11) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ3.f0();
                    if (c7639sQ3.O) {
                        c7639sQ3.m(c4643hD1);
                    } else {
                        c7639sQ3.o0();
                    }
                    Ve3.g(c7639sQ3, mp6, c3118bX1B3);
                    Ve3.g(c7639sQ3, mp7, ab1N5);
                    if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i7))) {
                        AbstractC6494o8.n(i7, c7639sQ3, i7, mp);
                    }
                    Ve3.g(c7639sQ3, mp9, interfaceC3170bi1C5);
                    c7639sQ3.b0(410769813);
                    if (((C0129Bf2) interfaceC2232Vl2.getValue()).a) {
                        z = false;
                        AbstractC7956tb3.o(null, c7639sQ3, 0);
                    } else {
                        z = false;
                    }
                    c7639sQ3.r(z);
                    c7639sQ3.b0(410771793);
                    if (strG == null) {
                        z2 = z;
                        c7739sm3 = c7739sm2;
                        c2893ag3 = c2893ag2;
                    } else {
                        c2893ag3 = c2893ag2;
                        c7739sm3 = c7739sm2;
                        DA2.b(strG, null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.t, c7639sQ3, 0, 1572864, 65530);
                        z2 = false;
                    }
                    c7639sQ3.r(z2);
                    c7639sQ3.r(true);
                    c7639sQ3.b0(1731177752);
                    C7739sm2 c7739sm7 = c7739sm3;
                    if (c7739sm7 == null || AbstractC7529s03.f(interfaceC6123mk1)) {
                        z3 = z2;
                        z4 = true;
                    } else {
                        DA2.b(D03.g(c7739sm7, (ArrayList) ((List) this.U), c7639sQ3), null, C0247Cj0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.J, c7639sQ3, 0, 1572864, 65530);
                        if (AbstractC2894ag3.b(AbstractC6552oM.S(c2893ag3.h), Boolean.TRUE)) {
                            DA2.b(AbstractC5952m63.i(R.string.toolsui_snakes_by_maya, c7639sQ3), null, C0247Cj0.q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.M, c7639sQ3, 0, 1572864, 65530);
                        }
                        z3 = false;
                        z4 = true;
                    }
                    AbstractC9355yo2.l(c7639sQ3, z3, z4, z4);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    C2527Yh1 c2527Yh4 = C2527Yh1.b;
                    InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh4, 1.0f);
                    C3118bX1 c3118bX1B4 = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ4, 48);
                    int i8 = c7639sQ4.P;
                    AB1 ab1N6 = c7639sQ4.n();
                    InterfaceC3170bi1 interfaceC3170bi1C6 = AbstractC3172bi3.c(c7639sQ4, interfaceC3170bi1D2);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD2 = C4962iQ.b;
                    boolean z14 = c7639sQ4.a instanceof InterfaceC5041ii;
                    if (!z14) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ4.f0();
                    if (c7639sQ4.O) {
                        c7639sQ4.m(c4643hD2);
                    } else {
                        c7639sQ4.o0();
                    }
                    MP mp10 = C4962iQ.f;
                    Ve3.g(c7639sQ4, mp10, c3118bX1B4);
                    MP mp11 = C4962iQ.e;
                    Ve3.g(c7639sQ4, mp11, ab1N6);
                    MP mp12 = C4962iQ.g;
                    if (c7639sQ4.O || !AbstractC2894ag3.b(c7639sQ4.Q(), Integer.valueOf(i8))) {
                        AbstractC6494o8.n(i8, c7639sQ4, i8, mp12);
                    }
                    MP mp13 = C4962iQ.d;
                    Ve3.g(c7639sQ4, mp13, interfaceC3170bi1C6);
                    C7739sm2 c7739sm8 = (C7739sm2) this.S;
                    int i9 = c7739sm8 != null ? c7739sm8.a : 0;
                    Integer numValueOf2 = c7739sm8 != null ? Integer.valueOf(c7739sm8.b) : null;
                    boolean z15 = this.R;
                    int i10 = z15 ? 0 : i9;
                    if (c7739sm8 == null || (string2 = Integer.valueOf(c7739sm8.b).toString()) == null) {
                        string2 = "-";
                    }
                    AbstractC3156bf2.b(numValueOf2, this.Q, i10, z15, AbstractC5952m63.j(R.string.toolsui_snakes_dice_desc, new Object[]{string2}, c7639sQ4), 0.0f, K52.g0, c7639sQ4, 1572864);
                    AbstractC4857i13.a(c7639sQ4, d.p(c2527Yh4, 14));
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement3 = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                    MM mmA3 = KM.a(AbstractC8255ui.g(2), C8289uq0.a0, c7639sQ4, 6);
                    int i11 = c7639sQ4.P;
                    AB1 ab1N7 = c7639sQ4.n();
                    InterfaceC3170bi1 interfaceC3170bi1C7 = AbstractC3172bi3.c(c7639sQ4, layoutWeightElement3);
                    if (!z14) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ4.f0();
                    if (c7639sQ4.O) {
                        c7639sQ4.m(c4643hD2);
                    } else {
                        c7639sQ4.o0();
                    }
                    Ve3.g(c7639sQ4, mp10, mmA3);
                    Ve3.g(c7639sQ4, mp11, ab1N7);
                    if (c7639sQ4.O || !AbstractC2894ag3.b(c7639sQ4.Q(), Integer.valueOf(i11))) {
                        AbstractC6494o8.n(i11, c7639sQ4, i11, mp12);
                    }
                    Ve3.g(c7639sQ4, mp13, interfaceC3170bi1C7);
                    boolean zB2 = ((C4499gg2) this.T).b();
                    C4494gf2 c4494gf2 = (C4494gf2) this.U;
                    InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) this.W;
                    if (zB2) {
                        c7639sQ4.b0(271007282);
                        z5 = false;
                        c7639sQ4.r(false);
                    } else {
                        z5 = false;
                        if (((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
                            c7639sQ4.b0(271044978);
                            c7639sQ4.r(false);
                        } else {
                            c7739sm4 = c7739sm8;
                            if (c4494gf2.a() && c7739sm4 != null && c7739sm4.h && c7739sm4.a == 0) {
                                strG2 = AbstractC7896tN0.g(c7639sQ4, 701483096, R.string.toolsui_snakes_again, c7639sQ4, false);
                            } else {
                                strG2 = c4494gf2.a() ? AbstractC7896tN0.g(c7639sQ4, 701485596, R.string.toolsui_snakes_turn_mine, c7639sQ4, false) : AbstractC7896tN0.g(c7639sQ4, 701488091, R.string.toolsui_snakes_turn_her, c7639sQ4, false);
                            }
                            str = strG2;
                        }
                        c7639sQ4.b0(701491015);
                        if (str == null) {
                            z6 = z5;
                        } else {
                            DA2.b(str, null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.t, c7639sQ4, 0, 1572864, 65530);
                            z6 = false;
                        }
                        c7639sQ4.r(z6);
                        c7639sQ4.b0(701493715);
                        c7739sm5 = c7739sm4;
                        if (c7739sm5 != null || ((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
                            z7 = z6;
                        } else {
                            DA2.b(D03.g(c7739sm5, (ArrayList) ((List) this.V), c7639sQ4), null, C0247Cj0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.J, c7639sQ4, 0, 1572864, 65530);
                            if (c4494gf2.e.contains(Integer.valueOf(c4494gf2.d.size() - 1))) {
                                DA2.b(AbstractC5952m63.i(R.string.toolsui_snakes_by_maya, c7639sQ4), null, C0247Cj0.q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.M, c7639sQ4, 0, 1572864, 65530);
                                z7 = false;
                            } else {
                                z8 = true;
                                z7 = false;
                            }
                            AbstractC9355yo2.l(c7639sQ4, z7, z8, z8);
                        }
                        z8 = true;
                        AbstractC9355yo2.l(c7639sQ4, z7, z8, z8);
                    }
                    str = null;
                    c7739sm4 = c7739sm8;
                    c7639sQ4.b0(701491015);
                    if (str == null) {
                        z6 = z5;
                    } else {
                        DA2.b(str, null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.t, c7639sQ4, 0, 1572864, 65530);
                        z6 = false;
                    }
                    c7639sQ4.r(z6);
                    c7639sQ4.b0(701493715);
                    c7739sm5 = c7739sm4;
                    if (c7739sm5 != null) {
                        z7 = z6;
                        z8 = true;
                    } else {
                        z7 = z6;
                        z8 = true;
                    }
                    AbstractC9355yo2.l(c7639sQ4, z7, z8, z8);
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ T52(C7739sm2 c7739sm2, long j, boolean z, Object obj, Object obj2, Object obj3, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(3);
        this.P = i;
        this.S = c7739sm2;
        this.Q = j;
        this.R = z;
        this.T = obj;
        this.U = obj2;
        this.V = obj3;
        this.W = interfaceC6123mk1;
    }
}
