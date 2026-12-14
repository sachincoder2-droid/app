package defpackage;

/* JADX INFO: renamed from: dk2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3715dk2 extends AbstractC4250fk2 {
    public final String a;
    public final String b;

    public C3715dk2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3715dk2)) {
            return false;
        }
        C3715dk2 c3715dk2 = (C3715dk2) obj;
        return AbstractC2894ag3.b(this.a, c3715dk2.a) && AbstractC2894ag3.b(this.b, c3715dk2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Exhausted(reason=");
        sb.append(this.a);
        sb.append(", body=");
        return NK.h(sb, this.b, ")");
    }
}
