package defpackage;

/* JADX INFO: renamed from: nR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6304nR extends AbstractC4710hU {
    public /* synthetic */ Object R;
    public final /* synthetic */ C8179uR S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6304nR(C8179uR c8179uR, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.S = c8179uR;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        Object objC = this.S.c(null, this);
        return objC == XU.O ? objC : new OU1(objC);
    }
}
