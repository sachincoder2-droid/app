package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class V1 extends AbstractC4710hU {
    public /* synthetic */ Object R;
    public final /* synthetic */ C5124j2 S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V1(C5124j2 c5124j2, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.S = c5124j2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        Object objJ = this.S.j(null, this);
        return objJ == XU.O ? objJ : new OU1(objJ);
    }
}
