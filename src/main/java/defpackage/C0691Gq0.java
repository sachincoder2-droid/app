package defpackage;

/* JADX INFO: renamed from: Gq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0691Gq0 extends AbstractC7693sc3 {
    public final String a;
    public final boolean b;

    public C0691Gq0(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0691Gq0)) {
            return false;
        }
        C0691Gq0 c0691Gq0 = (C0691Gq0) obj;
        return AbstractC2894ag3.b(this.a, c0691Gq0.a) && this.b == c0691Gq0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Tool(name=" + this.a + ", byMaya=" + this.b + ")";
    }
}
