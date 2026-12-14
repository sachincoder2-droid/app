package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: renamed from: Kr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1110Kr extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1110Kr(boolean z, int i) {
        super(2);
        this.P = i;
        this.Q = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i;
        int i2;
        long j;
        long j2;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    if (this.Q) {
                        i = 1639406678;
                        i2 = R.string.toolsui_home_set_pw;
                    } else {
                        i = 1639408281;
                        i2 = R.string.toolsui_home_change_pw;
                    }
                    String strC = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                    C4506gi.a.a();
                    DA2.b(strC, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131066);
                }
                break;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else if (this.Q) {
                    C6986pz0 c6986pz0N = AbstractC6726p03.n();
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0N, null, null, C4506gi.c().k, c7639sQ2, 48, 4);
                }
                break;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    String strI = AbstractC5952m63.i(this.Q ? R.string.settings_safety_contacts_choose_many : R.string.settings_safety_contacts_choose_one, c7639sQ3);
                    C4506gi.a.a();
                    DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ3, 0, 0, 131066);
                }
                break;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    C6986pz0 c6986pz0B = AbstractC3974ei3.b();
                    String strI2 = AbstractC5952m63.i(R.string.settings_core_show_hide, c7639sQ4);
                    if (this.Q) {
                        C4506gi.a.a();
                        j = C4506gi.c().k;
                    } else {
                        C4506gi.a.a();
                        j = C4506gi.c().q;
                    }
                    AbstractC3760dw0.a(c6986pz0B, strI2, null, j, c7639sQ4, 0, 4);
                }
                break;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    if (this.Q) {
                        c7639sQ5.b0(-1866056546);
                        AbstractC4624h83.c(0, c7639sQ5);
                    } else {
                        c7639sQ5.b0(-1866055938);
                        AbstractC4624h83.f(0, c7639sQ5);
                    }
                    c7639sQ5.r(false);
                }
                break;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    if (this.Q) {
                        c7639sQ6.b0(-1866152994);
                        AbstractC4624h83.c(0, c7639sQ6);
                    } else {
                        c7639sQ6.b0(-1866152386);
                        AbstractC4624h83.f(0, c7639sQ6);
                    }
                    c7639sQ6.r(false);
                }
                break;
            case 6:
                C7639sQ c7639sQ7 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    if (this.Q) {
                        c7639sQ7.b0(-1866139394);
                        AbstractC4624h83.c(0, c7639sQ7);
                    } else {
                        c7639sQ7.b0(-1866138786);
                        AbstractC4624h83.f(0, c7639sQ7);
                    }
                    c7639sQ7.r(false);
                }
                break;
            case 7:
                C7639sQ c7639sQ8 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    if (this.Q) {
                        c7639sQ8.b0(-1866119234);
                        AbstractC4624h83.c(0, c7639sQ8);
                    } else {
                        c7639sQ8.b0(-1866118626);
                        AbstractC4624h83.f(0, c7639sQ8);
                    }
                    c7639sQ8.r(false);
                }
                break;
            case 8:
                C7639sQ c7639sQ9 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    if (this.Q) {
                        c7639sQ9.b0(-1866086978);
                        AbstractC4624h83.c(0, c7639sQ9);
                    } else {
                        c7639sQ9.b0(-1866086370);
                        AbstractC4624h83.f(0, c7639sQ9);
                    }
                    c7639sQ9.r(false);
                }
                break;
            case 9:
                C7639sQ c7639sQ10 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    if (this.Q) {
                        c7639sQ10.b0(1453804983);
                        AbstractC4624h83.c(0, c7639sQ10);
                    } else {
                        c7639sQ10.b0(1453805591);
                        AbstractC4624h83.f(0, c7639sQ10);
                    }
                    c7639sQ10.r(false);
                }
                break;
            case 10:
                C7639sQ c7639sQ11 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    C6986pz0 c6986pz0I0 = AbstractC6726p03.i0();
                    String strI3 = AbstractC5952m63.i(R.string.toolsui_sites_check_again, c7639sQ11);
                    if (this.Q) {
                        C4506gi.a.a();
                        j2 = C4506gi.c().q;
                    } else {
                        C4506gi.a.a();
                        j2 = C4506gi.c().p;
                    }
                    AbstractC3760dw0.a(c6986pz0I0, strI3, d.l(C2527Yh1.b, 16), j2, c7639sQ11, 384, 0);
                }
                break;
            default:
                C7639sQ c7639sQ12 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    DA2.b(AbstractC5952m63.i(this.Q ? R.string.shell_yaad_wipe_title_last : R.string.shell_yaad_wipe_title, c7639sQ12), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ12, 0, 0, 131070);
                }
                break;
        }
        return UG2.a;
    }
}
