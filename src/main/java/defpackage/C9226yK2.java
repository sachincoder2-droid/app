package defpackage;

/* JADX INFO: renamed from: yK2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9226yK2 implements AK2 {
    public final int a;
    public final String b;

    public C9226yK2(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9226yK2)) {
            return false;
        }
        C9226yK2 c9226yK2 = (C9226yK2) obj;
        return this.a == c9226yK2.a && AbstractC2894ag3.b(this.b, c9226yK2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC0094Ax.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Failed(reason=");
        sb.append(AbstractC7055qD2.z(this.a));
        sb.append(", detail=");
        return NK.h(sb, this.b, ")");
    }
}
