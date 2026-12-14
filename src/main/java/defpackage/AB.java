package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class AB extends AbstractC4710hU {
    public HB R;
    public Object S;
    public boolean T;
    public /* synthetic */ Object U;
    public final /* synthetic */ HB V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AB(HB hb, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = hb;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return this.V.h(null, false, false, this);
    }
}
