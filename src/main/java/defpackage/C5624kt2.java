package defpackage;

import android.accessibilityservice.AccessibilityService;
import android.os.Handler;
import android.os.Looper;
import android.view.WindowManager;
import java.util.ArrayList;

/* JADX INFO: renamed from: kt2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5624kt2 {
    public final AccessibilityService a;
    public final Handler b = new Handler(Looper.getMainLooper());
    public final ArrayList c = new ArrayList();
    public C5356jt2 d;

    public C5624kt2(AccessibilityService accessibilityService) {
        this.a = accessibilityService;
    }

    public final void a() {
        C5356jt2 c5356jt2 = this.d;
        if (c5356jt2 == null) {
            return;
        }
        this.d = null;
        try {
            ((WindowManager) this.a.getSystemService("window")).removeView(c5356jt2);
        } catch (Throwable unused) {
        }
    }
}
