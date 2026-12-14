package defpackage;

import java.util.Locale;

/* JADX INFO: renamed from: Bt1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0184Bt1 {
    public final EnumC9374yt1 a;
    public final EnumC0080At1 b;
    public final int c;

    public C0184Bt1(EnumC9374yt1 enumC9374yt1, EnumC0080At1 enumC0080At1, int i, int i2) {
        enumC0080At1 = (i2 & 2) != 0 ? null : enumC0080At1;
        i = (i2 & 4) != 0 ? 0 : i;
        this.a = enumC9374yt1;
        this.b = enumC0080At1;
        this.c = i;
    }

    public final String a() {
        int i;
        String str;
        EnumC9374yt1 enumC9374yt1 = this.a;
        int i2 = enumC9374yt1.P;
        String str2 = enumC9374yt1.O;
        if (i2 != 5 || (i = this.c) == 0) {
            return AbstractC1329Mu.h("onb_said_", str2);
        }
        String strH = AbstractC1329Mu.h("onb_said_", str2);
        if (i == 1) {
            str = "KEY";
        } else if (i == 2) {
            str = "PERMISSIONS";
        } else if (i == 3) {
            str = "ACCESS";
        } else if (i == 4) {
            str = "HOME";
        } else {
            if (i != 5) {
                throw null;
            }
            str = "ANY";
        }
        return NK.g(strH, "_", str.toLowerCase(Locale.ROOT));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0184Bt1)) {
            return false;
        }
        C0184Bt1 c0184Bt1 = (C0184Bt1) obj;
        return this.a == c0184Bt1.a && this.b == c0184Bt1.b && this.c == c0184Bt1.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        EnumC0080At1 enumC0080At1 = this.b;
        int iHashCode2 = (iHashCode + (enumC0080At1 == null ? 0 : enumC0080At1.hashCode())) * 31;
        int i = this.c;
        return iHashCode2 + (i != 0 ? AbstractC0094Ax.C(i) : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Step(clip=");
        sb.append(this.a);
        sb.append(", onlyIf=");
        sb.append(this.b);
        sb.append(", page=");
        int i = this.c;
        if (i == 1) {
            str = "KEY";
        } else if (i == 2) {
            str = "PERMISSIONS";
        } else if (i == 3) {
            str = "ACCESS";
        } else if (i != 4) {
            str = i != 5 ? "null" : "ANY";
        } else {
            str = "HOME";
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}
