package defpackage;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: rR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7375rR extends AbstractC4710hU {
    public C8179uR R;
    public C8715wR S;
    public String T;
    public JSONObject U;
    public Map V;
    public long W;
    public /* synthetic */ Object X;
    public final /* synthetic */ C8179uR Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7375rR(C8179uR c8179uR, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Y = c8179uR;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        Object objG = this.Y.g(null, null, null, null, this);
        return objG == XU.O ? objG : new OU1(objG);
    }
}
