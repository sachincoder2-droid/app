package defpackage;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class BL extends AbstractC4710hU {
    public Object R;
    public JSONObject S;
    public /* synthetic */ Object T;
    public final /* synthetic */ ML U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BL(ML ml, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.U = ml;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        return this.U.u(null, this);
    }
}
