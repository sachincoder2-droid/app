package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class JN2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ CG2 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ C2628Zg2 Y;
    public final /* synthetic */ C2628Zg2 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;
    public final /* synthetic */ InterfaceC6123mk1 e0;
    public final /* synthetic */ InterfaceC6123mk1 f0;
    public final /* synthetic */ InterfaceC6123mk1 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JN2(CG2 cg2, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, C2628Zg2 c2628Zg2, C2628Zg2 c2628Zg3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, InterfaceC6123mk1 interfaceC6123mk9, InterfaceC6123mk1 interfaceC6123mk10, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = cg2;
        this.U = context;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = interfaceC6123mk3;
        this.Y = c2628Zg2;
        this.Z = c2628Zg3;
        this.a0 = interfaceC6123mk4;
        this.b0 = interfaceC6123mk5;
        this.c0 = interfaceC6123mk6;
        this.d0 = interfaceC6123mk7;
        this.e0 = interfaceC6123mk8;
        this.f0 = interfaceC6123mk9;
        this.g0 = interfaceC6123mk10;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((JN2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new JN2(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            IN2 in2 = new IN2(this.U, null);
            this.S = 1;
            obj = AbstractC5030if3.h(executorC8203uX, in2, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        Object obj2 = ((OU1) obj).O;
        boolean z = obj2 instanceof NU1;
        this.V.setValue(Boolean.valueOf(AbstractC2894ag3.b(z ? null : obj2, Boolean.FALSE)));
        if (z) {
            this.W.setValue(this.T.a(new Object[0], R.string.settings_voice_guardian_load_failed));
        }
        this.X.setValue(Boolean.TRUE);
        Bf3.m(this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0);
        return UG2.a;
    }
}
