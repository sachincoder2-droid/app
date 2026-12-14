package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: wD1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8661wD1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ String U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ String X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ C8322uy1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8661wD1(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, C8322uy1 c8322uy1, Context context, String str, String str2) {
        super(2, interfaceC4174fU);
        this.U = str;
        this.V = interfaceC6123mk1;
        this.W = context;
        this.X = str2;
        this.Y = interfaceC6123mk2;
        this.Z = interfaceC6123mk3;
        this.a0 = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8661wD1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1 = this.Z;
        C8322uy1 c8322uy1 = this.a0;
        String str = this.U;
        C8661wD1 c8661wD1 = new C8661wD1(interfaceC4174fU, this.V, this.Y, interfaceC6123mk1, c8322uy1, this.W, str, this.X);
        c8661wD1.T = obj;
        return c8661wD1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            String str = this.U;
            if (str == null) {
                this.V.setValue(Q50.O);
                return ug2;
            }
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C8393vD1 c8393vD1 = new C8393vD1(null, this.Y, this.Z, this.V, this.a0, this.W, str, this.X);
            this.S = 1;
            if (AbstractC5030if3.h(executorC8203uX, c8393vD1, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return ug2;
    }
}
