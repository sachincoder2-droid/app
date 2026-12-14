package defpackage;

/* JADX INFO: renamed from: yC2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9194yC2 extends AbstractC9028xb3 {
    public final String a;
    public final AC2 b;

    public C9194yC2(String str, AC2 ac2) {
        this.a = str;
        this.b = ac2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9194yC2)) {
            return false;
        }
        C9194yC2 c9194yC2 = (C9194yC2) obj;
        return AbstractC2894ag3.b(this.a, c9194yC2.a) && AbstractC2894ag3.b(this.b, c9194yC2.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        AC2 ac2 = this.b;
        return iHashCode + (ac2 == null ? 0 : ac2.hashCode());
    }

    public final String toString() {
        return "Skip(why=" + this.a + ", site=" + this.b + ")";
    }
}
