package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class A90 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ BU0 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ C7843tA W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A90(BU0 bu0, InterfaceC6123mk1 interfaceC6123mk1, Context context, C7843tA c7843tA, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = bu0;
        this.U = interfaceC6123mk1;
        this.V = context;
        this.W = c7843tA;
        this.X = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((A90) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new A90(this.T, this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            AbstractC6500o90.a.i(null);
            int i2 = M90.b;
            if (!((Boolean) this.U.getValue()).booleanValue()) {
                this.T.f("android.permission.CAMERA");
            }
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C9447z90 c9447z90 = new C9447z90(this.V, this.W, null);
            this.S = 1;
            if (AbstractC5030if3.h(executorC8203uX, c9447z90, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        int i3 = M90.b;
        this.X.setValue(Boolean.TRUE);
        return UG2.a;
    }
}
