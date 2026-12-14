package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;

/* JADX INFO: renamed from: vw1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8582vw1 {
    public final C9118xw1 a;

    public C8582vw1(int i, Surface surface) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            this.a = new C0092Aw1(new OutputConfiguration(i, surface));
        } else if (i2 >= 28) {
            this.a = new C9654zw1(new C9386yw1(new OutputConfiguration(i, surface)));
        } else {
            this.a = new C9118xw1(new C8850ww1(new OutputConfiguration(i, surface)));
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C8582vw1)) {
            return false;
        }
        return this.a.equals(((C8582vw1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public C8582vw1(C9118xw1 c9118xw1) {
        this.a = c9118xw1;
    }
}
