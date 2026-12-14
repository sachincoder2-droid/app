package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.layout.a;
import java.io.File;

/* JADX INFO: renamed from: ed, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3945ed extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3945ed(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, C1404Nm2 c1404Nm2, C2628Zg2 c2628Zg2, Context context, InterfaceC6123mk1 interfaceC6123mk2) {
        super(2);
        this.P = 5;
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.S = c1404Nm2;
        this.U = c2628Zg2;
        this.T = context;
        this.V = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        UG2 ug2 = UG2.a;
        Object obj3 = this.T;
        Object obj4 = this.S;
        Object obj5 = this.U;
        Object obj6 = this.V;
        Object obj7 = this.R;
        Object obj8 = this.Q;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    Object objQ = c7639sQ.Q();
                    C6536oI c6536oI = C6300nQ.a;
                    InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) obj4;
                    C5819ld c5819ld = (C5819ld) obj3;
                    if (objQ == c6536oI) {
                        objQ = (GT) interfaceC0139Bi0.k(c5819ld);
                        c7639sQ.l0(objQ);
                    }
                    GT gt = (GT) objQ;
                    OE2 oe2 = (OE2) obj8;
                    Object objC = oe2.f().c();
                    Object obj9 = this.R;
                    boolean zH = c7639sQ.h(AbstractC2894ag3.b(objC, obj9));
                    Object objQ2 = c7639sQ.Q();
                    if (zH || objQ2 == c6536oI) {
                        objQ2 = AbstractC2894ag3.b(oe2.f().c(), obj9) ? B80.b : ((GT) interfaceC0139Bi0.k(c5819ld)).b;
                        c7639sQ.l0(objQ2);
                    }
                    B80 b80 = (B80) objQ2;
                    Object objQ3 = c7639sQ.Q();
                    C9126xy1 c9126xy1 = oe2.d;
                    if (objQ3 == c6536oI) {
                        objQ3 = new C5017id(AbstractC2894ag3.b(obj9, c9126xy1.getValue()));
                        c7639sQ.l0(objQ3);
                    }
                    C5017id c5017id = (C5017id) objQ3;
                    C4616h70 c4616h70 = gt.a;
                    boolean zI = c7639sQ.i(gt);
                    Object objQ4 = c7639sQ.Q();
                    if (zI || objQ4 == c6536oI) {
                        objQ4 = new C3410cd(gt, 0);
                        c7639sQ.l0(objQ4);
                    }
                    InterfaceC3170bi1 interfaceC3170bi1B = a.b(c2527Yh1, (InterfaceC0659Gi0) objQ4);
                    c5017id.b.setValue(Boolean.valueOf(AbstractC2894ag3.b(obj9, c9126xy1.getValue())));
                    InterfaceC3170bi1 interfaceC3170bi1K = interfaceC3170bi1B.k(c5017id);
                    boolean zI2 = c7639sQ.i(obj9);
                    Object objQ5 = c7639sQ.Q();
                    if (zI2 || objQ5 == c6536oI) {
                        objQ5 = new C3678dd(obj9, 0);
                        c7639sQ.l0(objQ5);
                    }
                    InterfaceC0139Bi0 interfaceC0139Bi1 = (InterfaceC0139Bi0) objQ5;
                    boolean zG = c7639sQ.g(b80);
                    Object objQ6 = c7639sQ.Q();
                    if (zG || objQ6 == c6536oI) {
                        objQ6 = new K(b80, 6);
                        c7639sQ.l0(objQ6);
                    }
                    androidx.compose.animation.a.a((OE2) obj8, interfaceC0139Bi1, interfaceC3170bi1K, c4616h70, b80, (InterfaceC0555Fi0) objQ6, ZF2.m(-616195562, c7639sQ, new C8880x3((C2628Zg2) obj5, obj9, c5819ld, (JN) ((InterfaceC0763Hi0) obj6), 3)), c7639sQ, 12582912);
                }
                return ug2;
            case 1:
                ((InterfaceC6123mk1) obj7).setValue(Boolean.TRUE);
                AbstractC5030if3.f((WU) obj8, null, 0, new C7714sh((Context) obj4, (String) obj, (CD1) obj2, (Context) obj3, (InterfaceC6123mk1) obj7, (InterfaceC6123mk1) obj5, (C8322uy1) obj6, null), 3);
                return ug2;
            case 2:
                ((InterfaceC6123mk1) obj7).setValue(Boolean.TRUE);
                AbstractC5030if3.f((WU) obj8, null, 0, new C0342Dh((Context) obj4, (String) obj, (CD1) obj2, (Context) obj3, (InterfaceC6123mk1) obj7, (InterfaceC6123mk1) obj5, (InterfaceC6123mk1) obj6, null), 3);
                return ug2;
            case 3:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C6727p1 c6727p1 = new C6727p1((C4410gM) obj8, (C3064bK) obj7, (Context) obj4, (InterfaceC6123mk1) obj3, (InterfaceC6123mk1) obj5, (C8322uy1) obj6, 2);
                    C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
                    C4506gi.a.a();
                    IH.c(c6727p1, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ2, 14), null, null, null, null, AbstractC5220jO.g, c7639sQ2, 805306368, 494);
                }
                return ug2;
            case 4:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    C6727p1 c6727p2 = new C6727p1((T00) obj8, (File) obj7, (Context) obj4, (InterfaceC6123mk1) obj3, (InterfaceC6123mk1) obj5, (C8322uy1) obj6, 3);
                    C2175Ux1 c2175Ux2 = AbstractC0186Bu.a;
                    C4506gi.a.a();
                    IH.c(c6727p2, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ3, 14), null, null, null, null, AbstractC7363rO.d, c7639sQ3, 805306368, 494);
                }
                return ug2;
            case 5:
                C7639sQ c7639sQ4 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    AbstractC6905pf3.c(new C6727p1((C3639dU) ((WU) obj8), (InterfaceC6123mk1) obj7, (C1404Nm2) obj4, (C2628Zg2) obj5, (Context) obj3, (InterfaceC6123mk1) obj6), null, false, null, null, null, null, null, null, AO.k, c7639sQ4, 805306368, 510);
                }
                return ug2;
            case 6:
                C7639sQ c7639sQ5 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    AbstractC6905pf3.c(new C6727p1((C3639dU) ((WU) obj8), (InterfaceC6123mk1) obj7, (Context) obj4, (InterfaceC6123mk1) obj3, (C2628Zg2) obj5, (InterfaceC6123mk1) obj6), null, false, null, null, null, null, null, null, AO.m, c7639sQ5, 805306368, 510);
                }
                return ug2;
            case 7:
                C7639sQ c7639sQ6 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    AbstractC6905pf3.c(new C6727p1((C3639dU) ((WU) obj8), (InterfaceC6123mk1) obj7, (C9644zu) obj4, (C5625ku) obj3, (FT) obj5, (Context) obj6, 9), null, false, null, null, null, null, null, null, OO.d, c7639sQ6, 805306368, 510);
                }
                return ug2;
            case 8:
                C7639sQ c7639sQ7 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    MM mmA = KM.a(AbstractC8255ui.g(8), C8289uq0.a0, c7639sQ7, 6);
                    int i = c7639sQ7.P;
                    AB1 ab1N = c7639sQ7.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ7, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ7.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ7.f0();
                    if (c7639sQ7.O) {
                        c7639sQ7.m(c4643hD0);
                    } else {
                        c7639sQ7.o0();
                    }
                    Ve3.g(c7639sQ7, C4962iQ.f, mmA);
                    Ve3.g(c7639sQ7, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ7.O || !AbstractC2894ag3.b(c7639sQ7.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ7, i, mp);
                    }
                    Ve3.g(c7639sQ7, C4962iQ.d, interfaceC3170bi1C);
                    c7639sQ7.b0(-385664820);
                    for (String str : LH1.b) {
                        Bb3.f(AbstractC6622oc3.h(str, c7639sQ7), new FR((WU) obj8, (InterfaceC6123mk1) obj7, (C5730lH1) obj4, (String) obj3, (C3971ei0) obj5, str, (InterfaceC6123mk1) obj6, 10), AbstractC4532go0.m, d.d(c2527Yh1, 1.0f), false, false, androidx.compose.foundation.layout.a.b(0.0f, 12, 1), c7639sQ7, 1576320, 48);
                    }
                    c7639sQ7.r(false);
                    c7639sQ7.r(true);
                }
                return ug2;
            case 9:
                C7639sQ c7639sQ8 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    C6727p1 c6727p3 = new C6727p1((C0265Cn2) obj8, (InterfaceC6123mk1) obj7, (InterfaceC6123mk1) obj4, (S72) obj3, (InterfaceC6123mk1) obj5, (InterfaceC6123mk1) obj6, 22);
                    C2175Ux1 c2175Ux3 = AbstractC0186Bu.a;
                    C4506gi.a.a();
                    IH.c(c6727p3, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ8, 14), null, null, null, null, AbstractC9511zP.b, c7639sQ8, 805306368, 494);
                }
                return ug2;
            case 10:
                EnumC4104fC1 enumC4104fC1 = (EnumC4104fC1) obj;
                String str2 = (String) obj2;
                int iOrdinal = enumC4104fC1.ordinal();
                if (iOrdinal == 0) {
                    ((InterfaceC6123mk1) obj7).setValue(str2);
                } else if (iOrdinal == 1) {
                    ((InterfaceC6123mk1) obj4).setValue(str2);
                } else if (iOrdinal == 2) {
                    ((InterfaceC6123mk1) obj3).setValue(str2);
                } else if (iOrdinal == 3) {
                    ((InterfaceC6123mk1) obj5).setValue(str2);
                }
                AbstractC5030if3.f((WU) obj8, null, 0, new C3354cP2((S72) obj6, enumC4104fC1, str2, null), 3);
                return ug2;
            case 11:
                C7639sQ c7639sQ9 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    AbstractC6905pf3.c(new C3654dX2((C3639dU) ((WU) obj8), (C2628Zg2) obj5, (Context) obj7, (C3952ee1) obj4, (InterfaceC6123mk1) obj3, (InterfaceC6123mk1) obj6), null, false, null, null, null, null, null, null, UP.p, c7639sQ9, 805306368, 510);
                }
                return ug2;
            default:
                C7639sQ c7639sQ10 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    AbstractC6905pf3.c(new C6727p1((C3639dU) ((WU) obj8), (C2628Zg2) obj5, (Context) obj7, (JJ2) obj4, (InterfaceC6123mk1) obj3, (InterfaceC6123mk1) obj6), null, false, null, null, null, null, null, null, UP.l, c7639sQ10, 805306368, 510);
                }
                return ug2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3945ed(C3639dU c3639dU, C2628Zg2 c2628Zg2, Context context, Object obj, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, int i) {
        super(2);
        this.P = i;
        this.Q = c3639dU;
        this.U = c2628Zg2;
        this.R = context;
        this.S = obj;
        this.T = interfaceC6123mk1;
        this.V = interfaceC6123mk2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3945ed(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i) {
        super(2);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
        this.T = obj4;
        this.U = obj5;
        this.V = obj6;
    }
}
