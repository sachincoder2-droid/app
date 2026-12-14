package defpackage;

import org.json.JSONObject;

/* JADX INFO: renamed from: lR1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5770lR1 extends AbstractC4710hU {
    public NR1 R;
    public JSONObject S;
    public String T;
    public /* synthetic */ Object U;
    public final /* synthetic */ NR1 V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5770lR1(NR1 nr1, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = nr1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return NR1.b(this.V, null, this);
    }
}
