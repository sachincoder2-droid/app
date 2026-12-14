package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;

/* JADX INFO: renamed from: yY0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9280yY0 extends AbstractC4710hU {
    public MayaAccessibilityService R;
    public String S;
    public long T;
    public /* synthetic */ Object U;
    public final /* synthetic */ MayaAccessibilityService V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9280yY0(MayaAccessibilityService mayaAccessibilityService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = mayaAccessibilityService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
        return this.V.c(null, this);
    }
}
