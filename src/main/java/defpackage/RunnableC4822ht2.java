package defpackage;

import android.accessibilityservice.AccessibilityService;
import android.app.KeyguardManager;
import android.graphics.Point;
import android.os.Build;
import android.os.SystemClock;
import android.view.WindowManager;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: renamed from: ht2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC4822ht2 implements Runnable {
    public final /* synthetic */ C5624kt2 O;
    public final /* synthetic */ float P;
    public final /* synthetic */ float Q;

    public /* synthetic */ RunnableC4822ht2(C5624kt2 c5624kt2, float f, float f2) {
        this.O = c5624kt2;
        this.P = f;
        this.Q = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object nu1;
        Object nu2;
        C5624kt2 c5624kt2 = this.O;
        AccessibilityService accessibilityService = c5624kt2.a;
        try {
            nu1 = Boolean.valueOf(((KeyguardManager) accessibilityService.getSystemService("keyguard")).isKeyguardLocked());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.TRUE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        if (((Boolean) nu1).booleanValue()) {
            return;
        }
        ArrayList arrayList = c5624kt2.c;
        arrayList.add(new C5088it2(this.P, this.Q, SystemClock.uptimeMillis()));
        while (arrayList.size() > 4) {
            arrayList.remove(0);
        }
        C5356jt2 c5356jt2 = c5624kt2.d;
        if (c5356jt2 == null) {
            try {
                WindowManager windowManager = (WindowManager) accessibilityService.getSystemService("window");
                Point pointB = Cf3.b(accessibilityService);
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(pointB.x, pointB.y, 2032, 792, -3);
                layoutParams.gravity = 8388659;
                layoutParams.x = 0;
                layoutParams.y = 0;
                layoutParams.setTitle("maya-tap-marker");
                int i = Build.VERSION.SDK_INT;
                if (i >= 28) {
                    layoutParams.layoutInDisplayCutoutMode = 1;
                }
                if (i >= 30) {
                    layoutParams.setFitInsetsTypes(0);
                }
                C5356jt2 c5356jt3 = new C5356jt2(c5624kt2, accessibilityService);
                windowManager.addView(c5356jt3, layoutParams);
                c5624kt2.d = c5356jt3;
                nu2 = c5356jt3;
            } catch (Throwable th2) {
                nu2 = new NU1(th2);
            }
            Throwable thA = OU1.a(nu2);
            if (thA != null) {
                File file = AbstractC3806e6.a;
                String simpleName = thA.getClass().getSimpleName();
                String message = thA.getMessage();
                AbstractC7896tN0.l("TAP marker not shown: ", simpleName, " ", message != null ? AbstractC5868ln2.p0(80, message) : null);
            }
            boolean z = nu2 instanceof NU1;
            Object obj2 = nu2;
            if (z) {
                obj2 = null;
            }
            c5356jt2 = (C5356jt2) obj2;
            if (c5356jt2 == null) {
                return;
            }
        }
        c5356jt2.invalidate();
    }
}
