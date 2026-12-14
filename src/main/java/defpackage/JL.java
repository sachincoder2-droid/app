package defpackage;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class JL extends AbstractC4710hU {
    public ML R;
    public JSONObject S;
    public String T;
    public /* synthetic */ Object U;
    public final /* synthetic */ ML V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JL(ML ml, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = ml;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return this.V.z(null, this);
    }
}
