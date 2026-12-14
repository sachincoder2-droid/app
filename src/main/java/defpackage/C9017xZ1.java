package defpackage;

import org.json.JSONObject;

/* JADX INFO: renamed from: xZ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9017xZ1 extends AbstractC4710hU {
    public C9553zZ1 R;
    public JSONObject S;
    public String T;
    public /* synthetic */ Object U;
    public final /* synthetic */ C9553zZ1 V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9017xZ1(C9553zZ1 c9553zZ1, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = c9553zZ1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return C9553zZ1.d(this.V, null, this);
    }
}
