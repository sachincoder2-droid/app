package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: nD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6248nD extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC0555Fi0 U;
    public final /* synthetic */ C6516oD V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6248nD(InterfaceC0555Fi0 interfaceC0555Fi0, C6516oD c6516oD, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = interfaceC0555Fi0;
        this.V = c6516oD;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C6248nD) r((InterfaceC4174fU) obj2, (InterfaceC8401vF1) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6248nD c6248nD = new C6248nD(this.U, this.V, interfaceC4174fU);
        c6248nD.T = obj;
        return c6248nD;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C5980mD c5980mD = new C5980mD((InterfaceC8401vF1) this.T, new AtomicReference(null), this.V);
            this.S = 1;
            if (this.U.j(c5980mD, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        throw new C6288nN();
    }
}
