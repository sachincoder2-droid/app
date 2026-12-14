package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: Oj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1496Oj2 {
    public static volatile C1496Oj2 u;
    public final InterfaceC0139Bi0 a;
    public final Context b;
    public int g;
    public int h;
    public int i;
    public long j;
    public long l;
    public boolean m;
    public int o;
    public boolean q;
    public boolean r;
    public boolean s;
    public final ExecutorService c = Executors.newSingleThreadExecutor(new ThreadFactoryC2989b3(13));
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final Object e = new Object();
    public final float[] f = new float[160000];
    public final AtomicBoolean k = new AtomicBoolean(false);
    public final C8791wi n = new C8791wi();
    public final AtomicBoolean p = new AtomicBoolean(false);
    public volatile boolean t = true;

    public C1496Oj2(Context context, C11 c11) {
        this.a = c11;
        this.b = context.getApplicationContext();
    }

    /* JADX WARN: Code duplicated, block: B:128:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:163:0x0394  */
    /* JADX WARN: Code duplicated, block: B:172:0x03b1 A[Catch: all -> 0x03df, LOOP:7: B:170:0x03a9->B:172:0x03b1, LOOP_END, TryCatch #7 {all -> 0x03df, blocks: (B:169:0x039e, B:170:0x03a9, B:172:0x03b1, B:173:0x03b5, B:175:0x03b9, B:177:0x03c3, B:178:0x03c5), top: B:252:0x039e }] */
    /* JADX WARN: Code duplicated, block: B:175:0x03b9 A[Catch: all -> 0x03df, TryCatch #7 {all -> 0x03df, blocks: (B:169:0x039e, B:170:0x03a9, B:172:0x03b1, B:173:0x03b5, B:175:0x03b9, B:177:0x03c3, B:178:0x03c5), top: B:252:0x039e }] */
    /* JADX WARN: Code duplicated, block: B:177:0x03c3 A[Catch: all -> 0x03df, TryCatch #7 {all -> 0x03df, blocks: (B:169:0x039e, B:170:0x03a9, B:172:0x03b1, B:173:0x03b5, B:175:0x03b9, B:177:0x03c3, B:178:0x03c5), top: B:252:0x039e }] */
    /* JADX WARN: Code duplicated, block: B:181:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:186:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:189:0x03db A[Catch: all -> 0x03e3, TryCatch #0 {all -> 0x03e3, blocks: (B:187:0x03d8, B:189:0x03db, B:192:0x03e1, B:193:0x03e2), top: B:240:0x039d }] */
    /* JADX WARN: Code duplicated, block: B:196:0x0404  */
    /* JADX WARN: Code duplicated, block: B:199:0x040e  */
    /* JADX WARN: Code duplicated, block: B:202:0x042d  */
    /* JADX WARN: Code duplicated, block: B:210:0x0444  */
    /* JADX WARN: Code duplicated, block: B:212:0x0449  */
    /* JADX WARN: Code duplicated, block: B:213:0x044c  */
    /* JADX WARN: Code duplicated, block: B:217:0x045f  */
    /* JADX WARN: Code duplicated, block: B:223:0x0481 A[Catch: all -> 0x0485, TRY_LEAVE, TryCatch #3 {, blocks: (B:220:0x0474, B:221:0x0479, B:223:0x0481), top: B:245:0x0474 }] */
    /* JADX WARN: Code duplicated, block: B:245:0x0474 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x039e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x0487 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0135  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(float[] fArr, long j, boolean z, boolean z2) {
        long j2;
        int i;
        long j3;
        String str;
        String str2;
        int i2;
        C8434vN2 c8434vN2;
        boolean z3;
        int i3;
        boolean z4;
        C4272fq0 c4272fq0;
        C4004eq0 c4004eq0;
        C8791wi c8791wi;
        C0887In0 c0887In0;
        C0991Jn0 c0991Jn0;
        C8791wi c8791wi2;
        EnumC0783Hn0 enumC0783Hn0;
        int i4;
        boolean z5;
        String str3;
        String str4;
        String string;
        C1496Oj2 c1496Oj2 = this;
        if (c1496Oj2.p.getAndSet(false)) {
            c1496Oj2.n.clear();
            c1496Oj2.o = 0;
            c1496Oj2.q = false;
            c1496Oj2.r = false;
        }
        if (z2) {
            c1496Oj2.q = false;
            c1496Oj2.r = false;
        }
        C5911ly1 c5911ly1 = fArr.length == 0 ? new C5911ly1(new float[0], C4786hk2.h) : C2912ak2.d.k(c1496Oj2.b).c(fArr);
        float[] fArr2 = (float[]) c5911ly1.O;
        C4786hk2 c4786hk2 = (C4786hk2) c5911ly1.P;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!(fArr2.length == 0)) {
            long j4 = j > 0 ? j : jCurrentTimeMillis;
            long length = (((long) fArr.length) * 1000) / ((long) 16000);
            long j5 = j4 - length;
            float f = length;
            c1496Oj2.n.h(new C1392Nj2(fArr2, jCurrentTimeMillis, j5 + ((long) (c4786hk2.e * f)), j5 + ((long) (c4786hk2.f * f)), (long) (c4786hk2.g * f)));
            c1496Oj2.o += fArr2.length;
        }
        while ((!c1496Oj2.n.isEmpty()) && (c1496Oj2.o > 96000 || jCurrentTimeMillis - ((C1392Nj2) c1496Oj2.n.first()).b > 8000)) {
            c1496Oj2.o -= ((C1392Nj2) c1496Oj2.n.o()).a.length;
        }
        int i5 = z ? 9600 : 16000;
        int i6 = c1496Oj2.o;
        if (i6 < i5) {
            if (z && i6 >= 4000) {
                if (c1496Oj2.n.Q == 1) {
                    boolean z6 = c1496Oj2.r;
                    boolean z7 = c1496Oj2.q;
                    if (z6 && z7 && c4786hk2.b && c4786hk2.c) {
                        try {
                            File file = AbstractC3806e6.a;
                            AbstractC3806e6.c("GUARD tail covered speech=" + String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(i6 / 16000.0f)}, 1)) + "s");
                        } catch (Throwable unused) {
                        }
                        c1496Oj2.l = Math.max(c1496Oj2.l, ((C1392Nj2) c1496Oj2.n.last()).d);
                        c1496Oj2.n.clear();
                        c1496Oj2.o = 0;
                    } else {
                        C9238yN2 c9238yN2 = C9238yN2.a;
                        C9238yN2.R = System.currentTimeMillis();
                    }
                } else {
                    C9238yN2 c9238yN3 = C9238yN2.a;
                    C9238yN2.R = System.currentTimeMillis();
                }
            }
            int i7 = c1496Oj2.o;
            if (i7 != 0) {
                String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(i7 / 16000.0f)}, 1));
            }
            c1496Oj2.q = c4786hk2.d;
            c1496Oj2.r = false;
            return;
        }
        c1496Oj2.q = c4786hk2.d;
        c1496Oj2.r = true;
        float[] fArr3 = new float[i6];
        int length2 = 0;
        for (C1392Nj2 c1392Nj2 : c1496Oj2.n) {
            float[] fArr4 = c1392Nj2.a;
            System.arraycopy(fArr4, 0, fArr3, length2, fArr4.length);
            length2 += c1392Nj2.a.length;
        }
        Iterator it = c1496Oj2.n.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        long j6 = ((C1392Nj2) it.next()).c;
        loop2: while (true) {
            j2 = j6;
            do {
                if (!it.hasNext()) {
                    break loop2;
                } else {
                    j6 = ((C1392Nj2) it.next()).c;
                }
            } while (j2 <= j6);
        }
        Iterator it2 = c1496Oj2.n.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        long j7 = ((C1392Nj2) it2.next()).d;
        while (it2.hasNext()) {
            long j8 = ((C1392Nj2) it2.next()).d;
            if (j7 < j8) {
                j7 = j8;
            }
        }
        C8791wi<C1392Nj2> c8791wi3 = c1496Oj2.n;
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(c8791wi3, 10));
        for (C1392Nj2 c1392Nj3 : c8791wi3) {
            arrayList.add(new C5836lg1(c1392Nj3.c, c1392Nj3.d, c1392Nj3.e));
            c4786hk2 = c4786hk2;
            fArr3 = fArr3;
            c1496Oj2 = this;
        }
        float[] fArr5 = fArr3;
        C4786hk2 c4786hk3 = c4786hk2;
        long j9 = c1496Oj2.l;
        long j10 = AbstractC9162y53.c(arrayList) ? (j9 <= 0 || ((C5836lg1) arrayList.get(0)).a - j9 >= 500 || c1496Oj2.m) ? ((C5836lg1) arrayList.get(0)).a : 0L : 0L;
        long j11 = c1496Oj2.l;
        boolean z8 = c1496Oj2.m && j11 > 0 && AbstractC9162y53.c(arrayList) && ((C5836lg1) arrayList.get(0)).a - j11 < 500;
        c1496Oj2.n.clear();
        c1496Oj2.o = 0;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C9238yN2 c9238yN4 = C9238yN2.a;
        C7898tN2 c7898tN2B = C9238yN2.B(fArr5, true);
        C4272fq0 c4272fq1 = C4272fq0.a;
        String str5 = c7898tN2B.b;
        int i8 = c7898tN2B.h;
        boolean z9 = (i8 == 1 || i8 == 2) && !c7898tN2B.a();
        int i9 = c7898tN2B.h;
        boolean z10 = i9 == 3;
        float f2 = c7898tN2B.c;
        float fMax = i9 == 5 ? 0.0f : Math.max(0.15f, C9238yN2.A() * 0.5f);
        if (z9 && str5.equals("boss")) {
            i = 1;
        } else if (z9 && str5.equals("blocked")) {
            i = 3;
        } else if (z9) {
            i = 2;
        } else if (z10 || f2 < fMax) {
            i = 3;
        } else {
            i = 4;
        }
        try {
            File file2 = AbstractC3806e6.a;
            int i10 = c7898tN2B.h;
            String str6 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7898tN2B.c)}, 1));
            String str7 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(i6 / 16000.0f)}, 1));
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            if (i == 1) {
                str4 = "OWNER";
            } else if (i == 2) {
                str4 = "KNOWN";
            } else if (i == 3) {
                str4 = "STRANGER";
            } else {
                if (i != 4) {
                    throw null;
                }
                str4 = "UNSURE";
            }
            String lowerCase = str4.toLowerCase(Locale.ROOT);
            C8434vN2 c8434vN3 = c7898tN2B.j;
            try {
                if (c8434vN3 != null) {
                    String strA = c8434vN3.a();
                    StringBuilder sb = new StringBuilder();
                    j3 = j2;
                    try {
                        sb.append(" tie=");
                        sb.append(strA);
                        string = sb.toString();
                        if (string == null) {
                        }
                        AbstractC3806e6.c("GUARD id conf=" + AbstractC7055qD2.v(i10) + " score=" + str6 + " speech=" + str7 + "s ms=" + jElapsedRealtime2 + " heard=" + lowerCase + string);
                    } catch (Throwable unused2) {
                    }
                    C9238yN2 c9238yN5 = C9238yN2.a;
                    c0887In0 = c7898tN2B.k;
                    if (c0887In0 == null && C9238yN2.i) {
                        try {
                            synchronized (C9238yN2.J) {
                                try {
                                    c0991Jn0 = C9238yN2.K;
                                    c8791wi2 = (C8791wi) c0991Jn0.Q;
                                    enumC0783Hn0 = c0887In0.a;
                                    c8791wi2.h(enumC0783Hn0);
                                    while (c8791wi2.d() > c0991Jn0.P) {
                                        c8791wi2.o();
                                    }
                                    if (enumC0783Hn0 == EnumC0783Hn0.TIE) {
                                        str3 = c0887In0.b;
                                        if (!AbstractC8011tn2.o(str3)) {
                                            c0991Jn0.R = str3;
                                        }
                                    }
                                    i4 = C9238yN2.L + 1;
                                    C9238yN2.L = i4;
                                    if (i4 >= 20) {
                                        arrayList = null;
                                        try {
                                            C9238yN2.L = 0;
                                            z5 = true;
                                        } catch (Throwable th) {
                                            th = th;
                                            throw th;
                                        }
                                    } else {
                                        arrayList = null;
                                        z5 = false;
                                    }
                                    if (z5) {
                                        C9238yN2.h0();
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                        } catch (Throwable unused3) {
                        }
                    } else {
                        arrayList = null;
                    }
                    C9238yN2 c9238yN6 = C9238yN2.a;
                    str = c7898tN2B.a;
                    str2 = c7898tN2B.b;
                    float f3 = c7898tN2B.c;
                    i2 = c7898tN2B.h;
                    String str8 = c7898tN2B.f;
                    float f4 = c7898tN2B.i;
                    float f5 = i6 / 16000.0f;
                    boolean z11 = c4786hk3.d;
                    c8434vN2 = c7898tN2B.j;
                    C9238yN2.w = f4;
                    if (AbstractC8011tn2.o(str)) {
                        str = "Unknown";
                    }
                    C9238yN2.s = str;
                    if (AbstractC8011tn2.o(str2)) {
                        str2 = "unknown";
                    }
                    C9238yN2.t = str2;
                    C9238yN2.u = f3;
                    C9238yN2.a0 = i2;
                    C9238yN2.y = str8;
                    C9238yN2.T = c8434vN2;
                    C9238yN2.v = System.currentTimeMillis();
                    long j12 = C9238yN2.v;
                    String str9 = C9238yN2.t;
                    if (AbstractC7055qD2.a(i2)) {
                        z3 = arrayList;
                        i3 = 3;
                    } else {
                        String str10 = C9238yN2.t;
                        if (c8434vN2 == null && c8434vN2.b() && !str10.equals("boss")) {
                            z3 = arrayList;
                            i3 = 3;
                        } else {
                            i3 = 3;
                            z3 = 1;
                        }
                    }
                    if (i2 == i3) {
                        z4 = 1;
                    } else {
                        z4 = arrayList;
                    }
                    C9238yN2.x = new C6104mg1(j12, str9, z3, z4, j7, f5, j10, z11, z8);
                    c1496Oj2.l = j7;
                    c1496Oj2.m = i != 1 ? arrayList : 1;
                    c4272fq0 = C4272fq0.a;
                    c4004eq0 = new C4004eq0(j3, j7, i, c7898tN2B.c);
                    synchronized (c4272fq0) {
                        C4272fq0.b.h(c4004eq0);
                        while (true) {
                            c8791wi = C4272fq0.b;
                            if (c8791wi.Q <= 24) {
                                c8791wi.o();
                            }
                        }
                    }
                    c1496Oj2.a.k(c7898tN2B);
                    int i11 = C92.a;
                    return;
                }
                j3 = j2;
                C9238yN2 c9238yN7 = C9238yN2.a;
                c0887In0 = c7898tN2B.k;
                if (c0887In0 == null) {
                    arrayList = null;
                } else {
                    synchronized (C9238yN2.J) {
                        c0991Jn0 = C9238yN2.K;
                        c8791wi2 = (C8791wi) c0991Jn0.Q;
                        enumC0783Hn0 = c0887In0.a;
                        c8791wi2.h(enumC0783Hn0);
                        while (c8791wi2.d() > c0991Jn0.P) {
                            c8791wi2.o();
                        }
                        if (enumC0783Hn0 == EnumC0783Hn0.TIE) {
                            str3 = c0887In0.b;
                            if (!AbstractC8011tn2.o(str3)) {
                                c0991Jn0.R = str3;
                            }
                        }
                        i4 = C9238yN2.L + 1;
                        C9238yN2.L = i4;
                        if (i4 >= 20) {
                            arrayList = null;
                            C9238yN2.L = 0;
                            z5 = true;
                        } else {
                            arrayList = null;
                            z5 = false;
                        }
                        if (z5) {
                            C9238yN2.h0();
                        }
                    }
                }
            } catch (Throwable unused4) {
            }
            string = "";
            AbstractC3806e6.c("GUARD id conf=" + AbstractC7055qD2.v(i10) + " score=" + str6 + " speech=" + str7 + "s ms=" + jElapsedRealtime2 + " heard=" + lowerCase + string);
        } catch (Throwable unused5) {
            j3 = j2;
        }
        C9238yN2 c9238yN8 = C9238yN2.a;
        str = c7898tN2B.a;
        str2 = c7898tN2B.b;
        float f6 = c7898tN2B.c;
        i2 = c7898tN2B.h;
        String str11 = c7898tN2B.f;
        float f7 = c7898tN2B.i;
        float f8 = i6 / 16000.0f;
        boolean z12 = c4786hk3.d;
        c8434vN2 = c7898tN2B.j;
        C9238yN2.w = f7;
        if (AbstractC8011tn2.o(str)) {
            str = "Unknown";
        }
        C9238yN2.s = str;
        if (AbstractC8011tn2.o(str2)) {
            str2 = "unknown";
        }
        C9238yN2.t = str2;
        C9238yN2.u = f6;
        C9238yN2.a0 = i2;
        C9238yN2.y = str11;
        C9238yN2.T = c8434vN2;
        C9238yN2.v = System.currentTimeMillis();
        long j13 = C9238yN2.v;
        String str12 = C9238yN2.t;
        if (AbstractC7055qD2.a(i2)) {
            String str13 = C9238yN2.t;
            if (c8434vN2 == null) {
            }
            i3 = 3;
            z3 = 1;
        } else {
            z3 = arrayList;
            i3 = 3;
        }
        if (i2 == i3) {
            z4 = 1;
        } else {
            z4 = arrayList;
        }
        C9238yN2.x = new C6104mg1(j13, str12, z3, z4, j7, f8, j10, z12, z8);
        c1496Oj2.l = j7;
        c1496Oj2.m = i != 1 ? arrayList : 1;
        c4272fq0 = C4272fq0.a;
        c4004eq0 = new C4004eq0(j3, j7, i, c7898tN2B.c);
        synchronized (c4272fq0) {
            C4272fq0.b.h(c4004eq0);
            while (true) {
                c8791wi = C4272fq0.b;
                if (c8791wi.Q <= 24) {
                    c1496Oj2.a.k(c7898tN2B);
                    int i12 = C92.a;
                    return;
                }
                c8791wi.o();
            }
        }
    }

    public final Future b() {
        if (!this.d.get()) {
            return null;
        }
        C9238yN2 c9238yN2 = C9238yN2.a;
        if (!C9238yN2.F()) {
            return null;
        }
        if (!this.t && !C9238yN2.o) {
            return null;
        }
        try {
            return this.c.submit(new RunnableC1963Sw1(this, 9));
        } catch (RejectedExecutionException unused) {
            return null;
        }
    }

    public final float[] c(int i) {
        float[] fArr = new float[i];
        int i2 = ((this.g - i) + 160000) % 160000;
        for (int i3 = 0; i3 < i; i3++) {
            fArr[i3] = this.f[(i2 + i3) % 160000];
        }
        return fArr;
    }

    public final void d() {
        this.d.set(false);
        synchronized (this.e) {
            this.i = 0;
            this.h = 0;
            this.g = 0;
            this.s = true;
        }
        this.p.set(true);
        if (u == this) {
            u = null;
        }
        this.c.shutdownNow();
    }

    public final void e() {
        this.d.set(true);
        u = this;
    }

    public final float[] f(int i) {
        if (this.i < i) {
            return null;
        }
        C9238yN2 c9238yN2 = C9238yN2.a;
        if (!C9238yN2.F() || (!this.t && !C9238yN2.o)) {
            return null;
        }
        AtomicBoolean atomicBoolean = this.k;
        if (!atomicBoolean.compareAndSet(false, true)) {
            return null;
        }
        int iMin = Math.min(this.i, Math.min(this.h, 160000));
        if (iMin <= 0) {
            atomicBoolean.set(false);
            return null;
        }
        this.i = 0;
        return c(iMin);
    }
}
