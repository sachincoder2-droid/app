package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class LA {
    public final int a;
    public final C7414ra2 b;
    public final C8387vC c;
    public final List d;

    public LA(int i, C7414ra2 c7414ra2, C8387vC c8387vC, int i2) {
        c7414ra2 = (i2 & 2) != 0 ? null : c7414ra2;
        c8387vC = (i2 & 4) != 0 ? null : c8387vC;
        Q50 q50 = Q50.O;
        this.a = i;
        this.b = c7414ra2;
        this.c = c8387vC;
        this.d = q50;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LA)) {
            return false;
        }
        LA la = (LA) obj;
        return this.a == la.a && AbstractC2894ag3.b(this.b, la.b) && AbstractC2894ag3.b(this.c, la.c) && AbstractC2894ag3.b(this.d, la.d);
    }

    public final int hashCode() {
        int i = this.a;
        int iC = (i == 0 ? 0 : AbstractC0094Ax.C(i)) * 31;
        C7414ra2 c7414ra2 = this.b;
        int iHashCode = (iC + (c7414ra2 == null ? 0 : c7414ra2.hashCode())) * 31;
        C8387vC c8387vC = this.c;
        return this.d.hashCode() + ((iHashCode + (c8387vC != null ? c8387vC.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ShotResult(refused=");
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
                str = "STRIKER_ON_COIN";
                break;
            case 5:
                str = "BAD_SHOT";
                break;
            case 6:
                str = "BUSY";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", report=");
        sb.append(this.b);
        sb.append(", after=");
        sb.append(this.c);
        sb.append(", her=");
        return AbstractC3708dj.m(sb, this.d, ")");
    }
}
