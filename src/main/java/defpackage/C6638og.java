package defpackage;

/* JADX INFO: renamed from: og, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6638og extends AbstractC4710hU {
    public String R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C7709sg T;
    public int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6638og(C7709sg c7709sg, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.T = c7709sg;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.S = obj;
        this.U |= Integer.MIN_VALUE;
        Object objE = this.T.e(null, this);
        return objE == XU.O ? objE : new OU1(objE);
    }
}
