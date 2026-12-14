package defpackage;

import android.os.Looper;
import java.util.List;

/* JADX INFO: renamed from: ab, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2865ab {
    public C6946pp0 a(List list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new C6946pp0(AbstractC7214qp0.a(mainLooper));
        }
        throw new IllegalStateException("The main looper is not available");
    }

    public int b() {
        return 1073741823;
    }

    public String c() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }
}
