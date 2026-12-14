package defpackage;

/* JADX INFO: renamed from: jS1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5238jS1 extends AbstractC5506kS1 {
    public final String a;
    public final int b;

    public C5238jS1(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5238jS1)) {
            return false;
        }
        C5238jS1 c5238jS1 = (C5238jS1) obj;
        return AbstractC2894ag3.b(this.a, c5238jS1.a) && this.b == c5238jS1.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Unreachable(cause=");
        sb.append(this.a);
        sb.append(", http=");
        return AbstractC3708dj.l(sb, this.b, ")");
    }
}
