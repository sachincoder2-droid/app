package defpackage;

/* JADX INFO: renamed from: Ne2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1372Ne2 extends AbstractC1580Pe2 {
    public final String a;
    public final boolean b;

    public C1372Ne2(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1372Ne2)) {
            return false;
        }
        C1372Ne2 c1372Ne2 = (C1372Ne2) obj;
        return AbstractC2894ag3.b(this.a, c1372Ne2.a) && this.b == c1372Ne2.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Fail(message=" + this.a + ", permanent=" + this.b + ")";
    }
}
