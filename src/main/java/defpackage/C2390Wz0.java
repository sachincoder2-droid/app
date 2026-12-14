package defpackage;

/* JADX INFO: renamed from: Wz0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2390Wz0 {
    public final int a;
    public final Object b;

    public C2390Wz0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2390Wz0)) {
            return false;
        }
        C2390Wz0 c2390Wz0 = (C2390Wz0) obj;
        return this.a == c2390Wz0.a && AbstractC2894ag3.b(this.b, c2390Wz0.b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Object obj = this.b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "IndexedValue(index=" + this.a + ", value=" + this.b + ')';
    }
}
