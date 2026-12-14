package defpackage;

/* JADX INFO: renamed from: ou1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6699ou1 {
    public final String a;
    public final String b;

    public C6699ou1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6699ou1)) {
            return false;
        }
        C6699ou1 c6699ou1 = (C6699ou1) obj;
        return AbstractC2894ag3.b(this.a, c6699ou1.a) && AbstractC2894ag3.b(this.b, c6699ou1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Entry(name=");
        sb.append(this.a);
        sb.append(", number=");
        return NK.h(sb, this.b, ")");
    }
}
