package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: renamed from: th, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7982th extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C8322uy1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7982th(int i, C8322uy1 c8322uy1) {
        super(3);
        this.P = i;
        this.Q = c8322uy1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String strC;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    DA2.b(AbstractC5952m63.i(this.Q.h() > 1 ? R.string.settings_safety_applock_back : R.string.settings_safety_common_cancel, c7639sQ), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131070);
                }
                return UG2.a;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    String strJ = AbstractC5952m63.j(R.string.settings_voice_awareness_export, new Object[]{String.valueOf(this.Q.h())}, c7639sQ2);
                    C4506gi.a.a();
                    DA2.b(strJ, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ2, 0, 0, 131066);
                }
                return UG2.a;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    C8322uy1 c8322uy1 = this.Q;
                    if (c8322uy1.h() > 0) {
                        c7639sQ3.b0(-1448837308);
                        strC = AbstractC5952m63.h(R.plurals.settings_safety_ffeat_gallery_scan, c8322uy1.h(), new Object[]{String.valueOf(c8322uy1.h())}, c7639sQ3);
                        c7639sQ3.r(false);
                    } else {
                        strC = PU1.c(c7639sQ3, -1448833337, R.string.settings_safety_ffeat_gallery_all_checked, c7639sQ3, false);
                    }
                    DA2.b(strC, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ3, 0, 0, 131070);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    int iH = this.Q.h();
                    int i = 0;
                    int i2 = 0;
                    while (i2 < iH) {
                        C1309Mp c1309Mp = C8289uq0.Y;
                        C2527Yh1 c2527Yh1 = C2527Yh1.b;
                        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ4, 48);
                        int i3 = c7639sQ4.P;
                        AB1 ab1N = c7639sQ4.n();
                        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ4, c2527Yh1);
                        InterfaceC5228jQ.g.getClass();
                        C4643hD0 c4643hD0 = C4962iQ.b;
                        if (!(c7639sQ4.a instanceof InterfaceC5041ii)) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ4.f0();
                        if (c7639sQ4.O) {
                            c7639sQ4.m(c4643hD0);
                        } else {
                            c7639sQ4.o0();
                        }
                        Ve3.g(c7639sQ4, C4962iQ.f, c3118bX1B);
                        Ve3.g(c7639sQ4, C4962iQ.e, ab1N);
                        MP mp = C4962iQ.g;
                        if (c7639sQ4.O || !AbstractC2894ag3.b(c7639sQ4.Q(), Integer.valueOf(i3))) {
                            AbstractC6494o8.n(i3, c7639sQ4, i3, mp);
                        }
                        Ve3.g(c7639sQ4, C4962iQ.d, interfaceC3170bi1C);
                        AbstractC7956tb3.n(((C8427vM) AbstractC8779wf2.a.get(i2)).a, null, c7639sQ4, i);
                        AbstractC4857i13.a(c7639sQ4, d.p(c2527Yh1, 4));
                        DA2.b(D03.j(i2, c7639sQ4, i2 == 0 ? 1 : i), null, C0247Cj0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.M, c7639sQ4, 0, 1572864, 65530);
                        c7639sQ4.r(true);
                        i2++;
                        iH = iH;
                        i = i;
                    }
                }
                return UG2.a;
        }
    }
}
