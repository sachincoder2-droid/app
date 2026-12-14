package defpackage;

/* JADX INFO: renamed from: Ns, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1425Ns {
    public static final C1321Ms a = C1321Ms.a;

    default float a(float f, float f2, float f3) {
        a.getClass();
        float f4 = f2 + f;
        if ((f >= 0.0f && f4 <= f3) || (f < 0.0f && f4 > f3)) {
            return 0.0f;
        }
        float f5 = f4 - f3;
        return Math.abs(f) < Math.abs(f5) ? f : f5;
    }

    default InterfaceC9302yd b() {
        a.getClass();
        return C1321Ms.b;
    }
}
