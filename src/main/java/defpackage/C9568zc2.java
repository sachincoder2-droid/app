package defpackage;

/* JADX INFO: renamed from: zc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9568zc2 {
    public final String a;
    public final String b;

    public C9568zc2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9568zc2)) {
            return false;
        }
        C9568zc2 c9568zc2 = (C9568zc2) obj;
        return AbstractC2894ag3.b(this.a, c9568zc2.a) && AbstractC2894ag3.b(this.b, c9568zc2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Slide(heading=");
        sb.append(this.a);
        sb.append(", body=");
        return NK.h(sb, this.b, ")");
    }
}
