package defpackage;

import java.io.Serializable;

/* JADX INFO: renamed from: sR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7643sR extends AbstractC4710hU {
    public C8179uR R;
    public C8715wR S;
    public String T;
    public /* synthetic */ Object U;
    public final /* synthetic */ C8179uR V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7643sR(C8179uR c8179uR, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = c8179uR;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        Serializable serializableI = this.V.i(null, null, this);
        return serializableI == XU.O ? serializableI : new OU1(serializableI);
    }
}
