package defpackage;

import org.json.JSONObject;

/* JADX INFO: renamed from: dp1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3733dp1 extends AbstractC4710hU {
    public C4269fp1 R;
    public String S;
    public JSONObject T;
    public /* synthetic */ Object U;
    public final /* synthetic */ C4269fp1 V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3733dp1(C4269fp1 c4269fp1, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = c4269fp1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return this.V.b(null, null, this);
    }
}
