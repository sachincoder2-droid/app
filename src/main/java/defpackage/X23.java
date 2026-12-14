package defpackage;

import androidx.security.crypto.MasterKey;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class X23 implements Iterable, Serializable {
    public static final V23 P = new V23(AbstractC5674l43.b);
    public int O = 0;

    static {
        int i = B23.a;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:47:0x0116 A[LOOP:0: B:45:0x0110->B:47:0x0116, LOOP_END] */
    public static X23 f(Iterator it, int i) {
        ArrayDeque arrayDeque;
        X23 q53;
        if (i <= 0) {
            throw new IllegalArgumentException(AbstractC1329Mu.g("length (", i, ") must be >= 1"));
        }
        if (i == 1) {
            return (X23) it.next();
        }
        int i2 = i >>> 1;
        X23 x23F = f(it, i2);
        X23 x23F2 = f(it, i - i2);
        if (Reader.READ_DONE - x23F.g() < x23F2.g()) {
            throw new IllegalArgumentException(AbstractC1258Mc0.h(x23F.g(), x23F2.g(), "ByteString would be too long: ", "+"));
        }
        if (x23F2.g() == 0) {
            return x23F;
        }
        if (x23F.g() == 0) {
            return x23F2;
        }
        int iG = x23F2.g() + x23F.g();
        if (iG < 128) {
            int iG2 = x23F.g();
            int iG3 = x23F2.g();
            int i3 = iG2 + iG3;
            byte[] bArr = new byte[i3];
            q(0, iG2, x23F.g());
            q(0, iG2, i3);
            if (iG2 > 0) {
                x23F.h(0, bArr, 0, iG2);
            }
            q(0, iG3, x23F2.g());
            q(iG2, i3, i3);
            if (iG3 > 0) {
                x23F2.h(0, bArr, iG2, iG3);
            }
            return new V23(bArr);
        }
        if (x23F instanceof Q53) {
            Q53 q54 = (Q53) x23F;
            X23 x23 = q54.S;
            int iG4 = x23F2.g() + x23.g();
            X23 x24 = q54.R;
            if (iG4 < 128) {
                int iG5 = x23.g();
                int iG6 = x23F2.g();
                int i4 = iG5 + iG6;
                byte[] bArr2 = new byte[i4];
                q(0, iG5, x23.g());
                q(0, iG5, i4);
                if (iG5 > 0) {
                    x23.h(0, bArr2, 0, iG5);
                }
                q(0, iG6, x23F2.g());
                q(iG5, i4, i4);
                if (iG6 > 0) {
                    x23F2.h(0, bArr2, iG5, iG6);
                }
                q53 = new Q53(x24, new V23(bArr2));
            } else {
                if (x24.i() > x23.i() && q54.U > x23F2.i()) {
                    return new Q53(x24, new Q53(x23, x23F2));
                }
                if (iG >= Q53.v(Math.max(x23F.i(), x23F2.i()) + 1)) {
                    q53 = new Q53(x23F, x23F2);
                } else {
                    C1563Pa1 c1563Pa1 = new C1563Pa1(24);
                    c1563Pa1.B(x23F);
                    c1563Pa1.B(x23F2);
                    arrayDeque = (ArrayDeque) c1563Pa1.P;
                    q53 = (X23) arrayDeque.pop();
                    while (!arrayDeque.isEmpty()) {
                        q53 = new Q53((X23) arrayDeque.pop(), q53);
                    }
                }
            }
        } else if (iG >= Q53.v(Math.max(x23F.i(), x23F2.i()) + 1)) {
            q53 = new Q53(x23F, x23F2);
        } else {
            C1563Pa1 c1563Pa2 = new C1563Pa1(24);
            c1563Pa2.B(x23F);
            c1563Pa2.B(x23F2);
            arrayDeque = (ArrayDeque) c1563Pa2.P;
            q53 = (X23) arrayDeque.pop();
            while (!arrayDeque.isEmpty()) {
                q53 = new Q53((X23) arrayDeque.pop(), q53);
            }
        }
        return q53;
    }

    public static int q(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException(AbstractC1329Mu.g("Beginning index: ", i, " < 0"));
        }
        if (i2 < i) {
            throw new IndexOutOfBoundsException(AbstractC1258Mc0.h(i, i2, "Beginning index larger than ending index: ", ", "));
        }
        throw new IndexOutOfBoundsException(AbstractC1258Mc0.h(i2, i3, "End index: ", " >= "));
    }

    public static V23 s(byte[] bArr, int i, int i2) {
        q(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new V23(bArr2);
    }

    public static X23 t(InputStream inputStream) throws IOException {
        ArrayList arrayList = new ArrayList();
        int iMin = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        while (true) {
            byte[] bArr = new byte[iMin];
            int i = 0;
            while (i < iMin) {
                int i2 = inputStream.read(bArr, i, iMin - i);
                if (i2 == -1) {
                    break;
                }
                i += i2;
            }
            V23 v23S = i == 0 ? null : s(bArr, 0, i);
            if (v23S == null) {
                break;
            }
            arrayList.add(v23S);
            iMin = Math.min(iMin + iMin, 8192);
        }
        int size = arrayList.size();
        return size == 0 ? P : f(arrayList.iterator(), size);
    }

    public static void u(int i, int i2) {
        if (((i2 - (i + 1)) | i) < 0) {
            if (i >= 0) {
                throw new ArrayIndexOutOfBoundsException(AbstractC1258Mc0.h(i, i2, "Index > length: ", ", "));
            }
            throw new ArrayIndexOutOfBoundsException(AbstractC6494o8.j("Index < 0: ", i));
        }
    }

    public abstract byte d(int i);

    public abstract byte e(int i);

    public abstract boolean equals(Object obj);

    public abstract int g();

    public abstract void h(int i, byte[] bArr, int i2, int i3);

    public final int hashCode() {
        int iK = this.O;
        if (iK == 0) {
            int iG = g();
            iK = k(iG, 0, iG);
            if (iK == 0) {
                iK = 1;
            }
            this.O = iK;
        }
        return iK;
    }

    public abstract int i();

    public abstract boolean j();

    public abstract int k(int i, int i2, int i3);

    public abstract int l(int i, int i2, int i3);

    public abstract X23 m(int i, int i2);

    public abstract String n();

    public abstract void o(AbstractC3702dh3 abstractC3702dh3);

    public abstract boolean p();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public AbstractC8214uZ2 iterator() {
        return new J23(this);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return NK.h(AbstractC1329Mu.l("<ByteString@", g(), hexString, " size=", " contents=\""), g() <= 50 ? AbstractC5843lh3.l(this) : AbstractC5843lh3.l(m(0, 47)).concat("..."), "\">");
    }
}
