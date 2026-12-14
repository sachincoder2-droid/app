package defpackage;

import android.util.Rational;
import android.util.Size;

/* JADX INFO: renamed from: vX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8471vX {
    public final int a;
    public int b;
    public boolean c;
    public Object d;

    public C8471vX() {
        this.a = 4;
        this.d = new C8791wi();
    }

    public synchronized void a(String str, boolean z) {
        try {
            ((C8791wi) this.d).h(str);
            while (true) {
                C8791wi c8791wi = (C8791wi) this.d;
                if (c8791wi.Q <= this.a) {
                    break;
                } else {
                    c8791wi.o();
                }
            }
            this.b++;
            if (z) {
                this.c = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void b() {
        ((C8791wi) this.d).clear();
        this.b = 0;
        this.c = false;
    }

    public Size c(InterfaceC0199Bx0 interfaceC0199Bx0) {
        int iIntValue = ((Integer) interfaceC0199Bx0.d(InterfaceC0199Bx0.n, 0)).intValue();
        Size size = (Size) interfaceC0199Bx0.d(InterfaceC0199Bx0.q, null);
        if (size == null) {
            return size;
        }
        int iB = Xf3.b(Xf3.d(iIntValue), this.a, 1 == this.b);
        return (iB == 90 || iB == 270) ? new Size(size.getHeight(), size.getWidth()) : size;
    }

    public synchronized C5911ly1 d(FT0 ft0, YT0 yt0, boolean z) {
        String strF;
        try {
            if (this.b == 0) {
                return null;
            }
            C8791wi c8791wi = (C8791wi) this.d;
            if (c8791wi.Q == 1) {
                String str = (String) c8791wi.last();
                strF = AbstractC1329Mu.i(AbstractC4986iW.c(ft0, yt0), z ? "Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. " : "", "Ek chhoti, mazedaar line bolo (8-12 shabd), apne andaaz me: chhed-chhaad, taana, tareef ya Boss ki kismat pe. Board pe har chaal mat ginao. Koi tool mat chalao. Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana.", AbstractC0094Ax.n("[SYSTEM EVENT - Ludo", z ? " dost ke saath" : "", "] ", str, " "));
            } else {
                strF = AbstractC4986iW.f(AbstractC6552oM.q0(c8791wi), ft0, yt0, z);
            }
            return new C5911ly1(strF, Integer.valueOf(this.b));
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void e(int i) {
        int i2;
        try {
            int i3 = this.b - i;
            if (i3 < 0) {
                i3 = 0;
            }
            this.b = i3;
            while (true) {
                C8791wi c8791wi = (C8791wi) this.d;
                int i4 = c8791wi.Q;
                i2 = this.b;
                if (i4 <= i2) {
                    break;
                } else {
                    c8791wi.o();
                }
            }
            if (i2 == 0) {
                this.c = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public C8471vX(InterfaceC1449Ny interfaceC1449Ny, Rational rational) {
        this.a = interfaceC1449Ny.b();
        this.b = interfaceC1449Ny.c();
        this.d = rational;
        boolean z = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z = false;
        }
        this.c = z;
    }

    public C8471vX(int i, int i2) {
        switch (i2) {
            case 1:
                this.a = i;
                this.b = -1;
                break;
            default:
                this.a = i;
                this.b = -1;
                this.d = new C8266uk1(new InterfaceC3065bK0[16]);
                break;
        }
    }
}
