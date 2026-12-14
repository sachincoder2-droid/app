package defpackage;

import java.util.List;

/* JADX INFO: renamed from: cS0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3364cS0 {
    public final int a;
    public final int b;
    public final List c;
    public final List d;
    public final FT0 e;
    public final int f;
    public final AbstractC8292ur g;

    public C3364cS0(int i, int i2, List list, List list2, FT0 ft0, int i3, AbstractC8292ur abstractC8292ur, int i4) {
        i = (i4 & 1) != 0 ? 0 : i;
        i2 = (i4 & 2) != 0 ? 0 : i2;
        int i5 = i4 & 4;
        Q50 q50 = Q50.O;
        list = i5 != 0 ? q50 : list;
        list2 = (i4 & 8) != 0 ? q50 : list2;
        ft0 = (i4 & 16) != 0 ? null : ft0;
        i3 = (i4 & 32) != 0 ? 0 : i3;
        abstractC8292ur = (i4 & 64) != 0 ? null : abstractC8292ur;
        this.a = i;
        this.b = i2;
        this.c = list;
        this.d = list2;
        this.e = ft0;
        this.f = i3;
        this.g = abstractC8292ur;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3364cS0)) {
            return false;
        }
        C3364cS0 c3364cS0 = (C3364cS0) obj;
        return this.a == c3364cS0.a && this.b == c3364cS0.b && AbstractC2894ag3.b(this.c, c3364cS0.c) && AbstractC2894ag3.b(this.d, c3364cS0.d) && AbstractC2894ag3.b(this.e, c3364cS0.e) && this.f == c3364cS0.f && AbstractC2894ag3.b(this.g, c3364cS0.g);
    }

    public final int hashCode() {
        int i = this.a;
        int iE = AbstractC9355yo2.e(this.d, AbstractC9355yo2.e(this.c, AbstractC0707Gu0.q(this.b, (i == 0 ? 0 : AbstractC0094Ax.C(i)) * 31, 31), 31), 31);
        FT0 ft0 = this.e;
        int iQ = AbstractC0707Gu0.q(this.f, (iE + (ft0 == null ? 0 : ft0.hashCode())) * 31, 31);
        AbstractC8292ur abstractC8292ur = this.g;
        return iQ + (abstractC8292ur != null ? abstractC8292ur.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Report(refused=");
        switch (this.a) {
            case 1:
                str = "NO_GAME";
                break;
            case 2:
                str = "OVER";
                break;
            case 3:
                str = "NOT_YOUR_TURN";
                break;
            case 4:
                str = "ROLL_FIRST";
                break;
            case 5:
                str = "ALREADY_ROLLED";
                break;
            case 6:
                str = "NOT_LEGAL";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", roll=");
        sb.append(this.b);
        sb.append(", legal=");
        sb.append(this.c);
        sb.append(", played=");
        sb.append(this.d);
        sb.append(", state=");
        sb.append(this.e);
        sb.append(", human=");
        sb.append(this.f);
        sb.append(", spoken=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }
}
