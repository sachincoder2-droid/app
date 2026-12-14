package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class K01 extends L01 {
    public final boolean a;

    public K01(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof K01) && this.a == ((K01) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return "Shown(loaded=" + this.a + ")";
    }
}
