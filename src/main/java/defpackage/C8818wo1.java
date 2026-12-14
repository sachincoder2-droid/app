package defpackage;

import org.json.JSONObject;

/* JADX INFO: renamed from: wo1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8818wo1 extends AbstractC4710hU {
    public C9354yo1 R;
    public JSONObject S;
    public JSONObject T;
    public long U;
    public /* synthetic */ Object V;
    public final /* synthetic */ C9354yo1 W;
    public int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8818wo1(C9354yo1 c9354yo1, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.W = c9354yo1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.V = obj;
        this.X |= Integer.MIN_VALUE;
        return C9354yo1.a(this.W, this);
    }
}
