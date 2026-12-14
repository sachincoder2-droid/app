package defpackage;

/* JADX INFO: renamed from: ew2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4030ew2 extends AbstractC4710hU {
    public /* synthetic */ Object R;
    public final /* synthetic */ C4566gw2 S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4030ew2(C4566gw2 c4566gw2, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.S = c4566gw2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        Object objA = this.S.a(null, this);
        return objA == XU.O ? objA : new OU1(objA);
    }
}
