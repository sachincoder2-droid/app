package defpackage;

import androidx.security.crypto.MasterKey;

/* JADX INFO: loaded from: classes.dex */
public final class OE {
    public final int a;
    public final AbstractC7731sk2 b;
    public final VI1 c;
    public final AI d;
    public final VI1 e;
    public final AI f;
    public final int g;
    public final int h;
    public final boolean i;
    public final int j;
    public final int k;
    public final LE l;
    public final ME m;

    public /* synthetic */ OE(int i, int i2, int i3, boolean z, int i4, int i5, int i6) {
        this(i, null, null, null, null, null, (i6 & 64) != 0 ? 1 : i2, (i6 & 128) != 0 ? -1 : i3, (i6 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? false : z, (i6 & 512) != 0 ? 0 : i4, (i6 & 1024) != 0 ? 0 : i5, null, null);
    }

    public static OE a(OE oe, AbstractC7731sk2 abstractC7731sk2, ME me, int i) {
        return new OE(oe.a, (i & 2) != 0 ? oe.b : abstractC7731sk2, oe.c, oe.d, oe.e, oe.f, oe.g, oe.h, oe.i, oe.j, oe.k, oe.l, (i & 4096) != 0 ? oe.m : me);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OE)) {
            return false;
        }
        OE oe = (OE) obj;
        return this.a == oe.a && AbstractC2894ag3.b(this.b, oe.b) && AbstractC2894ag3.b(this.c, oe.c) && AbstractC2894ag3.b(this.d, oe.d) && AbstractC2894ag3.b(this.e, oe.e) && AbstractC2894ag3.b(this.f, oe.f) && this.g == oe.g && this.h == oe.h && this.i == oe.i && this.j == oe.j && this.k == oe.k && AbstractC2894ag3.b(this.l, oe.l) && AbstractC2894ag3.b(this.m, oe.m);
    }

    public final int hashCode() {
        int i = this.a;
        int iC = (i == 0 ? 0 : AbstractC0094Ax.C(i)) * 31;
        AbstractC7731sk2 abstractC7731sk2 = this.b;
        int iHashCode = (iC + (abstractC7731sk2 == null ? 0 : abstractC7731sk2.hashCode())) * 31;
        VI1 vi1 = this.c;
        int iHashCode2 = (iHashCode + (vi1 == null ? 0 : vi1.hashCode())) * 31;
        AI ai = this.d;
        int iHashCode3 = (iHashCode2 + (ai == null ? 0 : ai.hashCode())) * 31;
        VI1 vi2 = this.e;
        int iHashCode4 = (iHashCode3 + (vi2 == null ? 0 : vi2.hashCode())) * 31;
        AI ai2 = this.f;
        int iQ = AbstractC0707Gu0.q(this.k, AbstractC0707Gu0.q(this.j, AbstractC7055qD2.i(AbstractC0707Gu0.q(this.h, AbstractC0707Gu0.j(this.g, (iHashCode4 + (ai2 == null ? 0 : ai2.hashCode())) * 31, 31), 31), 31, this.i), 31), 31);
        LE le = this.l;
        int iHashCode5 = (iQ + (le == null ? 0 : le.hashCode())) * 31;
        ME me = this.m;
        return iHashCode5 + (me != null ? me.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("MoveReport(refused=");
        switch (this.a) {
            case 1:
                str = "NO_GAME";
                break;
            case 2:
                str = "NOT_YOUR_TURN";
                break;
            case 3:
                str = "GAME_OVER";
                break;
            case 4:
                str = "NOT_A_LEGAL_MOVE";
                break;
            case 5:
                str = "NOT_UNDERSTOOD";
                break;
            case 6:
                str = "NO_TAKEBACK";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", spoken=");
        sb.append(this.b);
        sb.append(", user=");
        sb.append(this.c);
        sb.append(", userDescribed=");
        sb.append(this.d);
        sb.append(", her=");
        sb.append(this.e);
        sb.append(", herDescribed=");
        sb.append(this.f);
        sb.append(", status=");
        sb.append(AbstractC1258Mc0.q(this.g));
        sb.append(", winner=");
        sb.append(this.h);
        sb.append(", inCheck=");
        sb.append(this.i);
        sb.append(", sideToMove=");
        sb.append(this.j);
        sb.append(", userColour=");
        sb.append(this.k);
        sb.append(", coach=");
        sb.append(this.l);
        sb.append(", end=");
        sb.append(this.m);
        sb.append(")");
        return sb.toString();
    }

    public OE(int i, AbstractC7731sk2 abstractC7731sk2, VI1 vi1, AI ai, VI1 vi2, AI ai2, int i2, int i3, boolean z, int i4, int i5, LE le, ME me) {
        this.a = i;
        this.b = abstractC7731sk2;
        this.c = vi1;
        this.d = ai;
        this.e = vi2;
        this.f = ai2;
        this.g = i2;
        this.h = i3;
        this.i = z;
        this.j = i4;
        this.k = i5;
        this.l = le;
        this.m = me;
    }
}
