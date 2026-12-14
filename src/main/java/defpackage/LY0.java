package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;

/* JADX INFO: loaded from: classes.dex */
public final class LY0 extends AbstractC4710hU {
    public long R;
    public long S;
    public InterfaceC0035Ai0 T;
    public /* synthetic */ Object U;
    public final /* synthetic */ MayaAccessibilityService V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LY0(MayaAccessibilityService mayaAccessibilityService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = mayaAccessibilityService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return this.V.b0(0L, 0L, null, this);
    }
}
