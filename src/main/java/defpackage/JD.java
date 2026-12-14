package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class JD extends KD {
    public final Throwable a;

    public JD(Throwable th) {
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof JD) {
            if (AbstractC2894ag3.b(this.a, ((JD) obj).a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // defpackage.KD
    public final String toString() {
        return "Closed(" + this.a + ')';
    }
}
