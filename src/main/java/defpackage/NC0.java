package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class NC0 extends AbstractC4710hU {
    public int R;
    public final /* synthetic */ InterfaceC0555Fi0 S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NC0(InterfaceC4174fU interfaceC4174fU, PU pu, InterfaceC0555Fi0 interfaceC0555Fi0, Object obj) {
        super(interfaceC4174fU, pu);
        this.S = interfaceC0555Fi0;
        this.T = obj;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        int i = this.R;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.R = 2;
            Gg3.i(obj);
            return obj;
        }
        this.R = 1;
        Gg3.i(obj);
        InterfaceC0555Fi0 interfaceC0555Fi0 = this.S;
        ZF2.d(2, interfaceC0555Fi0);
        return interfaceC0555Fi0.j(this.T, this);
    }
}
