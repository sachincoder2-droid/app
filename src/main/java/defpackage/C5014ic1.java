package defpackage;

/* JADX INFO: renamed from: ic1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5014ic1 implements InterfaceC6084mc1 {
    public final String a;
    public final String b;

    public C5014ic1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5014ic1)) {
            return false;
        }
        C5014ic1 c5014ic1 = (C5014ic1) obj;
        return AbstractC2894ag3.b(this.a, c5014ic1.a) && AbstractC2894ag3.b(this.b, c5014ic1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rejected(category=");
        sb.append(this.a);
        sb.append(", tellUser=");
        return NK.h(sb, this.b, ")");
    }
}
