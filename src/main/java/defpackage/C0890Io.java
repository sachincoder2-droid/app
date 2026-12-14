package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Io, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0890Io extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0890Io(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, Context context) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = interfaceC6123mk1;
        this.V = interfaceC6123mk2;
        this.W = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0890Io) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0890Io(interfaceC4174fU, this.U, this.V, this.W, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C0786Ho c0786Ho = new C0786Ho(this.T, null);
            this.S = 1;
            obj = AbstractC5030if3.h(executorC8203uX, c0786Ho, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C7866tF2 c7866tF2 = (C7866tF2) obj;
        UG2 ug2 = UG2.a;
        if (c7866tF2 == null) {
            return ug2;
        }
        this.U.setValue(Integer.valueOf(((Number) c7866tF2.O).intValue()));
        this.V.setValue(Integer.valueOf(((Number) c7866tF2.P).intValue()));
        this.W.setValue(Integer.valueOf(((Number) c7866tF2.Q).intValue()));
        return ug2;
    }
}
