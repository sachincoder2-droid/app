package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: sa0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7680sa0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ BU0 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ Context X;
    public final /* synthetic */ VQ0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7680sa0(BU0 bu0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context, VQ0 vq0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = bu0;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = context;
        this.Y = vq0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7680sa0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7680sa0(this.U, this.V, this.W, this.X, this.Y, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        XU xu = XU.O;
        int i = this.T;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            int i2 = AbstractC0419Ea0.b;
            boolean zBooleanValue = ((Boolean) this.V.getValue()).booleanValue();
            InterfaceC6123mk1 interfaceC6123mk2 = this.W;
            if (!zBooleanValue) {
                interfaceC6123mk2.setValue(EnumC8421vK1.Q);
                this.U.f("android.permission.CAMERA");
                return ug2;
            }
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C7412ra0 c7412ra0 = new C7412ra0(this.X, this.Y, null);
            this.S = interfaceC6123mk2;
            this.T = 1;
            obj = AbstractC5030if3.h(executorC8203uX, c7412ra0, this);
            if (obj == xu) {
                return xu;
            }
            interfaceC6123mk1 = interfaceC6123mk2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC6123mk1 = this.S;
            Gg3.i(obj);
        }
        int i3 = AbstractC0419Ea0.b;
        interfaceC6123mk1.setValue((EnumC8421vK1) obj);
        return ug2;
    }
}
