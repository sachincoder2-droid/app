package defpackage;

import android.os.Build;
import com.getmaya.android.R;

/* JADX INFO: renamed from: Eh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0446Eh extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C5303jh Q;
    public final /* synthetic */ C8322uy1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0446Eh(C5303jh c5303jh, C8322uy1 c8322uy1, int i) {
        super(3);
        this.P = i;
        this.Q = c5303jh;
        this.R = c8322uy1;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C5303jh c5303jh = this.Q;
                    EnumC0627Ga0 enumC0627Ga0A = c5303jh.a();
                    C8322uy1 c8322uy1 = this.R;
                    if (c8322uy1.h() < 0) {
                        enumC0627Ga0A = null;
                    }
                    if (enumC0627Ga0A == null) {
                        enumC0627Ga0A = c5303jh.a();
                    }
                    AbstractC4207fb3.f(enumC0627Ga0A, new C9322yh(c5303jh, c8322uy1, 3), c7639sQ, 0);
                }
                break;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C5303jh c5303jh2 = this.Q;
                    EnumC0338Dg enumC0338DgB = c5303jh2.b();
                    C8322uy1 c8322uy2 = this.R;
                    if (c8322uy2.h() < 0) {
                        enumC0338DgB = null;
                    }
                    if (enumC0338DgB == null) {
                        enumC0338DgB = c5303jh2.b();
                    }
                    AbstractC4207fb3.j(enumC0338DgB, new C9322yh(c5303jh2, c8322uy2, 4), c7639sQ2, 0);
                }
                break;
            default:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    String strI = AbstractC5952m63.i(R.string.settings_safety_applock_shots, c7639sQ3);
                    String strI2 = AbstractC5952m63.i(R.string.settings_safety_applock_shots_sub, c7639sQ3);
                    C8322uy1 c8322uy3 = this.R;
                    int iH = c8322uy3.h();
                    C5303jh c5303jh3 = this.Q;
                    AbstractC2904ai3.k(strI, iH >= 0 && c5303jh3.a.getBoolean("shots_blocked", true), new C9322yh(c5303jh3, c8322uy3, 5), strI2, null, false, "app_lock.shots", c7639sQ3, 1572864, 48);
                    AbstractC2904ai3.f(null, c7639sQ3, 0);
                    AbstractC2904ai3.k(AbstractC5952m63.i(R.string.settings_safety_applock_hide, c7639sQ3), c8322uy3.h() >= 0 && c5303jh3.a.getBoolean("hide_content", true), new C9322yh(c5303jh3, c8322uy3, 6), AbstractC5952m63.i(R.string.settings_safety_applock_hide_sub, c7639sQ3), null, false, "app_lock.hide_content", c7639sQ3, 1572864, 48);
                    if (Build.VERSION.SDK_INT < 33) {
                        AbstractC2904ai3.a(AbstractC7896tN0.h(C2527Yh1.b, 10, c7639sQ3, R.string.settings_safety_applock_old_android_shots, c7639sQ3), null, EnumC4567gx.O, c7639sQ3, 384, 2);
                    }
                }
                break;
        }
        return UG2.a;
    }
}
