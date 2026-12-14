package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: b5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2999b5 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ C3724dn V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2999b5(C3724dn c3724dn, InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, Context context) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = c3724dn;
        this.W = interfaceC6123mk1;
        this.X = interfaceC6123mk2;
        this.Y = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2999b5) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2999b5(this.V, interfaceC4174fU, this.W, this.X, this.Y, this.U);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            C3208br2 c3208br2 = C0054An.a;
            InterfaceC6123mk1 interfaceC6123mk2 = this.W;
            C7540s3 c7540s3 = new C7540s3(interfaceC6123mk2, 3);
            this.S = interfaceC6123mk2;
            this.T = 1;
            obj = AbstractC5030if3.h(AbstractC5651l00.b, new C9348yn(this.U, this.V, c7540s3, null), this);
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
        interfaceC6123mk1.setValue((InterfaceC9080xn) obj);
        this.X.setValue(null);
        InterfaceC6123mk1 interfaceC6123mk3 = this.Y;
        interfaceC6123mk3.setValue(Integer.valueOf(((Number) interfaceC6123mk3.getValue()).intValue() + 1));
        return UG2.a;
    }
}
