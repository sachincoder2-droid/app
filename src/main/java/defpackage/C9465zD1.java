package defpackage;

/* JADX INFO: renamed from: zD1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9465zD1 {
    public final String a;
    public final String b;

    public C9465zD1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9465zD1)) {
            return false;
        }
        C9465zD1 c9465zD1 = (C9465zD1) obj;
        return AbstractC2894ag3.b(this.a, c9465zD1.a) && AbstractC2894ag3.b(this.b, c9465zD1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PickedContact(name=");
        sb.append(this.a);
        sb.append(", number=");
        return NK.h(sb, this.b, ")");
    }
}
