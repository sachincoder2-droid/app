package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.ArrayList;

/* JADX INFO: renamed from: nZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6336nZ extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ MayaAccessibilityService Q;
    public final /* synthetic */ String R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6336nZ(MayaAccessibilityService mayaAccessibilityService, String str, int i) {
        super(0);
        this.P = i;
        this.Q = mayaAccessibilityService;
        this.R = str;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                ArrayList arrayListZ = this.Q.z(this.R);
                if (arrayListZ.isEmpty()) {
                    return null;
                }
                return arrayListZ;
            case 1:
                if (AbstractC2894ag3.b(this.Q.k(), this.R)) {
                    return Boolean.TRUE;
                }
                return null;
            default:
                String str = this.R;
                MayaAccessibilityService mayaAccessibilityService = this.Q;
                return (AccessibilityNodeInfo) AbstractC6552oM.K(mayaAccessibilityService.i(new C7407rZ(mayaAccessibilityService, str)));
        }
    }
}
