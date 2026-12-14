package defpackage;

import org.json.JSONObject;

/* JADX INFO: renamed from: i62, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4881i62 extends AbstractC4710hU {
    public S72 R;
    public JSONObject S;
    public /* synthetic */ Object T;
    public final /* synthetic */ S72 U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4881i62(S72 s72, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.U = s72;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        return this.U.b(null, this);
    }
}
