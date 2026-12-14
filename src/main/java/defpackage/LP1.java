package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class LP1 extends AbstractC4710hU {
    public /* synthetic */ Object R;
    public final /* synthetic */ ZP1 S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LP1(ZP1 zp1, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.S = zp1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        return this.S.c(null, null, this);
    }
}
