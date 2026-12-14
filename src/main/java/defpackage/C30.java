package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class C30 implements X42, D30 {
    public final /* synthetic */ int a;
    public final X42 b;
    public final int c;

    public C30(X42 x42, int i, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = x42;
                this.c = i;
                if (i >= 0) {
                    return;
                }
                throw new IllegalArgumentException(("count must be non-negative, but was " + i + '.').toString());
            default:
                this.b = x42;
                this.c = i;
                if (i >= 0) {
                    return;
                }
                throw new IllegalArgumentException(("count must be non-negative, but was " + i + '.').toString());
        }
    }

    @Override // defpackage.D30
    public final X42 a(int i) {
        switch (this.a) {
            case 0:
                int i2 = this.c;
                int i3 = i2 + i;
                return i3 < 0 ? new C30(this, i, 1) : new C3730do2(this.b, i2, i3);
            default:
                return i >= this.c ? this : new C30(this.b, i, 1);
        }
    }

    @Override // defpackage.D30
    public final X42 b(int i) {
        switch (this.a) {
            case 0:
                int i2 = this.c + i;
                return i2 < 0 ? new C30(this, i, 0) : new C30(this.b, i2, 0);
            default:
                int i3 = this.c;
                return i >= i3 ? U50.a : new C3730do2(this.b, i, i3);
        }
    }

    @Override // defpackage.X42
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new B30(this);
            default:
                return new B30(this, (byte) 0);
        }
    }
}
