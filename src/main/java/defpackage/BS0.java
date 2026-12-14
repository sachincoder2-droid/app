package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class BS0 extends ES0 {
    public final AS0 a;

    public BS0(AS0 as0) {
        this.a = as0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BS0) && AbstractC2894ag3.b(this.a, ((BS0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Done(result=" + this.a + ")";
    }
}
