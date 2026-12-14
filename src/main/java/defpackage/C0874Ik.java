package defpackage;

/* JADX INFO: renamed from: Ik, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0874Ik {
    public final int a;
    public final String b;

    public C0874Ik(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0874Ik)) {
            return false;
        }
        C0874Ik c0874Ik = (C0874Ik) obj;
        return this.a == c0874Ik.a && AbstractC2894ag3.b(this.b, c0874Ik.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC0094Ax.C(this.a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Line(from=");
        int i = this.a;
        if (i == 1) {
            str = "THEM";
        } else if (i != 2) {
            str = i != 3 ? "null" : "ASSISTANT";
        } else {
            str = "OWNER";
        }
        sb.append(str);
        sb.append(", text=");
        return NK.h(sb, this.b, ")");
    }
}
