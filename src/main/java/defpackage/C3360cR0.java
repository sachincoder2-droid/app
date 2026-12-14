package defpackage;

/* JADX INFO: renamed from: cR0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3360cR0 {
    public static final C3360cR0 e = new C3360cR0(false, false, false, "off");
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final String d;

    public C3360cR0(boolean z, boolean z2, boolean z3, String str) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3360cR0)) {
            return false;
        }
        C3360cR0 c3360cR0 = (C3360cR0) obj;
        return this.a == c3360cR0.a && this.b == c3360cR0.b && this.c == c3360cR0.c && AbstractC2894ag3.b(this.d, c3360cR0.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC7055qD2.i(AbstractC7055qD2.i(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Plan(appLockOn=");
        sb.append(this.a);
        sb.append(", privateSession=");
        sb.append(this.b);
        sb.append(", inApp=");
        sb.append(this.c);
        sb.append(", why=");
        return NK.h(sb, this.d, ")");
    }
}
