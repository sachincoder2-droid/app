package defpackage;

/* JADX INFO: renamed from: Dp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0374Dp {
    public final int a;
    public final int b;
    public final String c;

    public C0374Dp(int i, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    public final boolean a() {
        int i = this.b;
        return i == 1 || i == 2 || i == 3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0374Dp)) {
            return false;
        }
        C0374Dp c0374Dp = (C0374Dp) obj;
        return this.a == c0374Dp.a && this.b == c0374Dp.b && AbstractC2894ag3.b(this.c, c0374Dp.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC0707Gu0.j(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Reading(pct=");
        sb.append(this.a);
        sb.append(", charge=");
        int i = this.b;
        if (i == 1) {
            str = "CHARGING";
        } else if (i == 2) {
            str = "FULL";
        } else if (i == 3) {
            str = "PLUGGED_NOT_CHARGING";
        } else if (i != 4) {
            str = i != 5 ? "null" : "UNKNOWN";
        } else {
            str = "UNPLUGGED";
        }
        sb.append(str);
        sb.append(", source=");
        return NK.h(sb, this.c, ")");
    }
}
