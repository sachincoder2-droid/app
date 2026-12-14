package defpackage;

/* JADX INFO: renamed from: v11, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8336v11 {
    public final int a;
    public final Integer b;

    public C8336v11(int i, Integer num) {
        this.a = i;
        this.b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8336v11)) {
            return false;
        }
        C8336v11 c8336v11 = (C8336v11) obj;
        return this.a == c8336v11.a && AbstractC2894ag3.b(this.b, c8336v11.b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Integer num = this.b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "Recordings(total=" + this.a + ", unsilenced=" + this.b + ")";
    }
}
