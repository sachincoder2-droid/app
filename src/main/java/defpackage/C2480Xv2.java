package defpackage;

/* JADX INFO: renamed from: Xv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2480Xv2 extends AbstractRunnableC2168Uv2 {
    public final Runnable Q;

    public C2480Xv2(Runnable runnable, long j, C3731dp c3731dp) {
        super(j, c3731dp);
        this.Q = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.Q.run();
        } finally {
            this.P.getClass();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.Q;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(WW.f(runnable));
        sb.append(", ");
        sb.append(this.O);
        sb.append(", ");
        sb.append(this.P);
        sb.append(']');
        return sb.toString();
    }
}
