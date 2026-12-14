package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class VI extends AbstractC4710hU {
    public String R;
    public /* synthetic */ Object S;
    public final /* synthetic */ ZI T;
    public int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VI(ZI zi, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.T = zi;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.S = obj;
        this.U |= Integer.MIN_VALUE;
        return this.T.o(null, this);
    }
}
