package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: renamed from: Ih, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0862Ih extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0862Ih(boolean z, int i) {
        super(3);
        this.P = i;
        this.Q = z;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        UG2 ug2 = UG2.a;
        boolean z = this.Q;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    DA2.b(AbstractC5952m63.i(z ? R.string.settings_safety_applock_ear_fetching : R.string.settings_safety_applock_ear_fetch, c7639sQ), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131070);
                }
                return ug2;
            case 1:
                long j = ((C5772lS) obj3).a;
                float fI = C5772lS.i(j);
                float f = AbstractC0039Aj0.a;
                AbstractC4380gE1 abstractC4380gE1B = ((InterfaceC2299Wc1) obj2).b(C5772lS.b(j, 0, AbstractC7404rY0.l(fI * 0.76f), 0, 0, 12));
                return ((InterfaceC3145bd1) obj).q(C5772lS.i(j), abstractC4380gE1B.P, R50.O, new C7421rc(abstractC4380gE1B, z, j));
            case 2:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else if (z) {
                    c7639sQ2.b0(-849168002);
                    long j2 = C8427vM.d;
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    AbstractC3341cM1.a(d.l(c2527Yh1, 18), j2, 2, 0L, 0, c7639sQ2, 438, 24);
                    AbstractC4857i13.a(c7639sQ2, d.p(c2527Yh1, 10));
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_common_searching, c7639sQ2), null, j2, 0L, null, C1794Rg0.U, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ2, 196992, 0, 131034);
                    c7639sQ2.r(false);
                } else {
                    c7639sQ2.b0(-848821763);
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_home_scan, c7639sQ2), null, C8427vM.d, 0L, null, C1794Rg0.U, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ2, 196992, 0, 131034);
                    c7639sQ2.r(false);
                }
                return ug2;
            case 3:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else if (z) {
                    c7639sQ3.b0(1353141416);
                    AbstractC3760dw0.a(Yg3.b(), null, null, 0L, c7639sQ3, 48, 12);
                    DA2.b(AbstractC1329Mu.h("  ", AbstractC5952m63.i(R.string.settings_core_saved, c7639sQ3)), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ3, 0, 0, 131070);
                    c7639sQ3.r(false);
                } else {
                    c7639sQ3.b0(-1064724872);
                    DA2.b(AbstractC5952m63.i(R.string.settings_core_save, c7639sQ3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ3, 0, 0, 131070);
                    c7639sQ3.r(false);
                }
                return ug2;
            case 4:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    DA2.b(AbstractC5952m63.i(z ? R.string.settings_voice_common_testing : R.string.settings_voice_common_test, c7639sQ4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ4, 0, 0, 131070);
                }
                return ug2;
            case 5:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    DA2.b(z ? PU1.c(c7639sQ5, 1187659716, R.string.shell_common_checking, c7639sQ5, false) : PU1.c(c7639sQ5, 1187662021, R.string.shell_lic_update_check, c7639sQ5, false), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ5, 0, 0, 65534);
                }
                return ug2;
            default:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    String strI = AbstractC5952m63.i(z ? R.string.shell_yaad_delete_everything : R.string.shell_common_continue, c7639sQ6);
                    C4506gi.a.a();
                    DA2.b(strI, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ6, 0, 0, 131066);
                }
                return ug2;
        }
    }
}
