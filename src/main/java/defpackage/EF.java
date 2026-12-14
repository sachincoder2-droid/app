package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class EF extends HF {
    public final AbstractC7731sk2 a;

    public EF(AbstractC7731sk2 abstractC7731sk2) {
        this.a = abstractC7731sk2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EF) && AbstractC2894ag3.b(this.a, ((EF) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NotUnderstood(outcome=" + this.a + ")";
    }
}
