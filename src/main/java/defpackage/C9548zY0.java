package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;

/* JADX INFO: renamed from: zY0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9548zY0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ MayaAccessibilityService P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ long S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9548zY0(MayaAccessibilityService mayaAccessibilityService, int i, int i2, long j) {
        super(1);
        this.P = mayaAccessibilityService;
        this.Q = i;
        this.R = i2;
        this.S = j;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        boolean z;
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
        MayaAccessibilityService mayaAccessibilityService = this.P;
        mayaAccessibilityService.getClass();
        C9632zr c9632zrE = MayaAccessibilityService.e(accessibilityNodeInfo);
        if (c9632zrE == null || !c9632zrE.b(this.Q, this.R)) {
            z = false;
        } else {
            if (c9632zrE.c() >= this.S / ((long) 2) || !mayaAccessibilityService.y(accessibilityNodeInfo)) {
                z = false;
            } else {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }
}
