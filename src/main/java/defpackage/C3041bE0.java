package defpackage;

/* JADX INFO: renamed from: bE0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3041bE0 extends C2181Uz {
    public final C5181jE0 W;

    public C3041bE0(InterfaceC4174fU interfaceC4174fU, C5181jE0 c5181jE0) {
        super(1, interfaceC4174fU);
        this.W = c5181jE0;
    }

    @Override // defpackage.C2181Uz
    public final String C() {
        return "AwaitContinuation";
    }

    @Override // defpackage.C2181Uz
    public final Throwable s(C5181jE0 c5181jE0) {
        Throwable thB;
        Object objZ = this.W.Z();
        if (!(objZ instanceof C3576dE0) || (thB = ((C3576dE0) objZ).b()) == null) {
            return objZ instanceof C5752lN ? ((C5752lN) objZ).a : c5181jE0.V();
        }
        return thB;
    }
}
