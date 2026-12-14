package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class NH0 {
    public final MH0 a;
    public final MH0 b;
    public final int c;
    public final int d;

    public NH0(MH0 mh0, MH0 mh1, int i, int i2) {
        this.a = mh0;
        this.b = mh1;
        this.c = i;
        this.d = i2;
    }

    public static NH0 a(NH0 nh0, int i) {
        MH0 mh0 = nh0.a;
        MH0 mh1 = nh0.b;
        int i2 = nh0.c;
        nh0.getClass();
        return new NH0(mh0, mh1, i2, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NH0)) {
            return false;
        }
        NH0 nh0 = (NH0) obj;
        return this.a == nh0.a && this.b == nh0.b && this.c == nh0.c && this.d == nh0.d;
    }

    public final int hashCode() {
        MH0 mh0 = this.a;
        int iHashCode = (mh0 == null ? 0 : mh0.hashCode()) * 31;
        MH0 mh1 = this.b;
        return Integer.hashCode(this.d) + AbstractC0707Gu0.q(this.c, (iHashCode + (mh1 != null ? mh1.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("State(habit=");
        sb.append(this.a);
        sb.append(", seen=");
        sb.append(this.b);
        sb.append(", agree=");
        sb.append(this.c);
        sb.append(", against=");
        return AbstractC3708dj.l(sb, this.d, ")");
    }

    public /* synthetic */ NH0(MH0 mh0, MH0 mh1, int i, int i2, int i3) {
        this((i2 & 1) != 0 ? null : mh0, (i2 & 2) != 0 ? null : mh1, (i2 & 4) != 0 ? 0 : i, 0);
    }
}
