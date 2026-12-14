package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: gP2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4425gP2 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ InterfaceC0555Fi0 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ C4961iP2 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4425gP2(String str, long j, C3945ed c3945ed, InterfaceC6123mk1 interfaceC6123mk1, C4961iP2 c4961iP2, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(3);
        this.P = str;
        this.Q = j;
        this.R = c3945ed;
        this.S = interfaceC6123mk1;
        this.T = c4961iP2;
        this.U = interfaceC6123mk2;
        this.V = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String strG;
        C4425gP2 c4425gP2 = this;
        int i = 16;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC6123mk1 interfaceC6123mk1 = c4425gP2.S;
            EnumC4104fC1 enumC4104fC1 = (EnumC4104fC1) interfaceC6123mk1.getValue();
            C4961iP2 c4961iP2 = c4425gP2.T;
            InterfaceC6123mk1 interfaceC6123mk2 = c4425gP2.U;
            boolean z = false;
            Ff3.d(enumC4104fC1, new C0317Da2(c4961iP2, interfaceC6123mk1, interfaceC6123mk2, 15), c7639sQ, 0);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.d));
            c7639sQ.b0(1195986528);
            List list = BM2.a;
            for (YO2 yo2 : AbstractC4640hC1.b((EnumC4104fC1) interfaceC6123mk1.getValue()) ? BM2.b : BM2.c) {
                boolean zB = AbstractC2894ag3.b(yo2.a, c4425gP2.P);
                String str = (String) interfaceC6123mk2.getValue();
                String str2 = yo2.a;
                boolean zB2 = AbstractC2894ag3.b(str, str2);
                boolean zContains = ((Set) c4425gP2.V.getValue()).contains(str2);
                C1591Ph1 c1591Ph1 = new C1591Ph1(yo2, c4961iP2, interfaceC6123mk2, interfaceC6123mk1, 22);
                c7639sQ.b0(1196014044);
                InterfaceC0555Fi0 interfaceC0555Fi0 = c4425gP2.R;
                boolean zG = c7639sQ.g(interfaceC0555Fi0) | c7639sQ.g(yo2);
                Object objQ = c7639sQ.Q();
                if (zG || objQ == C6300nQ.a) {
                    objQ = new C0761Hh2((C3945ed) interfaceC0555Fi0, yo2, interfaceC6123mk1, i);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(z);
                C2527Yh1 c2527Yh2 = c2527Yh1;
                Ff3.e(yo2, zB, zB2, c4425gP2.Q, zContains, c1591Ph1, (InterfaceC0035Ai0) objQ, c7639sQ, 0);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, AbstractC7156qc1.b));
                z = z;
                c2527Yh1 = c2527Yh2;
                i = 16;
                c4425gP2 = this;
            }
            boolean z2 = z;
            c7639sQ.r(z2);
            if (AbstractC4157fP2.a[((EnumC4104fC1) AbstractC6494o8.s(c2527Yh1, AbstractC7156qc1.a, c7639sQ, interfaceC6123mk1)).ordinal()] == 1) {
                strG = AbstractC7896tN0.g(c7639sQ, 1196021560, R.string.settings_core_voicepick_venom_note, c7639sQ, z2);
            } else {
                c7639sQ.b0(1196024350);
                List list2 = AbstractC4640hC1.a;
                String strJ = AbstractC5952m63.j(R.string.settings_core_voicepick_applies_next, new Object[]{AbstractC4640hC1.a((EnumC4104fC1) interfaceC6123mk1.getValue()).b}, c7639sQ);
                c7639sQ.r(z2);
                strG = strJ;
            }
            AbstractC2904ai3.a(strG, null, null, c7639sQ, 0, 6);
        }
        return UG2.a;
    }
}
