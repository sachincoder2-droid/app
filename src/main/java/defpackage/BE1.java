package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class BE1 extends Bb3 {
    public final int b;

    public BE1(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BE1) && this.b == ((BE1) obj).b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b);
    }

    @Override // defpackage.Bb3
    public final String i() {
        return "plan_busy";
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("Busy(retryAfterS="), this.b, ")");
    }
}
