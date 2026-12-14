package defpackage;

import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.net.Uri;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class VO1 implements InterfaceC6283nL2 {
    public static final Set b0 = Collections.unmodifiableSet(EnumSet.of(UO1.P, UO1.Q));
    public static final Set c0 = Collections.unmodifiableSet(EnumSet.of(UO1.O, UO1.R, UO1.V, UO1.U, UO1.W));
    public static final C1194Lm d0;
    public static final C2645Zl e0;
    public static final C2485Xx f0;
    public static final ExecutorC3804e52 g0;
    public C0142Bj A;
    public C8360v60 B;
    public O2 C;
    public C8360v60 D;
    public O2 E;
    public Uri F;
    public long G;
    public long H;
    public long I;
    public long J;
    public long K;
    public long L;
    public long M;
    public long N;
    public int O;
    public X50 P;
    public final Xh3 Q;
    public Throwable R;
    public boolean S;
    public ScheduledFuture T;
    public boolean U;
    public C5207jK2 V;
    public C5207jK2 W;
    public double X;
    public int Y;
    public int Z;
    public final C6659ok1 a;
    public int a0;
    public final Executor b;
    public final ExecutorC3804e52 c;
    public final C2485Xx d;
    public final C2485Xx e;
    public final Object f = new Object();
    public final boolean g;
    public UO1 h;
    public UO1 i;
    public int j;
    public C6397nm k;
    public C6397nm l;
    public long m;
    public C6397nm n;
    public boolean o;
    public C0258Cm p;
    public C0258Cm q;
    public C1297Mm r;
    public final ArrayList s;
    public Integer t;
    public Integer u;
    public C1105Kp2 v;
    public Surface w;
    public Surface x;
    public MediaMuxer y;
    public final C6659ok1 z;

    static {
        C6129mm c6129mm = C6129mm.e;
        AW2 aw2I = AW2.i(Arrays.asList(c6129mm, C6129mm.d, C6129mm.c), new C1293Ml(c6129mm, 1));
        C6956pr2 c6956pr2A = C1194Lm.a();
        c6956pr2A.P = aw2I;
        c6956pr2A.S = -1;
        C1194Lm c1194LmD = c6956pr2A.d();
        d0 = c1194LmD;
        C7398rW2 c7398rW2A = C2645Zl.a();
        c7398rW2A.R = -1;
        c7398rW2A.P = c1194LmD;
        e0 = c7398rW2A.d();
        new RuntimeException("The video frame producer became inactive before any data was received.");
        f0 = new C2485Xx();
        g0 = new ExecutorC3804e52(AbstractC3162bg3.e());
    }

    public VO1(C2645Zl c2645Zl, C2485Xx c2485Xx, C2485Xx c2485Xx2) {
        this.g = BZ.a.d(C8628w60.class) != null;
        this.h = UO1.O;
        this.i = null;
        this.j = 0;
        this.k = null;
        this.l = null;
        this.m = 0L;
        this.n = null;
        this.o = false;
        this.p = null;
        this.q = null;
        this.r = null;
        this.s = new ArrayList();
        this.t = null;
        this.u = null;
        this.w = null;
        this.x = null;
        this.y = null;
        this.A = null;
        this.B = null;
        this.C = null;
        this.D = null;
        this.E = null;
        this.Z = 1;
        this.F = Uri.EMPTY;
        this.G = 0L;
        this.H = 0L;
        this.I = Long.MAX_VALUE;
        this.J = Long.MAX_VALUE;
        this.K = Long.MAX_VALUE;
        this.L = Long.MAX_VALUE;
        this.M = 0L;
        this.N = 0L;
        this.O = 1;
        this.P = null;
        this.Q = new Xh3(60, (C2485Xx) null);
        this.R = null;
        this.S = false;
        this.a0 = 3;
        this.T = null;
        this.U = false;
        this.W = null;
        this.X = 0.0d;
        KD0 kd0E = AbstractC3162bg3.e();
        this.b = kd0E;
        ExecutorC3804e52 executorC3804e52 = new ExecutorC3804e52(kd0E);
        this.c = executorC3804e52;
        Integer numValueOf = Integer.valueOf(c2645Zl.c);
        C1194Lm c1194LmD = c2645Zl.a;
        if (c1194LmD.d == -1) {
            if (c1194LmD == null) {
                throw new IllegalStateException("Property \"videoSpec\" has not been set");
            }
            C6956pr2 c6956pr2 = new C6956pr2(4);
            c6956pr2.P = c1194LmD.a;
            c6956pr2.Q = c1194LmD.b;
            c6956pr2.R = c1194LmD.c;
            c6956pr2.S = Integer.valueOf(c1194LmD.d);
            c6956pr2.S = Integer.valueOf(d0.d);
            c1194LmD = c6956pr2.d();
        }
        String strConcat = c1194LmD == null ? " videoSpec" : "";
        C7464rl c7464rl = c2645Zl.b;
        strConcat = c7464rl == null ? strConcat.concat(" audioSpec") : strConcat;
        if (!strConcat.isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(strConcat));
        }
        this.z = new C6659ok1(new C2645Zl(c1194LmD, c7464rl, numValueOf.intValue()));
        this.a = new C6659ok1(new C8272um(this.j, l(this.h), null));
        this.d = c2485Xx;
        this.e = c2485Xx2;
        this.V = new C5207jK2(c2485Xx, executorC3804e52, kd0E);
    }

    public static Object k(C6659ok1 c6659ok1) {
        try {
            return c6659ok1.a().get();
        } catch (InterruptedException | ExecutionException e) {
            throw new IllegalStateException(e);
        }
    }

    public static int l(UO1 uo1) {
        return (uo1 == UO1.S || uo1 == UO1.U) ? 1 : 2;
    }

    public static boolean o(YO1 yo1, C6397nm c6397nm) {
        return c6397nm != null && yo1.Q == c6397nm.Z;
    }

    public static void q(InterfaceC3807e60 interfaceC3807e60) {
        if (interfaceC3807e60 instanceof C8360v60) {
            C8360v60 c8360v60 = (C8360v60) interfaceC3807e60;
            c8360v60.h.execute(new RunnableC5145j60(c8360v60, 5));
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00c7 A[Catch: all -> 0x005d, TryCatch #2 {all -> 0x005d, blocks: (B:14:0x0020, B:15:0x002b, B:17:0x0031, B:19:0x003f, B:20:0x0043, B:21:0x004b, B:23:0x0051, B:26:0x0060, B:30:0x006d, B:33:0x0087, B:35:0x0096, B:40:0x00a3, B:54:0x00b9, B:55:0x00c3, B:57:0x00c7, B:58:0x00cf, B:60:0x00ee, B:61:0x00fe, B:62:0x010a, B:64:0x0110, B:69:0x011f), top: B:85:0x0020, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ee A[Catch: all -> 0x005d, TryCatch #2 {all -> 0x005d, blocks: (B:14:0x0020, B:15:0x002b, B:17:0x0031, B:19:0x003f, B:20:0x0043, B:21:0x004b, B:23:0x0051, B:26:0x0060, B:30:0x006d, B:33:0x0087, B:35:0x0096, B:40:0x00a3, B:54:0x00b9, B:55:0x00c3, B:57:0x00c7, B:58:0x00cf, B:60:0x00ee, B:61:0x00fe, B:62:0x010a, B:64:0x0110, B:69:0x011f), top: B:85:0x0020, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0110 A[Catch: all -> 0x005d, LOOP:2: B:62:0x010a->B:64:0x0110, LOOP_END, TRY_LEAVE, TryCatch #2 {all -> 0x005d, blocks: (B:14:0x0020, B:15:0x002b, B:17:0x0031, B:19:0x003f, B:20:0x0043, B:21:0x004b, B:23:0x0051, B:26:0x0060, B:30:0x006d, B:33:0x0087, B:35:0x0096, B:40:0x00a3, B:54:0x00b9, B:55:0x00c3, B:57:0x00c7, B:58:0x00cf, B:60:0x00ee, B:61:0x00fe, B:62:0x010a, B:64:0x0110, B:69:0x011f), top: B:85:0x0020, inners: #0 }] */
    public final void A(C6397nm c6397nm) {
        MediaMuxer mediaMuxerM;
        C0258Cm c0258Cm;
        Iterator it;
        if (this.y != null) {
            throw new AssertionError("Unable to set up media muxer when one already exists.");
        }
        boolean zM = m();
        Xh3 xh3 = this.Q;
        if (zM && xh3.c()) {
            throw new AssertionError("Audio is enabled but no audio sample is ready. Cannot start media muxer.");
        }
        X50 x50 = this.P;
        if (x50 == null) {
            throw new AssertionError("Media muxer cannot be started without an encoded video frame.");
        }
        try {
            this.P = null;
            long jK = x50.K();
            ArrayList arrayList = new ArrayList();
            while (!xh3.c()) {
                X50 x51 = (X50) xh3.a();
                if (x51.K() >= jK) {
                    arrayList.add(x51);
                }
            }
            long size = x50.size();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                size += ((X50) it2.next()).size();
            }
            long j = this.M;
            int i = 2;
            if (j != 0 && size > j) {
                String.format("Initial data exceeds file size limit %d > %d", Long.valueOf(size), Long.valueOf(this.M));
                r(c6397nm, 2, null);
                x50.close();
                return;
            }
            try {
                int i2 = ((C2645Zl) k(this.z)).c;
                int i3 = 0;
                if (i2 == -1) {
                    C1297Mm c1297Mm = this.r;
                    int i4 = e0.c != 1 ? 0 : 1;
                    if (c1297Mm != null) {
                        int i5 = c1297Mm.b;
                        if (i5 != 1) {
                            if (i5 != 2) {
                                i = i5 != 9 ? i4 : 1;
                            }
                        }
                    }
                    mediaMuxerM = c6397nm.m(i, new C2281Vy(this, 2));
                    c0258Cm = this.q;
                    if (c0258Cm != null) {
                        x(c0258Cm);
                        mediaMuxerM.setOrientationHint(c0258Cm.b);
                    }
                    ((C2917am) c6397nm.U.O).getClass();
                    this.u = Integer.valueOf(mediaMuxerM.addTrack((MediaFormat) this.C.P));
                    if (m()) {
                        this.t = Integer.valueOf(mediaMuxerM.addTrack((MediaFormat) this.E.P));
                    }
                    mediaMuxerM.start();
                    this.y = mediaMuxerM;
                    I(x50, c6397nm);
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        H((X50) it.next(), c6397nm);
                    }
                    x50.close();
                }
                if (i2 == 1) {
                    i3 = 1;
                }
                i = i3;
                mediaMuxerM = c6397nm.m(i, new C2281Vy(this, 2));
                c0258Cm = this.q;
                if (c0258Cm != null) {
                    x(c0258Cm);
                    mediaMuxerM.setOrientationHint(c0258Cm.b);
                }
                ((C2917am) c6397nm.U.O).getClass();
                this.u = Integer.valueOf(mediaMuxerM.addTrack((MediaFormat) this.C.P));
                if (m()) {
                    this.t = Integer.valueOf(mediaMuxerM.addTrack((MediaFormat) this.E.P));
                }
                mediaMuxerM.start();
                this.y = mediaMuxerM;
                I(x50, c6397nm);
                it = arrayList.iterator();
                while (it.hasNext()) {
                    H((X50) it.next(), c6397nm);
                }
                x50.close();
            } catch (IOException e) {
                r(c6397nm, 5, e);
                x50.close();
            }
        } catch (Throwable th) {
            try {
                x50.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    public final void B(C6397nm c6397nm) {
        int i;
        C0670Gl c0670Gl;
        String str;
        InterfaceC8015to2 c6117mj;
        C2645Zl c2645Zl = (C2645Zl) k(this.z);
        C1297Mm c1297Mm = this.r;
        int i2 = c2645Zl.c;
        String str2 = i2 != 1 ? "audio/mp4a-latm" : "audio/vorbis";
        int i3 = (i2 != 1 ? "audio/mp4a-latm" : "audio/vorbis").equals("audio/mp4a-latm") ? 2 : -1;
        if (c1297Mm == null || (c0670Gl = c1297Mm.e) == null) {
            i = i3;
            c0670Gl = null;
            str = str2;
        } else {
            String str3 = c0670Gl.b;
            if (Objects.equals(str3, "audio/none")) {
                i = i3;
                c0670Gl = null;
                str = str2;
            } else {
                i = c0670Gl.f;
                str = str3;
                if (i2 != -1) {
                    if (str2.equals(str3) && i3 == i) {
                        i = i3;
                        str = str3;
                    } else {
                        i = i3;
                        c0670Gl = null;
                        str = str2;
                    }
                }
            }
        }
        if (str == null) {
            throw new NullPointerException("Null mimeType");
        }
        C0670Gl c0670Gl2 = c0670Gl != null ? c0670Gl : null;
        C7464rl c7464rl = c2645Zl.b;
        C7197ql c7197ql = (C7197ql) (c0670Gl2 != null ? new C7131qW2(2, c7464rl, c0670Gl2) : new LW1(c7464rl, 7)).get();
        if (this.A != null) {
            s();
        }
        if (!c6397nm.X) {
            throw new AssertionError("Recording does not have audio enabled. Unable to create audio source for recording " + c6397nm);
        }
        TO1 to1 = (TO1) c6397nm.R.getAndSet(null);
        if (to1 == null) {
            throw new AssertionError("One-time audio source creation has already occurred for recording " + c6397nm);
        }
        C0142Bj c0142BjA = to1.a(c7197ql, g0);
        this.A = c0142BjA;
        String.format("Set up new audio source: 0x%x", Integer.valueOf(c0142BjA.hashCode()));
        C7464rl c7464rl2 = c2645Zl.b;
        if (c0670Gl2 != null) {
            c6117mj = new C6117mj(str, i, c7464rl2, c7197ql, c0670Gl2);
        } else {
            C6385nj c6385nj = new C6385nj();
            c6385nj.Q = str;
            c6385nj.O = i;
            c6385nj.P = 1;
            c6385nj.R = c7464rl2;
            c6385nj.S = c7197ql;
            c6117mj = c6385nj;
        }
        C6929pl c6929pl = (C6929pl) c6117mj.get();
        getClass();
        C8360v60 c8360v60 = new C8360v60(this.b, c6929pl);
        this.D = c8360v60;
        InterfaceC3005b60 interfaceC3005b60 = c8360v60.f;
        if (!(interfaceC3005b60 instanceof C7288r60)) {
            throw new AssertionError("The EncoderInput of audio isn't a ByteBufferInput.");
        }
        C0142Bj c0142Bj = this.A;
        c0142Bj.a.execute(new M7(5, c0142Bj, (C7288r60) interfaceC3005b60));
    }

    /* JADX WARN: Code duplicated, block: B:46:0x009a  */
    public final void C(C6397nm c6397nm, boolean z) {
        if (this.n != null) {
            throw new AssertionError("Attempted to start a new recording while another was in progress.");
        }
        P63 p63 = c6397nm.U;
        C2917am c2917am = (C2917am) p63.O;
        if (c2917am.a > 0) {
            this.M = Math.round(c2917am.a * 0.95d);
        } else {
            this.M = 0L;
        }
        C2917am c2917am2 = (C2917am) p63.O;
        if (c2917am2.b > 0) {
            this.N = TimeUnit.MILLISECONDS.toNanos(c2917am2.b);
        } else {
            this.N = 0L;
        }
        this.n = c6397nm;
        int iC = AbstractC0094Ax.C(this.Z);
        boolean z2 = c6397nm.X;
        if (iC != 0) {
            if (iC == 1) {
                this.Z = z2 ? 4 : 3;
            } else if (iC == 2 || iC == 3 || iC == 4 || iC == 5) {
                throw new AssertionError("Incorrectly invoke startInternal in audio state ".concat(AbstractC2951au1.l(this.Z)));
            }
        } else if (z2) {
            if (((C2645Zl) k(this.z)).b.e == 0) {
                throw new AssertionError("The Recorder doesn't support recording with audio");
            }
            try {
                if (!this.n.Y || this.D == null) {
                    B(c6397nm);
                }
                this.Z = 4;
            } catch (C0246Cj e) {
                e = e;
                this.Z = e instanceof C8660wD0 ? 5 : 6;
                this.R = e;
            } catch (C8660wD0 e2) {
                e = e2;
                this.Z = e instanceof C8660wD0 ? 5 : 6;
                this.R = e;
            }
        }
        E(c6397nm, false);
        if (m()) {
            C0142Bj c0142Bj = this.A;
            c0142Bj.a.execute(new RunnableC9332yj(c0142Bj, c6397nm.T.get(), 0));
            this.D.k();
        }
        this.B.k();
        C6397nm c6397nm2 = this.n;
        c6397nm2.w(new C7087qL2(c6397nm2.U, j()));
        if (z && this.n == c6397nm && !this.o) {
            if (m()) {
                this.D.e();
            }
            this.B.e();
            C6397nm c6397nm3 = this.n;
            c6397nm3.w(new C7087qL2(c6397nm3.U, j()));
        }
    }

    public final void D(C6397nm c6397nm, final long j, int i, Exception exc) throws Exception {
        if (this.n != c6397nm || this.o) {
            return;
        }
        this.o = true;
        this.O = i;
        if (m()) {
            while (true) {
                Xh3 xh3 = this.Q;
                if (xh3.c()) {
                    break;
                } else {
                    xh3.a();
                }
            }
            final C8360v60 c8360v60 = this.D;
            c8360v60.p.getClass();
            final long jR = C6718oz0.r();
            c8360v60.h.execute(new Runnable() { // from class: l60
                @Override // java.lang.Runnable
                public final void run() {
                    C8360v60 c8360v61 = c8360v60;
                    switch (AbstractC0094Ax.C(c8360v61.C)) {
                        case 0:
                        case 3:
                        case 7:
                            return;
                        case 1:
                        case 2:
                            int i2 = c8360v61.C;
                            c8360v61.i(4);
                            Long l = (Long) c8360v61.s.getLower();
                            long jLongValue = l.longValue();
                            if (jLongValue == Long.MAX_VALUE) {
                                throw new AssertionError("There should be a \"start\" before \"stop\"");
                            }
                            long j2 = j;
                            if (j2 == -1 || j2 < jLongValue) {
                                j2 = jR;
                            }
                            if (j2 < jLongValue) {
                                throw new AssertionError("The start time should be before the stop time.");
                            }
                            c8360v61.s = Range.create(l, Long.valueOf(j2));
                            D03.h(j2);
                            if (i2 == 3 && c8360v61.v != null) {
                                c8360v61.j();
                                return;
                            } else {
                                c8360v61.u = true;
                                c8360v61.w = AbstractC3162bg3.g().schedule(new RunnableC5145j60(c8360v61, 1), 1000L, TimeUnit.MILLISECONDS);
                                return;
                            }
                        case 4:
                        case 5:
                            c8360v61.i(1);
                            return;
                        case 6:
                        case 8:
                            throw new IllegalStateException("Encoder is released");
                        default:
                            throw new IllegalStateException("Unknown state: ".concat(NK.r(c8360v61.C)));
                    }
                }
            });
        }
        X50 x50 = this.P;
        if (x50 != null) {
            x50.close();
            this.P = null;
        }
        if (this.a0 != 2) {
            this.T = AbstractC3162bg3.g().schedule(new RunnableC6485o60(29, this, this.B), 1000L, TimeUnit.MILLISECONDS);
        } else {
            q(this.B);
        }
        final C8360v60 c8360v61 = this.B;
        c8360v61.p.getClass();
        final long jR2 = C6718oz0.r();
        c8360v61.h.execute(new Runnable() { // from class: l60
            @Override // java.lang.Runnable
            public final void run() {
                C8360v60 c8360v62 = c8360v61;
                switch (AbstractC0094Ax.C(c8360v62.C)) {
                    case 0:
                    case 3:
                    case 7:
                        return;
                    case 1:
                    case 2:
                        int i2 = c8360v62.C;
                        c8360v62.i(4);
                        Long l = (Long) c8360v62.s.getLower();
                        long jLongValue = l.longValue();
                        if (jLongValue == Long.MAX_VALUE) {
                            throw new AssertionError("There should be a \"start\" before \"stop\"");
                        }
                        long j2 = j;
                        if (j2 == -1 || j2 < jLongValue) {
                            j2 = jR2;
                        }
                        if (j2 < jLongValue) {
                            throw new AssertionError("The start time should be before the stop time.");
                        }
                        c8360v62.s = Range.create(l, Long.valueOf(j2));
                        D03.h(j2);
                        if (i2 == 3 && c8360v62.v != null) {
                            c8360v62.j();
                            return;
                        } else {
                            c8360v62.u = true;
                            c8360v62.w = AbstractC3162bg3.g().schedule(new RunnableC5145j60(c8360v62, 1), 1000L, TimeUnit.MILLISECONDS);
                            return;
                        }
                    case 4:
                    case 5:
                        c8360v62.i(1);
                        return;
                    case 6:
                    case 8:
                        throw new IllegalStateException("Encoder is released");
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(NK.r(c8360v62.C)));
                }
            }
        });
    }

    public final void E(final C6397nm c6397nm, boolean z) {
        ArrayList arrayList = this.s;
        if (!arrayList.isEmpty()) {
            C4419gO0 c4419gO0B = Z03.b(arrayList);
            if (!c4419gO0B.isDone()) {
                c4419gO0B.cancel(true);
            }
            arrayList.clear();
        }
        final int i = 0;
        arrayList.add(Kf3.i(new InterfaceC3496cx(this) { // from class: MO1
            public final /* synthetic */ VO1 P;

            {
                this.P = this;
            }

            @Override // defpackage.InterfaceC3496cx
            public final Object s(C3229bx c3229bx) {
                switch (i) {
                    case 0:
                        VO1 vo1 = this.P;
                        C8360v60 c8360v60 = vo1.B;
                        C2231Vl1 c2231Vl1 = new C2231Vl1(vo1, c3229bx, c6397nm, 4, false);
                        ExecutorC3804e52 executorC3804e52 = vo1.c;
                        synchronized (c8360v60.b) {
                            c8360v60.q = c2231Vl1;
                            c8360v60.r = executorC3804e52;
                            break;
                        }
                        return "videoEncodingFuture";
                    default:
                        VO1 vo2 = this.P;
                        vo2.getClass();
                        C0206Bz c0206Bz = new C0206Bz(3, vo2, c3229bx);
                        C0142Bj c0142Bj = vo2.A;
                        ExecutorC3804e52 executorC3804e53 = vo2.c;
                        c0142Bj.a.execute(new RunnableC3524d3(c0142Bj, executorC3804e53, new C7131qW2(vo2, c0206Bz, false, 13), 1));
                        C8360v60 c8360v61 = vo2.D;
                        C6397nm c6397nm2 = c6397nm;
                        C5410k52 c5410k52 = new C5410k52();
                        c5410k52.R = vo2;
                        c5410k52.O = c3229bx;
                        c5410k52.P = c0206Bz;
                        c5410k52.Q = c6397nm2;
                        synchronized (c8360v61.b) {
                            c8360v61.q = c5410k52;
                            c8360v61.r = executorC3804e53;
                            break;
                        }
                        return "audioEncodingFuture";
                }
            }
        }));
        if (m() && !z) {
            final int i2 = 1;
            arrayList.add(Kf3.i(new InterfaceC3496cx(this) { // from class: MO1
                public final /* synthetic */ VO1 P;

                {
                    this.P = this;
                }

                @Override // defpackage.InterfaceC3496cx
                public final Object s(C3229bx c3229bx) {
                    switch (i2) {
                        case 0:
                            VO1 vo1 = this.P;
                            C8360v60 c8360v60 = vo1.B;
                            C2231Vl1 c2231Vl1 = new C2231Vl1(vo1, c3229bx, c6397nm, 4, false);
                            ExecutorC3804e52 executorC3804e52 = vo1.c;
                            synchronized (c8360v60.b) {
                                c8360v60.q = c2231Vl1;
                                c8360v60.r = executorC3804e52;
                                break;
                            }
                            return "videoEncodingFuture";
                        default:
                            VO1 vo2 = this.P;
                            vo2.getClass();
                            C0206Bz c0206Bz = new C0206Bz(3, vo2, c3229bx);
                            C0142Bj c0142Bj = vo2.A;
                            ExecutorC3804e52 executorC3804e53 = vo2.c;
                            c0142Bj.a.execute(new RunnableC3524d3(c0142Bj, executorC3804e53, new C7131qW2(vo2, c0206Bz, false, 13), 1));
                            C8360v60 c8360v61 = vo2.D;
                            C6397nm c6397nm2 = c6397nm;
                            C5410k52 c5410k52 = new C5410k52();
                            c5410k52.R = vo2;
                            c5410k52.O = c3229bx;
                            c5410k52.P = c0206Bz;
                            c5410k52.Q = c6397nm2;
                            synchronized (c8360v61.b) {
                                c8360v61.q = c5410k52;
                                c8360v61.r = executorC3804e53;
                                break;
                            }
                            return "audioEncodingFuture";
                    }
                }
            }));
        }
        Z03.a(Z03.b(arrayList), new RF0(this, 8), AbstractC3162bg3.b());
    }

    public final void F() {
        C6397nm c6397nm = this.n;
        if (c6397nm != null) {
            c6397nm.w(new C7087qL2(c6397nm.U, j()));
        }
    }

    public final void G(UO1 uo1) {
        if (!b0.contains(this.h)) {
            throw new AssertionError("Can only updated non-pending state from a pending state, but state is " + this.h);
        }
        if (!c0.contains(uo1)) {
            throw new AssertionError("Invalid state transition. State is not a valid non-pending state while in a pending state: " + uo1);
        }
        if (this.i != uo1) {
            this.i = uo1;
            this.a.d(new C8272um(this.j, l(uo1), this.p));
        }
    }

    public final void H(X50 x50, C6397nm c6397nm) throws Exception {
        long size = x50.size() + this.G;
        long j = this.M;
        if (j != 0 && size > j) {
            String.format("Reach file size limit %d > %d", Long.valueOf(size), Long.valueOf(this.M));
            r(c6397nm, 2, null);
            return;
        }
        long jK = x50.K();
        long j2 = this.J;
        if (j2 == Long.MAX_VALUE) {
            this.J = jK;
            String.format("First audio time: %d (%s)", Long.valueOf(jK), D03.h(this.J));
        } else {
            TimeUnit timeUnit = TimeUnit.MICROSECONDS;
            long nanos = timeUnit.toNanos(jK - Math.min(this.I, j2));
            Re3.f("There should be a previous data for adjusting the duration.", this.L != Long.MAX_VALUE);
            long nanos2 = timeUnit.toNanos(jK - this.L) + nanos;
            long j3 = this.N;
            if (j3 != 0 && nanos2 > j3) {
                String.format("Audio data reaches duration limit %d > %d", Long.valueOf(nanos2), Long.valueOf(this.N));
                r(c6397nm, 9, null);
                return;
            }
        }
        this.y.writeSampleData(this.t.intValue(), x50.s(), x50.Z());
        this.G = size;
        this.L = jK;
    }

    public final void I(X50 x50, C6397nm c6397nm) throws Exception {
        if (this.u == null) {
            throw new AssertionError("Video data comes before the track is added to MediaMuxer.");
        }
        long size = x50.size() + this.G;
        long j = this.M;
        long j2 = 0;
        if (j != 0 && size > j) {
            String.format("Reach file size limit %d > %d", Long.valueOf(size), Long.valueOf(this.M));
            r(c6397nm, 2, null);
            return;
        }
        long jK = x50.K();
        long j3 = this.I;
        if (j3 == Long.MAX_VALUE) {
            this.I = jK;
            String.format("First video time: %d (%s)", Long.valueOf(jK), D03.h(this.I));
        } else {
            TimeUnit timeUnit = TimeUnit.MICROSECONDS;
            long nanos = timeUnit.toNanos(jK - Math.min(j3, this.J));
            Re3.f("There should be a previous data for adjusting the duration.", this.K != Long.MAX_VALUE);
            long nanos2 = timeUnit.toNanos(jK - this.K) + nanos;
            long j4 = this.N;
            if (j4 != 0 && nanos2 > j4) {
                String.format("Video data reaches duration limit %d > %d", Long.valueOf(nanos2), Long.valueOf(this.N));
                r(c6397nm, 9, null);
                return;
            }
            j2 = nanos;
        }
        this.y.writeSampleData(this.u.intValue(), x50.s(), x50.Z());
        this.G = size;
        this.H = j2;
        this.K = jK;
        F();
    }

    @Override // defpackage.InterfaceC6283nL2
    public final void a(C1105Kp2 c1105Kp2) {
        c(c1105Kp2, 1);
    }

    @Override // defpackage.InterfaceC6283nL2
    public final InterfaceC0168Bp1 b() {
        return this.a;
    }

    @Override // defpackage.InterfaceC6283nL2
    public final void c(C1105Kp2 c1105Kp2, int i) {
        synchronized (this.f) {
            try {
                Objects.toString(this.h);
                if (this.h == UO1.W) {
                    z(UO1.O);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.c.execute(new KO1(this, c1105Kp2, i, 0));
    }

    @Override // defpackage.InterfaceC6283nL2
    public final WK2 d(InterfaceC1449Ny interfaceC1449Ny) {
        return new XO1(interfaceC1449Ny);
    }

    @Override // defpackage.InterfaceC6283nL2
    public final InterfaceC0168Bp1 e() {
        return this.z;
    }

    @Override // defpackage.InterfaceC6283nL2
    public final void f(int i) {
        this.c.execute(new RunnableC6092me(this, i, 3));
    }

    public final void g(C1105Kp2 c1105Kp2, int i) {
        C6129mm c6129mm;
        if (c1105Kp2.a()) {
            return;
        }
        JO1 jo1 = new JO1(this);
        ExecutorC3804e52 executorC3804e52 = this.c;
        c1105Kp2.c(executorC3804e52, jo1);
        XO1 xo1 = new XO1(c1105Kp2.e.h());
        W30 w30 = c1105Kp2.c;
        WO1 wo1D = xo1.d(w30);
        Size size = c1105Kp2.b;
        if (wo1D == null) {
            c6129mm = C6129mm.i;
        } else {
            TreeMap treeMap = wo1D.b;
            Map.Entry entryCeilingEntry = treeMap.ceilingEntry(size);
            if (entryCeilingEntry != null) {
                c6129mm = (C6129mm) entryCeilingEntry.getValue();
            } else {
                Map.Entry entryFloorEntry = treeMap.floorEntry(size);
                c6129mm = entryFloorEntry != null ? (C6129mm) entryFloorEntry.getValue() : C6129mm.i;
            }
        }
        Objects.toString(c6129mm);
        Objects.toString(size);
        if (c6129mm != C6129mm.i) {
            C1297Mm c1297MmA = xo1.a(c6129mm, w30);
            this.r = c1297MmA;
            if (c1297MmA == null) {
                throw new AssertionError("Camera advertised available quality but did not produce EncoderProfiles  for advertised quality.");
            }
        }
        Objects.toString(this.B);
        C5207jK2 c5207jK2 = this.V;
        c5207jK2.c();
        Z03.h((InterfaceFutureC7364rO0) c5207jK2.Y).a(new KO1(this, c1105Kp2, i, 1), executorC3804e52);
    }

    /* JADX WARN: Code duplicated, block: B:66:0x011f A[Catch: all -> 0x00e9, TryCatch #1 {all -> 0x00e9, blocks: (B:39:0x00c3, B:41:0x00c7, B:42:0x00cf, B:80:0x0157, B:45:0x00d8, B:47:0x00dc, B:49:0x00e2, B:55:0x00ed, B:57:0x00f9, B:60:0x0104, B:61:0x0117, B:64:0x011b, B:66:0x011f, B:67:0x012a, B:69:0x012e, B:71:0x0134, B:75:0x013c, B:76:0x0144, B:78:0x0148, B:94:0x0180, B:95:0x0187), top: B:104:0x00c3 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x012a A[Catch: all -> 0x00e9, TryCatch #1 {all -> 0x00e9, blocks: (B:39:0x00c3, B:41:0x00c7, B:42:0x00cf, B:80:0x0157, B:45:0x00d8, B:47:0x00dc, B:49:0x00e2, B:55:0x00ed, B:57:0x00f9, B:60:0x0104, B:61:0x0117, B:64:0x011b, B:66:0x011f, B:67:0x012a, B:69:0x012e, B:71:0x0134, B:75:0x013c, B:76:0x0144, B:78:0x0148, B:94:0x0180, B:95:0x0187), top: B:104:0x00c3 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x012e A[Catch: all -> 0x00e9, TryCatch #1 {all -> 0x00e9, blocks: (B:39:0x00c3, B:41:0x00c7, B:42:0x00cf, B:80:0x0157, B:45:0x00d8, B:47:0x00dc, B:49:0x00e2, B:55:0x00ed, B:57:0x00f9, B:60:0x0104, B:61:0x0117, B:64:0x011b, B:66:0x011f, B:67:0x012a, B:69:0x012e, B:71:0x0134, B:75:0x013c, B:76:0x0144, B:78:0x0148, B:94:0x0180, B:95:0x0187), top: B:104:0x00c3 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x013b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0144 A[Catch: all -> 0x00e9, TryCatch #1 {all -> 0x00e9, blocks: (B:39:0x00c3, B:41:0x00c7, B:42:0x00cf, B:80:0x0157, B:45:0x00d8, B:47:0x00dc, B:49:0x00e2, B:55:0x00ed, B:57:0x00f9, B:60:0x0104, B:61:0x0117, B:64:0x011b, B:66:0x011f, B:67:0x012a, B:69:0x012e, B:71:0x0134, B:75:0x013c, B:76:0x0144, B:78:0x0148, B:94:0x0180, B:95:0x0187), top: B:104:0x00c3 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0148 A[Catch: all -> 0x00e9, TryCatch #1 {all -> 0x00e9, blocks: (B:39:0x00c3, B:41:0x00c7, B:42:0x00cf, B:80:0x0157, B:45:0x00d8, B:47:0x00dc, B:49:0x00e2, B:55:0x00ed, B:57:0x00f9, B:60:0x0104, B:61:0x0117, B:64:0x011b, B:66:0x011f, B:67:0x012a, B:69:0x012e, B:71:0x0134, B:75:0x013c, B:76:0x0144, B:78:0x0148, B:94:0x0180, B:95:0x0187), top: B:104:0x00c3 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0154  */
    public final void h(int i) {
        C6819pL2 c6819pL2;
        boolean z;
        C1105Kp2 c1105Kp2;
        if (this.n == null) {
            throw new AssertionError("Attempted to finalize in-progress recording, but no recording is in progress.");
        }
        MediaMuxer mediaMuxer = this.y;
        int i2 = 1;
        C6397nm c6397nmP = null;
        if (mediaMuxer != null) {
            try {
                mediaMuxer.stop();
                this.y.release();
            } catch (IllegalStateException e) {
                e.getMessage();
                if (i == 0) {
                    i = 1;
                }
            }
            this.y = null;
        } else if (i == 0) {
            i = 8;
        }
        this.n.c(this.F);
        P63 p63 = this.n.U;
        C6665om c6665omJ = j();
        Uri uri = this.F;
        Re3.e(uri, "OutputUri cannot be null.");
        C3720dm c3720dm = new C3720dm(uri);
        C6397nm c6397nm = this.n;
        int i3 = 0;
        if (i == 0) {
            c6819pL2 = new C6819pL2(p63, c6665omJ, c3720dm, 0);
        } else {
            Re3.b("An error type is required.", i != 0);
            c6819pL2 = new C6819pL2(p63, c6665omJ, c3720dm, i);
        }
        c6397nm.w(c6819pL2);
        C6397nm c6397nm2 = this.n;
        this.n = null;
        this.o = false;
        this.t = null;
        this.u = null;
        this.s.clear();
        this.F = Uri.EMPTY;
        this.G = 0L;
        this.H = 0L;
        this.I = Long.MAX_VALUE;
        this.J = Long.MAX_VALUE;
        this.K = Long.MAX_VALUE;
        this.L = Long.MAX_VALUE;
        this.O = 1;
        this.R = null;
        this.X = 0.0d;
        while (true) {
            Xh3 xh3 = this.Q;
            if (xh3.c()) {
                break;
            } else {
                xh3.a();
            }
        }
        x(null);
        int iC = AbstractC0094Ax.C(this.Z);
        if (iC == 1) {
            throw new AssertionError("Incorrectly finalize recording when audio state is IDLING");
        }
        int i4 = 4;
        if (iC == 2 || iC == 3) {
            this.Z = 2;
            C0142Bj c0142Bj = this.A;
            c0142Bj.a.execute(new Z9(c0142Bj, 3));
        } else if (iC == 4 || iC == 5) {
            this.Z = 1;
        }
        synchronized (this.f) {
            try {
                if (this.k != c6397nm2) {
                    throw new AssertionError("Active recording did not match finalized recording on finalize.");
                }
                this.k = null;
                switch (this.h.ordinal()) {
                    case 1:
                        z = false;
                        if (this.a0 == 3) {
                            c6397nmP = this.l;
                            this.l = null;
                            z(UO1.O);
                            i2 = 0;
                        } else if (this.g) {
                            this.x = null;
                            c1105Kp2 = this.v;
                            if (c1105Kp2 != null || c1105Kp2.a()) {
                                i2 = 0;
                            }
                            G(UO1.O);
                            i4 = 0;
                            i3 = i2;
                            i2 = i4;
                        } else if (this.B != null) {
                            i2 = 0;
                            i4 = 0;
                            c6397nmP = p(this.h);
                            c6397nmP = null;
                        } else {
                            i2 = 0;
                            i4 = i2;
                        }
                        break;
                    case 2:
                        z = true;
                        if (this.a0 == 3) {
                            c6397nmP = this.l;
                            this.l = null;
                            z(UO1.O);
                            i2 = 0;
                        } else if (this.g) {
                            this.x = null;
                            c1105Kp2 = this.v;
                            if (c1105Kp2 != null) {
                                i2 = 0;
                            } else {
                                i2 = 0;
                            }
                            G(UO1.O);
                            i4 = 0;
                            i3 = i2;
                            i2 = i4;
                        } else if (this.B != null) {
                            i2 = 0;
                            i4 = 0;
                            c6397nmP = p(this.h);
                            c6397nmP = null;
                        } else {
                            i2 = 0;
                            i4 = i2;
                        }
                        break;
                    case 3:
                        throw new AssertionError("Unexpected state on finalize of recording: " + this.h);
                    case 4:
                    case 5:
                    case 6:
                        if (!this.g) {
                            z(UO1.R);
                            z = false;
                            i2 = 0;
                            i4 = i2;
                        } else {
                            this.x = null;
                            C1105Kp2 c1105Kp3 = this.v;
                            if (c1105Kp3 == null || c1105Kp3.a()) {
                                i2 = 0;
                            }
                            z(UO1.O);
                            z = false;
                            i4 = 0;
                            i3 = i2;
                            i2 = i4;
                        }
                        break;
                    case 7:
                        c6397nmP = null;
                        z = false;
                        i4 = 0;
                        break;
                    default:
                        z = false;
                        i2 = 0;
                        i4 = i2;
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i3 != 0) {
            g(this.v, this.Y);
            return;
        }
        if (i2 != 0) {
            u();
            return;
        }
        if (c6397nmP != null) {
            if (this.g) {
                throw new AssertionError("Attempt to start a pending recording while the Recorder is waiting for a new surface request.");
            }
            C(c6397nmP, z);
        } else if (c6397nmP != null) {
            i(c6397nmP, i4);
        }
    }

    public final void i(C6397nm c6397nm, int i) {
        Uri uri = Uri.EMPTY;
        c6397nm.c(uri);
        C6665om c6665omA = C6665om.a(0L, 0L, new C7732sl(1, 0.0d, this.R));
        Re3.e(uri, "OutputUri cannot be null.");
        C3720dm c3720dm = new C3720dm(uri);
        Re3.b("An error type is required.", i != 0);
        c6397nm.w(new C6819pL2(c6397nm.U, c6665omA, c3720dm, i));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0040  */
    public final C6665om j() {
        int i;
        long j = this.H;
        long j2 = this.G;
        int i2 = this.Z;
        int iC = AbstractC0094Ax.C(i2);
        if (iC != 0) {
            i = 2;
            if (iC == 2) {
                i = 1;
            } else if (iC != 3) {
                i = 4;
                if (iC == 4) {
                    i = 3;
                } else if (iC != 5) {
                    throw new AssertionError("Invalid internal audio state: ".concat(AbstractC2951au1.l(i2)));
                }
            } else {
                C6397nm c6397nm = this.n;
                if (c6397nm != null && c6397nm.T.get()) {
                    i = 5;
                } else if (!this.S) {
                    i = 0;
                }
            }
        } else {
            i = 1;
        }
        return C6665om.a(j, j2, new C7732sl(i, this.X, this.R));
    }

    public final boolean m() {
        return this.Z == 4;
    }

    public final boolean n() {
        C6397nm c6397nm = this.n;
        return c6397nm != null && c6397nm.Y;
    }

    public final C6397nm p(UO1 uo1) {
        boolean z;
        if (uo1 == UO1.Q) {
            z = true;
        } else {
            if (uo1 != UO1.P) {
                throw new AssertionError("makePendingRecordingActiveLocked() can only be called from a pending state.");
            }
            z = false;
        }
        if (this.k != null) {
            throw new AssertionError("Cannot make pending recording active because another recording is already active.");
        }
        C6397nm c6397nm = this.l;
        if (c6397nm == null) {
            throw new AssertionError("Pending recording should exist when in a PENDING state.");
        }
        this.k = c6397nm;
        this.l = null;
        if (z) {
            z(UO1.T);
        } else {
            z(UO1.S);
        }
        return c6397nm;
    }

    public final void r(C6397nm c6397nm, int i, IOException iOException) throws Exception {
        boolean z;
        if (c6397nm != this.n) {
            throw new AssertionError("Internal error occurred on recording that is not the current in-progress recording.");
        }
        synchronized (this.f) {
            try {
                z = false;
                switch (this.h.ordinal()) {
                    case 0:
                    case 3:
                    case 8:
                        throw new AssertionError("In-progress recording error occurred while in unexpected state: " + this.h);
                    case 4:
                    case 5:
                        z(UO1.U);
                        z = true;
                    case 1:
                    case 2:
                    case 6:
                    case 7:
                        if (c6397nm != this.k) {
                            throw new AssertionError("Internal error occurred for recording but it is not the active recording.");
                        }
                        break;
                    default:
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            D(c6397nm, -1L, i, iOException);
        }
    }

    public final void s() {
        C0142Bj c0142Bj = this.A;
        if (c0142Bj == null) {
            throw new AssertionError("Cannot release null audio source.");
        }
        this.A = null;
        String.format("Releasing audio source: 0x%x", Integer.valueOf(c0142Bj.hashCode()));
        Z03.a(Kf3.i(new O2(c0142Bj, 1)), new C2659Zo1(c0142Bj, 3), AbstractC3162bg3.b());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void t(boolean z) {
        boolean z2;
        boolean z3;
        synchronized (this.f) {
            try {
                z2 = true;
                z3 = false;
                switch (this.h.ordinal()) {
                    case 0:
                    case 3:
                    case 8:
                        break;
                    case 1:
                    case 2:
                        G(UO1.V);
                        break;
                    case 4:
                    case 5:
                        Re3.f("In-progress recording shouldn't be null when in state " + this.h, this.n != null);
                        if (this.k != this.n) {
                            throw new AssertionError("In-progress recording does not match the active recording. Unable to reset encoder.");
                        }
                        if (!n()) {
                            z(UO1.V);
                            z3 = true;
                            z2 = false;
                        }
                        break;
                        break;
                    case 6:
                        z(UO1.V);
                        z2 = false;
                        break;
                    case 7:
                    default:
                        z2 = false;
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z2) {
            if (z3) {
                D(this.n, -1L, 4, null);
            }
        } else if (z) {
            v();
        } else {
            u();
        }
    }

    public final void u() {
        C8360v60 c8360v60 = this.D;
        if (c8360v60 != null) {
            c8360v60.h.execute(new RunnableC5145j60(c8360v60, 4));
            this.D = null;
            this.E = null;
        }
        if (this.A != null) {
            s();
        }
        this.Z = 1;
        v();
    }

    public final void v() {
        C1105Kp2 c1105Kp2;
        C8360v60 c8360v60 = this.B;
        boolean z = true;
        if (c8360v60 != null) {
            C5207jK2 c5207jK2 = this.W;
            if (c5207jK2 != null) {
                Re3.f(null, ((C8360v60) c5207jK2.T) == c8360v60);
                Objects.toString(this.B);
                this.W.i();
                this.W = null;
                this.B = null;
                this.C = null;
                y(null);
            } else {
                Objects.toString(c8360v60);
                C5207jK2 c5207jK3 = this.V;
                c5207jK3.c();
                Z03.h((InterfaceFutureC7364rO0) c5207jK3.Y);
            }
        }
        synchronized (this.f) {
            try {
                switch (this.h.ordinal()) {
                    case 1:
                    case 2:
                        G(UO1.O);
                        break;
                    case 4:
                    case 5:
                    case 8:
                        if (n()) {
                            z = false;
                            break;
                        }
                    case 3:
                    case 6:
                    case 7:
                        z(UO1.O);
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.U = false;
        if (!z || (c1105Kp2 = this.v) == null || c1105Kp2.a()) {
            return;
        }
        g(this.v, this.Y);
    }

    public final void w() {
        if (b0.contains(this.h)) {
            z(this.i);
        } else {
            throw new AssertionError("Cannot restore non-pending state when in state " + this.h);
        }
    }

    public final void x(C0258Cm c0258Cm) {
        Objects.toString(c0258Cm);
        this.p = c0258Cm;
        synchronized (this.f) {
            this.a.d(new C8272um(this.j, l(this.h), c0258Cm));
        }
    }

    public final void y(Surface surface) {
        int iHashCode;
        if (this.w == surface) {
            return;
        }
        this.w = surface;
        synchronized (this.f) {
            if (surface != null) {
                try {
                    iHashCode = surface.hashCode();
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                iHashCode = 0;
            }
            if (this.j != iHashCode) {
                this.j = iHashCode;
                this.a.d(new C8272um(iHashCode, l(this.h), this.p));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    public final void z(UO1 uo1) {
        int iL;
        UO1 uo2 = this.h;
        if (uo2 == uo1) {
            throw new AssertionError("Attempted to transition to state " + uo1 + ", but Recorder is already in state " + uo1);
        }
        Objects.toString(uo2);
        Objects.toString(uo1);
        Set set = b0;
        if (set.contains(uo1)) {
            if (!set.contains(this.h)) {
                if (!c0.contains(this.h)) {
                    throw new AssertionError("Invalid state transition. Should not be transitioning to a PENDING state from state " + this.h);
                }
                UO1 uo3 = this.h;
                this.i = uo3;
                iL = l(uo3);
            }
            this.h = uo1;
            if (iL == 0) {
                iL = l(uo1);
            }
            this.a.d(new C8272um(this.j, iL, this.p));
        }
        if (this.i != null) {
            this.i = null;
        }
        iL = 0;
        this.h = uo1;
        if (iL == 0) {
            iL = l(uo1);
        }
        this.a.d(new C8272um(this.j, iL, this.p));
    }
}
