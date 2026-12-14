package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class S5 extends AbstractC4710hU {
    public Object R;
    public String S;
    public MayaAccessibilityService T;
    public String U;
    public JSONObject V;
    public int W;
    public long X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ C2736a6 Z;
    public int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S5(C2736a6 c2736a6, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Z = c2736a6;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.Y = obj;
        this.a0 |= Integer.MIN_VALUE;
        return this.Z.q(null, this);
    }
}
