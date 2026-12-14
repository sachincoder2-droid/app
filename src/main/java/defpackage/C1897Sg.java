package defpackage;

import android.content.Context;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Sg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1897Sg extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ WU T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1897Sg(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, S72 s72, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, CG2 cg2, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, Context context) {
        super(2);
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.V = s72;
        this.S = interfaceC6123mk3;
        this.W = interfaceC6123mk4;
        this.X = cg2;
        this.T = c3639dU;
        this.Y = interfaceC6123mk5;
        this.Z = interfaceC6123mk6;
        this.a0 = interfaceC6123mk7;
        this.U = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        long jC;
        long j;
        boolean z;
        C1897Sg c1897Sg = this;
        UG2 ug2 = UG2.a;
        Object obj3 = c1897Sg.X;
        WU wu = c1897Sg.T;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        Object obj4 = c1897Sg.a0;
        Object obj5 = c1897Sg.Z;
        Object obj6 = c1897Sg.Y;
        Object obj7 = c1897Sg.W;
        Object obj8 = c1897Sg.V;
        switch (c1897Sg.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C6986pz0 c6986pz0I = AbstractC6726p03.I();
                    if (AbstractC6647oh3.g()) {
                        jC = AbstractC8407vH.c();
                    } else {
                        C4506gi.a.a();
                        jC = C4506gi.c().k;
                    }
                    AbstractC3760dw0.a(c6986pz0I, (String) obj8, a.e(AbstractC7183qh3.a(d.l(c2527Yh1, 34), RW1.a), false, null, null, new C1793Rg(c1897Sg.U, (String) obj8, (String) obj7, (String) obj3, c1897Sg.Q, (InterfaceC2142Up0) obj5, (C3639dU) wu, (InterfaceC0139Bi0) obj4, c1897Sg.R, (Context) obj6, c1897Sg.S, 0), 7), jC, c7639sQ, 0, 0);
                }
                return ug2;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                    return ug2;
                }
                String strI = AbstractC5952m63.i(R.string.settings_voice_images_intro, c7639sQ2);
                C4506gi.a.a();
                DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ2, 0, 0, 65530);
                AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, 10));
                c7639sQ2.b0(986136018);
                InterfaceC6123mk1 interfaceC6123mk1 = c1897Sg.Q;
                Iterator it = ((List) interfaceC6123mk1.getValue()).iterator();
                int i = 0;
                while (true) {
                    boolean zHasNext = it.hasNext();
                    C6536oI c6536oI = C6300nQ.a;
                    S72 s72 = (S72) obj8;
                    InterfaceC6123mk1 interfaceC6123mk2 = c1897Sg.R;
                    Object obj9 = obj4;
                    InterfaceC6123mk1 interfaceC6123mk3 = c1897Sg.S;
                    if (!zHasNext) {
                        Object obj10 = obj5;
                        int i2 = 0;
                        c7639sQ2.r(false);
                        if (((Boolean) interfaceC6123mk3.getValue()).booleanValue()) {
                            c7639sQ2.b0(506994372);
                            C1238Lx0 c1238Lx0 = new C1238Lx0(i2, interfaceC6123mk1, interfaceC6123mk3, s72);
                            c7639sQ2.b0(986190391);
                            Object objQ = c7639sQ2.Q();
                            if (objQ == c6536oI) {
                                objQ = new C1151Lb0(interfaceC6123mk3, 19);
                                c7639sQ2.l0(objQ);
                            }
                            c7639sQ2.r(false);
                            AbstractC5297jf3.b(null, c1238Lx0, (InterfaceC0035Ai0) objQ, c7639sQ2, 384, 1);
                            c7639sQ2.r(false);
                        } else {
                            Object objG = AbstractC6494o8.g(507186355, 986193867, c7639sQ2);
                            if (objG == c6536oI) {
                                objG = new C6643oh(interfaceC6123mk3, interfaceC6123mk2, 6);
                                c7639sQ2.l0(objG);
                            }
                            c7639sQ2.r(false);
                            IH.g((InterfaceC0035Ai0) objG, d.d(c2527Yh1, 1.0f), false, null, null, null, null, null, null, FO.a, c7639sQ2, 805306422, 508);
                            c7639sQ2.r(false);
                        }
                        float f = 12;
                        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f));
                        boolean z2 = !((Boolean) ((InterfaceC6123mk1) obj7).getValue()).booleanValue();
                        InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                        C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
                        C4506gi c4506gi = C4506gi.a;
                        c4506gi.a();
                        InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) obj7;
                        IH.c(new C3430ch((CG2) obj3, (C3639dU) wu, interfaceC6123mk4, (InterfaceC6123mk1) obj6, (InterfaceC6123mk1) obj10, (InterfaceC6123mk1) obj9, this.U, (S72) obj8), interfaceC3170bi1D, z2, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ2, 14), null, null, null, null, ZF2.m(-925076650, c7639sQ2, new C3698dh(interfaceC6123mk4, 10)), c7639sQ2, 805306416, 488);
                        c7639sQ2.b0(986258865);
                        InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) obj6;
                        if (!AbstractC8011tn2.o((String) interfaceC6123mk5.getValue())) {
                            String str = (String) AbstractC6494o8.s(c2527Yh1, 8, c7639sQ2, interfaceC6123mk5);
                            if (((Boolean) ((InterfaceC6123mk1) obj10).getValue()).booleanValue()) {
                                c4506gi.a();
                                j = C4506gi.c().q;
                            } else {
                                c4506gi.a();
                                j = C4506gi.c().o;
                            }
                            DA2.b(str, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ2, 0, 0, 65530);
                        }
                        c7639sQ2.r(false);
                        C6613ob c6613ob = (C6613ob) ((InterfaceC6123mk1) obj9).getValue();
                        if (c6613ob == null) {
                            return ug2;
                        }
                        AbstractC5030if3.b(c6613ob, AbstractC7896tN0.h(c2527Yh1, 8, c7639sQ2, R.string.settings_voice_images_test_image, c7639sQ2), AbstractC7183qh3.a(androidx.compose.foundation.layout.a.e(d.d(c2527Yh1, 1.0f), 1.0f), RW1.b(f)), C6044mT.a, c7639sQ2, 24584, 232);
                        return ug2;
                    }
                    Object next = it.next();
                    int i3 = i + 1;
                    if (i < 0) {
                        AbstractC6820pM.q();
                        throw null;
                    }
                    C0615Fx0 c0615Fx0 = (C0615Fx0) next;
                    Integer num = (Integer) interfaceC6123mk2.getValue();
                    if (num != null && num.intValue() == i) {
                        c7639sQ2.b0(1752990679);
                        C0823Hx0 c0823Hx0 = new C0823Hx0(interfaceC6123mk1, i, s72, interfaceC6123mk2, 0);
                        c7639sQ2.b0(749294170);
                        Object objQ2 = c7639sQ2.Q();
                        if (objQ2 == c6536oI) {
                            objQ2 = new C1151Lb0(interfaceC6123mk2, 18);
                            c7639sQ2.l0(objQ2);
                        }
                        c7639sQ2.r(false);
                        AbstractC5297jf3.b(c0615Fx0, c0823Hx0, (InterfaceC0035Ai0) objQ2, c7639sQ2, 384, 0);
                        c7639sQ2.r(false);
                    } else {
                        c7639sQ2.b0(1753376567);
                        boolean z3 = i > 0;
                        boolean z4 = i < AbstractC6820pM.f((List) interfaceC6123mk1.getValue());
                        int i4 = 0;
                        C0927Ix0 c0927Ix0 = new C0927Ix0(i, i4, interfaceC6123mk1, s72);
                        C1031Jx0 c1031Jx0 = new C1031Jx0(i, i4, interfaceC6123mk1, s72);
                        C1031Jx0 c1031Jx1 = new C1031Jx0(i, 1, interfaceC6123mk1, s72);
                        c7639sQ2.b0(749323116);
                        boolean zE = c7639sQ2.e(i);
                        Object objQ3 = c7639sQ2.Q();
                        if (zE || objQ3 == c6536oI) {
                            z = false;
                            objQ3 = new C1135Kx0(i, interfaceC6123mk2, interfaceC6123mk3, 0);
                            c7639sQ2.l0(objQ3);
                        } else {
                            z = false;
                        }
                        c7639sQ2.r(z);
                        AbstractC5297jf3.c(c0615Fx0, z3, z4, c0927Ix0, c1031Jx0, c1031Jx1, (InterfaceC0035Ai0) objQ3, new G80(i, interfaceC6123mk2, interfaceC6123mk1, s72), c7639sQ2, 0);
                        c7639sQ2.r(false);
                    }
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, 8));
                    c1897Sg = this;
                    i = i3;
                    it = it;
                    obj5 = obj5;
                    obj4 = obj9;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1897Sg(String str, Context context, String str2, String str3, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC2142Up0 interfaceC2142Up0, C3639dU c3639dU, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC6123mk1 interfaceC6123mk2, Context context2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(2);
        this.V = str;
        this.U = context;
        this.W = str2;
        this.X = str3;
        this.Q = interfaceC6123mk1;
        this.Z = interfaceC2142Up0;
        this.T = c3639dU;
        this.a0 = interfaceC0139Bi0;
        this.R = interfaceC6123mk2;
        this.Y = context2;
        this.S = interfaceC6123mk3;
    }
}
