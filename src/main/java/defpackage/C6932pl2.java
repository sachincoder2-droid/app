package defpackage;

/* JADX INFO: renamed from: pl2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6932pl2 {
    public final String a;
    public final boolean b;

    public C6932pl2(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6932pl2)) {
            return false;
        }
        C6932pl2 c6932pl2 = (C6932pl2) obj;
        return AbstractC2894ag3.b(this.a, c6932pl2.a) && this.b == c6932pl2.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ask(text=" + this.a + ", name=" + this.b + ")";
    }
}
