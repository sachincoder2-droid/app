package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: ng0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6371ng0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C6639og0 S;
    public int T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ C3426cg0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6371ng0(Context context, C3426cg0 c3426cg0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = c3426cg0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6371ng0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6371ng0(this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C6639og0 c6639og0;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            C6639og0 c6639og1 = C6639og0.a;
            this.S = c6639og1;
            this.T = 1;
            Object objA = C6639og0.a(this.U, this.V, this);
            if (objA == xu) {
                return xu;
            }
            c6639og0 = c6639og1;
            obj = objA;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6639og0 = this.S;
            Gg3.i(obj);
        }
        C6639og0 c6639og2 = C6639og0.a;
        c6639og0.getClass();
        C6639og0.b((InterfaceC5835lg0) obj);
        return UG2.a;
    }
}
