package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.List;

/* JADX INFO: renamed from: ri2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7454ri2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C9062xi2 T;
    public final /* synthetic */ MayaAccessibilityService U;
    public final /* synthetic */ C3973ei2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7454ri2(C9062xi2 c9062xi2, MayaAccessibilityService mayaAccessibilityService, C3973ei2 c3973ei2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c9062xi2;
        this.U = mayaAccessibilityService;
        this.V = c3973ei2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7454ri2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7454ri2(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i != 0 && i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(obj);
        do {
            C3973ei2 c3973ei2 = this.V;
            List list = c3973ei2.e;
            this.T.getClass();
            AccessibilityNodeInfo accessibilityNodeInfoH = C9062xi2.h(this.U, c3973ei2, list);
            if (accessibilityNodeInfoH != null) {
                return accessibilityNodeInfoH;
            }
            this.S = 1;
        } while (R03.b(400L, this) != xu);
        return xu;
    }
}
