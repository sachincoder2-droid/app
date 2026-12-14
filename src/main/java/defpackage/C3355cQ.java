package defpackage;

/* JADX INFO: renamed from: cQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3355cQ extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ ScrollCaptureCallbackC4426gQ T;
    public final /* synthetic */ Runnable U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3355cQ(ScrollCaptureCallbackC4426gQ scrollCaptureCallbackC4426gQ, Runnable runnable, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = scrollCaptureCallbackC4426gQ;
        this.U = runnable;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3355cQ) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3355cQ(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        ScrollCaptureCallbackC4426gQ scrollCaptureCallbackC4426gQ = this.T;
        if (i == 0) {
            Gg3.i(obj);
            C4280fs0 c4280fs0 = scrollCaptureCallbackC4426gQ.e;
            this.S = 1;
            Object objB = c4280fs0.b(0.0f - c4280fs0.b, this);
            if (objB != xu) {
                objB = ug2;
            }
            if (objB == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        M02 m02 = scrollCaptureCallbackC4426gQ.c;
        m02.a.setValue(Boolean.FALSE);
        this.U.run();
        return ug2;
    }
}
