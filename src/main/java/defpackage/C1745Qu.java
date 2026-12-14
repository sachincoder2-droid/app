package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: Qu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1745Qu implements Iterable, Serializable {
    public static final C1745Qu Q = new C1745Qu(AbstractC7049qC0.b);
    public static final InterfaceC1641Pu R;
    public int O = 0;
    public final byte[] P;

    static {
        R = J9.a() ? new H53(21) : new C1799Rh1(21);
    }

    public C1745Qu(byte[] bArr) {
        bArr.getClass();
        this.P = bArr;
    }

    public static int e(int i, int i2, int i3) {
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

    public static C1745Qu f(byte[] bArr, int i, int i2) {
        e(i, i + i2, bArr.length);
        return new C1745Qu(R.copyFrom(bArr, i, i2));
    }

    public byte d(int i) {
        return this.P[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1745Qu) || size() != ((C1745Qu) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C1745Qu)) {
            return obj.equals(this);
        }
        C1745Qu c1745Qu = (C1745Qu) obj;
        int i = this.O;
        int i2 = c1745Qu.O;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int size = size();
        if (size > c1745Qu.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > c1745Qu.size()) {
            StringBuilder sbH = AbstractC6079mb1.h("Ran off end of other: 0, ", size, ", ");
            sbH.append(c1745Qu.size());
            throw new IllegalArgumentException(sbH.toString());
        }
        int iH = h() + size;
        int iH2 = h();
        int iH3 = c1745Qu.h();
        while (iH2 < iH) {
            if (this.P[iH2] != c1745Qu.P[iH3]) {
                return false;
            }
            iH2++;
            iH3++;
        }
        return true;
    }

    public void g(int i, byte[] bArr) {
        System.arraycopy(this.P, 0, bArr, 0, i);
    }

    public int h() {
        return 0;
    }

    public final int hashCode() {
        int i = this.O;
        if (i == 0) {
            int size = size();
            int iH = h();
            int i2 = size;
            for (int i3 = iH; i3 < iH + size; i3++) {
                i2 = (i2 * 31) + this.P[i3];
            }
            i = i2 == 0 ? 1 : i2;
            this.O = i;
        }
        return i;
    }

    public byte i(int i) {
        return this.P[i];
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C1433Nu(this);
    }

    public int size() {
        return this.P.length;
    }

    public final String toString() {
        C1745Qu c1537Ou;
        String string;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            string = Aa3.b(this);
        } else {
            StringBuilder sb = new StringBuilder();
            int iE = e(0, 47, size());
            if (iE == 0) {
                c1537Ou = Q;
            } else {
                c1537Ou = new C1537Ou(this.P, h(), iE);
            }
            sb.append(Aa3.b(c1537Ou));
            sb.append("...");
            string = sb.toString();
        }
        return NK.h(AbstractC1329Mu.l("<ByteString@", size, hexString, " size=", " contents=\""), string, "\">");
    }
}
