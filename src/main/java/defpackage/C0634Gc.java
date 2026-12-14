package defpackage;

import android.os.Build;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: Gc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0634Gc implements JL2 {
    public final ViewConfiguration a;

    public C0634Gc(ViewConfiguration viewConfiguration) {
        this.a = viewConfiguration;
    }

    @Override // defpackage.JL2
    public final float a() {
        return this.a.getScaledMaximumFlingVelocity();
    }

    @Override // defpackage.JL2
    public final long b() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // defpackage.JL2
    public final long c() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // defpackage.JL2
    public final float d() {
        return this.a.getScaledTouchSlop();
    }

    @Override // defpackage.JL2
    public final float e() {
        if (Build.VERSION.SDK_INT >= 34) {
            return C0738Hc.a.b(this.a);
        }
        return 2.0f;
    }

    @Override // defpackage.JL2
    public final float f() {
        if (Build.VERSION.SDK_INT >= 34) {
            return C0738Hc.a.a(this.a);
        }
        return 16.0f;
    }
}
