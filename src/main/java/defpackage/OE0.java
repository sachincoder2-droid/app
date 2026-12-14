package defpackage;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class OE0 implements Closeable, Flushable {
    public static final String[] V = new String[128];
    public final Writer O;
    public int[] P;
    public int Q;
    public final String R;
    public boolean S;
    public String T;
    public final boolean U;

    static {
        for (int i = 0; i <= 31; i++) {
            V[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = V;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public OE0(Writer writer) {
        int[] iArr = new int[32];
        this.P = iArr;
        this.Q = 0;
        if (iArr.length == 0) {
            this.P = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.P;
        int i = this.Q;
        this.Q = i + 1;
        iArr2[i] = 6;
        this.R = ":";
        this.U = true;
        if (writer == null) {
            throw new NullPointerException("out == null");
        }
        this.O = writer;
    }

    public void C(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.T != null) {
            throw new IllegalStateException();
        }
        if (this.Q == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.T = str;
    }

    public OE0 F() throws IOException {
        if (this.T != null) {
            if (!this.U) {
                this.T = null;
                return this;
            }
            c0();
        }
        c();
        this.O.write("null");
        return this;
    }

    public final int H() {
        int i = this.Q;
        if (i != 0) {
            return this.P[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d  */
    public final void N(String str) throws IOException {
        String str2;
        String[] strArr = V;
        Writer writer = this.O;
        writer.write(34);
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i < i2) {
                        writer.write(str, i, i2 - i);
                    }
                    writer.write(str2);
                    i = i2 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                    writer.write(str, i, i2 - i);
                }
                writer.write(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            writer.write(str, i, length - i);
        }
        writer.write(34);
    }

    public void O(long j) throws IOException {
        c0();
        c();
        this.O.write(Long.toString(j));
    }

    public void Q(Boolean bool) throws IOException {
        if (bool == null) {
            F();
            return;
        }
        c0();
        c();
        this.O.write(bool.booleanValue() ? "true" : "false");
    }

    public void U(Number number) throws IOException {
        if (number == null) {
            F();
            return;
        }
        c0();
        String string = number.toString();
        if (this.S || !(string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            c();
            this.O.append((CharSequence) string);
        } else {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
        }
    }

    public void V(String str) throws IOException {
        if (str == null) {
            F();
            return;
        }
        c0();
        c();
        N(str);
    }

    public void W(boolean z) throws IOException {
        c0();
        c();
        this.O.write(z ? "true" : "false");
    }

    public final void c() throws IOException {
        int iH = H();
        if (iH == 1) {
            this.P[this.Q - 1] = 2;
            return;
        }
        Writer writer = this.O;
        if (iH == 2) {
            writer.append(',');
            return;
        }
        if (iH == 4) {
            writer.append((CharSequence) this.R);
            this.P[this.Q - 1] = 5;
            return;
        }
        if (iH != 6) {
            if (iH != 7) {
                throw new IllegalStateException("Nesting problem.");
            }
            if (!this.S) {
                throw new IllegalStateException("JSON must have only one top-level value.");
            }
        }
        this.P[this.Q - 1] = 7;
    }

    public final void c0() throws IOException {
        if (this.T != null) {
            int iH = H();
            if (iH == 5) {
                this.O.write(44);
            } else if (iH != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            this.P[this.Q - 1] = 4;
            N(this.T);
            this.T = null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.O.close();
        int i = this.Q;
        if (i > 1 || (i == 1 && this.P[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.Q = 0;
    }

    public void d() throws IOException {
        c0();
        c();
        int i = this.Q;
        int[] iArr = this.P;
        if (i == iArr.length) {
            this.P = Arrays.copyOf(iArr, i * 2);
        }
        int[] iArr2 = this.P;
        int i2 = this.Q;
        this.Q = i2 + 1;
        iArr2[i2] = 1;
        this.O.write(91);
    }

    public void flush() throws IOException {
        if (this.Q == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.O.flush();
    }

    public void g() throws IOException {
        c0();
        c();
        int i = this.Q;
        int[] iArr = this.P;
        if (i == iArr.length) {
            this.P = Arrays.copyOf(iArr, i * 2);
        }
        int[] iArr2 = this.P;
        int i2 = this.Q;
        this.Q = i2 + 1;
        iArr2[i2] = 3;
        this.O.write(123);
    }

    public final void m(int i, int i2, char c) throws IOException {
        int iH = H();
        if (iH != i2 && iH != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.T == null) {
            this.Q--;
            this.O.write(c);
        } else {
            throw new IllegalStateException("Dangling name: " + this.T);
        }
    }

    public void w() throws IOException {
        m(1, 2, ']');
    }

    public void y() throws IOException {
        m(3, 5, '}');
    }
}
