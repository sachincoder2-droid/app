package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Db2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0321Db2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ C7955tb2 V;
    public final /* synthetic */ C3671db2 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0321Db2(Context context, C7955tb2 c7955tb2, C3671db2 c3671db2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = c7955tb2;
        this.W = c3671db2;
        this.X = interfaceC6123mk1;
        this.Y = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0321Db2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0321Db2(this.U, this.V, this.W, this.X, this.Y, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            C2292Wa2 c2292Wa2 = C2292Wa2.a;
            C2175Ux1 c2175Ux1 = AbstractC1984Tb2.a;
            InterfaceC6123mk1 interfaceC6123mk2 = this.X;
            interfaceC6123mk2.setValue(c2292Wa2);
            String str = this.W.a;
            C1980Ta2 c1980Ta2 = (C1980Ta2) this.Y.getValue();
            String str2 = c1980Ta2 != null ? c1980Ta2.a : null;
            if (str2 == null) {
                str2 = "";
            }
            this.S = interfaceC6123mk2;
            this.T = 1;
            obj = AbstractC1984Tb2.j(this.U, this.V, str, str2, "", this);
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
        C2175Ux1 c2175Ux2 = AbstractC1984Tb2.a;
        interfaceC6123mk1.setValue((InterfaceC2604Za2) obj);
        return UG2.a;
    }
}
