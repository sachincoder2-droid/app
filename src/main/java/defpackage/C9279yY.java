package defpackage;

/* JADX INFO: renamed from: yY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9279yY implements InterfaceC9154y40 {
    public final int a;
    public final int b;

    public C9279yY(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException(AbstractC1329Mu.e(i, i2, "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were ", " and ", " respectively.").toString());
        }
    }

    @Override // defpackage.InterfaceC9154y40
    public final void a(E40 e40) {
        int i = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = i + 1;
            int i4 = e40.b;
            if (i4 <= i3) {
                i = i4;
                break;
            }
            i = (Character.isHighSurrogate(e40.b((i4 - i3) + (-1))) && Character.isLowSurrogate(e40.b(e40.b - i3))) ? i + 2 : i3;
        }
        int iE = 0;
        for (int i5 = 0; i5 < this.b; i5++) {
            int i6 = iE + 1;
            int i7 = e40.c + i6;
            C5294jf0 c5294jf0 = (C5294jf0) e40.f;
            if (i7 >= c5294jf0.e()) {
                iE = c5294jf0.e() - e40.c;
                break;
            }
            iE = (Character.isHighSurrogate(e40.b((e40.c + i6) + (-1))) && Character.isLowSurrogate(e40.b(e40.c + i6))) ? iE + 2 : i6;
        }
        int i8 = e40.c;
        e40.a(i8, iE + i8);
        int i9 = e40.b;
        e40.a(i9 - i, i9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9279yY)) {
            return false;
        }
        C9279yY c9279yY = (C9279yY) obj;
        return this.a == c9279yY.a && this.b == c9279yY.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        sb.append(this.a);
        sb.append(", lengthAfterCursor=");
        return AbstractC3708dj.k(sb, this.b, ')');
    }
}
