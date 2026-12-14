package defpackage;

/* JADX INFO: renamed from: Gp1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0688Gp1 extends AbstractC1104Kp1 {
    public final String a;
    public final String b;

    public C0688Gp1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0688Gp1)) {
            return false;
        }
        C0688Gp1 c0688Gp1 = (C0688Gp1) obj;
        return AbstractC2894ag3.b(this.a, c0688Gp1.a) && AbstractC2894ag3.b(this.b, c0688Gp1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AckAgain(savedAs=");
        sb.append(this.a);
        sb.append(", where=");
        return NK.h(sb, this.b, ")");
    }
}
