package defpackage;

/* JADX INFO: renamed from: lU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5780lU {
    public final boolean a;
    public final String b;

    public C5780lU(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5780lU)) {
            return false;
        }
        C5780lU c5780lU = (C5780lU) obj;
        return this.a == c5780lU.a && AbstractC2894ag3.b(this.b, c5780lU.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Turn(fromUser=" + this.a + ", text=" + this.b + ")";
    }
}
