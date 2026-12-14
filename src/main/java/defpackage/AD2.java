package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class AD2 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ InterfaceC6123mk1 P;
    public final /* synthetic */ FD2 Q;
    public final /* synthetic */ Context R;
    public final /* synthetic */ InterfaceC6123mk1 S;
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
    public final /* synthetic */ C8322uy1 d0;
    public final /* synthetic */ C8322uy1 e0;
    public final /* synthetic */ InterfaceC6123mk1 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AD2(InterfaceC6123mk1 interfaceC6123mk1, FD2 fd2, Context context, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, InterfaceC6123mk1 interfaceC6123mk9, InterfaceC6123mk1 interfaceC6123mk10, InterfaceC6123mk1 interfaceC6123mk11, InterfaceC6123mk1 interfaceC6123mk12, C8322uy1 c8322uy1, C8322uy1 c8322uy2, InterfaceC6123mk1 interfaceC6123mk13) {
        super(3);
        this.P = interfaceC6123mk1;
        this.Q = fd2;
        this.R = context;
        this.S = interfaceC6123mk2;
        this.T = interfaceC6123mk3;
        this.U = interfaceC6123mk4;
        this.V = interfaceC6123mk5;
        this.W = interfaceC6123mk6;
        this.X = interfaceC6123mk7;
        this.Y = interfaceC6123mk8;
        this.Z = interfaceC6123mk9;
        this.a0 = interfaceC6123mk10;
        this.b0 = interfaceC6123mk11;
        this.c0 = interfaceC6123mk12;
        this.d0 = c8322uy1;
        this.e0 = c8322uy2;
        this.f0 = interfaceC6123mk13;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            String strI = AbstractC5952m63.i(R.string.settings_safety_touchguard_intro, c7639sQ);
            ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
            C4506gi.a.a();
            DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
            String strH = AbstractC7896tN0.h(C2527Yh1.b, 12, c7639sQ, R.string.settings_safety_touchguard_enable_label, c7639sQ);
            String strI2 = AbstractC5952m63.i(R.string.settings_safety_touchguard_enable_sub, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1 = this.P;
            AbstractC2904ai3.k(strH, ((Boolean) interfaceC6123mk1.getValue()).booleanValue(), new C9466zD2(this.Q, this.R, this.P, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, 0), strI2, null, false, "touch_guard.enable", c7639sQ, 1572864, 48);
            if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                AbstractC2904ai3.f(null, c7639sQ, 0);
                InterfaceC6123mk1 interfaceC6123mk2 = this.S;
                AbstractC2904ai3.k(AbstractC5952m63.i(((Boolean) interfaceC6123mk2.getValue()).booleanValue() ? R.string.settings_safety_touchguard_armed_label : R.string.settings_safety_touchguard_arm_label, c7639sQ), ((Boolean) interfaceC6123mk2.getValue()).booleanValue(), new C9466zD2(this.Q, this.R, this.S, this.P, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, 1), AbstractC5952m63.j(R.string.settings_safety_touchguard_arm_sub, new Object[]{"12"}, c7639sQ), null, false, "touch_guard.arm", c7639sQ, 1572864, 48);
            }
        }
        return UG2.a;
    }
}
