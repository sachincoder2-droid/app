package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class MC0 extends LU1 {
    public int P;
    public final /* synthetic */ InterfaceC0555Fi0 Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MC0(InterfaceC4174fU interfaceC4174fU, InterfaceC0555Fi0 interfaceC0555Fi0, Object obj) {
        super(interfaceC4174fU);
        this.Q = interfaceC0555Fi0;
        this.R = obj;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        int i = this.P;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.P = 2;
            Gg3.i(obj);
            return obj;
        }
        this.P = 1;
        Gg3.i(obj);
        InterfaceC0555Fi0 interfaceC0555Fi0 = this.Q;
        ZF2.d(2, interfaceC0555Fi0);
        return interfaceC0555Fi0.j(this.R, this);
    }
}
