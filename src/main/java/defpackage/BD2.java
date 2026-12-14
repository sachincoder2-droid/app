package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class BD2 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ FD2 R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;
    public final /* synthetic */ C8322uy1 e0;
    public final /* synthetic */ C8322uy1 f0;
    public final /* synthetic */ InterfaceC6123mk1 g0;
    public final /* synthetic */ boolean h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BD2(InterfaceC6123mk1 interfaceC6123mk1, FD2 fd2, Context context, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, InterfaceC6123mk1 interfaceC6123mk9, InterfaceC6123mk1 interfaceC6123mk10, InterfaceC6123mk1 interfaceC6123mk11, InterfaceC6123mk1 interfaceC6123mk12, C8322uy1 c8322uy1, C8322uy1 c8322uy2, InterfaceC6123mk1 interfaceC6123mk13, boolean z) {
        super(3);
        this.Q = interfaceC6123mk1;
        this.R = fd2;
        this.S = context;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
        this.V = interfaceC6123mk4;
        this.W = interfaceC6123mk5;
        this.X = interfaceC6123mk6;
        this.Y = interfaceC6123mk7;
        this.Z = interfaceC6123mk8;
        this.a0 = interfaceC6123mk9;
        this.b0 = interfaceC6123mk10;
        this.c0 = interfaceC6123mk11;
        this.d0 = interfaceC6123mk12;
        this.e0 = c8322uy1;
        this.f0 = c8322uy2;
        this.g0 = interfaceC6123mk13;
        this.h0 = z;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String strJ;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    String strJ2 = AbstractC5952m63.j(R.string.settings_safety_touchguard_godmode_body, new Object[]{"7"}, c7639sQ);
                    ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                    C4506gi.a.a();
                    DA2.b(strJ2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 12));
                    if (this.h0) {
                        c7639sQ.b0(-1216766033);
                        String strI = AbstractC5952m63.i(R.string.settings_safety_touchguard_godmode_title, c7639sQ);
                        String strI2 = AbstractC5952m63.i(R.string.settings_safety_touchguard_godmode_toggle_sub, c7639sQ);
                        InterfaceC6123mk1 interfaceC6123mk1 = this.Q;
                        AbstractC2904ai3.k(strI, ((Boolean) interfaceC6123mk1.getValue()).booleanValue(), new C9466zD2(this.R, this.S, this.Q, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, 2), strI2, null, false, "touch_guard.god_mode", c7639sQ, 1572864, 48);
                        if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                            AbstractC2904ai3.a(AbstractC7896tN0.h(c2527Yh1, 10, c7639sQ, R.string.settings_safety_touchguard_godmode_override_warn, c7639sQ), null, EnumC4567gx.Q, c7639sQ, 384, 2);
                        }
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(-1217109513);
                        AbstractC2904ai3.a(AbstractC5952m63.i(R.string.settings_safety_touchguard_godmode_needs_voice, c7639sQ), null, EnumC4567gx.P, c7639sQ, 384, 2);
                        c7639sQ.r(false);
                    }
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC2904ai3.j(AbstractC6726p03.y0(), AbstractC5952m63.i(R.string.settings_safety_touchguard_title, c7639sQ2), null, AbstractC5952m63.i(R.string.settings_safety_touchguard_subtitle, c7639sQ2), 0L, null, false, "touch_guard.enable", ZF2.m(-959077214, c7639sQ2, new AD2(this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0)), c7639sQ2, 113246208, 116);
                    c7639sQ2.b0(-512026517);
                    boolean zBooleanValue = ((Boolean) this.Q.getValue()).booleanValue();
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    if (zBooleanValue) {
                        c7639sQ2.r(false);
                        float f = 20;
                        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, f));
                        C6986pz0 c6986pz0A = AbstractC7188qi3.a();
                        String strI3 = AbstractC5952m63.i(R.string.settings_safety_touchguard_godmode_title, c7639sQ2);
                        String strI4 = AbstractC5952m63.i(R.string.settings_safety_touchguard_godmode_subtitle, c7639sQ2);
                        C4506gi.a.a();
                        AbstractC2904ai3.j(c6986pz0A, strI3, null, strI4, C4506gi.c().o, null, false, "touch_guard.god_mode", ZF2.m(1034371673, c7639sQ2, new BD2(this.h0, this.U, this.R, this.S, this.Q, this.T, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0)), c7639sQ2, 113246208, 100);
                        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, f));
                        C6986pz0 c6986pz0A2 = Gh3.a();
                        String strI5 = AbstractC5952m63.i(R.string.settings_safety_touchguard_off_title, c7639sQ2);
                        String strI6 = AbstractC5952m63.i(R.string.settings_safety_touchguard_off_subtitle, c7639sQ2);
                        InterfaceC6123mk1 interfaceC6123mk2 = this.W;
                        boolean z = this.h0;
                        InterfaceC6123mk1 interfaceC6123mk3 = this.V;
                        FD2 fd2 = this.R;
                        AbstractC2904ai3.j(c6986pz0A2, strI5, null, strI6, 0L, null, false, "touch_guard.off", ZF2.m(1982861402, c7639sQ2, new C6484o6(z, interfaceC6123mk3, fd2, interfaceC6123mk2)), c7639sQ2, 113246208, 116);
                        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, f));
                        AbstractC2904ai3.j(AbstractC6726p03.A(), AbstractC5952m63.i(R.string.settings_safety_touchguard_touch_title, c7639sQ2), null, AbstractC5952m63.i(R.string.settings_safety_touchguard_touch_subtitle, c7639sQ2), 0L, null, false, "touch_guard.on_touch", ZF2.m(-1363616165, c7639sQ2, new C7530s1(this.f0, this.R, this.e0, this.X, this.a0, this.b0, this.Z)), c7639sQ2, 113246208, 116);
                        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, f));
                        AbstractC2904ai3.j(Jg3.f(), AbstractC5952m63.i(R.string.settings_safety_touchguard_detect_title, c7639sQ2), null, AbstractC5952m63.i(R.string.settings_safety_touchguard_detect_subtitle, c7639sQ2), 0L, null, false, "touch_guard.detect", ZF2.m(-415126436, c7639sQ2, new C8880x3(this.d0, fd2, this.c0, this.Y, 24)), c7639sQ2, 113246208, 116);
                        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, f));
                        C6986pz0 c6986pz0M = AbstractC6726p03.M();
                        String strI7 = AbstractC5952m63.i(R.string.settings_safety_touchguard_log_title, c7639sQ2);
                        InterfaceC6123mk1 interfaceC6123mk4 = this.g0;
                        if (((List) interfaceC6123mk4.getValue()).isEmpty()) {
                            strJ = PU1.c(c7639sQ2, 1317873010, R.string.settings_safety_touchguard_log_empty_subtitle, c7639sQ2, false);
                        } else {
                            c7639sQ2.b0(1317980704);
                            strJ = AbstractC5952m63.j(R.string.settings_safety_touchguard_log_count, new Object[]{String.valueOf(((List) interfaceC6123mk4.getValue()).size())}, c7639sQ2);
                            c7639sQ2.r(false);
                        }
                        AbstractC2904ai3.j(c6986pz0M, strI7, null, strJ, 0L, null, false, "touch_guard.log", ZF2.m(533363293, c7639sQ2, new C0858Ig((Object) interfaceC6123mk4, (Object) this.S, (Object) fd2, 26, false)), c7639sQ2, 113246208, 116);
                        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, 24));
                    } else {
                        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, 24));
                        c7639sQ2.r(false);
                    }
                }
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BD2(boolean z, InterfaceC6123mk1 interfaceC6123mk1, FD2 fd2, Context context, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, InterfaceC6123mk1 interfaceC6123mk9, InterfaceC6123mk1 interfaceC6123mk10, InterfaceC6123mk1 interfaceC6123mk11, InterfaceC6123mk1 interfaceC6123mk12, C8322uy1 c8322uy1, C8322uy1 c8322uy2, InterfaceC6123mk1 interfaceC6123mk13) {
        super(3);
        this.h0 = z;
        this.Q = interfaceC6123mk1;
        this.R = fd2;
        this.S = context;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
        this.V = interfaceC6123mk4;
        this.W = interfaceC6123mk5;
        this.X = interfaceC6123mk6;
        this.Y = interfaceC6123mk7;
        this.Z = interfaceC6123mk8;
        this.a0 = interfaceC6123mk9;
        this.b0 = interfaceC6123mk10;
        this.c0 = interfaceC6123mk11;
        this.d0 = interfaceC6123mk12;
        this.e0 = c8322uy1;
        this.f0 = c8322uy2;
        this.g0 = interfaceC6123mk13;
    }
}
