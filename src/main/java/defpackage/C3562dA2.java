package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.List;

/* JADX INFO: renamed from: dA2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3562dA2 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3562dA2(int i, Object obj, Object obj2) {
        super(3);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String strJ;
        int i = 7;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        int i2 = 2;
        C6536oI c6536oI = C6300nQ.a;
        UG2 ug2 = UG2.a;
        Object obj4 = this.Q;
        Object obj5 = this.R;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                ((Number) obj3).intValue();
                c7639sQ.b0(-102778667);
                Object objQ = c7639sQ.Q();
                if (objQ == c6536oI) {
                    objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
                }
                WU wu = ((DQ) objQ).O;
                Object objQ2 = c7639sQ.Q();
                if (objQ2 == c6536oI) {
                    objQ2 = T03.h(null, H53.Y);
                    c7639sQ.l0(objQ2);
                }
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
                InterfaceC6123mk1 interfaceC6123mk1O = T03.o((InterfaceC0139Bi0) obj4, c7639sQ);
                C1703Qj1 c1703Qj1 = (C1703Qj1) obj5;
                boolean zG = c7639sQ.g(c1703Qj1);
                Object objQ3 = c7639sQ.Q();
                if (zG || objQ3 == c6536oI) {
                    objQ3 = new C2080Tz2(i2, interfaceC6123mk1, c1703Qj1);
                    c7639sQ.l0(objQ3);
                }
                A03.a(c1703Qj1, (InterfaceC0139Bi0) objQ3, c7639sQ);
                boolean zI = c7639sQ.i(wu) | c7639sQ.g(c1703Qj1) | c7639sQ.g(interfaceC6123mk1O);
                Object objQ4 = c7639sQ.Q();
                if (zI || objQ4 == c6536oI) {
                    objQ4 = new C3294cA2((C3639dU) wu, interfaceC6123mk1, (C1703Qj1) obj5, interfaceC6123mk1O, null);
                    c7639sQ.l0(objQ4);
                }
                InterfaceC3170bi1 interfaceC3170bi1A = AbstractC2456Xp2.a(c2527Yh1, c1703Qj1, (InterfaceC0555Fi0) objQ4);
                c7639sQ.r(false);
                return interfaceC3170bi1A;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    EnumC2025Tm enumC2025Tm = (EnumC2025Tm) obj4;
                    Context context = (Context) obj5;
                    AbstractC3137bb3.j(enumC2025Tm == null, new C3557d92(context, 14), GP.a, c7639sQ2, 384);
                    EnumC2025Tm[] enumC2025TmArrValues = EnumC2025Tm.values();
                    int length = enumC2025TmArrValues.length;
                    for (int i3 = 0; i3 < length; i3++) {
                        EnumC2025Tm enumC2025Tm2 = enumC2025TmArrValues[i3];
                        AbstractC3137bb3.j(enumC2025Tm == enumC2025Tm2, new C7038q92(10, context, enumC2025Tm2), ZF2.m(1940438732, c7639sQ2, new GA1(7, enumC2025Tm2, enumC2025Tm)), c7639sQ2, 384);
                    }
                }
                return ug2;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    for (EnumC7858tD2 enumC7858tD2 : EnumC7858tD2.T) {
                        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) obj4;
                        boolean z = enumC7858tD2 == ((EnumC7858tD2) interfaceC6123mk2.getValue());
                        C0761Hh2 c0761Hh2 = new C0761Hh2(enumC7858tD2, (FD2) obj5, interfaceC6123mk2, i);
                        JN jnM = ZF2.m(-1589202304, c7639sQ3, new C9009xX1(enumC7858tD2, 13));
                        float f = AbstractC8231ud0.a;
                        C4506gi c4506gi = C4506gi.a;
                        c4506gi.a();
                        long j = C4506gi.c().k;
                        c4506gi.a();
                        IH.d(z, c0761Hh2, jnM, null, false, null, null, null, AbstractC8231ud0.a(0L, 0L, j, C4506gi.c().p, c7639sQ3, 3455), null, null, null, c7639sQ3, 384, 0, 3832);
                    }
                }
                return ug2;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    if (((I10) obj4) instanceof D10) {
                        strJ = PU1.c(c7639sQ4, 1165579189, R.string.shell_common_try_again, c7639sQ4, false);
                    } else {
                        c7639sQ4.b0(1165581674);
                        strJ = AbstractC5952m63.j(R.string.shell_comp_update_version, new Object[]{((C4665hI2) obj5).b}, c7639sQ4);
                        c7639sQ4.r(false);
                    }
                    DA2.b(strJ, null, 0L, 0L, null, C1794Rg0.V, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ4, 196608, 0, 131038);
                }
                return ug2;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    C6986pz0 c6986pz0C = P73.c();
                    C4506gi c4506gi2 = C4506gi.a;
                    c4506gi2.a();
                    AbstractC3760dw0.a(c6986pz0C, null, d.l(c2527Yh1, 44), C4506gi.c().k, c7639sQ5, 432, 0);
                    float f2 = 12;
                    AbstractC4857i13.a(c7639sQ5, d.f(c2527Yh1, f2));
                    String strI = AbstractC5952m63.i(((GB2) ((InterfaceC2232Vl2) obj4).getValue()) == GB2.Q ? R.string.shell_lic_promax_active : R.string.shell_lic_pro_active, c7639sQ5);
                    c4506gi2.a();
                    DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ5, 0, 0, 65530);
                    String strH = AbstractC7896tN0.h(c2527Yh1, 8, c7639sQ5, R.string.shell_lic_pro_verified, c7639sQ5);
                    c4506gi2.a();
                    DA2.b(strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ5, 0, 0, 65530);
                    InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) obj5;
                    if (((String) interfaceC6123mk3.getValue()).length() > 0) {
                        String str = (String) AbstractC6494o8.s(c2527Yh1, f2, c7639sQ5, interfaceC6123mk3);
                        c4506gi2.a();
                        DA2.b(str, null, C4506gi.c().l, 0L, null, null, AbstractC7442rg0.R, Xa3.m(2), null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ5, 12582912, 0, 65338);
                    }
                }
                return ug2;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    for (String str2 : AbstractC6820pM.i("boss", "family", "friend", "guest", "blocked")) {
                        InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) obj4;
                        boolean zB = AbstractC2894ag3.b((String) interfaceC6123mk4.getValue(), str2);
                        c7639sQ6.b0(-645233681);
                        boolean zG2 = c7639sQ6.g(str2);
                        Object objQ5 = c7639sQ6.Q();
                        if (zG2 || objQ5 == c6536oI) {
                            objQ5 = new C0527Fb0(str2, interfaceC6123mk4, 2);
                            c7639sQ6.l0(objQ5);
                        }
                        c7639sQ6.r(false);
                        JN jnM2 = ZF2.m(-1492347064, c7639sQ6, new GA1(9, (CG2) obj5, str2));
                        float f3 = AbstractC8231ud0.a;
                        C4506gi c4506gi3 = C4506gi.a;
                        c4506gi3.a();
                        long j2 = C4506gi.c().k;
                        c4506gi3.a();
                        IH.d(zB, (InterfaceC0035Ai0) objQ5, jnM2, null, false, null, null, null, AbstractC8231ud0.a(0L, 0L, j2, C4506gi.c().p, c7639sQ6, 3455), null, null, null, c7639sQ6, 384, 0, 3832);
                    }
                }
                return ug2;
            default:
                C7639sQ c7639sQ7 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    for (String str3 : (List) obj4) {
                        C6986pz0 c6986pz0L = AbstractC6726p03.L();
                        c7639sQ7.b0(1100183115);
                        InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) obj5;
                        boolean zG3 = c7639sQ7.g(interfaceC6123mk5) | c7639sQ7.g(str3);
                        Object objQ6 = c7639sQ7.Q();
                        if (zG3 || objQ6 == c6536oI) {
                            objQ6 = new C0527Fb0(str3, interfaceC6123mk5, 3);
                            c7639sQ7.l0(objQ6);
                        }
                        c7639sQ7.r(false);
                        AbstractC8333v03.a(c6986pz0L, str3, null, null, 0L, (InterfaceC0035Ai0) objQ6, c7639sQ7, 0, 28);
                    }
                }
                return ug2;
        }
    }
}
