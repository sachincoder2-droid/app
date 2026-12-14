package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DH2 {
    public final CH2 a;

    public DH2(CH2 ch2) {
        this.a = ch2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DH2) && this.a == ((DH2) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ended(end=" + this.a + ")";
    }
}
