package defpackage;

import org.json.JSONObject;

/* JADX INFO: renamed from: rB0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7312rB0 extends AbstractC4710hU {
    public JSONObject R;
    public /* synthetic */ Object S;
    public final /* synthetic */ BB0 T;
    public int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7312rB0(BB0 bb0, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.T = bb0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.S = obj;
        this.U |= Integer.MIN_VALUE;
        return this.T.i(null, null, this);
    }
}
