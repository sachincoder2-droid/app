package defpackage;

import android.os.Build;
import android.widget.EdgeEffect;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public abstract class N53 {
    public static final byte[] a = {77, 86, 80, 49};
    public static C6986pz0 b;

    public static int a(int i) {
        if (i >= 29936) {
            int i2 = 30000 - i;
            return 2050 - (i2 <= 50 ? i2 : 50);
        }
        if (i > -29936) {
            return AbstractC9316yf3.i(i, -1900, 1900);
        }
        int i3 = i + 30000;
        if (i3 > 50) {
            i3 = 50;
        }
        return (-2000) - (50 - i3);
    }

    public static float b(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return AbstractC8618w40.b(edgeEffect);
        }
        return 0.0f;
    }

    public static float c(EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 31) {
            return AbstractC8618w40.c(edgeEffect, f, f2);
        }
        AbstractC8350v40.a(edgeEffect, f, f2);
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v23 */
    public static InterfaceC0408Dx1 d(BufferedInputStream bufferedInputStream, byte[] bArr, String str, long j, O2 o2) throws Throwable {
        Throwable th;
        byte[] bArr2;
        GeneralSecurityException generalSecurityException;
        byte[] bArr3;
        byte[] bArr4;
        byte[] bArr5;
        byte[] bArr6;
        IOException iOException;
        byte[] bArr7;
        byte[] bArr8;
        BufferedInputStream bufferedInputStream2 = bufferedInputStream;
        if (bArr.length != 32) {
            return new C0200Bx1(8, AbstractC1329Mu.g("key is ", bArr.length, " bytes"));
        }
        Inflater inflater = new Inflater();
        byte[] bArr9 = 28;
        try {
            try {
                byte[] bArr10 = new byte[28];
                if (!f(bufferedInputStream2, bArr10, 28)) {
                    C0200Bx1 c0200Bx1 = new C0200Bx1(1, "shorter than a header");
                    inflater.end();
                    return c0200Bx1;
                }
                for (int i = 0; i < 4; i++) {
                    if (bArr10[i] != a[i]) {
                        C0200Bx1 c0200Bx2 = new C0200Bx1(1, "no magic");
                        inflater.end();
                        return c0200Bx2;
                    }
                }
                int i2 = bArr10[4] & 255;
                int i3 = bArr10[5] & 255;
                if (i2 != 1) {
                    C0200Bx1 c0200Bx3 = new C0200Bx1(2, "format " + i2);
                    inflater.end();
                    return c0200Bx3;
                }
                if (i3 != 1) {
                    C0200Bx1 c0200Bx4 = new C0200Bx1(2, "method " + i3);
                    inflater.end();
                    return c0200Bx4;
                }
                int iG = g(bArr10);
                long jH = h(8, bArr10);
                long jI = i(bArr10);
                if (iG >= 1 && iG <= 1023 && jH >= 1024 && jH <= 4194304 && jI > 0) {
                    int i4 = iG + 28;
                    byte[] bArr11 = new byte[i4];
                    System.arraycopy(bArr10, 0, bArr11, 0, 28);
                    byte[] bArr12 = new byte[iG];
                    if (!f(bufferedInputStream2, bArr12, iG)) {
                        C0200Bx1 c0200Bx5 = new C0200Bx1(1, "truncated name");
                        inflater.end();
                        return c0200Bx5;
                    }
                    System.arraycopy(bArr12, 0, bArr11, 28, iG);
                    String str2 = new String(bArr12, SD.a);
                    if (!AbstractC2894ag3.b(str2, str)) {
                        C0200Bx1 c0200Bx6 = new C0200Bx1(3, "is '" + AbstractC5868ln2.p0(60, str2) + "'");
                        inflater.end();
                        return c0200Bx6;
                    }
                    if (jI != j) {
                        C0200Bx1 c0200Bx7 = new C0200Bx1(3, "plaintext size " + jI);
                        inflater.end();
                        return c0200Bx7;
                    }
                    int i5 = (int) jH;
                    long j2 = i5;
                    long j3 = ((jI + j2) - 1) / j2;
                    int i6 = i5 + (i5 >> 8) + 80;
                    byte[] bArr13 = new byte[i6];
                    byte[] bArr14 = new byte[i6];
                    long j4 = j2;
                    try {
                        byte[] bArr15 = new byte[Math.min(i5, 262144)];
                        try {
                            try {
                                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
                                byte[] bArr16 = new byte[12];
                                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                                byte[] bArr17 = bArr13;
                                SecretKeySpec secretKeySpec2 = secretKeySpec;
                                System.arraycopy(bArr10, 20, bArr16, 0, 8);
                                byte[] bArr18 = new byte[iG + 33];
                                System.arraycopy(bArr11, 0, bArr18, 0, i4);
                                byte[] bArr19 = new byte[4];
                                long j5 = 0;
                                long j6 = 0;
                                while (j5 < j3) {
                                    long j7 = j3 - 1;
                                    int i7 = i4;
                                    byte b2 = j5 == j7 ? (byte) 1 : (byte) 0;
                                    if (!f(bufferedInputStream2, bArr19, 4)) {
                                        C0200Bx1 c0200Bx8 = new C0200Bx1(5, "ends before chunk " + j5 + " of " + j3);
                                        AbstractC0450Ei.t(bArr14);
                                        AbstractC0450Ei.t(bArr15);
                                        inflater.end();
                                        return c0200Bx8;
                                    }
                                    long j8 = j3;
                                    byte[] bArr20 = bArr16;
                                    long jH2 = h(0, bArr19);
                                    byte[] bArr21 = bArr19;
                                    if (jH2 < 16 || jH2 > i6) {
                                        C0200Bx1 c0200Bx9 = new C0200Bx1(5, "chunk " + j5 + " length " + jH2);
                                        AbstractC0450Ei.t(bArr14);
                                        AbstractC0450Ei.t(bArr15);
                                        inflater.end();
                                        return c0200Bx9;
                                    }
                                    int i8 = (int) jH2;
                                    byte[] bArr22 = bArr17;
                                    if (!f(bufferedInputStream2, bArr22, i8)) {
                                        C0200Bx1 c0200Bx10 = new C0200Bx1(5, "chunk " + j5 + " is cut short");
                                        AbstractC0450Ei.t(bArr14);
                                        AbstractC0450Ei.t(bArr15);
                                        inflater.end();
                                        return c0200Bx10;
                                    }
                                    byte[] bArr23 = bArr20;
                                    e(bArr23, j5, 8);
                                    e(bArr18, j5, i7);
                                    bArr18[iG + 32] = b2;
                                    try {
                                        int i9 = i6;
                                        int i10 = iG;
                                        Cipher cipher2 = cipher;
                                        SecretKeySpec secretKeySpec3 = secretKeySpec2;
                                        cipher2.init(2, secretKeySpec3, new GCMParameterSpec(128, bArr23));
                                        cipher2.updateAAD(bArr18);
                                        int iDoFinal = cipher2.doFinal(bArr22, 0, i8, bArr14, 0);
                                        long j9 = j4;
                                        long j10 = b2 != 0 ? jI - (j9 * j7) : j9;
                                        inflater.reset();
                                        inflater.setInput(bArr14, 0, iDoFinal);
                                        byte[] bArr24 = bArr22;
                                        long j11 = 0;
                                        while (true) {
                                            if (inflater.finished()) {
                                                bArr24 = bArr24;
                                                break;
                                            }
                                            bArr24 = bArr24;
                                            try {
                                                int iInflate = inflater.inflate(bArr15);
                                                if (iInflate == 0) {
                                                    if (inflater.needsInput() || inflater.needsDictionary()) {
                                                        break;
                                                    }
                                                } else {
                                                    Cipher cipher3 = cipher2;
                                                    byte[] bArr25 = bArr23;
                                                    j11 += (long) iInflate;
                                                    if (j11 > j10) {
                                                        C0200Bx1 c0200Bx11 = new C0200Bx1(5, "chunk " + j5 + " inflates past its size");
                                                        AbstractC0450Ei.t(bArr14);
                                                        AbstractC0450Ei.t(bArr15);
                                                        inflater.end();
                                                        return c0200Bx11;
                                                    }
                                                    try {
                                                        o2.i(iInflate, bArr15);
                                                        bArr23 = bArr25;
                                                        cipher2 = cipher3;
                                                    } catch (Exception e) {
                                                        C0200Bx1 c0200Bx12 = new C0200Bx1(6, e.getClass().getSimpleName());
                                                        AbstractC0450Ei.t(bArr14);
                                                        AbstractC0450Ei.t(bArr15);
                                                        inflater.end();
                                                        return c0200Bx12;
                                                    }
                                                }
                                            } catch (DataFormatException unused) {
                                                C0200Bx1 c0200Bx13 = new C0200Bx1(5, "chunk " + j5 + " does not inflate");
                                                AbstractC0450Ei.t(bArr14);
                                                AbstractC0450Ei.t(bArr15);
                                                inflater.end();
                                                return c0200Bx13;
                                            }
                                        }
                                        Cipher cipher4 = cipher2;
                                        byte[] bArr26 = bArr23;
                                        if (inflater.finished() && j11 == j10 && inflater.getRemaining() == 0) {
                                            j6 += j11;
                                            j5++;
                                            bufferedInputStream2 = bufferedInputStream;
                                            secretKeySpec2 = secretKeySpec3;
                                            bArr18 = bArr18;
                                            bArr16 = bArr26;
                                            i6 = i9;
                                            iG = i10;
                                            i4 = i7;
                                            cipher = cipher4;
                                            j3 = j8;
                                            bArr19 = bArr21;
                                            bArr17 = bArr24;
                                            j4 = j9;
                                        }
                                        C0200Bx1 c0200Bx14 = new C0200Bx1(5, "chunk " + j5 + " is " + j11 + " bytes, not " + j10);
                                        AbstractC0450Ei.t(bArr14);
                                        AbstractC0450Ei.t(bArr15);
                                        inflater.end();
                                        return c0200Bx14;
                                    } catch (AEADBadTagException unused2) {
                                        C0200Bx1 c0200Bx15 = new C0200Bx1(4, "chunk " + j5 + " of " + j8);
                                        AbstractC0450Ei.t(bArr14);
                                        AbstractC0450Ei.t(bArr15);
                                        inflater.end();
                                        return c0200Bx15;
                                    }
                                }
                                long j12 = j6;
                                if (bufferedInputStream.read() != -1) {
                                    C0200Bx1 c0200Bx16 = new C0200Bx1(5, "bytes after the last chunk");
                                    AbstractC0450Ei.t(bArr14);
                                    AbstractC0450Ei.t(bArr15);
                                    inflater.end();
                                    return c0200Bx16;
                                }
                                InterfaceC0408Dx1 c0304Cx1 = j12 == jI ? new C0304Cx1(j12) : new C0200Bx1(5, j12 + " of " + jI + " bytes");
                                AbstractC0450Ei.t(bArr14);
                                AbstractC0450Ei.t(bArr15);
                                inflater.end();
                                return c0304Cx1;
                            } catch (OutOfMemoryError unused3) {
                                bArr6 = bArr14;
                                bArr5 = bArr15;
                                C0200Bx1 c0200Bx17 = new C0200Bx1(6, "out of memory");
                                if (bArr6 != null) {
                                    AbstractC0450Ei.t(bArr6);
                                }
                                if (bArr5 != null) {
                                    AbstractC0450Ei.t(bArr5);
                                }
                                inflater.end();
                                return c0200Bx17;
                            } catch (Throwable th2) {
                                th = th2;
                                bArr2 = bArr14;
                                bArr9 = bArr15;
                                if (bArr2 != null) {
                                    AbstractC0450Ei.t(bArr2);
                                }
                                if (bArr9 != 0) {
                                    AbstractC0450Ei.t(bArr9);
                                }
                                inflater.end();
                                throw th;
                            }
                        } catch (IOException e2) {
                            iOException = e2;
                            bArr8 = bArr14;
                            bArr7 = bArr15;
                            C0200Bx1 c0200Bx18 = new C0200Bx1(7, iOException.getClass().getSimpleName());
                            if (bArr8 != null) {
                                AbstractC0450Ei.t(bArr8);
                            }
                            if (bArr7 != null) {
                                AbstractC0450Ei.t(bArr7);
                            }
                            inflater.end();
                            return c0200Bx18;
                        } catch (GeneralSecurityException e3) {
                            generalSecurityException = e3;
                            bArr4 = bArr14;
                            bArr3 = bArr15;
                            C0200Bx1 c0200Bx19 = new C0200Bx1(8, generalSecurityException.getClass().getSimpleName());
                            if (bArr4 != null) {
                                AbstractC0450Ei.t(bArr4);
                            }
                            if (bArr3 != null) {
                                AbstractC0450Ei.t(bArr3);
                            }
                            inflater.end();
                            return c0200Bx19;
                        }
                    } catch (IOException e4) {
                        iOException = e4;
                        bArr8 = bArr14;
                        bArr7 = null;
                    } catch (OutOfMemoryError unused4) {
                        bArr6 = bArr14;
                        bArr5 = null;
                    } catch (GeneralSecurityException e5) {
                        generalSecurityException = e5;
                        bArr4 = bArr14;
                        bArr3 = null;
                    } catch (Throwable th3) {
                        th = th3;
                        bArr2 = bArr14;
                        bArr9 = 0;
                    }
                }
                C0200Bx1 c0200Bx20 = new C0200Bx1(1, "header out of range");
                inflater.end();
                return c0200Bx20;
            } catch (IOException e6) {
                iOException = e6;
                bArr7 = null;
                bArr8 = null;
            } catch (OutOfMemoryError unused5) {
                bArr5 = null;
                bArr6 = null;
            } catch (GeneralSecurityException e7) {
                generalSecurityException = e7;
                bArr3 = null;
                bArr4 = null;
            } catch (Throwable th4) {
                th = th4;
                bArr9 = 0;
                bArr2 = null;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public static void e(byte[] bArr, long j, int i) {
        bArr[i] = (byte) (j >> 24);
        bArr[i + 1] = (byte) (j >> 16);
        bArr[i + 2] = (byte) (j >> 8);
        bArr[i + 3] = (byte) j;
    }

    public static boolean f(BufferedInputStream bufferedInputStream, byte[] bArr, int i) throws IOException {
        int i2;
        int i3 = 0;
        while (i3 < i) {
            try {
                i2 = bufferedInputStream.read(bArr, i3, i - i3);
            } catch (EOFException unused) {
                i2 = -1;
            }
            if (i2 < 0) {
                return false;
            }
            i3 += i2;
        }
        return true;
    }

    public static int g(byte[] bArr) {
        return (bArr[7] & 255) | ((bArr[6] & 255) << 8);
    }

    public static long h(int i, byte[] bArr) {
        return (((long) bArr[i + 3]) & 255) | ((((long) bArr[i]) & 255) << 24) | ((((long) bArr[i + 1]) & 255) << 16) | ((((long) bArr[i + 2]) & 255) << 8);
    }

    public static long i(byte[] bArr) {
        return (h(12, bArr) << 32) | h(16, bArr);
    }
}
