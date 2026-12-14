package defpackage;

/* JADX INFO: renamed from: zF2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9474zF2 {
    public final boolean a;
    public final String b;

    public C9474zF2(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9474zF2)) {
            return false;
        }
        C9474zF2 c9474zF2 = (C9474zF2) obj;
        return this.a == c9474zF2.a && AbstractC2894ag3.b(this.b, c9474zF2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Turn(fromMaya=" + this.a + ", text=" + this.b + ")";
    }
}
