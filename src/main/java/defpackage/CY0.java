package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;

/* JADX INFO: loaded from: classes.dex */
public final class CY0 extends AbstractC4710hU {
    public MayaAccessibilityService R;
    public AccessibilityNodeInfo S;
    public String T;
    public int U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ MayaAccessibilityService X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CY0(MayaAccessibilityService mayaAccessibilityService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.X = mayaAccessibilityService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
        return this.X.t(null, null, this);
    }
}
