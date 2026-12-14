package defpackage;

import android.content.Context;
import android.media.SoundPool;
import android.os.SystemClock;
import com.google.crypto.tink.subtle.Base64;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.LongUnaryOperator;

/* JADX INFO: renamed from: qj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7190qj0 {
    public static final C7190qj0 a = new C7190qj0();
    public static final C3639dU b = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static volatile SoundPool d;
    public static final AtomicIntegerArray e;
    public static final ConcurrentHashMap.KeySetView f;
    public static final AtomicIntegerArray g;
    public static final N7 h;
    public static final C2544Yl2 i;
    public static final ZN1 j;

    static {
        C5954m70 c5954m70 = EnumC8377v92.q0;
        e = new AtomicIntegerArray(c5954m70.d());
        f = ConcurrentHashMap.newKeySet();
        g = new AtomicIntegerArray(c5954m70.d());
        h = new N7(4);
        C2544Yl2 c2544Yl2A = U63.a(Boolean.TRUE);
        i = c2544Yl2A;
        j = new ZN1(c2544Yl2A);
    }

    public static void a(Context context) {
        if (c.compareAndSet(false, true)) {
            AbstractC5030if3.f(b, null, 0, new C6386nj0(context.getApplicationContext(), null), 3);
        }
    }

    public static void b(C7190qj0 c7190qj0, EnumC8377v92 enumC8377v92, float f2, int i2) {
        SoundPool soundPool;
        int i3;
        Object c9181y92;
        Object nu1;
        int i4;
        float f3 = (i2 & 2) != 0 ? 1.0f : f2;
        c7190qj0.getClass();
        if (((Boolean) i.getValue()).booleanValue() && (soundPool = d) != null && (i3 = e.get(enumC8377v92.ordinal())) != 0 && f.contains(Integer.valueOf(i3))) {
            float fH = AbstractC9316yf3.h(f3, 0.0f, 1.0f);
            if (fH <= 0.0f) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            N7 n7 = h;
            synchronized (n7) {
                int iOrdinal = enumC8377v92.ordinal();
                long[] jArr = (long[]) n7.Q;
                long j2 = jArr[iOrdinal];
                if (jElapsedRealtime - j2 >= n7.P || jElapsedRealtime < j2) {
                    jArr[iOrdinal] = jElapsedRealtime;
                    ((float[]) n7.O)[iOrdinal] = fH;
                    c9181y92 = C8913x92.a;
                } else {
                    float[] fArr = (float[]) n7.O;
                    if (fH > fArr[iOrdinal]) {
                        fArr[iOrdinal] = fH;
                        c9181y92 = new C9181y92(fH);
                    } else {
                        c9181y92 = C8645w92.a;
                    }
                }
            }
            if (c9181y92.equals(C8645w92.a)) {
                return;
            }
            if (c9181y92 instanceof C9181y92) {
                int i5 = g.get(enumC8377v92.ordinal());
                if (i5 != 0) {
                    try {
                        soundPool.setVolume(i5, ((C9181y92) c9181y92).a, ((C9181y92) c9181y92).a);
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                return;
            }
            c9181y92.equals(C8913x92.a);
            PN1.O.getClass();
            float fH2 = AbstractC9316yf3.h(1.0f * (enumC8377v92.P ? (float) ((AbstractC9316yf3.g(PN1.P.c(), 0.0d, 1.0d) * 0.12d) + 0.94d) : 1.0f), 0.5f, 2.0f);
            AtomicLong atomicLong = AbstractC1235Lw1.a;
            long j3 = ((long) (enumC8377v92.O / fH2)) + 1;
            if (j3 > 0) {
                final long j4 = jElapsedRealtime + j3;
                AbstractC1235Lw1.a.updateAndGet(new LongUnaryOperator() { // from class: Kw1
                    @Override // java.util.function.LongUnaryOperator
                    public final long applyAsLong(long j5) {
                        return Math.max(j5, j4);
                    }
                });
            }
            try {
                switch (enumC8377v92.ordinal()) {
                    case 3:
                    case 5:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case TYPE_ENUM_VALUE:
                    case TYPE_SFIXED32_VALUE:
                    case 16:
                    case 21:
                        i4 = 1;
                        break;
                    case 4:
                    case 6:
                    case 11:
                    case 12:
                    case TYPE_UINT32_VALUE:
                    default:
                        i4 = 0;
                        break;
                    case TYPE_SINT32_VALUE:
                    case TYPE_SINT64_VALUE:
                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                    case 20:
                        i4 = 2;
                        break;
                }
                nu1 = Integer.valueOf(soundPool.play(i3, fH, fH, i4, 0, fH2));
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = 0;
            }
            g.set(enumC8377v92.ordinal(), ((Number) nu1).intValue());
        }
    }

    public static void d(Context context, boolean z) {
        C2544Yl2 c2544Yl2 = i;
        Boolean boolValueOf = Boolean.valueOf(z);
        c2544Yl2.getClass();
        c2544Yl2.j(null, boolValueOf);
        if (!z) {
            try {
                SoundPool soundPool = d;
                if (soundPool != null) {
                    soundPool.autoPause();
                }
            } catch (Throwable unused) {
            }
        }
        AbstractC5030if3.f(b, null, 0, new C6922pj0(null, context.getApplicationContext(), z), 3);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:24:0x0082 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0070 -> B:25:0x0083). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0080 -> B:25:0x0083). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(java.util.List r13, defpackage.InterfaceC4174fU r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof defpackage.C6654oj0
            if (r0 == 0) goto L13
            r0 = r14
            oj0 r0 = (defpackage.C6654oj0) r0
            int r1 = r0.X
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.X = r1
            goto L18
        L13:
            oj0 r0 = new oj0
            r0.<init>(r12, r14)
        L18:
            java.lang.Object r14 = r0.V
            XU r1 = defpackage.XU.O
            int r2 = r0.X
            UG2 r3 = defpackage.UG2.a
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 != r4) goto L31
            long r5 = r0.U
            DV r13 = r0.T
            java.util.Iterator r2 = r0.S
            qj0 r7 = r0.R
            defpackage.Gg3.i(r14)
            goto L83
        L31:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L39:
            defpackage.Gg3.i(r14)
            boolean r14 = r13.isEmpty()
            if (r14 == 0) goto L43
            return r3
        L43:
            long r5 = android.os.SystemClock.uptimeMillis()
            BT r14 = new BT
            r2 = 24
            r14.<init>(r2)
            java.util.List r13 = defpackage.AbstractC6552oM.k0(r13, r14)
            java.util.Iterator r13 = r13.iterator()
            r7 = r12
            r2 = r13
        L58:
            boolean r13 = r2.hasNext()
            if (r13 == 0) goto L8c
            java.lang.Object r13 = r2.next()
            DV r13 = (defpackage.DV) r13
            long r8 = r13.a
            long r8 = r8 + r5
            long r10 = android.os.SystemClock.uptimeMillis()
            long r8 = r8 - r10
            r10 = 0
            int r14 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r14 <= 0) goto L83
            r0.R = r7
            r0.S = r2
            r0.T = r13
            r0.U = r5
            r0.X = r4
            java.lang.Object r14 = defpackage.R03.b(r8, r0)
            if (r14 != r1) goto L83
            return r1
        L83:
            v92 r14 = r13.b
            r8 = 4
            float r13 = r13.c
            b(r7, r14, r13, r8)
            goto L58
        L8c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C7190qj0.c(java.util.List, fU):java.lang.Object");
    }
}
