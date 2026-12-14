package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class KP1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ MayaAccessibilityService Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ ZP1 S;
    public final /* synthetic */ C8977xP1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KP1(MayaAccessibilityService mayaAccessibilityService, String str, C8977xP1 c8977xP1, ZP1 zp1) {
        super(0);
        this.Q = mayaAccessibilityService;
        this.R = str;
        this.T = c8977xP1;
        this.S = zp1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        Object next;
        switch (this.P) {
            case 0:
                MayaAccessibilityService mayaAccessibilityService = this.Q;
                String strK = mayaAccessibilityService.k();
                String str = this.R;
                if (AbstractC2894ag3.b(strK, str)) {
                    return ZP1.j;
                }
                this.T.getClass();
                Iterator it = mayaAccessibilityService.z("Reels").iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        C8208uY0 c8208uY0 = (C8208uY0) next;
                        if (mayaAccessibilityService.y(c8208uY0.a)) {
                            this.S.getClass();
                            AccessibilityNodeInfo accessibilityNodeInfo = c8208uY0.a;
                            if (ZP1.n(accessibilityNodeInfo, "Reels")) {
                                CharSequence packageName = accessibilityNodeInfo.getPackageName();
                                if (!AbstractC2894ag3.b(packageName != null ? packageName.toString() : null, str)) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        next = null;
                    }
                }
                C8208uY0 c8208uY1 = (C8208uY0) next;
                if (c8208uY1 != null) {
                    return c8208uY1.a;
                }
                return null;
            default:
                MayaAccessibilityService mayaAccessibilityService2 = this.Q;
                if (AbstractC2894ag3.b(mayaAccessibilityService2.k(), this.R)) {
                    C8977xP1 c8977xP1 = this.T;
                    String str2 = c8977xP1.b;
                    this.S.getClass();
                    if (ZP1.i(mayaAccessibilityService2, c8977xP1, str2, c8977xP1.c) != null || ZP1.p(mayaAccessibilityService2, c8977xP1)) {
                        return Boolean.TRUE;
                    }
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KP1(MayaAccessibilityService mayaAccessibilityService, String str, ZP1 zp1, C8977xP1 c8977xP1) {
        super(0);
        this.Q = mayaAccessibilityService;
        this.R = str;
        this.S = zp1;
        this.T = c8977xP1;
    }
}
