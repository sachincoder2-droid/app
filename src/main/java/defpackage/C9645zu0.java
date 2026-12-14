package defpackage;

/* JADX INFO: renamed from: zu0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9645zu0 {
    public final String a;
    public final int b;

    public C9645zu0(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9645zu0)) {
            return false;
        }
        C9645zu0 c9645zu0 = (C9645zu0) obj;
        return AbstractC2894ag3.b(this.a, c9645zu0.a) && this.b == c9645zu0.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Meta(version=");
        sb.append(this.a);
        sb.append(", blank=");
        return AbstractC3708dj.l(sb, this.b, ")");
    }
}
