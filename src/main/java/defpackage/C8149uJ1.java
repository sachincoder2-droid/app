package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: uJ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8149uJ1 extends CancellationException {
    public C8149uJ1(long j) {
        super(AbstractC2951au1.f(j, "Timed out waiting for ", " ms"));
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(AbstractC4083f73.a);
        return this;
    }
}
