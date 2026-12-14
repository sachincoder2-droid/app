package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Xa0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2394Xa0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ C8322uy1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2394Xa0(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C8322uy1 c8322uy1, Context context) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = interfaceC6123mk1;
        this.W = c8322uy1;
        this.X = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2394Xa0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8322uy1 c8322uy1 = this.W;
        return new C2394Xa0(interfaceC4174fU, this.V, this.X, c8322uy1, this.U);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        C8322uy1 c8322uy1;
        XU xu = XU.O;
        int i = this.T;
        Context context = this.U;
        if (i != 0) {
            if (i == 1) {
                interfaceC6123mk1 = this.S;
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c8322uy1 = (C8322uy1) this.S;
                Gg3.i(obj);
            }
            c8322uy1.i(((Number) obj).intValue());
            this.X.setValue(Boolean.TRUE);
            return UG2.a;
        }
        Gg3.i(obj);
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C2186Va0 c2186Va0 = new C2186Va0(context, null);
        InterfaceC6123mk1 interfaceC6123mk2 = this.V;
        this.S = interfaceC6123mk2;
        this.T = 1;
        obj = AbstractC5030if3.h(executorC8203uX, c2186Va0, this);
        if (obj == xu) {
            return xu;
        }
        interfaceC6123mk1 = interfaceC6123mk2;
        interfaceC6123mk1.setValue((EnumC3195bo1) obj);
        ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
        C2290Wa0 c2290Wa0 = new C2290Wa0(context, null);
        C8322uy1 c8322uy2 = this.W;
        this.S = c8322uy2;
        this.T = 2;
        obj = AbstractC5030if3.h(executorC8203uX2, c2290Wa0, this);
        if (obj == xu) {
            return xu;
        }
        c8322uy1 = c8322uy2;
        c8322uy1.i(((Number) obj).intValue());
        this.X.setValue(Boolean.TRUE);
        return UG2.a;
    }
}
