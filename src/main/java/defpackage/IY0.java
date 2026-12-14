package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;

/* JADX INFO: loaded from: classes.dex */
public final class IY0 extends AbstractC4710hU {
    public MayaAccessibilityService R;
    public AccessibilityNodeInfo S;
    public String T;
    public String U;
    public long V;
    public boolean W;
    public /* synthetic */ Object X;
    public final /* synthetic */ MayaAccessibilityService Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IY0(MayaAccessibilityService mayaAccessibilityService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Y = mayaAccessibilityService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.U(null, 0L, this);
    }
}
