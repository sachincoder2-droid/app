package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class HE0 implements Closeable {
    public final Reader O;
    public long W;
    public int X;
    public String Y;
    public int[] Z;
    public String[] b0;
    public int[] c0;
    public boolean P = false;
    public final char[] Q = new char[1024];
    public int R = 0;
    public int S = 0;
    public int T = 0;
    public int U = 0;
    public int V = 0;
    public int a0 = 1;

    public HE0(Reader reader) {
        int[] iArr = new int[32];
        this.Z = iArr;
        iArr[0] = 6;
        this.b0 = new String[32];
        this.c0 = new int[32];
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.O = reader;
    }

    public final boolean C(int i) throws IOException {
        int i2;
        int i3;
        int i4 = this.U;
        int i5 = this.R;
        this.U = i4 - i5;
        int i6 = this.S;
        char[] cArr = this.Q;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.S = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.S = 0;
        }
        this.R = 0;
        do {
            int i8 = this.S;
            int i9 = this.O.read(cArr, i8, cArr.length - i8);
            if (i9 == -1) {
                return false;
            }
            i2 = this.S + i9;
            this.S = i2;
            if (this.T == 0 && (i3 = this.U) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.R++;
                this.U = i3 + 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    public String F() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.a0;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.Z[i2];
            if (i3 == 1 || i3 == 2) {
                sb.append('[');
                sb.append(this.c0[i2]);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String str = this.b0[i2];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }

    public boolean H() throws IOException {
        int iM = this.V;
        if (iM == 0) {
            iM = m();
        }
        return (iM == 2 || iM == 4) ? false : true;
    }

    public final boolean N(char c) throws AU0 {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        g();
        return false;
    }

    final String O() {
        StringBuilder sbK = AbstractC1329Mu.k(this.T + 1, (this.R - this.U) + 1, " at line ", " column ", " path ");
        sbK.append(F());
        return sbK.toString();
    }

    public boolean Q() {
        int iM = this.V;
        if (iM == 0) {
            iM = m();
        }
        if (iM == 5) {
            this.V = 0;
            int[] iArr = this.c0;
            int i = this.a0 - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iM != 6) {
            throw new IllegalStateException("Expected a boolean but was " + s0() + O());
        }
        this.V = 0;
        int[] iArr2 = this.c0;
        int i2 = this.a0 - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return false;
    }

    public int U() {
        int iM = this.V;
        if (iM == 0) {
            iM = m();
        }
        if (iM == 15) {
            long j = this.W;
            int i = (int) j;
            if (j != i) {
                throw new NumberFormatException("Expected an int but was " + this.W + O());
            }
            this.V = 0;
            int[] iArr = this.c0;
            int i2 = this.a0 - 1;
            iArr[i2] = iArr[i2] + 1;
            return i;
        }
        if (iM == 16) {
            this.Y = new String(this.Q, this.R, this.X);
            this.R += this.X;
        } else {
            if (iM != 8 && iM != 9 && iM != 10) {
                throw new IllegalStateException("Expected an int but was " + s0() + O());
            }
            if (iM == 10) {
                this.Y = k0();
            } else {
                this.Y = f0(iM == 8 ? '\'' : '\"');
            }
            try {
                int i3 = Integer.parseInt(this.Y);
                this.V = 0;
                int[] iArr2 = this.c0;
                int i4 = this.a0 - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        }
        this.V = 11;
        double d = Double.parseDouble(this.Y);
        int i5 = (int) d;
        if (i5 != d) {
            throw new NumberFormatException("Expected an int but was " + this.Y + O());
        }
        this.Y = null;
        this.V = 0;
        int[] iArr3 = this.c0;
        int i6 = this.a0 - 1;
        iArr3[i6] = iArr3[i6] + 1;
        return i5;
    }

    public String V() {
        String strF0;
        int iM = this.V;
        if (iM == 0) {
            iM = m();
        }
        if (iM == 14) {
            strF0 = k0();
        } else if (iM == 12) {
            strF0 = f0('\'');
        } else {
            if (iM != 13) {
                throw new IllegalStateException("Expected a name but was " + s0() + O());
            }
            strF0 = f0('\"');
        }
        this.V = 0;
        this.b0[this.a0 - 1] = strF0;
        return strF0;
    }

    public final int W(boolean z) throws IOException {
        int i = this.R;
        int i2 = this.S;
        while (true) {
            if (i == i2) {
                this.R = i;
                if (!C(1)) {
                    if (!z) {
                        return -1;
                    }
                    throw new EOFException("End of input" + O());
                }
                i = this.R;
                i2 = this.S;
            }
            int i3 = i + 1;
            char[] cArr = this.Q;
            char c = cArr[i];
            if (c == '\n') {
                this.T++;
                this.U = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.R = i3;
                    if (i3 == i2) {
                        this.R = i;
                        boolean zC = C(2);
                        this.R++;
                        if (!zC) {
                            return c;
                        }
                    }
                    g();
                    int i4 = this.R;
                    char c2 = cArr[i4];
                    if (c2 == '*') {
                        this.R = i4 + 1;
                        while (true) {
                            if (this.R + 2 > this.S && !C(2)) {
                                v0("Unterminated comment");
                                throw null;
                            }
                            int i5 = this.R;
                            if (cArr[i5] != '\n') {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= 2) {
                                        i = this.R + 2;
                                        i2 = this.S;
                                        break;
                                    }
                                    if (cArr[this.R + i6] != "*/".charAt(i6)) {
                                        break;
                                    }
                                    i6++;
                                }
                            } else {
                                this.T++;
                                this.U = i5 + 1;
                            }
                            this.R++;
                        }
                    } else {
                        if (c2 != '/') {
                            return c;
                        }
                        this.R = i4 + 1;
                        u0();
                        i = this.R;
                        i2 = this.S;
                    }
                } else {
                    if (c != '#') {
                        this.R = i3;
                        return c;
                    }
                    this.R = i3;
                    g();
                    u0();
                    i = this.R;
                    i2 = this.S;
                }
            }
            i = i3;
        }
    }

    public void c() {
        int iM = this.V;
        if (iM == 0) {
            iM = m();
        }
        if (iM == 3) {
            t0(1);
            this.c0[this.a0 - 1] = 0;
            this.V = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + s0() + O());
        }
    }

    public void c0() {
        int iM = this.V;
        if (iM == 0) {
            iM = m();
        }
        if (iM != 7) {
            throw new IllegalStateException("Expected null but was " + s0() + O());
        }
        this.V = 0;
        int[] iArr = this.c0;
        int i = this.a0 - 1;
        iArr[i] = iArr[i] + 1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.V = 0;
        this.Z[0] = 8;
        this.a0 = 1;
        this.O.close();
    }

    public void d() {
        int iM = this.V;
        if (iM == 0) {
            iM = m();
        }
        if (iM == 1) {
            t0(3);
            this.V = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + s0() + O());
        }
    }

    public final String f0(char c) throws AU0 {
        int i;
        char[] cArr;
        int i2;
        StringBuilder sb = null;
        do {
            int i3 = this.R;
            int i4 = this.S;
            while (true) {
                int i5 = i4;
                i = i3;
                while (true) {
                    cArr = this.Q;
                    if (i3 < i5) {
                        int i6 = i3 + 1;
                        char c2 = cArr[i3];
                        if (c2 == c) {
                            this.R = i6;
                            int i7 = (i6 - i) - 1;
                            if (sb == null) {
                                return new String(cArr, i, i7);
                            }
                            sb.append(cArr, i, i7);
                            return sb.toString();
                        }
                        char c3 = '\n';
                        if (c2 == '\\') {
                            this.R = i6;
                            int i8 = i6 - i;
                            int i9 = i8 - 1;
                            if (sb == null) {
                                sb = new StringBuilder(Math.max(i8 * 2, 16));
                            }
                            sb.append(cArr, i, i9);
                            if (this.R == this.S && !C(1)) {
                                v0("Unterminated escape sequence");
                                throw null;
                            }
                            int i10 = this.R;
                            int i11 = i10 + 1;
                            this.R = i11;
                            char c4 = cArr[i10];
                            if (c4 != '\n') {
                                if (c4 != '\"' && c4 != '\'' && c4 != '/' && c4 != '\\') {
                                    if (c4 == 'b') {
                                        c3 = '\b';
                                    } else if (c4 == 'f') {
                                        c3 = '\f';
                                    } else if (c4 == 'n') {
                                        continue;
                                    } else if (c4 == 'r') {
                                        c3 = '\r';
                                    } else if (c4 == 't') {
                                        c3 = '\t';
                                    } else {
                                        if (c4 != 'u') {
                                            v0("Invalid escape sequence");
                                            throw null;
                                        }
                                        if (i10 + 5 > this.S && !C(4)) {
                                            v0("Unterminated escape sequence");
                                            throw null;
                                        }
                                        int i12 = this.R;
                                        int i13 = i12 + 4;
                                        c3 = 0;
                                        while (i12 < i13) {
                                            char c5 = cArr[i12];
                                            char c6 = (char) (c3 << 4);
                                            if (c5 >= '0' && c5 <= '9') {
                                                i2 = c5 - '0';
                                            } else if (c5 >= 'a' && c5 <= 'f') {
                                                i2 = c5 - 'W';
                                            } else {
                                                if (c5 < 'A' || c5 > 'F') {
                                                    throw new NumberFormatException("\\u".concat(new String(cArr, this.R, 4)));
                                                }
                                                i2 = c5 - '7';
                                            }
                                            c3 = (char) (i2 + c6);
                                            i12++;
                                        }
                                        this.R += 4;
                                    }
                                }
                                sb.append(c3);
                                i3 = this.R;
                                i4 = this.S;
                            } else {
                                this.T++;
                                this.U = i11;
                            }
                            c3 = c4;
                            sb.append(c3);
                            i3 = this.R;
                            i4 = this.S;
                        } else {
                            if (c2 == '\n') {
                                this.T++;
                                this.U = i6;
                            }
                            i3 = i6;
                        }
                    }
                }
            }
            if (sb == null) {
                sb = new StringBuilder(Math.max((i3 - i) * 2, 16));
            }
            sb.append(cArr, i, i3 - i);
            this.R = i3;
        } while (C(1));
        v0("Unterminated string");
        throw null;
    }

    public final void g() throws AU0 {
        if (this.P) {
            return;
        }
        v0("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    public String g0() {
        String str;
        int iM = this.V;
        if (iM == 0) {
            iM = m();
        }
        if (iM == 10) {
            str = k0();
        } else if (iM == 8) {
            str = f0('\'');
        } else if (iM == 9) {
            str = f0('\"');
        } else if (iM == 11) {
            str = this.Y;
            this.Y = null;
        } else if (iM == 15) {
            str = Long.toString(this.W);
        } else {
            if (iM != 16) {
                throw new IllegalStateException("Expected a string but was " + s0() + O());
            }
            str = new String(this.Q, this.R, this.X);
            this.R += this.X;
        }
        this.V = 0;
        int[] iArr = this.c0;
        int i = this.a0 - 1;
        iArr[i] = iArr[i] + 1;
        return str;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    public final String k0() throws AU0 {
        String string;
        StringBuilder sb = null;
        int i = 0;
        while (true) {
            int i2 = 0;
            while (true) {
                int i3 = this.R;
                int i4 = i3 + i2;
                int i5 = this.S;
                char[] cArr = this.Q;
                if (i4 < i5) {
                    char c = cArr[i3 + i2];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i2++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        g();
                    }
                    i = i2;
                } else if (i2 >= cArr.length) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i2, 16));
                    }
                    sb.append(cArr, this.R, i2);
                    this.R += i2;
                    if (!C(1)) {
                    }
                } else if (!C(i2 + 1)) {
                    i = i2;
                }
                if (sb == null) {
                    string = new String(cArr, this.R, i);
                } else {
                    sb.append(cArr, this.R, i);
                    string = sb.toString();
                }
                this.R += i;
                return string;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0179 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:116:0x017a  */
    /* JADX WARN: Code duplicated, block: B:119:0x018a  */
    /* JADX WARN: Code duplicated, block: B:122:0x0190  */
    /* JADX WARN: Code duplicated, block: B:125:0x019b  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a1 A[PHI: r2 r4
  0x01a1: PHI (r2v46 int) = (r2v45 int), (r2v48 int) binds: [B:118:0x0188, B:125:0x019b] A[DONT_GENERATE, DONT_INLINE]
  0x01a1: PHI (r4v10 int) = (r4v9 int), (r4v12 int) binds: [B:118:0x0188, B:125:0x019b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:128:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:130:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:170:0x0216  */
    /* JADX WARN: Code duplicated, block: B:171:0x0218  */
    /* JADX WARN: Code duplicated, block: B:183:0x0239 A[DONT_INVERT, PHI: r1
  0x0239: PHI (r1v65 int) = (r1v64 int), (r1v68 int) binds: [B:169:0x0214, B:175:0x0221] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:184:0x023b  */
    /* JADX WARN: Code duplicated, block: B:197:0x025e  */
    /* JADX WARN: Code duplicated, block: B:199:0x0264  */
    /* JADX WARN: Code duplicated, block: B:202:0x0269  */
    /* JADX WARN: Code duplicated, block: B:207:0x0279 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:208:0x027a  */
    /* JADX WARN: Code duplicated, block: B:210:0x0284  */
    /* JADX WARN: Code duplicated, block: B:212:0x028c  */
    /* JADX WARN: Code duplicated, block: B:222:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:231:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:233:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:275:0x018d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x018d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:0x0198 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00e6  */
    public final int m() throws IOException {
        int iW;
        int i;
        int iW2;
        int i2;
        String str;
        String str2;
        int i3;
        char c;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z;
        char c2;
        int i8;
        int i9;
        int i10;
        int i11;
        int[] iArr = this.Z;
        int i12 = 1;
        int i13 = this.a0 - 1;
        int i14 = iArr[i13];
        char[] cArr = this.Q;
        if (i14 == 1) {
            iArr[i13] = 2;
        } else if (i14 == 2) {
            int iW3 = W(true);
            if (iW3 != 44) {
                if (iW3 != 59) {
                    if (iW3 == 93) {
                        this.V = 4;
                        return 4;
                    }
                    v0("Unterminated array");
                    throw null;
                }
                g();
            }
        } else {
            if (i14 == 3 || i14 == 5) {
                iArr[i13] = 4;
                if (i14 == 5 && (iW = W(true)) != 44) {
                    if (iW != 59) {
                        if (iW == 125) {
                            this.V = 2;
                            return 2;
                        }
                        v0("Unterminated object");
                        throw null;
                    }
                    g();
                }
                int iW4 = W(true);
                if (iW4 == 34) {
                    this.V = 13;
                    return 13;
                }
                if (iW4 == 39) {
                    g();
                    this.V = 12;
                    return 12;
                }
                if (iW4 == 125) {
                    if (i14 != 5) {
                        this.V = 2;
                        return 2;
                    }
                    v0("Expected name");
                    throw null;
                }
                g();
                this.R--;
                if (N((char) iW4)) {
                    this.V = 14;
                    return 14;
                }
                v0("Expected name");
                throw null;
            }
            if (i14 != 4) {
                if (i14 == 6) {
                    if (this.P) {
                        W(true);
                        int i15 = this.R;
                        int i16 = i15 - 1;
                        this.R = i16;
                        if ((i15 + 4 <= this.S || C(5)) && cArr[i16] == ')' && cArr[i15] == ']' && cArr[i15 + 1] == '}' && cArr[i15 + 2] == '\'' && cArr[i15 + 3] == '\n') {
                            this.R += 5;
                        }
                    }
                    this.Z[this.a0 - 1] = 7;
                } else if (i14 == 7) {
                    i = 0;
                    if (W(false) == -1) {
                        this.V = 17;
                        return 17;
                    }
                    g();
                    this.R--;
                } else {
                    i = 0;
                    if (i14 == 8) {
                        throw new IllegalStateException("JsonReader is closed");
                    }
                }
                iW2 = W(true);
                if (iW2 != 34) {
                    this.V = 9;
                    return 9;
                }
                if (iW2 != 39) {
                    g();
                    this.V = 8;
                    return 8;
                }
                if (iW2 != 44 || iW2 == 59) {
                    i2 = 1;
                } else {
                    if (iW2 == 91) {
                        this.V = 3;
                        return 3;
                    }
                    if (iW2 != 93) {
                        if (iW2 == 123) {
                            this.V = 1;
                            return 1;
                        }
                        int i17 = this.R - 1;
                        this.R = i17;
                        char c3 = cArr[i17];
                        if (c3 == 't' || c3 == 'T') {
                            str = "true";
                            str2 = "TRUE";
                            i3 = 5;
                        } else {
                            if (c3 != 'f' && c3 != 'F') {
                                if (c3 != 'n' && c3 != 'N') {
                                    i3 = i;
                                    break;
                                }
                                str = "null";
                                str2 = "NULL";
                                i3 = 7;
                                if (i3 != 0) {
                                    return i3;
                                }
                                i4 = this.R;
                                i5 = this.S;
                                i6 = i;
                                i7 = i6;
                                int i18 = i7;
                                z = true;
                                long j = 0;
                                while (true) {
                                    if (i4 + i7 != i5) {
                                        c2 = cArr[i4 + i7];
                                        if (c2 != '+') {
                                            if (c2 != 'E' || c2 == 'e') {
                                                i8 = i5;
                                                i9 = 6;
                                                if (i6 != 2 || i6 == 4) {
                                                    i6 = 5;
                                                    i7++;
                                                    i5 = i8;
                                                    i12 = 1;
                                                }
                                            } else if (c2 == '-') {
                                                i8 = i5;
                                                i9 = 6;
                                                if (i6 == 0) {
                                                    i6 = 1;
                                                    i18 = 1;
                                                } else {
                                                    if (i6 != 5) {
                                                    }
                                                    i6 = i9;
                                                }
                                                i7++;
                                                i5 = i8;
                                                i12 = 1;
                                            } else if (c2 == '.') {
                                                i8 = i5;
                                                i9 = 6;
                                                if (i6 == 2) {
                                                    i6 = 3;
                                                    i7++;
                                                    i5 = i8;
                                                    i12 = 1;
                                                }
                                            } else if (c2 >= '0' && c2 <= '9') {
                                                if (i6 == i12 || i6 == 0) {
                                                    i8 = i5;
                                                    i9 = 6;
                                                    j = -(c2 - '0');
                                                    i6 = 2;
                                                } else if (i6 != 2) {
                                                    i8 = i5;
                                                    if (i6 == 3) {
                                                        i9 = 6;
                                                        i6 = 4;
                                                    } else {
                                                        i9 = 6;
                                                        if (i6 == 5 || i6 == 6) {
                                                            i6 = 7;
                                                        }
                                                    }
                                                } else if (j != 0) {
                                                    i8 = i5;
                                                    long j2 = (10 * j) - ((long) (c2 - '0'));
                                                    z &= j > -922337203685477580L || (j == -922337203685477580L && j2 < j);
                                                    j = j2;
                                                    i9 = 6;
                                                }
                                                i7++;
                                                i5 = i8;
                                                i12 = 1;
                                            } else if (!N(c2)) {
                                                i11 = 2;
                                                if (i6 != 2) {
                                                    if (i6 != i11 || i6 == 4 || i6 == 7) {
                                                        this.X = i7;
                                                        i10 = 16;
                                                        this.V = 16;
                                                    }
                                                } else if (z || ((j == Long.MIN_VALUE && i18 == 0) || (j == 0 && i18 != 0))) {
                                                    i11 = 2;
                                                    if (i6 != i11) {
                                                    }
                                                    this.X = i7;
                                                    i10 = 16;
                                                    this.V = 16;
                                                } else {
                                                    if (i18 == 0) {
                                                        j = -j;
                                                    }
                                                    this.W = j;
                                                    this.R += i7;
                                                    i10 = 15;
                                                    this.V = 15;
                                                }
                                            }
                                            if (i10 != 0) {
                                                return i10;
                                            }
                                            if (N(cArr[this.R])) {
                                                v0("Expected value");
                                                throw null;
                                            }
                                            g();
                                            this.V = 10;
                                            return 10;
                                        }
                                        i8 = i5;
                                        i9 = 6;
                                        if (i6 != 5) {
                                        }
                                        i6 = i9;
                                        i7++;
                                        i5 = i8;
                                        i12 = 1;
                                    } else if (i7 != cArr.length) {
                                        if (!C(i7 + 1)) {
                                            int i19 = this.R;
                                            i5 = this.S;
                                            i4 = i19;
                                            c2 = cArr[i4 + i7];
                                            if (c2 != '+') {
                                                if (c2 != 'E') {
                                                    i8 = i5;
                                                    i9 = 6;
                                                    if (i6 != 2) {
                                                    }
                                                    i6 = 5;
                                                    i7++;
                                                    i5 = i8;
                                                    i12 = 1;
                                                } else {
                                                    i8 = i5;
                                                    i9 = 6;
                                                    if (i6 != 2) {
                                                    }
                                                    i6 = 5;
                                                    i7++;
                                                    i5 = i8;
                                                    i12 = 1;
                                                }
                                                if (i10 != 0) {
                                                    return i10;
                                                }
                                                if (N(cArr[this.R])) {
                                                    v0("Expected value");
                                                    throw null;
                                                }
                                                g();
                                                this.V = 10;
                                                return 10;
                                            }
                                            i8 = i5;
                                            i9 = 6;
                                            if (i6 != 5) {
                                            }
                                            i6 = i9;
                                            i7++;
                                            i5 = i8;
                                            i12 = 1;
                                        }
                                        i11 = 2;
                                        if (i6 != 2) {
                                            if (i6 != i11) {
                                            }
                                            this.X = i7;
                                            i10 = 16;
                                            this.V = 16;
                                        } else {
                                            if (z) {
                                            }
                                            i11 = 2;
                                            if (i6 != i11) {
                                            }
                                            this.X = i7;
                                            i10 = 16;
                                            this.V = 16;
                                        }
                                        if (i10 != 0) {
                                            return i10;
                                        }
                                        if (N(cArr[this.R])) {
                                            v0("Expected value");
                                            throw null;
                                        }
                                        g();
                                        this.V = 10;
                                        return 10;
                                    }
                                    i10 = 0;
                                    if (i10 != 0) {
                                        return i10;
                                    }
                                    if (N(cArr[this.R])) {
                                        v0("Expected value");
                                        throw null;
                                    }
                                    g();
                                    this.V = 10;
                                    return 10;
                                }
                            }
                            str = "false";
                            str2 = "FALSE";
                            i3 = 6;
                        }
                        int length = str.length();
                        int i20 = 1;
                        while (true) {
                            if (i20 >= length) {
                                if ((this.R + length >= this.S && !C(length + 1)) || !N(cArr[this.R + length])) {
                                    this.R += length;
                                    this.V = i3;
                                    break;
                                }
                                break;
                            }
                            if ((this.R + i20 < this.S || C(i20 + 1)) && ((c = cArr[this.R + i20]) == str.charAt(i20) || c == str2.charAt(i20))) {
                                i20++;
                            }
                            i3 = i;
                            break;
                        }
                        if (i3 != 0) {
                            return i3;
                        }
                        i4 = this.R;
                        i5 = this.S;
                        i6 = i;
                        i7 = i6;
                        int i110 = i7;
                        z = true;
                        long j3 = 0;
                        while (true) {
                            if (i4 + i7 != i5) {
                                c2 = cArr[i4 + i7];
                                if (c2 != '+') {
                                    if (c2 != 'E') {
                                        i8 = i5;
                                        i9 = 6;
                                        if (i6 != 2) {
                                        }
                                        i6 = 5;
                                        i7++;
                                        i5 = i8;
                                        i12 = 1;
                                    } else {
                                        i8 = i5;
                                        i9 = 6;
                                        if (i6 != 2) {
                                        }
                                        i6 = 5;
                                        i7++;
                                        i5 = i8;
                                        i12 = 1;
                                    }
                                    if (i10 != 0) {
                                        return i10;
                                    }
                                    if (N(cArr[this.R])) {
                                        v0("Expected value");
                                        throw null;
                                    }
                                    g();
                                    this.V = 10;
                                    return 10;
                                }
                                i8 = i5;
                                i9 = 6;
                                if (i6 != 5) {
                                }
                                i6 = i9;
                                i7++;
                                i5 = i8;
                                i12 = 1;
                            } else if (i7 != cArr.length) {
                                if (!C(i7 + 1)) {
                                    int i111 = this.R;
                                    i5 = this.S;
                                    i4 = i111;
                                    c2 = cArr[i4 + i7];
                                    if (c2 != '+') {
                                        if (c2 != 'E') {
                                            i8 = i5;
                                            i9 = 6;
                                            if (i6 != 2) {
                                            }
                                            i6 = 5;
                                            i7++;
                                            i5 = i8;
                                            i12 = 1;
                                        } else {
                                            i8 = i5;
                                            i9 = 6;
                                            if (i6 != 2) {
                                            }
                                            i6 = 5;
                                            i7++;
                                            i5 = i8;
                                            i12 = 1;
                                        }
                                        if (i10 != 0) {
                                            return i10;
                                        }
                                        if (N(cArr[this.R])) {
                                            v0("Expected value");
                                            throw null;
                                        }
                                        g();
                                        this.V = 10;
                                        return 10;
                                    }
                                    i8 = i5;
                                    i9 = 6;
                                    if (i6 != 5) {
                                    }
                                    i6 = i9;
                                    i7++;
                                    i5 = i8;
                                    i12 = 1;
                                }
                                i11 = 2;
                                if (i6 != 2) {
                                    if (i6 != i11) {
                                    }
                                    this.X = i7;
                                    i10 = 16;
                                    this.V = 16;
                                } else {
                                    if (z) {
                                    }
                                    i11 = 2;
                                    if (i6 != i11) {
                                    }
                                    this.X = i7;
                                    i10 = 16;
                                    this.V = 16;
                                }
                                if (i10 != 0) {
                                    return i10;
                                }
                                if (N(cArr[this.R])) {
                                    v0("Expected value");
                                    throw null;
                                }
                                g();
                                this.V = 10;
                                return 10;
                            }
                            i10 = 0;
                            if (i10 != 0) {
                                return i10;
                            }
                            if (N(cArr[this.R])) {
                                v0("Expected value");
                                throw null;
                            }
                            g();
                            this.V = 10;
                            return 10;
                        }
                    }
                    i2 = 1;
                    if (i14 == 1) {
                        this.V = 4;
                        return 4;
                    }
                }
                if (i14 == i2 && i14 != 2) {
                    v0("Unexpected value");
                    throw null;
                }
                g();
                this.R -= i2;
                this.V = 7;
                return 7;
            }
            iArr[i13] = 5;
            int iW5 = W(true);
            if (iW5 != 58) {
                if (iW5 != 61) {
                    v0("Expected ':'");
                    throw null;
                }
                g();
                if (this.R < this.S || C(1)) {
                    int i21 = this.R;
                    if (cArr[i21] == '>') {
                        this.R = i21 + 1;
                    }
                }
            }
        }
        i = 0;
        iW2 = W(true);
        if (iW2 != 34) {
            this.V = 9;
            return 9;
        }
        if (iW2 != 39) {
            g();
            this.V = 8;
            return 8;
        }
        if (iW2 != 44) {
            i2 = 1;
        } else {
            i2 = 1;
        }
        if (i14 == i2) {
        }
        g();
        this.R -= i2;
        this.V = 7;
        return 7;
    }

    public IE0 s0() {
        int iM = this.V;
        if (iM == 0) {
            iM = m();
        }
        switch (iM) {
            case 1:
                return IE0.Q;
            case 2:
                return IE0.R;
            case 3:
                return IE0.O;
            case 4:
                return IE0.P;
            case 5:
            case 6:
                return IE0.V;
            case 7:
                return IE0.W;
            case 8:
            case 9:
            case 10:
            case 11:
                return IE0.T;
            case 12:
            case TYPE_UINT32_VALUE:
            case TYPE_ENUM_VALUE:
                return IE0.S;
            case TYPE_SFIXED32_VALUE:
            case 16:
                return IE0.U;
            case TYPE_SINT32_VALUE:
                return IE0.X;
            default:
                throw new AssertionError();
        }
    }

    public final void t0(int i) {
        int i2 = this.a0;
        int[] iArr = this.Z;
        if (i2 == iArr.length) {
            int i3 = i2 * 2;
            this.Z = Arrays.copyOf(iArr, i3);
            this.c0 = Arrays.copyOf(this.c0, i3);
            this.b0 = (String[]) Arrays.copyOf(this.b0, i3);
        }
        int[] iArr2 = this.Z;
        int i4 = this.a0;
        this.a0 = i4 + 1;
        iArr2[i4] = i;
    }

    public String toString() {
        return getClass().getSimpleName() + O();
    }

    public final void u0() {
        char c;
        do {
            if (this.R >= this.S && !C(1)) {
                return;
            }
            int i = this.R;
            int i2 = i + 1;
            this.R = i2;
            c = this.Q[i];
            if (c == '\n') {
                this.T++;
                this.U = i2;
                return;
            }
        } while (c != '\r');
    }

    public final void v0(String str) throws AU0 {
        throw new AU0(str + O());
    }

    public void w() {
        int iM = this.V;
        if (iM == 0) {
            iM = m();
        }
        if (iM != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + s0() + O());
        }
        int i = this.a0;
        this.a0 = i - 1;
        int[] iArr = this.c0;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.V = 0;
    }

    public void y() {
        int iM = this.V;
        if (iM == 0) {
            iM = m();
        }
        if (iM != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + s0() + O());
        }
        int i = this.a0;
        int i2 = i - 1;
        this.a0 = i2;
        this.b0[i2] = null;
        int[] iArr = this.c0;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.V = 0;
    }
}
