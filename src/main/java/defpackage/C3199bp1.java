package defpackage;

import org.json.JSONObject;

/* JADX INFO: renamed from: bp1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3199bp1 extends AbstractC4710hU {
    public C3466cp1 R;
    public JSONObject S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C3466cp1 U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3199bp1(C3466cp1 c3466cp1, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.U = c3466cp1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        return this.U.b(null, null, this);
    }
}
