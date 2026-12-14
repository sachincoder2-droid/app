package defpackage;

import android.graphics.RectF;

/* JADX INFO: renamed from: Fy1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0620Fy1 {
    static void a(C1461Ob c1461Ob, C6298nP1 c6298nP1) {
        if (c1461Ob.b == null) {
            c1461Ob.b = new RectF();
        }
        RectF rectF = c1461Ob.b;
        float f = c6298nP1.d;
        rectF.set(c6298nP1.a, c6298nP1.b, c6298nP1.c, f);
        c1461Ob.a.addOval(c1461Ob.b, AbstractC7148qa3.c(1));
    }

    static void b(InterfaceC0620Fy1 interfaceC0620Fy1, C6298nP1 c6298nP1) {
        C1461Ob c1461Ob = (C1461Ob) interfaceC0620Fy1;
        float f = c6298nP1.a;
        if (!Float.isNaN(f)) {
            float f2 = c6298nP1.b;
            if (!Float.isNaN(f2)) {
                float f3 = c6298nP1.c;
                if (!Float.isNaN(f3)) {
                    float f4 = c6298nP1.d;
                    if (!Float.isNaN(f4)) {
                        if (c1461Ob.b == null) {
                            c1461Ob.b = new RectF();
                        }
                        c1461Ob.b.set(f, f2, f3, f4);
                        c1461Ob.a.addRect(c1461Ob.b, AbstractC7148qa3.c(1));
                        return;
                    }
                }
            }
        }
        throw new IllegalStateException("Invalid rectangle, make sure no value is NaN");
    }

    static void c(InterfaceC0620Fy1 interfaceC0620Fy1, PW1 pw1) {
        C1461Ob c1461Ob = (C1461Ob) interfaceC0620Fy1;
        if (c1461Ob.b == null) {
            c1461Ob.b = new RectF();
        }
        c1461Ob.b.set(pw1.a, pw1.b, pw1.c, pw1.d);
        if (c1461Ob.c == null) {
            c1461Ob.c = new float[8];
        }
        float[] fArr = c1461Ob.c;
        long j = pw1.e;
        fArr[0] = LU.b(j);
        fArr[1] = LU.c(j);
        long j2 = pw1.f;
        fArr[2] = LU.b(j2);
        fArr[3] = LU.c(j2);
        long j3 = pw1.g;
        fArr[4] = LU.b(j3);
        fArr[5] = LU.c(j3);
        long j4 = pw1.h;
        fArr[6] = LU.b(j4);
        fArr[7] = LU.c(j4);
        c1461Ob.a.addRoundRect(c1461Ob.b, c1461Ob.c, AbstractC7148qa3.c(1));
    }

    static void d(C1461Ob c1461Ob, C1461Ob c1461Ob2) {
        c1461Ob.a.addPath(c1461Ob2.a, C1935Sp1.e(0L), C1935Sp1.f(0L));
    }
}
