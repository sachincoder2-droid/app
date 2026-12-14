package defpackage;

/* JADX INFO: renamed from: gQ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4429gQ2 {
    public final EnumC4161fQ2 a;
    public final boolean b;
    public final String c;

    public C4429gQ2(EnumC4161fQ2 enumC4161fQ2, boolean z, String str) {
        this.a = enumC4161fQ2;
        this.b = z;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4429gQ2)) {
            return false;
        }
        C4429gQ2 c4429gQ2 = (C4429gQ2) obj;
        return this.a == c4429gQ2.a && this.b == c4429gQ2.b && AbstractC2894ag3.b(this.c, c4429gQ2.c);
    }

    public final int hashCode() {
        EnumC4161fQ2 enumC4161fQ2 = this.a;
        return this.c.hashCode() + AbstractC7055qD2.i((enumC4161fQ2 == null ? 0 : enumC4161fQ2.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Check(cause=");
        sb.append(this.a);
        sb.append(", show=");
        sb.append(this.b);
        sb.append(", why=");
        return NK.h(sb, this.c, ")");
    }
}
