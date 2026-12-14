package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class PC1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ MayaAccessibilityService Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PC1(MayaAccessibilityService mayaAccessibilityService, int i, int i2) {
        super(0);
        this.P = i2;
        this.Q = mayaAccessibilityService;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                List listR = C3038bD1.r(this.Q, this.R);
                if (!listR.isEmpty()) {
                    return listR;
                }
                return null;
            default:
                List listR2 = C3038bD1.r(this.Q, this.R);
                if (!listR2.isEmpty()) {
                    return listR2;
                }
                return null;
        }
    }
}
