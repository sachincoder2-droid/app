package defpackage;

/* JADX INFO: renamed from: g2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4322g2 extends AbstractC4710hU {
    public /* synthetic */ Object R;
    public final /* synthetic */ C5124j2 S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4322g2(C5124j2 c5124j2, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.S = c5124j2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        Object objR = this.S.r(null, null, null, this);
        return objR == XU.O ? objR : new OU1(objR);
    }
}
