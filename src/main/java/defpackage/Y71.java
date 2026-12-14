package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class Y71 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public AtomicReference S;
    public int T;
    public final /* synthetic */ AtomicReference U;
    public final /* synthetic */ MayaForegroundService V;
    public final /* synthetic */ QQ0 W;
    public final /* synthetic */ QR2 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y71(AtomicReference atomicReference, MayaForegroundService mayaForegroundService, QQ0 qq0, QR2 qr2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = atomicReference;
        this.V = mayaForegroundService;
        this.W = qq0;
        this.X = qr2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((Y71) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new Y71(this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        AtomicReference atomicReference;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            AtomicReference atomicReference2 = this.U;
            this.S = atomicReference2;
            this.T = 1;
            Object objL = MayaForegroundService.l(this.V, this.W, this.X, this);
            if (objL == xu) {
                return xu;
            }
            atomicReference = atomicReference2;
            obj = objL;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            atomicReference = this.S;
            Gg3.i(obj);
        }
        atomicReference.set(obj);
        return UG2.a;
    }
}
