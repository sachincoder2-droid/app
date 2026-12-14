package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: Oz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1557Oz extends CancellationException {
    public static final C1557Oz O = new C1557Oz();

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(AbstractC4083f73.a);
        return this;
    }
}
