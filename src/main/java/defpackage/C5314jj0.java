package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: jj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5314jj0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C5582kj0 S;
    public int T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5314jj0(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5314jj0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5314jj0(this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C5582kj0 c5582kj0;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            C5582kj0 c5582kj1 = C5582kj0.a;
            this.S = c5582kj1;
            this.T = 1;
            Object objA = C5582kj0.a(this.U, this);
            if (objA == xu) {
                return xu;
            }
            c5582kj0 = c5582kj1;
            obj = objA;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5582kj0 = this.S;
            Gg3.i(obj);
        }
        C5582kj0 c5582kj2 = C5582kj0.a;
        c5582kj0.getClass();
        C5582kj0.c((InterfaceC4780hj0) obj);
        return UG2.a;
    }
}
