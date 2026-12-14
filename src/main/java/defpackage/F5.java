package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class F5 {
    public final String a;
    public final String b;

    public F5(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F5)) {
            return false;
        }
        F5 f5 = (F5) obj;
        return AbstractC2894ag3.b(this.a, f5.a) && AbstractC2894ag3.b(this.b, f5.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Observation(elements=");
        sb.append(this.a);
        sb.append(", foregroundPackage=");
        return NK.h(sb, this.b, ")");
    }
}
