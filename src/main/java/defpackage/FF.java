package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class FF extends HF {
    public final DF a;

    public FF(DF df) {
        this.a = df;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FF) && AbstractC2894ag3.b(this.a, ((FF) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Played(result=" + this.a + ")";
    }
}
