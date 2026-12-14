package defpackage;

/* JADX INFO: renamed from: St, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1949St extends AbstractC4710hU {
    public /* synthetic */ Object R;
    public final /* synthetic */ C2053Tt S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1949St(C2053Tt c2053Tt, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.S = c2053Tt;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        Object objF = this.S.F(null, 0, 0L, this);
        return objF == XU.O ? objF : new LD(objF);
    }
}
