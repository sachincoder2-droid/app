package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DE1 extends Bb3 {
    public final long b;

    public DE1(long j) {
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DE1) && this.b == ((DE1) obj).b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b);
    }

    @Override // defpackage.Bb3
    public final String i() {
        return "budget_daily";
    }

    public final String toString() {
        return AbstractC3708dj.i(this.b, ")", new StringBuilder("LimitDaily(resetsAtMs="));
    }
}
