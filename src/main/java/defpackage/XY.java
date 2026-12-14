package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;

/* JADX INFO: loaded from: classes.dex */
public final class XY extends AbstractC4710hU {
    public C7675sZ R;
    public MayaAccessibilityService S;
    public int T;
    public boolean U;
    public /* synthetic */ Object V;
    public final /* synthetic */ C7675sZ W;
    public int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XY(C7675sZ c7675sZ, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.W = c7675sZ;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.V = obj;
        this.X |= Integer.MIN_VALUE;
        return this.W.f(null, 0, false, false, this);
    }
}
