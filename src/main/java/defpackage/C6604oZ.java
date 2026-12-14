package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;

/* JADX INFO: renamed from: oZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6604oZ extends AbstractC4710hU {
    public C7675sZ R;
    public MayaAccessibilityService S;
    public String T;
    public C2493Xz U;
    public AccessibilityNodeInfo V;
    public /* synthetic */ Object W;
    public final /* synthetic */ C7675sZ X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6604oZ(C7675sZ c7675sZ, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.X = c7675sZ;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.w(null, null, this);
    }
}
