package defpackage;

import org.json.JSONObject;

/* JADX INFO: renamed from: n30, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6202n30 extends AbstractC4710hU {
    public C7006q30 R;
    public String S;
    public JSONObject T;
    public /* synthetic */ Object U;
    public final /* synthetic */ C7006q30 V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6202n30(C7006q30 c7006q30, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = c7006q30;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return this.V.b(null, null, this);
    }
}
