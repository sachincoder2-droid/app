package defpackage;

/* JADX INFO: renamed from: Py0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1658Py0 extends AbstractC4710hU {
    public /* synthetic */ Object R;
    public final /* synthetic */ C5646kz0 S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1658Py0(C5646kz0 c5646kz0, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.S = c5646kz0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        Object objT = this.S.t(null, null, this);
        return objT == XU.O ? objT : new OU1(objT);
    }
}
