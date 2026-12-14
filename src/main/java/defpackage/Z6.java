package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.graphics.a;
import com.getmaya.android.R;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class Z6 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z6(InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, JN jn) {
        super(2);
        this.P = 12;
        this.Q = C3653dX1.a;
        this.R = interfaceC0555Fi0;
        this.S = interfaceC0555Fi1;
        this.T = jn;
    }

    private final Object c(Object obj, Object obj2) {
        C7639sQ c7639sQ;
        boolean z;
        C7639sQ c7639sQ2 = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
            c7639sQ2.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
            int i = c7639sQ2.P;
            AB1 ab1N = c7639sQ2.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ2.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD0);
            } else {
                c7639sQ2.o0();
            }
            Ve3.g(c7639sQ2, C4962iQ.f, mmA);
            Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ2, i, mp);
            }
            Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
            if (((List) this.Q).isEmpty()) {
                c7639sQ2.b0(-222719414);
                String strI = AbstractC5952m63.i(R.string.settings_voice_picker_empty, c7639sQ2);
                ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                C4506gi.a.a();
                DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ2, 0, 0, 65530);
                c7639sQ2.r(false);
                c7639sQ = c7639sQ2;
                z = true;
            } else {
                c7639sQ2.b0(-222437593);
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.R;
                String str = (String) interfaceC6123mk1.getValue();
                C1041Jz2 c1041Jz2N = AbstractC2904ai3.n(c7639sQ2);
                InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                c7639sQ2.b0(1378300587);
                Object objQ = c7639sQ2.Q();
                if (objQ == C6300nQ.a) {
                    objQ = new C3819e82(interfaceC6123mk1, 18);
                    c7639sQ2.l0(objQ);
                }
                c7639sQ2.r(false);
                IH.i(str, (InterfaceC0139Bi0) objQ, interfaceC3170bi1D, false, false, null, null, NP.e, null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N, c7639sQ2, 12583344, 12582912, 0, 1965944);
                c7639sQ = c7639sQ2;
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 8));
                z = true;
                Zg3.a(d.h(c2527Yh1, 0.0f, 320, 1), null, null, false, null, null, null, false, new C6942po0((List) this.S, (InterfaceC0139Bi0) this.T, 4), c7639sQ, 6, 254);
                c7639sQ.r(false);
            }
            c7639sQ.r(z);
        }
        return UG2.a;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) throws IOException {
        boolean z;
        Object obj3;
        int i;
        float f;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        int i2 = 3;
        C6536oI c6536oI = C6300nQ.a;
        UG2 ug2 = UG2.a;
        Object obj4 = this.T;
        Object obj5 = this.S;
        Object obj6 = this.R;
        Object obj7 = this.Q;
        switch (this.P) {
            case 0:
                float fFloatValue = ((Number) obj).floatValue();
                long jLongValue = ((Number) obj2).longValue();
                InterfaceC0139Bi0 interfaceC0139Bi0 = ((H7) obj7).r;
                String str = String.format(Locale.ROOT, "%.3f", Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue)}, 1));
                Y2 y2 = (Y2) obj6;
                if (fFloatValue < y2.a) {
                    i2 = 2;
                } else if (fFloatValue >= y2.b) {
                    i2 = 1;
                }
                int length = ((String) obj5).length();
                StringBuilder sbB = AbstractC2868ab2.b("ATTEND model p=", str, " would=");
                sbB.append(AbstractC0094Ax.b(i2));
                sbB.append(" took_ms=");
                sbB.append(jLongValue);
                sbB.append(" chars=");
                sbB.append(length);
                interfaceC0139Bi0.k(sbB.toString());
                ((C4682hN) ((InterfaceC4414gN) obj4)).j0(Float.valueOf(fFloatValue));
                return ug2;
            case 1:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC6905pf3.c(new C8637w8((InterfaceC6123mk1) obj7, (C2017Tk) obj6, (Context) obj5, (InterfaceC6123mk1) obj4), null, false, null, null, null, null, null, null, VN.e, c7639sQ, 805306368, 510);
                }
                return ug2;
            case 2:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
                    int i3 = c7639sQ2.P;
                    AB1 ab1N = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD0);
                    } else {
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, C4962iQ.f, mmA);
                    Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i3))) {
                        AbstractC6494o8.n(i3, c7639sQ2, i3, mp);
                    }
                    Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
                    c7639sQ2.b0(1081796068);
                    InterfaceC2232Vl2 interfaceC2232Vl2 = (InterfaceC2232Vl2) obj7;
                    C8387vC c8387vC = ((MA) interfaceC2232Vl2.getValue()).b;
                    if (c8387vC != null && !c8387vC.b()) {
                        AbstractC7956tb3.h(AbstractC5952m63.i(R.string.toolsui_carrom_new_confirm, c7639sQ2), null, false, false, null, null, c7639sQ2, 0, 62);
                        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, 10));
                    }
                    c7639sQ2.r(false);
                    Dg3.g(((MA) interfaceC2232Vl2.getValue()).d, (String) obj5, new S8(7, (C3639dU) ((WU) obj6), (InterfaceC6123mk1) obj4), c7639sQ2, 0);
                    c7639sQ2.r(true);
                }
                return ug2;
            case 3:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    AbstractC6905pf3.c(new C5180jE((C3639dU) ((WU) obj7), (InterfaceC6123mk1) obj6, (InterfaceC6123mk1) obj5, (Context) obj4), null, false, null, null, null, null, null, null, AbstractC4150fO.b, c7639sQ3, 805306368, 510);
                }
                return ug2;
            case 4:
                C7639sQ c7639sQ4 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    C8637w8 c8637w8 = new C8637w8(8, (C4410gM) obj7, (C3064bK) obj6, (InterfaceC6123mk1) obj5, (C8322uy1) obj4, false);
                    C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
                    C4506gi.a.a();
                    IH.c(c8637w8, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ4, 14), null, null, null, null, AbstractC5220jO.j, c7639sQ4, 805306368, 494);
                }
                return ug2;
            case 5:
                C7639sQ c7639sQ5 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    UF2 uf2 = VJ2.a;
                    OE2 oe2 = (OE2) obj7;
                    Object objC = oe2.c();
                    c7639sQ5.b0(-438678252);
                    float f2 = AbstractC2894ag3.b(objC, obj5) ? 1.0f : 0.0f;
                    c7639sQ5.r(false);
                    Float fValueOf = Float.valueOf(f2);
                    Object value = oe2.d.getValue();
                    c7639sQ5.b0(-438678252);
                    float f3 = AbstractC2894ag3.b(value, obj5) ? 1.0f : 0.0f;
                    c7639sQ5.r(false);
                    Float fValueOf2 = Float.valueOf(f3);
                    oe2.f();
                    c7639sQ5.b0(438406499);
                    c7639sQ5.r(false);
                    ME2 me2B = RE2.b(oe2, fValueOf, fValueOf2, (InterfaceC1262Md0) obj6, uf2, c7639sQ5, 0);
                    boolean zG = c7639sQ5.g(me2B);
                    Object objQ = c7639sQ5.Q();
                    if (zG || objQ == c6536oI) {
                        z = false;
                        C8731wV c8731wV = new C8731wV(me2B, false ? 1 : 0);
                        c7639sQ5.l0(c8731wV);
                        obj3 = c8731wV;
                    } else {
                        z = false;
                        obj3 = objQ;
                    }
                    InterfaceC3170bi1 interfaceC3170bi1A = a.a(c2527Yh1, (InterfaceC0139Bi0) obj3);
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, z);
                    int i4 = c7639sQ5.P;
                    AB1 ab1N2 = c7639sQ5.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ5, interfaceC3170bi1A);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD1 = C4962iQ.b;
                    if (!(c7639sQ5.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ5.f0();
                    if (c7639sQ5.O) {
                        c7639sQ5.m(c4643hD1);
                    } else {
                        c7639sQ5.o0();
                    }
                    Ve3.g(c7639sQ5, C4962iQ.f, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ5, C4962iQ.e, ab1N2);
                    MP mp2 = C4962iQ.g;
                    if (c7639sQ5.O || !AbstractC2894ag3.b(c7639sQ5.Q(), Integer.valueOf(i4))) {
                        AbstractC6494o8.n(i4, c7639sQ5, i4, mp2);
                    }
                    Ve3.g(c7639sQ5, C4962iQ.d, interfaceC3170bi1C2);
                    ((InterfaceC0659Gi0) obj4).i(obj5, c7639sQ5, 0);
                    c7639sQ5.r(true);
                }
                return ug2;
            case 6:
                C7639sQ c7639sQ6 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    C8637w8 c8637w9 = new C8637w8(12, (T00) obj7, (File) obj6, (InterfaceC6123mk1) obj5, (C8322uy1) obj4, false);
                    C2175Ux1 c2175Ux2 = AbstractC0186Bu.a;
                    C4506gi.a.a();
                    IH.c(c8637w9, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ6, 14), null, null, null, null, AbstractC7363rO.g, c7639sQ6, 805306368, 494);
                }
                return ug2;
            case 7:
                C7639sQ c7639sQ7 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    AbstractC6905pf3.c(new C4894i90((C3639dU) ((WU) obj7), (InterfaceC6123mk1) obj6, (Context) obj5, (C8322uy1) obj4), null, false, null, null, null, null, null, null, AbstractC7899tO.d, c7639sQ7, 805306368, 510);
                }
                return ug2;
            case 8:
                C7639sQ c7639sQ8 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) obj6;
                    boolean z2 = (AbstractC8011tn2.o((String) interfaceC6123mk1.getValue()) ^ true) && ((Boolean) ((InterfaceC6123mk1) obj5).getValue()).booleanValue();
                    c7639sQ8.b0(-644650977);
                    InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) obj7;
                    boolean zG2 = c7639sQ8.g(interfaceC0555Fi0);
                    Object objQ2 = c7639sQ8.Q();
                    Object obj8 = objQ2;
                    if (zG2 || objQ2 == c6536oI) {
                        C8119uC c8119uC = new C8119uC(interfaceC0555Fi0, interfaceC6123mk1, (InterfaceC6123mk1) obj4, 1);
                        c7639sQ8.l0(c8119uC);
                        obj8 = c8119uC;
                    }
                    c7639sQ8.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) obj8, null, z2, null, null, null, null, null, null, AO.s, c7639sQ8, 805306368, 506);
                }
                return ug2;
            case 9:
                C7639sQ c7639sQ9 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    AbstractC6905pf3.c(new C8637w8((C5625ku) obj7, (List) obj6, (C7081qK0) ((InterfaceC0139Bi0) obj5), (List) obj4, 23), null, false, null, null, null, null, null, null, OO.k, c7639sQ9, 805306368, 510);
                }
                return ug2;
            case 10:
                C7639sQ c7639sQ10 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    AbstractC6905pf3.c(new C8637w8((C5670l4) ((InterfaceC0139Bi0) obj7), (List) obj6, (C3166bh2) obj5, (C3166bh2) obj4, 24), null, false, null, null, null, null, null, null, RO.s, c7639sQ10, 805306368, 510);
                }
                return ug2;
            case 11:
                C7639sQ c7639sQ11 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    AbstractC6905pf3.c(new C8637w8((C4724hX1) obj7, (J91) obj6, (C2628Zg2) obj5, (InterfaceC6123mk1) obj4, 27), null, false, null, null, null, null, null, null, TO.e, c7639sQ11, 805306368, 510);
                }
                return ug2;
            case 12:
                C7639sQ c7639sQ12 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1A2 = ((InterfaceC3385cX1) obj7).a(true);
                    if (((InterfaceC0555Fi0) obj6) != null) {
                        f = AbstractC5831lf1.c;
                        i = 0;
                    } else {
                        i = 0;
                        f = 0;
                    }
                    InterfaceC3170bi1 interfaceC3170bi1Q = androidx.compose.foundation.layout.a.q(interfaceC3170bi1A2, f, 0.0f, ((InterfaceC0555Fi0) obj5) != null ? AbstractC5831lf1.c : i, 0.0f, 10);
                    InterfaceC2611Zc1 interfaceC2611Zc1E2 = AbstractC1837Rr.e(C8289uq0.O, false);
                    int i5 = c7639sQ12.P;
                    AB1 ab1N3 = c7639sQ12.n();
                    InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ12, interfaceC3170bi1Q);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD2 = C4962iQ.b;
                    if (!(c7639sQ12.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ12.f0();
                    if (c7639sQ12.O) {
                        c7639sQ12.m(c4643hD2);
                    } else {
                        c7639sQ12.o0();
                    }
                    Ve3.g(c7639sQ12, C4962iQ.f, interfaceC2611Zc1E2);
                    Ve3.g(c7639sQ12, C4962iQ.e, ab1N3);
                    MP mp3 = C4962iQ.g;
                    if (c7639sQ12.O || !AbstractC2894ag3.b(c7639sQ12.Q(), Integer.valueOf(i5))) {
                        AbstractC6494o8.n(i5, c7639sQ12, i5, mp3);
                    }
                    Ve3.g(c7639sQ12, C4962iQ.d, interfaceC3170bi1C3);
                    ((InterfaceC0555Fi0) obj4).j(c7639sQ12, 0);
                    c7639sQ12.r(true);
                }
                return ug2;
            case TYPE_UINT32_VALUE:
                C7639sQ c7639sQ13 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ13.F()) {
                    c7639sQ13.V();
                } else {
                    MM mmA2 = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ13, 0);
                    int i6 = c7639sQ13.P;
                    AB1 ab1N4 = c7639sQ13.n();
                    InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ13, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD3 = C4962iQ.b;
                    if (!(c7639sQ13.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ13.f0();
                    if (c7639sQ13.O) {
                        c7639sQ13.m(c4643hD3);
                    } else {
                        c7639sQ13.o0();
                    }
                    Ve3.g(c7639sQ13, C4962iQ.f, mmA2);
                    Ve3.g(c7639sQ13, C4962iQ.e, ab1N4);
                    MP mp4 = C4962iQ.g;
                    if (c7639sQ13.O || !AbstractC2894ag3.b(c7639sQ13.Q(), Integer.valueOf(i6))) {
                        AbstractC6494o8.n(i6, c7639sQ13, i6, mp4);
                    }
                    Ve3.g(c7639sQ13, C4962iQ.d, interfaceC3170bi1C4);
                    InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) obj6;
                    String str2 = (String) interfaceC6123mk2.getValue();
                    C1041Jz2 c1041Jz2N = AbstractC2904ai3.n(c7639sQ13);
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                    c7639sQ13.b0(486383467);
                    Object objQ3 = c7639sQ13.Q();
                    if (objQ3 == c6536oI) {
                        objQ3 = new C4187fX0(interfaceC6123mk2, 7);
                        c7639sQ13.l0(objQ3);
                    }
                    c7639sQ13.r(false);
                    IH.i(str2, (InterfaceC0139Bi0) objQ3, interfaceC3170bi1D, false, false, null, null, UO.d, null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N, c7639sQ13, 12583344, 12582912, 0, 1965944);
                    AbstractC4857i13.a(c7639sQ13, d.f(c2527Yh1, 8));
                    List list = (List) obj7;
                    if (list.isEmpty()) {
                        c7639sQ13.b0(-2101610108);
                        String strI = AbstractC5952m63.i(R.string.settings_safety_messages_no_match, c7639sQ13);
                        ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        C4506gi.a.a();
                        DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ13, 0, 0, 65530);
                        c7639sQ13.r(false);
                    } else {
                        c7639sQ13.b0(-2101336006);
                        Zg3.a(d.h(c2527Yh1, 0.0f, 360, 1), null, null, false, null, null, null, false, new C7081qK0(list, (Set) obj5, (U7) ((InterfaceC0555Fi0) obj4), 9), c7639sQ13, 6, 254);
                        c7639sQ13.r(false);
                    }
                    c7639sQ13.r(true);
                }
                return ug2;
            case TYPE_ENUM_VALUE:
                C7639sQ c7639sQ14 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ14.F()) {
                    c7639sQ14.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1D2 = AbstractC9058xh3.d(d.h(c2527Yh1, 0.0f, 420, 1), AbstractC9058xh3.c(0, c7639sQ14, 0, 1));
                    MM mmA3 = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ14, 0);
                    int i7 = c7639sQ14.P;
                    AB1 ab1N5 = c7639sQ14.n();
                    InterfaceC3170bi1 interfaceC3170bi1C5 = AbstractC3172bi3.c(c7639sQ14, interfaceC3170bi1D2);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD4 = C4962iQ.b;
                    if (!(c7639sQ14.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ14.f0();
                    if (c7639sQ14.O) {
                        c7639sQ14.m(c4643hD4);
                    } else {
                        c7639sQ14.o0();
                    }
                    Ve3.g(c7639sQ14, C4962iQ.f, mmA3);
                    Ve3.g(c7639sQ14, C4962iQ.e, ab1N5);
                    MP mp5 = C4962iQ.g;
                    if (c7639sQ14.O || !AbstractC2894ag3.b(c7639sQ14.Q(), Integer.valueOf(i7))) {
                        AbstractC6494o8.n(i7, c7639sQ14, i7, mp5);
                    }
                    Ve3.g(c7639sQ14, C4962iQ.d, interfaceC3170bi1C5);
                    InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) obj6;
                    String str3 = (String) interfaceC6123mk3.getValue();
                    C1041Jz2 c1041Jz2N2 = AbstractC2904ai3.n(c7639sQ14);
                    InterfaceC3170bi1 interfaceC3170bi1D3 = d.d(c2527Yh1, 1.0f);
                    float f4 = AbstractC7156qc1.b;
                    InterfaceC3170bi1 interfaceC3170bi1Q2 = androidx.compose.foundation.layout.a.q(interfaceC3170bi1D3, 0.0f, 0.0f, 0.0f, f4, 7);
                    c7639sQ14.b0(-519046335);
                    Object objQ4 = c7639sQ14.Q();
                    if (objQ4 == c6536oI) {
                        objQ4 = new C4187fX0(interfaceC6123mk3, 9);
                        c7639sQ14.l0(objQ4);
                    }
                    c7639sQ14.r(false);
                    IH.i(str3, (InterfaceC0139Bi0) objQ4, interfaceC3170bi1Q2, false, false, null, AbstractC3084bP.g, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N2, c7639sQ14, 1573296, 12582912, 0, 1966008);
                    InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) obj5;
                    String str4 = (String) interfaceC6123mk4.getValue();
                    C1041Jz2 c1041Jz2N3 = AbstractC2904ai3.n(c7639sQ14);
                    InterfaceC3170bi1 interfaceC3170bi1Q3 = androidx.compose.foundation.layout.a.q(d.d(c2527Yh1, 1.0f), 0.0f, 0.0f, 0.0f, f4, 7);
                    c7639sQ14.b0(-519035166);
                    Object objQ5 = c7639sQ14.Q();
                    if (objQ5 == c6536oI) {
                        objQ5 = new C4187fX0(interfaceC6123mk4, 10);
                        c7639sQ14.l0(objQ5);
                    }
                    c7639sQ14.r(false);
                    IH.i(str4, (InterfaceC0139Bi0) objQ5, interfaceC3170bi1Q3, false, false, null, AbstractC3084bP.h, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N3, c7639sQ14, 1573296, 12582912, 0, 1966008);
                    c7639sQ14.b0(-519025557);
                    int i8 = 0;
                    for (Object obj9 : (InterfaceC5686l70) obj7) {
                        int i9 = i8 + 1;
                        if (i8 < 0) {
                            AbstractC6820pM.q();
                            throw null;
                        }
                        List list2 = (List) obj4;
                        IH.i((String) ((InterfaceC6123mk1) list2.get(i8)).getValue(), new C6817pL0(list2, i8, 2), androidx.compose.foundation.layout.a.q(d.d(c2527Yh1, 1.0f), 0.0f, 0.0f, 0.0f, AbstractC7156qc1.b, 7), false, false, null, ZF2.m(34782100, c7639sQ14, new K((EnumC8408vH0) obj9, 25)), null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, AbstractC2904ai3.n(c7639sQ14), c7639sQ14, 1573248, 12582912, 0, 1966008);
                        i8 = i9;
                    }
                    c7639sQ14.r(false);
                    c7639sQ14.r(true);
                }
                return ug2;
            case TYPE_SFIXED32_VALUE:
                C9489zJ1 c9489zJ1 = (C9489zJ1) obj;
                long j = ((C1935Sp1) obj2).a;
                c9489zJ1.a();
                AbstractC7718sh3.g((C3773dz1) obj7, (C2628Zg2) obj6, (InterfaceC6123mk1) obj5, (InterfaceC6123mk1) obj4, c9489zJ1.c);
                return ug2;
            case 16:
                C7639sQ c7639sQ15 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ15.F()) {
                    c7639sQ15.V();
                } else {
                    AbstractC4242fi3.a(AbstractC9419z32.a.a((C9151y32) obj7), ZF2.m(935424596, c7639sQ15, new U7((InterfaceC3170bi1) obj6, (C7811t32) obj5, (JN) ((InterfaceC0555Fi0) obj4), 18)), c7639sQ15, 56);
                }
                return ug2;
            case TYPE_SINT32_VALUE:
                C7639sQ c7639sQ16 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ16.F()) {
                    c7639sQ16.V();
                } else {
                    InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) obj7;
                    boolean zBooleanValue = ((Boolean) interfaceC6123mk5.getValue()).booleanValue();
                    c7639sQ16.b0(1816335831);
                    Object objQ6 = c7639sQ16.Q();
                    if (objQ6 == c6536oI) {
                        objQ6 = new C3819e82(interfaceC6123mk5, 13);
                        c7639sQ16.l0(objQ6);
                    }
                    c7639sQ16.r(false);
                    N80.a(zBooleanValue, (InterfaceC0139Bi0) objQ6, null, ZF2.m(1466449420, c7639sQ16, new F82((InterfaceC6123mk1) obj6, interfaceC6123mk5, (C3639dU) ((WU) obj5), (S72) obj4)), c7639sQ16, 3120);
                }
                return ug2;
            case TYPE_SINT64_VALUE:
                return c(obj, obj2);
            default:
                int iIntValue = ((Number) obj).intValue();
                long jLongValue2 = ((Number) obj2).longValue();
                if (iIntValue == 21589) {
                    if (jLongValue2 < 1) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    InterfaceC2469Xt interfaceC2469Xt = (InterfaceC2469Xt) obj7;
                    byte b = interfaceC2469Xt.readByte();
                    boolean z3 = (b & 1) == 1;
                    boolean z4 = (b & 2) == 2;
                    boolean z5 = (b & 4) == 4;
                    long j2 = z3 ? 5L : 1L;
                    if (z4) {
                        j2 += 4;
                    }
                    if (z5) {
                        j2 += 4;
                    }
                    if (jLongValue2 < j2) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    if (z3) {
                        ((C5766lQ1) obj6).O = Long.valueOf(((long) interfaceC2469Xt.G()) * 1000);
                    }
                    if (z4) {
                        ((C5766lQ1) obj5).O = Long.valueOf(((long) interfaceC2469Xt.G()) * 1000);
                    }
                    if (z5) {
                        ((C5766lQ1) obj4).O = Long.valueOf(((long) interfaceC2469Xt.G()) * 1000);
                    }
                }
                return ug2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Z6(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        super(2);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
        this.T = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z6(String str, InterfaceC6123mk1 interfaceC6123mk1, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk2) {
        super(2);
        this.P = 2;
        this.S = str;
        this.Q = interfaceC6123mk1;
        this.R = c3639dU;
        this.T = interfaceC6123mk2;
    }
}
