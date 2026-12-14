package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class W10 extends Z10 {
    public final String a;
    public final boolean b;

    public W10(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W10)) {
            return false;
        }
        W10 w10 = (W10) obj;
        return AbstractC2894ag3.b(this.a, w10.a) && this.b == w10.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Reuse(body=" + this.a + ", userSpoke=" + this.b + ")";
    }
}
