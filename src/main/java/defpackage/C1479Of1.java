package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: Of1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1479Of1 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Context R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1479Of1(boolean z, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context, InterfaceC6123mk1 interfaceC6123mk3) {
        super(3);
        this.Q = z;
        this.S = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.R = context;
        this.U = interfaceC6123mk3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v21, types: [Q50] */
    /* JADX WARN: Type inference failed for: r9v22, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Iterable, java.util.List] */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        ?? arrayList;
        String strG;
        UG2 ug2 = UG2.a;
        InterfaceC6123mk1 interfaceC6123mk1 = this.U;
        boolean z = this.Q;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    InterfaceC6123mk1 interfaceC6123mk2 = this.S;
                    List list = (List) interfaceC6123mk2.getValue();
                    InterfaceC3170bi1 interfaceC3170bi1 = null;
                    InterfaceC6123mk1 interfaceC6123mk3 = this.T;
                    if (list != null) {
                        arrayList = new ArrayList();
                        for (Object obj4 : list) {
                            if (((Set) interfaceC6123mk3.getValue()).contains(((C0854If) obj4).a)) {
                                arrayList.add(obj4);
                            }
                        }
                    } else {
                        arrayList = 0;
                    }
                    if (arrayList == 0) {
                        arrayList = Q50.O;
                    }
                    if (list == null) {
                        c7639sQ.b0(-1938943724);
                        String strI = AbstractC5952m63.i(R.string.settings_safety_messages_loading_apps, c7639sQ);
                        ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        C4506gi.a.a();
                        DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                        c7639sQ.r(false);
                    } else if (arrayList.isEmpty()) {
                        c7639sQ.b0(-1938723469);
                        String strI2 = AbstractC5952m63.i(R.string.settings_safety_messages_none_chosen, c7639sQ);
                        ZA2 za2B1 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                        C4506gi.a.a();
                        DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 0, 0, 65530);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(-1938491930);
                        int i = 0;
                        for (Object obj5 : arrayList) {
                            int i2 = i + 1;
                            if (i < 0) {
                                ?? r21 = interfaceC3170bi1;
                                AbstractC6820pM.q();
                                throw r21;
                            }
                            C0854If c0854If = (C0854If) obj5;
                            c7639sQ.b0(1877131372);
                            if (i > 0) {
                                AbstractC2904ai3.f(interfaceC3170bi1, c7639sQ, 0);
                            }
                            c7639sQ.r(false);
                            InterfaceC6123mk1 interfaceC6123mk4 = interfaceC6123mk3;
                            AbstractC2904ai3.k(c0854If.b, true, new C5670l4((Object) c0854If, interfaceC6123mk3, (Object) this.R, interfaceC6123mk2, 20), AbstractC2885af.a.contains(c0854If.a) ? PU1.c(c7639sQ, 1866767557, R.string.settings_safety_messages_app_messages, c7639sQ, false) : PU1.c(c7639sQ, 1866882536, R.string.settings_safety_messages_app_other, c7639sQ, false), null, false, "", c7639sQ, 1572912, 48);
                            i = i2;
                            interfaceC3170bi1 = interfaceC3170bi1;
                            interfaceC6123mk3 = interfaceC6123mk4;
                        }
                        c7639sQ.r(false);
                    }
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    String strH = AbstractC7896tN0.h(c2527Yh1, AbstractC7156qc1.c, c7639sQ, R.string.settings_safety_messages_choose_apps, c7639sQ);
                    boolean z2 = list != null;
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                    c7639sQ.b0(1877159074);
                    Object objQ = c7639sQ.Q();
                    if (objQ == C6300nQ.a) {
                        objQ = new O91(interfaceC6123mk1, 2);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    AbstractC3248c11.c(strH, (InterfaceC0035Ai0) objQ, interfaceC3170bi1D, null, z2, 0L, c7639sQ, 432, 40);
                    if (z) {
                        c7639sQ.b0(-1937491250);
                        strG = AbstractC5952m63.j(R.string.settings_safety_messages_never_announced, new Object[]{"3"}, c7639sQ);
                        c7639sQ.r(false);
                    } else {
                        strG = AbstractC7896tN0.g(c7639sQ, -1937355439, R.string.settings_safety_messages_alerts_off_note, c7639sQ, false);
                    }
                    String str = strG;
                    ZA2 za2B2 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    C4506gi.a.a();
                    DA2.b(str, a.q(c2527Yh1, 0.0f, AbstractC7156qc1.b, 0.0f, 0.0f, 13), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ, 48, 0, 65528);
                }
                return ug2;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    String strI3 = AbstractC5952m63.i(R.string.settings_safety_screenlock_let_label, c7639sQ2);
                    String strC = z ? PU1.c(c7639sQ2, 1440713731, R.string.settings_safety_screenlock_let_sub_ready, c7639sQ2, false) : PU1.c(c7639sQ2, 1440823812, R.string.settings_safety_screenlock_let_sub_none, c7639sQ2, false);
                    InterfaceC6123mk1 interfaceC6123mk5 = this.S;
                    boolean z3 = ((Boolean) interfaceC6123mk5.getValue()).booleanValue() && z;
                    Context context = this.R;
                    AbstractC2904ai3.k(strI3, z3, new C1585Pg(interfaceC6123mk5, context, z), strC, null, false, "screenlock.let", c7639sQ2, 1572864, 48);
                    c7639sQ2.b0(-1477527688);
                    InterfaceC6123mk1 interfaceC6123mk6 = this.T;
                    boolean zBooleanValue = ((Boolean) interfaceC6123mk6.getValue()).booleanValue();
                    EnumC4567gx enumC4567gx = EnumC4567gx.P;
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    if (zBooleanValue) {
                        float f = AbstractC7156qc1.c;
                        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, f));
                        String strP = C4309fz1.a.p(context);
                        c7639sQ2.b0(-1477524712);
                        if (strP == null) {
                            strP = AbstractC5952m63.i(R.string.settings_safety_screenlock_paused_fallback, c7639sQ2);
                        }
                        c7639sQ2.r(false);
                        AbstractC2904ai3.a(strP, null, enumC4567gx, c7639sQ2, 384, 2);
                        AbstractC3248c11.c(PU1.d(c2527Yh2, f, c7639sQ2, R.string.settings_safety_screenlock_resume, c7639sQ2), new C3244c02(0, interfaceC6123mk6, interfaceC6123mk1, context), d.d(c2527Yh2, 1.0f), null, false, 0L, c7639sQ2, 384, 56);
                    }
                    c7639sQ2.r(false);
                    C3775e c3775e = C3775e.a;
                    if (C3775e.l(context) != EnumC6721p.O) {
                        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, AbstractC7156qc1.c));
                        AbstractC2904ai3.a(C3775e.e(context), null, enumC4567gx, c7639sQ2, 384, 2);
                    }
                }
                return ug2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1479Of1(boolean z, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(3);
        this.Q = z;
        this.R = context;
        this.S = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
    }
}
