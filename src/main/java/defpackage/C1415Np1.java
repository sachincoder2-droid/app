package defpackage;

/* JADX INFO: renamed from: Np1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1415Np1 extends AbstractC1727Qp1 {
    public final String a;
    public final String b;

    public C1415Np1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1415Np1)) {
            return false;
        }
        C1415Np1 c1415Np1 = (C1415Np1) obj;
        return AbstractC2894ag3.b(this.a, c1415Np1.a) && AbstractC2894ag3.b(this.b, c1415Np1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KeyValue(key=");
        sb.append(this.a);
        sb.append(", value=");
        return NK.h(sb, this.b, ")");
    }
}
