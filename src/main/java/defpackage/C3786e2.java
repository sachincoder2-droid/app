package defpackage;

/* JADX INFO: renamed from: e2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3786e2 extends AbstractC4710hU {
    public /* synthetic */ Object R;
    public final /* synthetic */ C5124j2 S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3786e2(C5124j2 c5124j2, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.S = c5124j2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        Object objP = this.S.p(null, null, null, this);
        return objP == XU.O ? objP : new OU1(objP);
    }
}
