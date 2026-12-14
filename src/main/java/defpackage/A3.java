package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class A3 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A3(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, InterfaceC0035Ai0 interfaceC0035Ai2, InterfaceC0035Ai0 interfaceC0035Ai3, InterfaceC0035Ai0 interfaceC0035Ai4, InterfaceC0035Ai0 interfaceC0035Ai5, InterfaceC0035Ai0 interfaceC0035Ai6, InterfaceC0035Ai0 interfaceC0035Ai7, InterfaceC0035Ai0 interfaceC0035Ai8, InterfaceC0035Ai0 interfaceC0035Ai9, InterfaceC0035Ai0 interfaceC0035Ai10, InterfaceC0035Ai0 interfaceC0035Ai11) {
        super(3);
        this.P = 0;
        this.Q = interfaceC0035Ai0;
        this.R = interfaceC0035Ai1;
        this.S = interfaceC0035Ai2;
        this.T = interfaceC0035Ai3;
        this.U = interfaceC0035Ai4;
        this.V = interfaceC0035Ai5;
        this.W = interfaceC0035Ai6;
        this.X = interfaceC0035Ai7;
        this.Y = interfaceC0035Ai8;
        this.Z = interfaceC0035Ai9;
        this.a0 = interfaceC0035Ai10;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String strJ;
        C6536oI c6536oI = C6300nQ.a;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        UG2 ug2 = UG2.a;
        Object obj4 = this.a0;
        Object obj5 = this.Y;
        Object obj6 = this.X;
        Object obj7 = this.Z;
        Object obj8 = this.W;
        Object obj9 = this.Q;
        Object obj10 = this.R;
        Object obj11 = this.V;
        Object obj12 = this.T;
        Object obj13 = this.S;
        Object obj14 = this.U;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC2904ai3.g(AbstractC5952m63.i(R.string.settings_core_advanced_group_look, c7639sQ), null, ZF2.m(892935053, c7639sQ, new C8880x3((InterfaceC0035Ai0) obj9, (InterfaceC0035Ai0) obj10, (InterfaceC0035Ai0) obj13, (InterfaceC0035Ai0) obj12, 0)), c7639sQ, 384);
                    float f = 20;
                    AbstractC2904ai3.g(AbstractC7896tN0.h(c2527Yh1, f, c7639sQ, R.string.settings_core_advanced_group_safety, c7639sQ), null, ZF2.m(-773307068, c7639sQ, new C9148y3((InterfaceC0035Ai0) obj14, (InterfaceC0035Ai0) obj11, (InterfaceC0035Ai0) obj8, (InterfaceC0035Ai0) obj6, (InterfaceC0035Ai0) obj5, (InterfaceC0035Ai0) obj7, 0)), c7639sQ, 384);
                    AbstractC2904ai3.g(AbstractC7896tN0.h(c2527Yh1, f, c7639sQ, R.string.settings_core_advanced_group_system, c7639sQ), null, ZF2.m(1387249477, c7639sQ, new C9416z3(0, (InterfaceC0035Ai0) obj4)), c7639sQ, 384);
                    c7639sQ.b0(-1042793167);
                    c7639sQ.r(false);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 16));
                    Mh3.a(null, c7639sQ, 0);
                    c7639sQ.b0(-1042778424);
                    c7639sQ.r(false);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 24));
                }
                break;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C5303jh c5303jh = (C5303jh) obj9;
                    C8322uy1 c8322uy1 = (C8322uy1) obj10;
                    AbstractC2904ai3.j(AbstractC3707di3.d(), AbstractC5952m63.i(R.string.settings_safety_applock_title, c7639sQ2), null, AbstractC5952m63.i(R.string.settings_safety_applock_hub_sub, c7639sQ2), 0L, null, false, "page.app_lock", ZF2.m(-1012643604, c7639sQ2, new C0858Ig((Object) c5303jh, (Object) c8322uy1, (InterfaceC6123mk1) obj13, 1)), c7639sQ2, 113246208, 116);
                    float f2 = 16;
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f2));
                    AbstractC2904ai3.j(AbstractC6726p03.R(), AbstractC5952m63.i(R.string.settings_safety_applock_ways_title, c7639sQ2), null, AbstractC5952m63.i(R.string.settings_safety_applock_ways_sub, c7639sQ2), 0L, null, false, "app_lock.ways", ZF2.m(980805283, c7639sQ2, new C3534d5((InterfaceC6123mk1) obj13, (InterfaceC6123mk1) obj12, (InterfaceC6123mk1) obj14, (InterfaceC6123mk1) obj11, (InterfaceC6123mk1) obj8, (InterfaceC6123mk1) obj6, (InterfaceC6123mk1) obj5, (C8322uy1) obj10, (BU0) obj7, (Context) obj4)), c7639sQ2, 113246208, 116);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f2));
                    AbstractC2904ai3.j(AbstractC6726p03.u(), AbstractC5952m63.i(R.string.settings_safety_applock_relock_title, c7639sQ2), null, null, 0L, null, false, "app_lock.relock", ZF2.m(1929295012, c7639sQ2, new C0446Eh(c5303jh, c8322uy1, 0)), c7639sQ2, 113246208, 124);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f2));
                    AbstractC2904ai3.j(Hf3.a(), AbstractC5952m63.i(R.string.settings_safety_applock_vmode_title, c7639sQ2), null, AbstractC5952m63.i(R.string.settings_safety_applock_vmode_sub, c7639sQ2), 0L, null, false, "app_lock.voice_mode", ZF2.m(-1417182555, c7639sQ2, new C0446Eh(c5303jh, c8322uy1, 1)), c7639sQ2, 113246208, 116);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f2));
                    AbstractC2904ai3.j(AbstractC3707di3.d(), AbstractC5952m63.i(R.string.settings_safety_applock_privacy_title, c7639sQ2), null, null, 0L, null, false, "", ZF2.m(-468692826, c7639sQ2, new C0446Eh(c5303jh, c8322uy1, 2)), c7639sQ2, 113246208, 124);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f2));
                    AbstractC2904ai3.j(AbstractC9058xh3.a(), AbstractC5952m63.i(R.string.settings_safety_applock_done_title_short, c7639sQ2), null, null, 0L, null, false, "", TN.g, c7639sQ2, 113246208, 124);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, 24));
                }
                break;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) obj13;
                    InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) obj12;
                    AbstractC2904ai3.j(AbstractC6726p03.H(), AbstractC5952m63.i(R.string.settings_safety_flset_title, c7639sQ3), null, AbstractC5952m63.i(R.string.settings_safety_flset_subtitle, c7639sQ3), 0L, null, false, "page.face_lock", ZF2.m(-1163869172, c7639sQ3, new C4064f4(7, interfaceC6123mk1, interfaceC6123mk2)), c7639sQ3, 113246208, 116);
                    boolean z = ((Boolean) interfaceC6123mk1.getValue()).booleanValue() && ((EnumC3195bo1) interfaceC6123mk2.getValue()) == null;
                    float f3 = 16;
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh1, f3));
                    C0835Ia0 c0835Ia0 = (C0835Ia0) obj14;
                    C8322uy1 c8322uy2 = (C8322uy1) obj11;
                    InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) obj8;
                    AbstractC2904ai3.j(AbstractC3707di3.d(), AbstractC5952m63.i(R.string.settings_safety_flset_inside_title, c7639sQ3), null, AbstractC5952m63.i(R.string.settings_safety_flset_inside_subtitle, c7639sQ3), 0L, null, false, "face_lock.inside", ZF2.m(-1109606347, c7639sQ3, new C6484o6(c0835Ia0, z, c8322uy2, interfaceC6123mk3)), c7639sQ3, 113246208, 116);
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh1, f3));
                    int iH = c8322uy2.h();
                    c7639sQ3.b0(-2060919377);
                    boolean zE = c7639sQ3.e(iH);
                    Object objQ = c7639sQ3.Q();
                    if (zE || objQ == c6536oI) {
                        C3775e c3775e = C3775e.a;
                        objQ = C3775e.l((Context) obj6);
                        c7639sQ3.l0(objQ);
                    }
                    c7639sQ3.r(false);
                    AbstractC2904ai3.j(AbstractC6726p03.d(), AbstractC5952m63.i(R.string.settings_safety_flset_apps_title, c7639sQ3), null, AbstractC5952m63.i(R.string.settings_safety_flset_apps_subtitle, c7639sQ3), 0L, null, false, "face_lock.app_lock", ZF2.m(913893204, c7639sQ3, new C2498Ya0((C0835Ia0) obj14, z, (EnumC6721p) objQ, (C8322uy1) obj11, (InterfaceC6123mk1) obj5, (InterfaceC6123mk1) obj8, (Context) obj7)), c7639sQ3, 113246208, 116);
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh1, f3));
                    AbstractC2904ai3.j(Gh3.a(), AbstractC5952m63.i(R.string.settings_safety_flset_how_title, c7639sQ3), null, null, 0L, null, false, "face_lock.liveness", ZF2.m(-1357574541, c7639sQ3, new C0858Ig((Object) c0835Ia0, (Object) c8322uy2, interfaceC6123mk3, 10, false)), c7639sQ3, 113246208, 124);
                    AbstractC2904ai3.g(AbstractC7896tN0.h(c2527Yh1, 12, c7639sQ3, R.string.settings_safety_flset_history, c7639sQ3), null, ZF2.m(-2022141844, c7639sQ3, new C4064f4((XZ0) ((InterfaceC0035Ai0) obj9), (C8322uy1) obj4, 8)), c7639sQ3, 384);
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh1, f3));
                    c7639sQ3.b0(-2060710299);
                    Object objQ2 = c7639sQ3.Q();
                    if (objQ2 == c6536oI) {
                        objQ2 = new C1770Ra0(interfaceC6123mk3, 1);
                        c7639sQ3.l0(objQ2);
                    }
                    c7639sQ3.r(false);
                    A73.a((InterfaceC0139Bi0) obj10, (InterfaceC0139Bi0) objQ2, c7639sQ3, 48);
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh1, 24));
                }
                break;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    for (C0908Is1 c0908Is1 : (List) obj10) {
                        String str = c0908Is1.a.a;
                        InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) obj13;
                        if (AbstractC2894ag3.b((String) interfaceC6123mk4.getValue(), str)) {
                            strJ = PU1.c(c7639sQ4, 1218891899, R.string.settings_voice_hunter_remove_confirm, c7639sQ4, false);
                        } else {
                            c7639sQ4.b0(1218894691);
                            strJ = AbstractC5952m63.j(R.string.settings_voice_hunter_remove, new Object[]{c0908Is1.a.b}, c7639sQ4);
                            c7639sQ4.r(false);
                        }
                        InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) obj12;
                        AbstractC3248c11.c(strJ, new Z40(str, (Context) obj14, (C3639dU) ((WU) obj11), interfaceC6123mk4, interfaceC6123mk5, (CG2) obj8, c0908Is1, (KF0) ((InterfaceC0035Ai0) obj9), (InterfaceC6123mk1) obj6, (InterfaceC6123mk1) obj5, (InterfaceC6123mk1) obj7, (InterfaceC6123mk1) obj4), null, null, !((Boolean) interfaceC6123mk5.getValue()).booleanValue(), 0L, c7639sQ4, 0, 44);
                    }
                }
                break;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    c7639sQ5.b0(-1484294404);
                    C8702wN2 c8702wN2 = (C8702wN2) obj9;
                    boolean zG = c7639sQ5.g(c8702wN2);
                    Object objQ3 = c7639sQ5.Q();
                    if (zG || objQ3 == c6536oI) {
                        objQ3 = new C2133Un((C8702wN2) obj9, (C2628Zg2) obj10, (C2628Zg2) obj13, (InterfaceC6123mk1) obj12, (InterfaceC6123mk1) obj14, (InterfaceC6123mk1) obj11, (InterfaceC6123mk1) obj8, (InterfaceC6123mk1) obj6, (InterfaceC6123mk1) obj5, (InterfaceC6123mk1) obj7, 5);
                        c7639sQ5.l0(objQ3);
                    }
                    c7639sQ5.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ3, null, false, null, null, null, null, null, null, ZF2.m(1251744023, c7639sQ5, new C4129fI2(c8702wN2, 6)), c7639sQ5, 805306368, 510);
                    AbstractC6905pf3.c(new C8653wB1((WU) obj4, (C8702wN2) obj9, (C2628Zg2) obj10, (C2628Zg2) obj13, (InterfaceC6123mk1) obj12, (InterfaceC6123mk1) obj14, (InterfaceC6123mk1) obj11, (InterfaceC6123mk1) obj8, (InterfaceC6123mk1) obj6, (InterfaceC6123mk1) obj5, (InterfaceC6123mk1) obj7), null, false, null, null, null, null, null, null, OP.i, c7639sQ5, 805306368, 510);
                }
                break;
            default:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) obj13;
                    InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) obj12;
                    boolean z2 = (Bf3.i(interfaceC6123mk6) || ((Boolean) interfaceC6123mk7.getValue()).booleanValue()) ? false : true;
                    c7639sQ6.b0(756712312);
                    Object objQ4 = c7639sQ6.Q();
                    if (objQ4 == c6536oI) {
                        objQ4 = new C6643oh((InterfaceC6123mk1) obj14, (InterfaceC6123mk1) obj11, 19);
                        c7639sQ6.l0(objQ4);
                    }
                    c7639sQ6.r(false);
                    C2628Zg2 c2628Zg2 = (C2628Zg2) obj10;
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ4, null, z2, null, null, null, null, null, null, ZF2.m(2100491907, c7639sQ6, new C9523zS(c2628Zg2, 1)), c7639sQ6, 805306374, 506);
                    AbstractC4857i13.a(c7639sQ6, d.p(c2527Yh1, 4));
                    for (Iterator it = ((List) obj9).iterator(); it.hasNext(); it = it) {
                        String str2 = (String) it.next();
                        InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) obj12;
                        AbstractC6905pf3.c(new C3430ch((WU) obj8, interfaceC6123mk8, (InterfaceC6123mk1) obj14, (Context) obj6, str2, (C2628Zg2) obj5, (CG2) obj7, (List) obj4), null, (((Boolean) interfaceC6123mk6.getValue()).booleanValue() || ((Boolean) interfaceC6123mk7.getValue()).booleanValue() || !(c2628Zg2.isEmpty() ^ true)) ? false : true, null, null, null, null, null, null, ZF2.m(-1705240027, c7639sQ6, new C6240nB(str2, interfaceC6123mk8, 1)), c7639sQ6, 805306368, 506);
                    }
                }
                break;
        }
        return ug2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A3(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C0835Ia0 c0835Ia0, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk3, Context context, InterfaceC6123mk1 interfaceC6123mk4, Context context2, XZ0 xz0, C8322uy1 c8322uy2) {
        super(3);
        this.P = 2;
        this.R = interfaceC0139Bi0;
        this.S = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.U = c0835Ia0;
        this.V = c8322uy1;
        this.W = interfaceC6123mk3;
        this.X = context;
        this.Y = interfaceC6123mk4;
        this.Z = context2;
        this.Q = xz0;
        this.a0 = c8322uy2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A3(Object obj, Object obj2, Object obj3, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, int i) {
        super(3);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.V = interfaceC6123mk3;
        this.W = obj4;
        this.X = obj5;
        this.Y = obj6;
        this.Z = obj7;
        this.a0 = obj8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A3(List list, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context, C3639dU c3639dU, CG2 cg2, KF0 kf0, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6) {
        super(3);
        this.P = 3;
        this.R = list;
        this.S = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.U = context;
        this.V = c3639dU;
        this.W = cg2;
        this.Q = kf0;
        this.X = interfaceC6123mk3;
        this.Y = interfaceC6123mk4;
        this.Z = interfaceC6123mk5;
        this.a0 = interfaceC6123mk6;
    }
}
