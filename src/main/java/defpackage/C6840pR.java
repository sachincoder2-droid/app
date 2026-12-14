package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: pR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6840pR extends AbstractC4710hU {
    public C8179uR R;
    public Map S;
    public C8715wR T;
    public /* synthetic */ Object U;
    public final /* synthetic */ C8179uR V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6840pR(C8179uR c8179uR, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = c8179uR;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        Object objE = this.V.e(null, null, null, null, this);
        return objE == XU.O ? objE : new OU1(objE);
    }
}
