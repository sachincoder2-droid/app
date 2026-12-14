package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;

/* JADX INFO: loaded from: classes.dex */
public final class KY0 extends AbstractC4710hU {
    public MayaAccessibilityService R;
    public AccessibilityNodeInfo S;
    public String T;
    public EnumC7067qG2 U;
    public StringBuilder V;
    public int W;
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ MayaAccessibilityService Z;
    public int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KY0(MayaAccessibilityService mayaAccessibilityService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Z = mayaAccessibilityService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.Y = obj;
        this.a0 |= Integer.MIN_VALUE;
        return this.Z.a0(null, null, null, this);
    }
}
