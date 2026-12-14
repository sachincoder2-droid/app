package defpackage;

/* JADX INFO: renamed from: zP1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9513zP1 {
    public final EnumC2778aF1 a;
    public final int b;
    public final String c;

    public C9513zP1(EnumC2778aF1 enumC2778aF1, int i, String str) {
        this.a = enumC2778aF1;
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9513zP1)) {
            return false;
        }
        C9513zP1 c9513zP1 = (C9513zP1) obj;
        return this.a == c9513zP1.a && this.b == c9513zP1.b && AbstractC2894ag3.b(this.c, c9513zP1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC0707Gu0.j(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Step(platform=");
        sb.append(this.a);
        sb.append(", kind=");
        int i = this.b;
        if (i == 1) {
            str = "HAND_OVER";
        } else if (i == 2) {
            str = "NEXT";
        } else if (i == 3) {
            str = "CAPTION";
        } else if (i != 4) {
            str = i != 5 ? "null" : "CHECK";
        } else {
            str = "SHARE";
        }
        sb.append(str);
        sb.append(", text=");
        return NK.h(sb, this.c, ")");
    }
}
