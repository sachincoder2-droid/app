package defpackage;

/* JADX INFO: renamed from: b62, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3007b62 {
    public final String a;
    public final char b;
    public final Object c;

    public C3007b62(String str, char c, Object obj) {
        this.a = str;
        this.b = c;
        this.c = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3007b62)) {
            return false;
        }
        C3007b62 c3007b62 = (C3007b62) obj;
        return AbstractC2894ag3.b(this.a, c3007b62.a) && this.b == c3007b62.b && AbstractC2894ag3.b(this.c, c3007b62.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((Character.hashCode(this.b) + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Entry(key=" + this.a + ", type=" + this.b + ", value=" + this.c + ")";
    }
}
