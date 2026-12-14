package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class N4 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC0035Ai0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N4(boolean z, XZ0 xz0, InterfaceC6123mk1 interfaceC6123mk1, Context context) {
        super(3);
        this.Q = z;
        this.T = xz0;
        this.R = interfaceC6123mk1;
        this.S = context;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC2904ai3.j(AbstractC3707di3.d(), AbstractC5952m63.i(R.string.settings_core_adv_wake_screen_title, c7639sQ), null, AbstractC5952m63.i(R.string.settings_core_adv_wake_screen_sub, c7639sQ), 0L, null, false, "screen_lock.wake_screen", ZF2.m(-1270692139, c7639sQ, new M4(0, this.R, this.S)), c7639sQ, 113246208, 116);
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 16));
                    C6986pz0 c6986pz0D = AbstractC3707di3.d();
                    String strI = AbstractC5952m63.i(R.string.settings_core_adv_unlock_title, c7639sQ);
                    if (this.Q) {
                        i = -1874565838;
                        i2 = R.string.settings_core_adv_unlock_on;
                    } else {
                        i = -1874563981;
                        i2 = R.string.settings_core_adv_unlock_off;
                    }
                    AbstractC2904ai3.h(c6986pz0D, strI, AbstractC7896tN0.g(c7639sQ, i, i2, c7639sQ, false), this.T, null, 0L, "page.lock_credentials", c7639sQ, 1572864);
                    AbstractC2904ai3.a(AbstractC7896tN0.h(c2527Yh1, 12, c7639sQ, R.string.settings_core_adv_password_note, c7639sQ), null, EnumC4567gx.O, c7639sQ, 384, 2);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 24));
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    InterfaceC6123mk1 interfaceC6123mk1 = this.R;
                    boolean z = this.Q;
                    boolean z2 = z || ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
                    c7639sQ2.b0(215141301);
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    if (!z && ((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                        AbstractC4624h83.j(AbstractC5952m63.i(R.string.shell_setup_battery_missing, c7639sQ2), EnumC4533go1.Q, null, c7639sQ2, 48);
                        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, 10));
                    }
                    c7639sQ2.r(false);
                    AbstractC4624h83.a(AbstractC5952m63.i(R.string.shell_setup_finish, c7639sQ2), new C8101u8(this.S, (C1591Ph1) this.T, 3), d.d(c2527Yh2, 1.0f), z2, false, AbstractC6726p03.n(), c7639sQ2, 384, 16);
                    if (!z2) {
                        DA2.b(AbstractC5952m63.i(R.string.shell_setup_finish_needs_battery, c7639sQ2), a.q(d.d(c2527Yh2, 1.0f), 0.0f, 6, 0.0f, 0.0f, 13), AbstractC7766st1.i, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, AbstractC7766st1.u, c7639sQ2, 432, 1572864, 65016);
                    }
                }
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N4(boolean z, InterfaceC6123mk1 interfaceC6123mk1, Context context, C1591Ph1 c1591Ph1) {
        super(3);
        this.Q = z;
        this.R = interfaceC6123mk1;
        this.S = context;
        this.T = c1591Ph1;
    }
}
