package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class XM implements InterfaceC9154y40 {
    public final C0950Jd a;
    public final int b;

    public XM(C0950Jd c0950Jd, int i) {
        this.a = c0950Jd;
        this.b = i;
    }

    @Override // defpackage.InterfaceC9154y40
    public final void a(E40 e40) {
        int i = e40.d;
        boolean z = i != -1;
        C0950Jd c0950Jd = this.a;
        if (z) {
            e40.d(i, c0950Jd.O, e40.e);
        } else {
            e40.d(e40.b, c0950Jd.O, e40.c);
        }
        int i2 = e40.b;
        int i3 = e40.c;
        int i4 = i2 == i3 ? i3 : -1;
        int i5 = this.b;
        int i6 = AbstractC9316yf3.i(i5 > 0 ? (i4 + i5) - 1 : (i4 + i5) - c0950Jd.O.length(), 0, ((C5294jf0) e40.f).e());
        e40.f(i6, i6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XM)) {
            return false;
        }
        XM xm = (XM) obj;
        return AbstractC2894ag3.b(this.a.O, xm.a.O) && this.b == xm.b;
    }

    public final int hashCode() {
        return (this.a.O.hashCode() * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommitTextCommand(text='");
        sb.append(this.a.O);
        sb.append("', newCursorPosition=");
        return AbstractC3708dj.k(sb, this.b, ')');
    }

    public XM(String str, int i) {
        this(new C0950Jd(6, str, null), i);
    }
}
