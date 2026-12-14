package defpackage;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class NT0 extends AbstractC4710hU {
    public WT0 R;
    public String S;
    public JSONObject T;
    public /* synthetic */ Object U;
    public final /* synthetic */ WT0 V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NT0(WT0 wt0, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = wt0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return this.V.b(null, null, this);
    }
}
