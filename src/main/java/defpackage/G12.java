package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class G12 extends H12 {
    public final Z52 a;

    public G12(Z52 z52) {
        this.a = z52;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof G12) && AbstractC2894ag3.b(this.a, ((G12) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ready(matcher=" + this.a + ")";
    }
}
