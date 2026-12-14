package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6454o0 {
    public static final C6454o0 c;
    public static final C6454o0 d;
    public final boolean a;
    public final Throwable b;

    static {
        if (AbstractC8061u0.R) {
            d = null;
            c = null;
        } else {
            d = new C6454o0(false, null);
            c = new C6454o0(true, null);
        }
    }

    public C6454o0(boolean z, CancellationException cancellationException) {
        this.a = z;
        this.b = cancellationException;
    }
}
