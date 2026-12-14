package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class X10 extends Z10 {
    public final boolean a;

    public X10(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof X10) && this.a == ((X10) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return "StillFailing(timedOut=" + this.a + ")";
    }
}
