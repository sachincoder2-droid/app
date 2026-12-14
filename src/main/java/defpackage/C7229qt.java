package defpackage;

/* JADX INFO: renamed from: qt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7229qt {
    public final String a;
    public final String b;
    public final boolean c;

    public C7229qt(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7229qt)) {
            return false;
        }
        C7229qt c7229qt = (C7229qt) obj;
        return AbstractC2894ag3.b(this.a, c7229qt.a) && AbstractC2894ag3.b(this.b, c7229qt.b) && this.c == c7229qt.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Saved(url=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", desktop=");
        return PU1.e(sb, this.c, ")");
    }
}
