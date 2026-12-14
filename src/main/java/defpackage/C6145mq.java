package defpackage;

/* JADX INFO: renamed from: mq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6145mq extends AbstractC4710hU {
    public /* synthetic */ Object R;
    public final /* synthetic */ C8824wq S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6145mq(C8824wq c8824wq, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.S = c8824wq;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        return this.S.f(null, null, this);
    }
}
