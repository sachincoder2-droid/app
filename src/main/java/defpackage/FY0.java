package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;

/* JADX INFO: loaded from: classes.dex */
public final class FY0 extends AbstractC4710hU {
    public Object R;
    public Float S;
    public C9632zr T;
    public C9012xY0 U;
    public String V;
    public String W;
    public boolean X;
    public boolean Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ MayaAccessibilityService a0;
    public int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FY0(MayaAccessibilityService mayaAccessibilityService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.a0 = mayaAccessibilityService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.Z = obj;
        this.b0 |= Integer.MIN_VALUE;
        return this.a0.O(false, false, null, this);
    }
}
