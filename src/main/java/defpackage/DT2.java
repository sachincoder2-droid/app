package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;

/* JADX INFO: loaded from: classes.dex */
public final class DT2 extends AbstractC4710hU {
    public MayaAccessibilityService R;
    public /* synthetic */ Object S;
    public final /* synthetic */ ET2 T;
    public int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DT2(ET2 et2, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.T = et2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.S = obj;
        this.U |= Integer.MIN_VALUE;
        return this.T.g0(null, this);
    }
}
