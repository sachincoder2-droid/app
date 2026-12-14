package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C6989q extends CancellationException {
    public final transient Object O;

    public C6989q(Object obj) {
        super("Flow was aborted, no more elements needed");
        this.O = obj;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
