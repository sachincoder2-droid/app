package defpackage;

/* JADX INFO: renamed from: ql1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7199ql1 implements InterfaceC7734sl1 {
    public final C7642sQ2 a;
    public final C5207jK2 b;
    public int d;
    public final C3731dp f;
    public final String g;
    public final float h;
    public final short[] c = new short[1280];
    public final C2305We e = new C2305We(4);

    public C7199ql1(C7642sQ2 c7642sQ2) {
        this.a = c7642sQ2;
        this.b = new C5207jK2(c7642sQ2);
        C3731dp c3731dp = new C3731dp();
        c3731dp.O = 625341585;
        this.f = c3731dp;
        this.g = "model";
        this.h = 0.8f;
    }

    @Override // defpackage.InterfaceC7734sl1
    public final void a() {
        this.b.h();
        C2305We c2305We = this.e;
        c2305We.O = 0;
        c2305We.P = 0;
        this.f.O = 625341585;
        this.d = 0;
    }

    @Override // defpackage.InterfaceC7734sl1
    public final float b() {
        return this.h;
    }

    @Override // defpackage.InterfaceC7734sl1
    public final float c(int i, byte[] bArr) {
        Object nu1;
        float f;
        float f2 = 0.0f;
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= i) {
                return f2;
            }
            int i4 = this.d;
            this.d = i4 + 1;
            short s = (short) ((bArr[i3] << 8) | (bArr[i2] & 255));
            C3731dp c3731dp = this.f;
            c3731dp.getClass();
            if (s == 0) {
                int i5 = 0;
                for (int i6 = 0; i6 < 4; i6++) {
                    int i7 = c3731dp.O;
                    int i8 = i7 ^ (i7 << 13);
                    int i9 = i8 ^ (i8 >>> 17);
                    int i10 = i9 ^ (i9 << 5);
                    c3731dp.O = i10;
                    i5 += ((i10 >>> 8) % 21) - 10;
                }
                s = (short) i5;
            }
            short[] sArr = this.c;
            sArr[i4] = s;
            i2 += 2;
            if (this.d == 1280) {
                this.d = 0;
                try {
                    nu1 = this.b.g(sArr);
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                C8714wQ2 c8714wQ2 = (C8714wQ2) nu1;
                if (c8714wQ2 != null) {
                    C2305We c2305We = this.e;
                    int i11 = c2305We.P;
                    float[] fArr = (float[]) c2305We.Q;
                    fArr[i11] = c8714wQ2.a;
                    c2305We.P = (i11 + 1) % fArr.length;
                    int i12 = c2305We.O;
                    if (i12 < fArr.length) {
                        c2305We.O = i12 + 1;
                    }
                    if (c2305We.O < fArr.length) {
                        f = 0.0f;
                    } else {
                        f = fArr[0];
                        int length = fArr.length;
                        for (int i13 = 1; i13 < length; i13++) {
                            float f3 = fArr[i13];
                            if (f3 < f) {
                                f = f3;
                            }
                        }
                    }
                    if (f > f2) {
                        f2 = f;
                    }
                }
            }
        }
    }

    @Override // defpackage.InterfaceC7734sl1
    public final void close() {
        this.a.a();
    }

    @Override // defpackage.InterfaceC7734sl1
    public final String d() {
        return this.g;
    }
}
