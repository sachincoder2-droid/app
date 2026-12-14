package defpackage;

/* JADX INFO: renamed from: Lg0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1171Lg0 {
    public static final float[] a = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};
    public static volatile C8263uj2 b = new C8263uj2(0);
    public static final Object[] c;

    static {
        Object[] objArr = new Object[0];
        c = objArr;
        synchronized (objArr) {
            b.f((int) 115.0f, new C1274Mg0(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            b.f((int) 130.0f, new C1274Mg0(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            b.f((int) 150.0f, new C1274Mg0(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            b.f((int) 180.0f, new C1274Mg0(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            b.f((int) 200.0f, new C1274Mg0(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        if ((b.e(0) / 100.0f) - 0.01f <= 1.03f) {
            throw new IllegalStateException("You should only apply non-linear scaling to font scales > 1");
        }
    }

    public static InterfaceC1067Kg0 a(float f) {
        float fE;
        InterfaceC1067Kg0 c1274Mg0;
        if (f < 1.03f) {
            return null;
        }
        int i = (int) (f * 100.0f);
        InterfaceC1067Kg0 interfaceC1067Kg0 = (InterfaceC1067Kg0) b.d(i);
        if (interfaceC1067Kg0 != null) {
            return interfaceC1067Kg0;
        }
        C8263uj2 c8263uj2 = b;
        if (c8263uj2.O) {
            O63.a(c8263uj2);
        }
        int iO = AbstractC6190n03.o(c8263uj2.R, i, c8263uj2.P);
        if (iO >= 0) {
            return (InterfaceC1067Kg0) b.h(iO);
        }
        int i2 = -(iO + 1);
        int i3 = i2 - 1;
        if (i2 >= b.g()) {
            C1274Mg0 c1274Mg1 = new C1274Mg0(new float[]{1.0f}, new float[]{f});
            b(f, c1274Mg1);
            return c1274Mg1;
        }
        float[] fArr = a;
        if (i3 < 0) {
            c1274Mg0 = new C1274Mg0(fArr, fArr);
            fE = 1.0f;
        } else {
            fE = b.e(i3) / 100.0f;
            c1274Mg0 = (InterfaceC1067Kg0) b.h(i3);
        }
        float fE2 = b.e(i2) / 100.0f;
        float fMax = (Math.max(0.0f, Math.min(1.0f, fE == fE2 ? 0.0f : (f - fE) / (fE2 - fE))) * 1.0f) + 0.0f;
        InterfaceC1067Kg0 interfaceC1067Kg1 = (InterfaceC1067Kg0) b.h(i2);
        float[] fArr2 = new float[9];
        for (int i4 = 0; i4 < 9; i4++) {
            float f2 = fArr[i4];
            float fB = c1274Mg0.b(f2);
            fArr2[i4] = ((interfaceC1067Kg1.b(f2) - fB) * fMax) + fB;
        }
        C1274Mg0 c1274Mg2 = new C1274Mg0(fArr, fArr2);
        b(f, c1274Mg2);
        return c1274Mg2;
    }

    public static void b(float f, C1274Mg0 c1274Mg0) {
        synchronized (c) {
            C8263uj2 c8263uj2Clone = b.clone();
            c8263uj2Clone.f((int) (f * 100.0f), c1274Mg0);
            b = c8263uj2Clone;
        }
    }
}
