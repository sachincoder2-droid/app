package defpackage;

/* JADX INFO: renamed from: pg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6906pg extends AbstractC4710hU {
    public Object R;
    public String S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C7709sg U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6906pg(C7709sg c7709sg, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.U = c7709sg;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        Object objF = this.U.f(this);
        return objF == XU.O ? objF : new OU1(objF);
    }
}
