package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class A7 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ H7 T;
    public final /* synthetic */ F6 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A7(F6 f6, H7 h7, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = h7;
        this.U = f6;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((A7) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new A7(this.U, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        F6 f6 = this.U;
        H7 h7 = this.T;
        try {
            try {
                try {
                    if (i == 0) {
                        Gg3.i(obj);
                        this.S = 1;
                        h7.getClass();
                        Object objH = AbstractC8746wY2.h(new C8364v7(f6, h7, null), this);
                        if (objH != xu) {
                            objH = ug2;
                        }
                        if (objH == xu) {
                            return xu;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Gg3.i(obj);
                    }
                } catch (CancellationException e) {
                    throw e;
                }
            } catch (Throwable th) {
                InterfaceC0139Bi0 interfaceC0139Bi0 = h7.r;
                String simpleName = th.getClass().getSimpleName();
                String message = th.getMessage();
                interfaceC0139Bi0.k("AGENTIC turn crashed: " + simpleName + ": " + (message != null ? AbstractC5868ln2.p0(160, message) : null));
            }
            H7.t(h7, f6);
            return ug2;
        } catch (Throwable th2) {
            H7.t(h7, f6);
            throw th2;
        }
    }
}
