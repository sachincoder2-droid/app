package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class QU2 implements InterfaceC8778wf1 {
    public final C1309Mp a;
    public final int b;

    public QU2(C1309Mp c1309Mp, int i) {
        this.a = c1309Mp;
        this.b = i;
    }

    @Override // defpackage.InterfaceC8778wf1
    public final int a(C2765aC0 c2765aC0, long j, int i) {
        int i2 = (int) (j & 4294967295L);
        int i3 = this.b;
        if (i < i2 - (i3 * 2)) {
            return AbstractC9316yf3.i(this.a.a(i, i2), i3, (i2 - i3) - i);
        }
        return Math.round((1 + 0.0f) * ((i2 - i) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QU2)) {
            return false;
        }
        QU2 qu2 = (QU2) obj;
        return AbstractC2894ag3.b(this.a, qu2.a) && this.b == qu2.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Vertical(alignment=");
        sb.append(this.a);
        sb.append(", margin=");
        return AbstractC3708dj.k(sb, this.b, ')');
    }
}
