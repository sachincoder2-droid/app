package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class EE1 extends Bb3 {
    public final long b;

    public EE1(long j) {
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EE1) && this.b == ((EE1) obj).b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b);
    }

    @Override // defpackage.Bb3
    public final String i() {
        return "budget_weekly";
    }

    public final String toString() {
        return AbstractC3708dj.i(this.b, ")", new StringBuilder("LimitWeekly(resetsAtMs="));
    }
}
