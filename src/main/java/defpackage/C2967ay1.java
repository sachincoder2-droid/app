package defpackage;

/* JADX INFO: renamed from: ay1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2967ay1 extends AbstractC7148qa3 {
    public final String a;
    public final String b;

    public C2967ay1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2967ay1)) {
            return false;
        }
        C2967ay1 c2967ay1 = (C2967ay1) obj;
        return AbstractC2894ag3.b(this.a, c2967ay1.a) && AbstractC2894ag3.b(this.b, c2967ay1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refuse(why=");
        sb.append(this.a);
        sb.append(", code=");
        return NK.h(sb, this.b, ")");
    }
}
