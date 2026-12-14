package defpackage;

import android.media.MediaCodec;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Range;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: k60, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC5413k60 implements Runnable {
    public final /* synthetic */ int O = 2;
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    public /* synthetic */ RunnableC5413k60(C7824t60 c7824t60, MediaCodec.BufferInfo bufferInfo, MediaCodec mediaCodec, int i) {
        this.Q = c7824t60;
        this.R = bufferInfo;
        this.S = mediaCodec;
        this.P = i;
    }

    /* JADX WARN: Code duplicated, block: B:228:0x0377 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC4075f60 interfaceC4075f60;
        Executor executor;
        Executor executor2;
        InterfaceC4075f60 interfaceC4075f61;
        boolean z;
        boolean z2;
        boolean z3;
        MediaCodec.BufferInfo bufferInfo;
        Executor executor3;
        boolean z4;
        Executor executor4;
        InterfaceC4075f60 interfaceC4075f62;
        C6718oz0 c6718oz0;
        long j;
        long j2;
        long j3;
        switch (this.O) {
            case 0:
                ((C8360v60) this.Q).d(this.P, (String) this.R, (Throwable) this.S);
                return;
            case 1:
                C7824t60 c7824t60 = (C7824t60) this.Q;
                MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) this.R;
                MediaCodec mediaCodec = (MediaCodec) this.S;
                int i = this.P;
                if (c7824t60.i) {
                    String str = c7824t60.j.a;
                    return;
                }
                switch (AbstractC0094Ax.C(c7824t60.j.C)) {
                    case 0:
                    case 7:
                    case 8:
                        return;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        synchronized (c7824t60.j.b) {
                            C8360v60 c8360v60 = c7824t60.j;
                            interfaceC4075f60 = c8360v60.q;
                            executor = c8360v60.r;
                            break;
                        }
                        if (!c7824t60.b) {
                            c7824t60.b = true;
                            try {
                                Objects.requireNonNull(interfaceC4075f60);
                                executor.execute(new RunnableC7556s60(interfaceC4075f60, 0));
                            } catch (RejectedExecutionException unused) {
                                String str2 = c7824t60.j.a;
                            }
                            break;
                        }
                        if (c7824t60.d || bufferInfo2.size <= 0 || (bufferInfo2.flags & 2) != 0) {
                            String str3 = c7824t60.j.a;
                            executor2 = executor;
                            interfaceC4075f61 = interfaceC4075f60;
                            z4 = false;
                            if (i != -9999) {
                                c7824t60.j.e.releaseOutputBuffer(i, z4);
                            }
                            executor3 = executor2;
                            break;
                        } else {
                            C3036bD c3036bD = c7824t60.a;
                            if (c3036bD != null) {
                                long j4 = bufferInfo2.presentationTimeUs;
                                int i2 = c3036bD.a;
                                C6718oz0 c6718oz1 = (C6718oz0) c3036bD.c;
                                if (i2 == 0) {
                                    c6718oz1.getClass();
                                    c6718oz0 = c6718oz1;
                                    if (Math.abs(j4 - TimeUnit.NANOSECONDS.toMicros(SystemClock.elapsedRealtimeNanos())) < Math.abs(j4 - C6718oz0.r())) {
                                        c3036bD.a = 2;
                                    } else {
                                        c3036bD.a = 1;
                                    }
                                } else {
                                    c6718oz0 = c6718oz1;
                                }
                                int iC = AbstractC0094Ax.C(c3036bD.a);
                                if (iC == 0) {
                                    executor2 = executor;
                                    interfaceC4075f61 = interfaceC4075f60;
                                    j = j4;
                                } else {
                                    if (iC != 1) {
                                        throw new AssertionError("Unknown timebase: ".concat(AbstractC9355yo2.r(c3036bD.a)));
                                    }
                                    if (c3036bD.b == -1) {
                                        long j5 = Long.MAX_VALUE;
                                        int i3 = 3;
                                        int i4 = 0;
                                        long j6 = 0;
                                        while (i4 < i3) {
                                            long j7 = j4;
                                            long j8 = j6;
                                            c6718oz0.getClass();
                                            long jR = C6718oz0.r();
                                            Executor executor5 = executor;
                                            InterfaceC4075f60 interfaceC4075f63 = interfaceC4075f60;
                                            long micros = TimeUnit.NANOSECONDS.toMicros(SystemClock.elapsedRealtimeNanos());
                                            long jR2 = C6718oz0.r();
                                            long j9 = jR2 - jR;
                                            if (i4 == 0 || j9 < j5) {
                                                j3 = micros - ((jR + jR2) >> 1);
                                                j5 = j9;
                                            } else {
                                                j3 = j8;
                                            }
                                            i4++;
                                            j4 = j7;
                                            i3 = 3;
                                            interfaceC4075f60 = interfaceC4075f63;
                                            j6 = j3;
                                            executor = executor5;
                                        }
                                        executor2 = executor;
                                        j2 = j4;
                                        long j10 = j6;
                                        interfaceC4075f61 = interfaceC4075f60;
                                        c3036bD.b = Math.max(0L, j10);
                                    } else {
                                        executor2 = executor;
                                        interfaceC4075f61 = interfaceC4075f60;
                                        j2 = j4;
                                    }
                                    j = j2 - c3036bD.b;
                                }
                                bufferInfo2.presentationTimeUs = j;
                            } else {
                                executor2 = executor;
                                interfaceC4075f61 = interfaceC4075f60;
                            }
                            long j11 = bufferInfo2.presentationTimeUs;
                            if (j11 <= c7824t60.e) {
                                String str4 = c7824t60.j.a;
                            } else {
                                c7824t60.e = j11;
                                if (c7824t60.j.s.contains(Long.valueOf(j11))) {
                                    C8360v60 c8360v61 = c7824t60.j;
                                    long j12 = bufferInfo2.presentationTimeUs;
                                    while (true) {
                                        ArrayDeque arrayDeque = c8360v61.o;
                                        if (!arrayDeque.isEmpty()) {
                                            Range range = (Range) arrayDeque.getFirst();
                                            if (j12 > ((Long) range.getUpper()).longValue()) {
                                                arrayDeque.removeFirst();
                                                long jLongValue = (((Long) range.getUpper()).longValue() - ((Long) range.getLower()).longValue()) + c8360v61.t;
                                                c8360v61.t = jLongValue;
                                                D03.h(jLongValue);
                                            }
                                        }
                                    }
                                    C8360v60 c8360v62 = c7824t60.j;
                                    long j13 = bufferInfo2.presentationTimeUs;
                                    Iterator it = c8360v62.o.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            Range range2 = (Range) it.next();
                                            if (range2.contains(Long.valueOf(j13))) {
                                                z = true;
                                            } else if (j13 < ((Long) range2.getLower()).longValue()) {
                                            }
                                        }
                                        z = false;
                                    }
                                    boolean z5 = c7824t60.g;
                                    if (!z5 && z) {
                                        C8360v60 c8360v63 = c7824t60.j;
                                        String str5 = c8360v63.a;
                                        c7824t60.g = true;
                                        synchronized (c8360v63.b) {
                                            C8360v60 c8360v64 = c7824t60.j;
                                            executor4 = c8360v64.r;
                                            interfaceC4075f62 = c8360v64.q;
                                            break;
                                        }
                                        Objects.requireNonNull(interfaceC4075f62);
                                        executor4.execute(new RunnableC7556s60(interfaceC4075f62, 0));
                                        C8360v60 c8360v65 = c7824t60.j;
                                        if (c8360v65.C == 3 && ((c8360v65.c || BZ.a.d(C6653oj.class) == null) && (!c7824t60.j.c || BZ.a.d(C6015mL2.class) == null))) {
                                            InterfaceC3005b60 interfaceC3005b60 = c7824t60.j.f;
                                            if (interfaceC3005b60 instanceof C7288r60) {
                                                ((C7288r60) interfaceC3005b60).c(false);
                                            }
                                            C8360v60 c8360v66 = c7824t60.j;
                                            c8360v66.getClass();
                                            Bundle bundle = new Bundle();
                                            bundle.putInt("drop-input-frames", 1);
                                            c8360v66.e.setParameters(bundle);
                                        }
                                        c7824t60.j.v = Long.valueOf(bufferInfo2.presentationTimeUs);
                                        C8360v60 c8360v67 = c7824t60.j;
                                        if (c8360v67.u) {
                                            ScheduledFuture scheduledFuture = c8360v67.w;
                                            if (scheduledFuture != null) {
                                                scheduledFuture.cancel(true);
                                            }
                                            c7824t60.j.j();
                                            c7824t60.j.u = false;
                                        }
                                    } else if (z5 && !z) {
                                        C8360v60 c8360v68 = c7824t60.j;
                                        String str6 = c8360v68.a;
                                        c7824t60.g = false;
                                        if (c8360v68.c && (bufferInfo2.flags & 1) == 0) {
                                            c7824t60.h = true;
                                        }
                                    }
                                    if (c7824t60.g) {
                                        String str7 = c7824t60.j.a;
                                    } else {
                                        C8360v60 c8360v69 = c7824t60.j;
                                        long j14 = c8360v69.t;
                                        if ((j14 > 0 ? bufferInfo2.presentationTimeUs - j14 : bufferInfo2.presentationTimeUs) <= c7824t60.f) {
                                            String str8 = c8360v69.a;
                                            if (c8360v69.c && (bufferInfo2.flags & 1) != 0) {
                                                c7824t60.h = true;
                                            }
                                        } else {
                                            boolean z6 = c7824t60.c;
                                            if (!z6 && !c7824t60.h && c8360v69.c) {
                                                c7824t60.h = true;
                                            }
                                            if (!c7824t60.h) {
                                                z2 = true;
                                                z3 = false;
                                            } else if ((bufferInfo2.flags & 1) != 0) {
                                                z3 = false;
                                                c7824t60.h = false;
                                                z2 = true;
                                            } else {
                                                z4 = false;
                                                String str9 = c8360v69.a;
                                                c8360v69.g();
                                                if (i != -9999) {
                                                    try {
                                                        c7824t60.j.e.releaseOutputBuffer(i, z4);
                                                    } catch (MediaCodec.CodecException e) {
                                                        C8360v60 c8360v610 = c7824t60.j;
                                                        c8360v610.getClass();
                                                        c8360v610.b(1, e.getMessage(), e);
                                                        return;
                                                    }
                                                }
                                                executor3 = executor2;
                                            }
                                            if (!z6) {
                                                c7824t60.c = z2;
                                                String str10 = c8360v69.a;
                                                SystemClock.uptimeMillis();
                                                SystemClock.elapsedRealtime();
                                            }
                                            long j15 = c7824t60.j.t;
                                            long j16 = j15 > 0 ? bufferInfo2.presentationTimeUs - j15 : bufferInfo2.presentationTimeUs;
                                            if (bufferInfo2.presentationTimeUs == j16) {
                                                bufferInfo = bufferInfo2;
                                            } else {
                                                Re3.f(null, j16 > c7824t60.f ? true : z3);
                                                bufferInfo = new MediaCodec.BufferInfo();
                                                bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, j16, bufferInfo2.flags);
                                            }
                                            c7824t60.f = bufferInfo.presentationTimeUs;
                                            try {
                                                Y50 y50 = new Y50(mediaCodec, i, bufferInfo);
                                                executor3 = executor2;
                                                c7824t60.a(y50, interfaceC4075f61, executor3);
                                            } catch (MediaCodec.CodecException e2) {
                                                C8360v60 c8360v611 = c7824t60.j;
                                                c8360v611.getClass();
                                                c8360v611.b(1, e2.getMessage(), e2);
                                                return;
                                            }
                                        }
                                    }
                                } else {
                                    C8360v60 c8360v612 = c7824t60.j;
                                    String str11 = c8360v612.a;
                                    if (c8360v612.u && bufferInfo2.presentationTimeUs >= ((Long) c8360v612.s.getUpper()).longValue()) {
                                        ScheduledFuture scheduledFuture2 = c7824t60.j.w;
                                        if (scheduledFuture2 != null) {
                                            scheduledFuture2.cancel(true);
                                        }
                                        c7824t60.j.v = Long.valueOf(bufferInfo2.presentationTimeUs);
                                        c7824t60.j.j();
                                        c7824t60.j.u = false;
                                    }
                                }
                            }
                            z4 = false;
                            if (i != -9999) {
                                c7824t60.j.e.releaseOutputBuffer(i, z4);
                            }
                            executor3 = executor2;
                            break;
                        }
                        if (c7824t60.d) {
                            return;
                        }
                        if ((bufferInfo2.flags & 4) == 0) {
                            C8360v60 c8360v613 = c7824t60.j;
                            if (!c8360v613.A || bufferInfo2.presentationTimeUs <= ((Long) c8360v613.s.getUpper()).longValue()) {
                                return;
                            }
                        }
                        c7824t60.d = true;
                        c7824t60.j.l(new RunnableC3524d3(c7824t60, executor3, interfaceC4075f61, 12));
                        return;
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(NK.r(c7824t60.j.C)));
                }
            default:
                C0674Gm c0674Gm = (C0674Gm) this.R;
                int i5 = this.P;
                Runnable runnable = (Runnable) this.S;
                GI2 gi2 = (GI2) this.Q;
                InterfaceC2252Vq2 interfaceC2252Vq2 = gi2.f;
                try {
                    try {
                        Q70 q70 = gi2.c;
                        Objects.requireNonNull(q70);
                        ((C6866pX1) interfaceC2252Vq2).y(new C8019tp2(q70, 8));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) gi2.a.getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            ((C6866pX1) interfaceC2252Vq2).y(new C1341Mx(i5, gi2, c0674Gm));
                        } else {
                            gi2.a(c0674Gm, i5);
                        }
                        break;
                    } catch (C2044Tq2 unused2) {
                        gi2.d.a(c0674Gm, i5 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
        }
    }

    public /* synthetic */ RunnableC5413k60(C8360v60 c8360v60, int i, String str, Throwable th) {
        this.Q = c8360v60;
        this.P = i;
        this.R = str;
        this.S = th;
    }

    public /* synthetic */ RunnableC5413k60(GI2 gi2, C0674Gm c0674Gm, int i, Runnable runnable) {
        this.Q = gi2;
        this.R = c0674Gm;
        this.P = i;
        this.S = runnable;
    }
}
