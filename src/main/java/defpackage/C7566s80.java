package defpackage;

import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: s80, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7566s80 {
    public final int a;
    public final int b;
    public final long c;
    public final byte[] d;

    public C7566s80(byte[] bArr, int i, int i2) {
        this(-1L, bArr, i, i2);
    }

    public static C7566s80 a(String str) {
        byte[] bytes = str.concat("\u0000").getBytes(C8370v80.c0);
        return new C7566s80(bytes, 2, bytes.length);
    }

    public static C7566s80 b(long j, ByteOrder byteOrder) {
        return c(new long[]{j}, byteOrder);
    }

    public static C7566s80 c(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C8370v80.R[4] * jArr.length]);
        byteBufferWrap.order(byteOrder);
        for (long j : jArr) {
            byteBufferWrap.putInt((int) j);
        }
        return new C7566s80(byteBufferWrap.array(), 4, jArr.length);
    }

    public static C7566s80 d(C8102u80[] c8102u80Arr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C8370v80.R[5] * c8102u80Arr.length]);
        byteBufferWrap.order(byteOrder);
        for (C8102u80 c8102u80 : c8102u80Arr) {
            byteBufferWrap.putInt((int) c8102u80.a);
            byteBufferWrap.putInt((int) c8102u80.b);
        }
        return new C7566s80(byteBufferWrap.array(), 5, c8102u80Arr.length);
    }

    public static C7566s80 e(int i, ByteOrder byteOrder) {
        return f(new int[]{i}, byteOrder);
    }

    public static C7566s80 f(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C8370v80.R[3] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i : iArr) {
            byteBufferWrap.putShort((short) i);
        }
        return new C7566s80(byteBufferWrap.array(), 3, iArr.length);
    }

    public final double g(ByteOrder byteOrder) {
        Object objJ = j(byteOrder);
        if (objJ == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (objJ instanceof String) {
            return Double.parseDouble((String) objJ);
        }
        if (objJ instanceof long[]) {
            long[] jArr = (long[]) objJ;
            if (jArr.length == 1) {
                return jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objJ instanceof int[]) {
            int[] iArr = (int[]) objJ;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objJ instanceof double[]) {
            double[] dArr = (double[]) objJ;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objJ instanceof C8102u80[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        C8102u80[] c8102u80Arr = (C8102u80[]) objJ;
        if (c8102u80Arr.length != 1) {
            throw new NumberFormatException("There are more than one component");
        }
        C8102u80 c8102u80 = c8102u80Arr[0];
        return c8102u80.a / c8102u80.b;
    }

    public final int h(ByteOrder byteOrder) throws Throwable {
        Object objJ = j(byteOrder);
        if (objJ == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (objJ instanceof String) {
            return Integer.parseInt((String) objJ);
        }
        if (objJ instanceof long[]) {
            long[] jArr = (long[]) objJ;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objJ instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) objJ;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    public final String i(ByteOrder byteOrder) throws Throwable {
        Object objJ = j(byteOrder);
        if (objJ == null) {
            return null;
        }
        if (objJ instanceof String) {
            return (String) objJ;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (objJ instanceof long[]) {
            long[] jArr = (long[]) objJ;
            while (i < jArr.length) {
                sb.append(jArr[i]);
                i++;
                if (i != jArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objJ instanceof int[]) {
            int[] iArr = (int[]) objJ;
            while (i < iArr.length) {
                sb.append(iArr[i]);
                i++;
                if (i != iArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objJ instanceof double[]) {
            double[] dArr = (double[]) objJ;
            while (i < dArr.length) {
                sb.append(dArr[i]);
                i++;
                if (i != dArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (!(objJ instanceof C8102u80[])) {
            return null;
        }
        C8102u80[] c8102u80Arr = (C8102u80[]) objJ;
        while (i < c8102u80Arr.length) {
            sb.append(c8102u80Arr[i].a);
            sb.append('/');
            sb.append(c8102u80Arr[i].b);
            i++;
            if (i != c8102u80Arr.length) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r13v17, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v18, types: [java.io.Serializable, long[]] */
    /* JADX WARN: Type inference failed for: r13v19, types: [java.io.Serializable, u80[]] */
    /* JADX WARN: Type inference failed for: r13v20, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v21, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v22, types: [java.io.Serializable, u80[]] */
    /* JADX WARN: Type inference failed for: r13v23, types: [double[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v24, types: [double[], java.io.Serializable] */
    public final Serializable j(ByteOrder byteOrder) throws Throwable {
        C7298r80 c7298r80;
        byte b;
        int length = 0;
        byte[] bArr = this.d;
        C7298r80 c7298r81 = null;
        try {
            c7298r80 = new C7298r80(bArr);
            try {
                c7298r80.P = byteOrder;
                int i = this.a;
                int i2 = this.b;
                switch (i) {
                    case 1:
                    case 6:
                        if (bArr.length != 1 || (b = bArr[0]) < 0 || b > 1) {
                            String str = new String(bArr, C8370v80.c0);
                            try {
                                c7298r80.close();
                                break;
                            } catch (IOException unused) {
                            }
                            return str;
                        }
                        String str2 = new String(new char[]{(char) (b + 48)});
                        try {
                            c7298r80.close();
                            break;
                        } catch (IOException unused2) {
                        }
                        return str2;
                    case 2:
                    case 7:
                        if (i2 >= C8370v80.S.length) {
                            int i3 = 0;
                            while (true) {
                                byte[] bArr2 = C8370v80.S;
                                if (i3 >= bArr2.length) {
                                    length = bArr2.length;
                                } else if (bArr[i3] == bArr2[i3]) {
                                    i3++;
                                }
                            }
                        }
                        StringBuilder sb = new StringBuilder();
                        try {
                            while (length < i2) {
                                byte b2 = bArr[length];
                                if (b2 == 0) {
                                    String string = sb.toString();
                                    c7298r80.close();
                                    return string;
                                }
                                if (b2 >= 32) {
                                    sb.append((char) b2);
                                } else {
                                    sb.append('?');
                                }
                                length++;
                            }
                            c7298r80.close();
                            break;
                        } catch (IOException unused3) {
                        }
                        String string2 = sb.toString();
                        return string2;
                    case 3:
                        ?? r13 = new int[i2];
                        while (length < i2) {
                            r13[length] = c7298r80.readUnsignedShort();
                            length++;
                        }
                        try {
                            c7298r80.close();
                            break;
                        } catch (IOException unused4) {
                        }
                        return r13;
                    case 4:
                        ?? r14 = new long[i2];
                        while (length < i2) {
                            r14[length] = ((long) c7298r80.readInt()) & 4294967295L;
                            length++;
                        }
                        try {
                            c7298r80.close();
                            break;
                        } catch (IOException unused5) {
                        }
                        return r14;
                    case 5:
                        ?? r15 = new C8102u80[i2];
                        while (length < i2) {
                            r15[length] = new C8102u80(((long) c7298r80.readInt()) & 4294967295L, ((long) c7298r80.readInt()) & 4294967295L);
                            length++;
                        }
                        try {
                            c7298r80.close();
                            break;
                        } catch (IOException unused6) {
                        }
                        return r15;
                    case 8:
                        ?? r16 = new int[i2];
                        while (length < i2) {
                            r16[length] = c7298r80.readShort();
                            length++;
                        }
                        try {
                            c7298r80.close();
                            break;
                        } catch (IOException unused7) {
                        }
                        return r16;
                    case 9:
                        ?? r17 = new int[i2];
                        while (length < i2) {
                            r17[length] = c7298r80.readInt();
                            length++;
                        }
                        try {
                            c7298r80.close();
                            break;
                        } catch (IOException unused8) {
                        }
                        return r17;
                    case 10:
                        ?? r18 = new C8102u80[i2];
                        while (length < i2) {
                            r18[length] = new C8102u80(c7298r80.readInt(), c7298r80.readInt());
                            length++;
                        }
                        try {
                            c7298r80.close();
                            break;
                        } catch (IOException unused9) {
                        }
                        return r18;
                    case 11:
                        ?? r19 = new double[i2];
                        while (length < i2) {
                            r19[length] = c7298r80.readFloat();
                            length++;
                        }
                        try {
                            c7298r80.close();
                            break;
                        } catch (IOException unused10) {
                        }
                        return r19;
                    case 12:
                        ?? r110 = new double[i2];
                        while (length < i2) {
                            r110[length] = c7298r80.readDouble();
                            length++;
                        }
                        try {
                            c7298r80.close();
                            break;
                        } catch (IOException unused11) {
                        }
                        return r110;
                    default:
                        try {
                            c7298r80.close();
                            break;
                        } catch (IOException unused12) {
                        }
                        return null;
                }
            } catch (IOException unused13) {
                if (c7298r80 != null) {
                    try {
                        c7298r80.close();
                    } catch (IOException unused14) {
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                c7298r81 = c7298r80;
                if (c7298r81 != null) {
                    try {
                        c7298r81.close();
                    } catch (IOException unused15) {
                    }
                }
                throw th;
            }
        } catch (IOException unused16) {
            c7298r80 = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(C8370v80.Q[this.a]);
        sb.append(", data length:");
        return AbstractC3708dj.l(sb, this.d.length, ")");
    }

    public C7566s80(long j, byte[] bArr, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = bArr;
    }
}
