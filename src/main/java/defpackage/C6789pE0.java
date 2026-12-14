package defpackage;

/* JADX INFO: renamed from: pE0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6789pE0 {
    public final Object a;
    public final Object b;

    public C6789pE0(Number number, Object obj) {
        this.a = number;
        this.b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6789pE0)) {
            return false;
        }
        C6789pE0 c6789pE0 = (C6789pE0) obj;
        return AbstractC2894ag3.b(this.a, c6789pE0.a) && AbstractC2894ag3.b(this.b, c6789pE0.b);
    }

    public final int hashCode() {
        int iHashCode;
        Object obj = this.a;
        int iHashCode2 = 0;
        if (obj instanceof Enum) {
            iHashCode = ((Enum) obj).ordinal();
        } else {
            iHashCode = obj != null ? obj.hashCode() : 0;
        }
        int i = iHashCode * 31;
        Object obj2 = this.b;
        if (obj2 instanceof Enum) {
            iHashCode2 = ((Enum) obj2).ordinal();
        } else if (obj2 != null) {
            iHashCode2 = obj2.hashCode();
        }
        return iHashCode2 + i;
    }

    public final String toString() {
        return "JoinedKey(left=" + this.a + ", right=" + this.b + ')';
    }
}
