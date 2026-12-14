package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Sa0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1874Sa0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1874Sa0(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, int i) {
        super(2);
        this.P = i;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.S = interfaceC6123mk3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ?? r5;
        Object obj3;
        UG2 ug2 = UG2.a;
        InterfaceC6123mk1 interfaceC6123mk1 = this.S;
        InterfaceC6123mk1 interfaceC6123mk2 = this.R;
        C6536oI c6536oI = C6300nQ.a;
        InterfaceC6123mk1 interfaceC6123mk3 = this.Q;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                    int i = c7639sQ.P;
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
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ, i, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    String str = (String) interfaceC6123mk3.getValue();
                    C1041Jz2 c1041Jz2N = AbstractC2904ai3.n(c7639sQ);
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                    c7639sQ.b0(-1310028305);
                    Object objQ = c7639sQ.Q();
                    Object obj4 = objQ;
                    if (objQ == c6536oI) {
                        C7540s3 c7540s3 = new C7540s3(interfaceC6123mk3, 29);
                        c7639sQ.l0(c7540s3);
                        obj4 = c7540s3;
                    }
                    c7639sQ.r(false);
                    IH.i(str, (InterfaceC0139Bi0) obj4, interfaceC3170bi1D, false, false, null, AbstractC9239yO.d, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N, c7639sQ, 1573296, 12582912, 0, 1966008);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 8));
                    List list = (List) interfaceC6123mk2.getValue();
                    if (list == null) {
                        c7639sQ.b0(-1955847684);
                        String strI = AbstractC5952m63.i(R.string.settings_safety_flset_loading_apps, c7639sQ);
                        ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        C4506gi.a.a();
                        DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(-1955633350);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj5 : list) {
                            C3970ei c3970ei = (C3970ei) obj5;
                            if (AbstractC8011tn2.o((String) interfaceC6123mk3.getValue()) || AbstractC5868ln2.x(c3970ei.b, (String) interfaceC6123mk3.getValue(), true)) {
                                arrayList.add(obj5);
                            }
                        }
                        c7639sQ.b0(-1310007434);
                        Object objQ2 = c7639sQ.Q();
                        if (objQ2 == c6536oI) {
                            r5 = 0;
                            C1770Ra0 c1770Ra0 = new C1770Ra0(interfaceC6123mk1, false ? 1 : 0);
                            c7639sQ.l0(c1770Ra0);
                            obj3 = c1770Ra0;
                        } else {
                            r5 = 0;
                            obj3 = objQ2;
                        }
                        c7639sQ.r(r5);
                        InterfaceC0139Bi0[] interfaceC0139Bi0Arr = new InterfaceC0139Bi0[2];
                        interfaceC0139Bi0Arr[r5] = (InterfaceC0139Bi0) obj3;
                        interfaceC0139Bi0Arr[1] = Z80.S;
                        Zg3.a(d.h(c2527Yh1, 0.0f, 380, 1), null, null, false, null, null, null, false, new C7851tC(AbstractC6552oM.k0(arrayList, B52.b(interfaceC0139Bi0Arr)), interfaceC6123mk1, 1), c7639sQ, 6, 254);
                        c7639sQ.r(false);
                    }
                    c7639sQ.r(true);
                }
                return ug2;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                    return ug2;
                }
                C2527Yh1 c2527Yh2 = C2527Yh1.b;
                MM mmA2 = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
                int i2 = c7639sQ2.P;
                AB1 ab1N2 = c7639sQ2.n();
                InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, c2527Yh2);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD1 = C4962iQ.b;
                boolean z = c7639sQ2.a instanceof InterfaceC5041ii;
                if (!z) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ2.f0();
                if (c7639sQ2.O) {
                    c7639sQ2.m(c4643hD1);
                } else {
                    c7639sQ2.o0();
                }
                MP mp2 = C4962iQ.f;
                Ve3.g(c7639sQ2, mp2, mmA2);
                MP mp3 = C4962iQ.e;
                Ve3.g(c7639sQ2, mp3, ab1N2);
                MP mp4 = C4962iQ.g;
                if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i2))) {
                    AbstractC6494o8.n(i2, c7639sQ2, i2, mp4);
                }
                MP mp5 = C4962iQ.d;
                Ve3.g(c7639sQ2, mp5, interfaceC3170bi1C2);
                String str2 = (String) interfaceC6123mk3.getValue();
                c7639sQ2.b0(-1085657031);
                Object objQ3 = c7639sQ2.Q();
                if (objQ3 == c6536oI) {
                    objQ3 = new C1770Ra0(interfaceC6123mk3, 2);
                    c7639sQ2.l0(objQ3);
                }
                c7639sQ2.r(false);
                IH.i(str2, (InterfaceC0139Bi0) objQ3, null, false, false, null, AO.v, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, AbstractC2904ai3.n(c7639sQ2), c7639sQ2, 1572912, 12582912, 0, 1966012);
                String strH = AbstractC7896tN0.h(c2527Yh2, 10, c7639sQ2, R.string.settings_safety_faces_who_to_you, c7639sQ2);
                ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                C4506gi c4506gi = C4506gi.a;
                c4506gi.a();
                DA2.b(strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ2, 0, 0, 65530);
                AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, 4));
                AbstractC3956ef0.a(null, AbstractC8255ui.g(6), null, 0, 0, null, ZF2.m(622827869, c7639sQ2, new C3698dh(interfaceC6123mk2, 8)), c7639sQ2, 1572912, 61);
                AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, 8));
                C1309Mp c1309Mp = C8289uq0.Y;
                c7639sQ2.b0(-1085616423);
                Object objQ4 = c7639sQ2.Q();
                if (objQ4 == c6536oI) {
                    objQ4 = new C7879tJ(interfaceC6123mk1, 25);
                    c7639sQ2.l0(objQ4);
                }
                c7639sQ2.r(false);
                InterfaceC3170bi1 interfaceC3170bi1E = a.e(c2527Yh2, false, null, null, (InterfaceC0035Ai0) objQ4, 7);
                C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ2, 48);
                int i3 = c7639sQ2.P;
                AB1 ab1N3 = c7639sQ2.n();
                InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1E);
                if (!z) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ2.f0();
                if (c7639sQ2.O) {
                    c7639sQ2.m(c4643hD1);
                } else {
                    c7639sQ2.o0();
                }
                Ve3.g(c7639sQ2, mp2, c3118bX1B);
                Ve3.g(c7639sQ2, mp3, ab1N3);
                if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i3))) {
                    AbstractC6494o8.n(i3, c7639sQ2, i3, mp4);
                }
                Ve3.g(c7639sQ2, mp5, interfaceC3170bi1C3);
                boolean zBooleanValue = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
                c7639sQ2.b0(348493842);
                Object objQ5 = c7639sQ2.Q();
                if (objQ5 == c6536oI) {
                    objQ5 = new C1770Ra0(interfaceC6123mk1, 3);
                    c7639sQ2.l0(objQ5);
                }
                c7639sQ2.r(false);
                c4506gi.a();
                AbstractC7591sE.a(zBooleanValue, (InterfaceC0139Bi0) objQ5, null, false, AbstractC2899ah3.b(C4506gi.c().k, c7639sQ2), null, c7639sQ2, 48);
                String strI2 = AbstractC5952m63.i(R.string.settings_safety_faces_present_consent, c7639sQ2);
                ZA2 za2B2 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                c4506gi.a();
                DA2.b(strI2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ2, 0, 0, 65530);
                c7639sQ2.r(true);
                c7639sQ2.r(true);
                return ug2;
        }
    }
}
