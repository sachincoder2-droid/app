package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;

/* JADX INFO: loaded from: classes.dex */
public final class GY0 extends AbstractC4710hU {
    public /* synthetic */ Object R;
    public final /* synthetic */ MayaAccessibilityService S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GY0(MayaAccessibilityService mayaAccessibilityService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.S = mayaAccessibilityService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        return this.S.P(false, this);
    }
}
