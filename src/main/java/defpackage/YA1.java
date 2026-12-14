package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class YA1 extends AbstractC2762aB1 {
    public final C0104Az1 a;

    public YA1(C0104Az1 c0104Az1) {
        this.a = c0104Az1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YA1) && AbstractC2894ag3.b(this.a, ((YA1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Found(source=" + this.a + ")";
    }
}
