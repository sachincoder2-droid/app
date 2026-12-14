package defpackage;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: zl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9608zl {
    public final Executor a;
    public final Handler b;

    public C9608zl(Executor executor, Handler handler) {
        if (executor == null) {
            throw new NullPointerException("Null cameraExecutor");
        }
        this.a = executor;
        if (handler == null) {
            throw new NullPointerException("Null schedulerHandler");
        }
        this.b = handler;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9608zl)) {
            return false;
        }
        C9608zl c9608zl = (C9608zl) obj;
        return this.a.equals(c9608zl.a) && this.b.equals(c9608zl.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        return "CameraThreadConfig{cameraExecutor=" + this.a + ", schedulerHandler=" + this.b + "}";
    }
}
