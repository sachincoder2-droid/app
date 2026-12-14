package defpackage;

/* JADX INFO: renamed from: z52, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9429z52 implements InterfaceC9154y40 {
    public final C0950Jd a;
    public final int b;

    public C9429z52(String str, int i) {
        this.a = new C0950Jd(6, str, null);
        this.b = i;
    }

    @Override // defpackage.InterfaceC9154y40
    public final void a(E40 e40) {
        int i = e40.d;
        boolean z = i != -1;
        C0950Jd c0950Jd = this.a;
        if (z) {
            e40.d(i, c0950Jd.O, e40.e);
            String str = c0950Jd.O;
            if (str.length() > 0) {
                e40.e(i, str.length() + i);
            }
        } else {
            int i2 = e40.b;
            e40.d(i2, c0950Jd.O, e40.c);
            String str2 = c0950Jd.O;
            if (str2.length() > 0) {
                e40.e(i2, str2.length() + i2);
            }
        }
        int i3 = e40.b;
        int i4 = e40.c;
        int i5 = i3 == i4 ? i4 : -1;
        int i6 = this.b;
        int i7 = AbstractC9316yf3.i(i6 > 0 ? (i5 + i6) - 1 : (i5 + i6) - c0950Jd.O.length(), 0, ((C5294jf0) e40.f).e());
        e40.f(i7, i7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9429z52)) {
            return false;
        }
        C9429z52 c9429z52 = (C9429z52) obj;
        return AbstractC2894ag3.b(this.a.O, c9429z52.a.O) && this.b == c9429z52.b;
    }

    public final int hashCode() {
        return (this.a.O.hashCode() * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingTextCommand(text='");
        sb.append(this.a.O);
        sb.append("', newCursorPosition=");
        return AbstractC3708dj.k(sb, this.b, ')');
    }
}
