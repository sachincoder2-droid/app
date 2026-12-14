package defpackage;

/* JADX INFO: renamed from: Av1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0088Av1 {
    public int a = 1;
    public float b = 1.0f;
    public boolean c;
    public int d;

    public final int a(EnumC5004ia1 enumC5004ia1, float f) {
        boolean z = false;
        int i = 1;
        if (enumC5004ia1 == EnumC5004ia1.R || enumC5004ia1 == EnumC5004ia1.O) {
            this.c = false;
            this.d = 0;
        } else if (f > 0.06f) {
            this.c = true;
            this.d = 0;
        } else if (this.c) {
            this.d++;
        }
        boolean z2 = this.d >= 18;
        if (this.c && z2) {
            z = true;
        }
        int iOrdinal = enumC5004ia1.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                i = 4;
                if (iOrdinal != 2) {
                    if (iOrdinal == 3) {
                        i = 5;
                    } else {
                        if (iOrdinal != 4) {
                            throw new C6288nN();
                        }
                        i = 6;
                    }
                } else if (f > 0.06f || !z) {
                    i = 3;
                }
            } else {
                i = 2;
            }
        }
        if (i != this.a) {
            this.a = i;
            this.b = 0.0f;
        } else {
            float f2 = this.b;
            if (f2 < 1.0f) {
                this.b = AbstractC9316yf3.e(f2 + 0.04f, 1.0f);
            }
        }
        return this.a;
    }
}
