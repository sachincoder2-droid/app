package defpackage;

/* JADX INFO: renamed from: qH0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7069qH0 {
    public final String a;
    public final String b;

    public C7069qH0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7069qH0)) {
            return false;
        }
        C7069qH0 c7069qH0 = (C7069qH0) obj;
        return AbstractC2894ag3.b(this.a, c7069qH0.a) && AbstractC2894ag3.b(this.b, c7069qH0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Alert(area=");
        sb.append(this.a);
        sb.append(", text=");
        return NK.h(sb, this.b, ")");
    }
}
