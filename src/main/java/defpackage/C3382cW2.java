package defpackage;

/* JADX INFO: renamed from: cW2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3382cW2 {
    public final String a;
    public final int b;

    public C3382cW2(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3382cW2)) {
            return false;
        }
        C3382cW2 c3382cW2 = (C3382cW2) obj;
        return AbstractC2894ag3.b(this.a, c3382cW2.a) && this.b == c3382cW2.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WorkGenerationalId(workSpecId=");
        sb.append(this.a);
        sb.append(", generation=");
        return AbstractC3708dj.k(sb, this.b, ')');
    }
}
