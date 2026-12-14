package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class RE1 {
    public final String a;
    public final long b;

    public RE1(long j, String str) {
        this.a = str;
        this.b = j;
    }

    public final boolean a(long j) {
        return this.a.length() > 0 && j < this.b - 60000;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RE1)) {
            return false;
        }
        RE1 re1 = (RE1) obj;
        return AbstractC2894ag3.b(this.a, re1.a) && this.b == re1.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlanToken(value=");
        sb.append(this.a);
        sb.append(", expiresAtMs=");
        return AbstractC3708dj.i(this.b, ")", sb);
    }
}
