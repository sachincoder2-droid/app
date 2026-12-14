package defpackage;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class WB2 extends AbstractC4710hU {
    public YB2 R;
    public String S;
    public JSONObject T;
    public /* synthetic */ Object U;
    public final /* synthetic */ YB2 V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WB2(YB2 yb2, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = yb2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return this.V.b(null, null, this);
    }
}
