package defpackage;

import android.content.Context;
import androidx.security.crypto.MasterKey;
import java.io.File;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: gl1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4521gl1 {
    public static volatile Context c;
    public static int h;
    public static int i;
    public static volatile Thread j;
    public static boolean k;
    public static InterfaceC7734sl1 m;
    public static boolean n;
    public static boolean o;
    public static C5332jn2 p;
    public static boolean q;
    public static C3985el1 r;
    public static float s;
    public static long t;
    public static final C4521gl1 a = new C4521gl1();
    public static final C3985el1 b = new C3985el1(new byte[0], 0, 0, 0, false);
    public static final C4636hB1 d = new C4636hB1(192000);
    public static final LinkedBlockingQueue e = new LinkedBlockingQueue(64);
    public static final long[] f = new long[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
    public static final long[] g = new long[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
    public static volatile String l = "live";

    public static String a(float f2) {
        return String.format(Locale.ROOT, "%.3f", Arrays.copyOf(new Object[]{Float.valueOf(f2)}, 1));
    }

    public static long c(long j2) {
        C3985el1 c3985el1 = r;
        if (c3985el1 == null) {
            return System.currentTimeMillis();
        }
        return c3985el1.b - (c3985el1.d - j2);
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0175 A[Catch: all -> 0x012c, TryCatch #2 {all -> 0x012c, blocks: (B:78:0x0104, B:80:0x0108, B:82:0x010e, B:85:0x0118, B:87:0x0128, B:92:0x0133, B:94:0x0137, B:96:0x013d, B:98:0x0143, B:110:0x017a, B:114:0x0188, B:113:0x0184, B:99:0x0153, B:101:0x0159, B:105:0x0165, B:108:0x016f, B:109:0x0175), top: B:128:0x0104 }] */
    public final void b(C3985el1 c3985el1) {
        InterfaceC7734sl1 interfaceC7734sl1;
        long j2;
        Object nu1;
        Object nu2;
        C5332jn2 c5332jn2 = null;
        if (c3985el1 == b) {
            if ((m instanceof C7466rl1) || o) {
                m = null;
                n = false;
                o = false;
            }
            InterfaceC7734sl1 interfaceC7734sl2 = m;
            if (interfaceC7734sl2 != null) {
                interfaceC7734sl2.a();
            }
            C5332jn2 c5332jn3 = p;
            if (c5332jn3 != null) {
                c5332jn3.h = false;
                c5332jn3.j = 0;
                c5332jn3.k = 0;
                c5332jn3.l = 0;
            }
            q = false;
            s = 0.0f;
            t = 0L;
            return;
        }
        C6931pl1 c6931pl1 = C8806wl1.b;
        if (c6931pl1.b) {
            r = c3985el1;
            InterfaceC7734sl1 interfaceC7734sl3 = m;
            if (interfaceC7734sl3 != null) {
                interfaceC7734sl1 = interfaceC7734sl3;
            } else if (n) {
                interfaceC7734sl1 = null;
            } else {
                n = true;
                Context context = c;
                if (context == null) {
                    interfaceC7734sl3 = null;
                } else {
                    try {
                        nu2 = C7191qj1.D(context);
                    } catch (Throwable th) {
                        nu2 = new NU1(th);
                    }
                    boolean z = nu2 instanceof NU1;
                    Object obj = nu2;
                    if (z) {
                        obj = null;
                    }
                    interfaceC7734sl3 = (InterfaceC7734sl1) obj;
                    m = interfaceC7734sl3;
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c(interfaceC7734sl3 != null ? AbstractC1258Mc0.j("NAME head src=", interfaceC7734sl3.d(), " thr=", a(interfaceC7734sl3.b())) : "NAME head none - names only by words");
                }
                interfaceC7734sl1 = interfaceC7734sl3;
            }
            if (c3985el1.e) {
                C5332jn2 c5332jn4 = p;
                if (c5332jn4 == null) {
                    Context context2 = c;
                    if (context2 != null) {
                        try {
                            nu1 = new C5332jn2(context2, new C2650Zm0(this, 27), new C3663da(1, this, C4521gl1.class, "segment", "segment(Lcom/getmaya/android/msa/vad/VadSegment;)V", 0, 14));
                        } catch (Throwable th2) {
                            nu1 = new NU1(th2);
                        }
                        c5332jn2 = (C5332jn2) (nu1 instanceof NU1 ? null : nu1);
                        p = c5332jn2;
                    }
                    c5332jn4 = c5332jn2;
                }
                if (c5332jn4 != null) {
                    if (!q) {
                        c5332jn4.d(c3985el1.c);
                        q = true;
                    }
                    byte[] bArr = c3985el1.a;
                    c5332jn4.c(bArr.length, bArr);
                }
            } else {
                q = false;
            }
            if (interfaceC7734sl1 != null) {
                byte[] bArr2 = c3985el1.a;
                float fC = interfaceC7734sl1.c(bArr2.length, bArr2);
                if (c3985el1.e && fC > s) {
                    s = fC;
                }
                if (fC > 0.0f) {
                    float fB = interfaceC7734sl1.b();
                    long j3 = c3985el1.b;
                    boolean z2 = c3985el1.e;
                    synchronized (c6931pl1) {
                        if (fC < fB) {
                            return;
                        }
                        try {
                            if (!c6931pl1.e) {
                                long j4 = c6931pl1.g;
                                if (j4 <= 0 || j3 - j4 > 500) {
                                    long[] jArr = c6931pl1.r;
                                    int i2 = c6931pl1.t;
                                    jArr[i2] = j3;
                                    c6931pl1.t = (i2 + 1) % 16;
                                    int i3 = c6931pl1.s;
                                    if (i3 < 16) {
                                        c6931pl1.s = i3 + 1;
                                    }
                                    if (z2 && c6931pl1.b && c6931pl1.c <= j3) {
                                        if (c6931pl1.l > 0) {
                                            c6931pl1.m = true;
                                            c6931pl1.h = Math.max(c6931pl1.h, j3 + c6931pl1.a);
                                            j2 = c6931pl1.l;
                                        } else {
                                            long j5 = c6931pl1.p;
                                            if (j5 > 0) {
                                                long j6 = j3 - j5;
                                                if (0 > j6 || j6 >= 1001) {
                                                    c6931pl1.d(j3, true);
                                                    j2 = j3 - 2000;
                                                } else {
                                                    c6931pl1.d(j3, j5 - c6931pl1.o <= 1800);
                                                    j2 = c6931pl1.o;
                                                }
                                            } else {
                                                c6931pl1.d(j3, true);
                                                j2 = j3 - 2000;
                                            }
                                        }
                                        long jMin = j2 - 400;
                                        long j7 = c6931pl1.q;
                                        if (j7 >= 0) {
                                            jMin = Math.min(j7, jMin);
                                        }
                                        c6931pl1.q = jMin;
                                    }
                                    long j8 = c3985el1.b;
                                    if (j8 - t > 2000) {
                                        t = j8;
                                        File file2 = AbstractC3806e6.a;
                                        AbstractC0094Ax.y(AbstractC0094Ax.n("NAME spot score=", a(fC), " thr=", a(interfaceC7734sl1.b()), " src="), interfaceC7734sl1.d());
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            }
        }
    }
}
