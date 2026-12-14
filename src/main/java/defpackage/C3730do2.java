package defpackage;

import java.util.Iterator;

/* JADX INFO: renamed from: do2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3730do2 implements X42, D30 {
    public final X42 a;
    public final int b;
    public final int c;

    public C3730do2(X42 x42, int i, int i2) {
        this.a = x42;
        this.b = i;
        this.c = i2;
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC6494o8.j("startIndex should be non-negative, but is ", i).toString());
        }
        if (i2 < 0) {
            throw new IllegalArgumentException(AbstractC6494o8.j("endIndex should be non-negative, but is ", i2).toString());
        }
        if (i2 < i) {
            throw new IllegalArgumentException(AbstractC1258Mc0.h(i2, i, "endIndex should be not less than startIndex, but was ", " < ").toString());
        }
    }

    @Override // defpackage.D30
    public final X42 a(int i) {
        int i2 = this.c;
        int i3 = this.b;
        if (i >= i2 - i3) {
            return this;
        }
        return new C3730do2(this.a, i3, i + i3);
    }

    @Override // defpackage.D30
    public final X42 b(int i) {
        int i2 = this.c;
        int i3 = this.b;
        if (i >= i2 - i3) {
            return U50.a;
        }
        return new C3730do2(this.a, i3 + i, i2);
    }

    @Override // defpackage.X42
    public final Iterator iterator() {
        return new C1083Kk0(this);
    }
}
