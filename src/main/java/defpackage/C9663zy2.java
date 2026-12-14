package defpackage;

/* JADX INFO: renamed from: zy2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9663zy2 extends AbstractC0517Ey2 {
    public final int a;
    public final String b;

    public C9663zy2(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9663zy2)) {
            return false;
        }
        C9663zy2 c9663zy2 = (C9663zy2) obj;
        return this.a == c9663zy2.a && AbstractC2894ag3.b(this.b, c9663zy2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refused(err=");
        sb.append(this.a);
        sb.append(", errmsg=");
        return NK.h(sb, this.b, ")");
    }
}
