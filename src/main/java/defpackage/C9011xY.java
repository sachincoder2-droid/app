package defpackage;

/* JADX INFO: renamed from: xY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9011xY implements InterfaceC9154y40 {
    public final int a;
    public final int b;

    public C9011xY(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException(AbstractC1329Mu.e(i, i2, "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were ", " and ", " respectively.").toString());
        }
    }

    @Override // defpackage.InterfaceC9154y40
    public final void a(E40 e40) {
        int i = e40.c;
        int i2 = this.b;
        int iE = i + i2;
        int i3 = (i ^ iE) & (i2 ^ iE);
        C5294jf0 c5294jf0 = (C5294jf0) e40.f;
        if (i3 < 0) {
            iE = c5294jf0.e();
        }
        e40.a(e40.c, Math.min(iE, c5294jf0.e()));
        int i4 = e40.b;
        int i5 = this.a;
        int i6 = i4 - i5;
        if (((i4 ^ i6) & (i5 ^ i4)) < 0) {
            i6 = 0;
        }
        e40.a(Math.max(0, i6), e40.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9011xY)) {
            return false;
        }
        C9011xY c9011xY = (C9011xY) obj;
        return this.a == c9011xY.a && this.b == c9011xY.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextCommand(lengthBeforeCursor=");
        sb.append(this.a);
        sb.append(", lengthAfterCursor=");
        return AbstractC3708dj.k(sb, this.b, ')');
    }
}
