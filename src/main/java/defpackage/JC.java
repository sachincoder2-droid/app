package defpackage;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class JC extends AbstractC4710hU {
    public PC R;
    public String S;
    public JSONObject T;
    public /* synthetic */ Object U;
    public final /* synthetic */ PC V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JC(PC pc, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = pc;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return this.V.b(null, null, this);
    }
}
