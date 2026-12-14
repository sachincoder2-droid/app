package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioRouting;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AutomaticGainControl;
import android.media.audiofx.EnvironmentalReverb;
import android.media.audiofx.NoiseSuppressor;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class AO2 {
    public static final long[] g4 = {400, 1500, 3000, 5000, 8000, 12000, 20000};
    public static final Set h4 = B52.i(3, 4, 8, 7, 22, 11, 23, 26, 27, 9, 19, 13);
    public volatile boolean A;
    public C3197bp A0;
    public volatile long A1;
    public volatile long A2;
    public volatile boolean A3;
    public volatile long B;
    public long B0;
    public final AtomicInteger B1;
    public volatile float B2;
    public volatile long B3;
    public volatile boolean C;
    public final C8791wi C0;
    public final BF2 C1;
    public volatile long C2;
    public volatile long C3;
    public volatile boolean D;
    public volatile boolean D0;
    public final C8810wm1 D1;
    public volatile long D2;
    public volatile long D3;
    public volatile int E;
    public final AudioManager E0;
    public final float[] E1;
    public volatile long E2;
    public volatile boolean E3;
    public volatile boolean F;
    public volatile AudioRecord F0;
    public int F1;
    public final AtomicLong F2;
    public volatile long F3;
    public long G;
    public volatile AudioRecord G0;
    public final float[] G1;
    public final A70 G2;
    public volatile long G3;
    public long H;
    public C2020Tk2 H0;
    public final float[] H1;
    public final C1253Mb H2;
    public long H3;
    public boolean I;
    public C4766hg1 I0;
    public int I1;
    public final C5491kO2 I2;
    public volatile int I3;
    public C4689hO2 J;
    public final int J0;
    public final C6183mz1 J1;
    public final C9009xX1 J2;
    public final ReentrantLock J3;
    public C6831pO2 K;
    public AcousticEchoCanceler K0;
    public boolean K1;
    public volatile LW1 K2;
    public volatile boolean K3;
    public SharedPreferences.OnSharedPreferenceChangeListener L;
    public NoiseSuppressor L0;
    public C5915lz1 L1;
    public volatile boolean L2;
    public volatile int L3;
    public final C0078At M;
    public AutomaticGainControl M0;
    public boolean M1;
    public volatile boolean M2;
    public volatile long M3;
    public volatile boolean N;
    public volatile AudioTrack N0;
    public boolean N1;
    public long N2;
    public volatile long N3;
    public volatile long O;
    public final int O0;
    public volatile long O1;
    public long O2;
    public volatile boolean O3;
    public volatile boolean P;
    public final ConcurrentLinkedQueue P0;
    public int P1;
    public final C6222n70 P2;
    public volatile C2020Tk2 P3;
    public volatile boolean Q;
    public final AtomicInteger Q0;
    public volatile int Q1;
    public final C6222n70 Q2;
    public volatile boolean Q3;
    public volatile long R;
    public C2020Tk2 R0;
    public volatile int R1;
    public final C6222n70 R2;
    public volatile long R3;
    public volatile int S;
    public C2020Tk2 S0;
    public ByteArrayOutputStream S1;
    public volatile InterfaceC0035Ai0 S2;
    public final C5491kO2 S3;
    public volatile Set T;
    public C1563Pa1 T0;
    public volatile Future T1;
    public final AtomicInteger T2;
    public volatile boolean T3;
    public final C9640zt U;
    public C4889i80 U0;
    public final ExecutorService U1;
    public final AtomicLong U2;
    public volatile boolean U3;
    public volatile String V;
    public volatile EnumC4483gd1 V0;
    public final C6222n70 V1;
    public volatile InterfaceC0659Gi0 V2;
    public volatile long V3;
    public volatile boolean W;
    public SharedPreferences.OnSharedPreferenceChangeListener W0;
    public int W1;
    public volatile long W2;
    public volatile long W3;
    public volatile long X;
    public volatile boolean X0;
    public final ConcurrentLinkedQueue X1;
    public final AtomicInteger X2;
    public volatile boolean X3;
    public volatile boolean Y;
    public volatile boolean Y0;
    public final AtomicLong Y1;
    public final AtomicInteger Y2;
    public volatile boolean Y3;
    public final AtomicInteger Z;
    public volatile String Z0;
    public volatile boolean Z1;
    public volatile long Z2;
    public volatile InterfaceC0035Ai0 Z3;
    public final Context a;
    public final Object a0;
    public volatile boolean a1;
    public long a2;
    public volatile boolean a3;
    public volatile InterfaceC0139Bi0 a4;
    public final boolean b;
    public volatile int b0;
    public volatile boolean b1;
    public boolean b2;
    public int b3;
    public volatile int b4;
    public final C6547oK2 c;
    public volatile int c0;
    public final AtomicInteger c1;
    public volatile long c2;
    public long c3;
    public long c4;
    public final InterfaceC0139Bi0 d;
    public volatile long d0;
    public volatile boolean d1;
    public volatile boolean d2;
    public int d3;
    public int d4;
    public final InterfaceC0139Bi0 e;
    public volatile long e0;
    public volatile C6831pO2 e1;
    public volatile long e2;
    public final C5300jg1 e3;
    public volatile int e4;
    public final InterfaceC0139Bi0 f;
    public volatile boolean f0;
    public int f1;
    public long f2;
    public final AudioTimestamp f3;
    public volatile int f4;
    public final InterfaceC0139Bi0 g;
    public volatile boolean g0;
    public int g1;
    public long g2;
    public AudioRecord g3;
    public final InterfaceC0139Bi0 h;
    public String h0;
    public final C6666om0 h1;
    public long h2;
    public final C1223Lt1 h3;
    public final InterfaceC0139Bi0 i;
    public C4421gO2 i0;
    public volatile C2020Tk2 i1;
    public long i2;
    public final C4140fL1 i3;
    public final InterfaceC0035Ai0 j;
    public AudioRecord j0;
    public final C5139j5 j1;
    public long j2;
    public final C0379Dq0 j3;
    public final C3639dU k = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b).H(new C9050xg0(this)));
    public C4421gO2 k0;
    public final C7814t40 k1;
    public long k2;
    public final C4535gp k3;
    public volatile boolean l;
    public AudioTrack l0;
    public boolean l1;
    public volatile long l2;
    public final C6222n70[] l3;
    public volatile boolean m;
    public volatile boolean m0;
    public C2345Wo m1;
    public volatile long m2;
    public final C6222n70 m3;
    public volatile float n;
    public volatile long n0;
    public final C6302nQ1 n1;
    public float n2;
    public volatile boolean n3;
    public volatile boolean o;
    public volatile float o0;
    public long o1;
    public final C6222n70 o2;
    public final AtomicBoolean o3;
    public volatile boolean p;
    public long p0;
    public long p1;
    public final C6222n70 p2;
    public boolean p3;
    public volatile boolean q;
    public final Object q0;
    public boolean q1;
    public int q2;
    public volatile boolean q3;
    public volatile boolean r;
    public volatile int r0;
    public final C2553Yo r1;
    public YM r2;
    public final AtomicInteger r3;
    public volatile boolean s;
    public int s0;
    public final C4708hT1 s1;
    public InterfaceC0035Ai0 s2;
    public final C6838pQ1 s3;
    public volatile boolean t;
    public int t0;
    public int t1;
    public final C5465kI0 t2;
    public final C4153fO2 t3;
    public final C5553kd1 u;
    public volatile long u0;
    public int u1;
    public volatile boolean u2;
    public volatile long u3;
    public volatile boolean v;
    public volatile long v0;
    public final C6222n70 v1;
    public volatile long v2;
    public int v3;
    public volatile C9104xt w;
    public volatile long w0;
    public final C6222n70 w1;
    public volatile long w2;
    public final AudioTimestamp w3;
    public final C9372yt x;
    public volatile long x0;
    public int x1;
    public long x2;
    public int x3;
    public volatile String y;
    public final CI2 y0;
    public long y1;
    public float y2;
    public boolean y3;
    public volatile String z;
    public final C2657Zo z0;
    public final C3844eE1 z1;
    public final StringBuilder z2;
    public long z3;

    public AO2(Context context, float f, boolean z, boolean z2, boolean z3, boolean z4, C6547oK2 c6547oK2, C2862aa1 c2862aa1, C2862aa1 c2862aa2, C2862aa1 c2862aa3, C2862aa1 c2862aa4, C2862aa1 c2862aa5, C2862aa1 c2862aa6, Z91 z91) {
        this.a = context;
        this.b = z4;
        this.c = c6547oK2;
        this.d = c2862aa1;
        this.e = c2862aa2;
        this.f = c2862aa3;
        this.g = c2862aa4;
        this.h = c2862aa5;
        this.i = c2862aa6;
        this.j = z91;
        this.l = z;
        this.m = z2;
        this.n = AbstractC9316yf3.h(f, 0.0f, 2.0f);
        this.r = z3;
        C5553kd1 c5553kd1 = new C5553kd1();
        c5553kd1.a = 1;
        c5553kd1.d = -1.0f;
        this.u = c5553kd1;
        this.x = new C9372yt();
        this.I = true;
        this.M = new C0078At();
        this.T = V50.O;
        this.U = new C9640zt();
        this.Z = new AtomicInteger(0);
        this.a0 = new Object();
        this.p0 = -1L;
        this.q0 = new Object();
        this.y0 = new CI2();
        C2657Zo c2657Zo = new C2657Zo();
        c2657Zo.a = 0.05f;
        c2657Zo.d = 1;
        this.z0 = c2657Zo;
        this.C0 = new C8791wi();
        this.E0 = (AudioManager) context.getSystemService("audio");
        this.J0 = 16000;
        this.O0 = 24000;
        this.P0 = new ConcurrentLinkedQueue();
        this.Q0 = new AtomicInteger(0);
        this.V0 = EnumC4483gd1.P;
        this.b1 = true;
        this.c1 = new AtomicInteger(0);
        this.f1 = -1;
        this.h1 = new C6666om0(11);
        C5139j5 c5139j5 = new C5139j5(new C4337g5(new HT(context)), new C5491kO2(this, 0));
        this.j1 = c5139j5;
        this.k1 = new C7814t40(new C6743p40(), c5139j5);
        this.m1 = new C2345Wo();
        this.n1 = new C6302nQ1();
        this.o1 = -1L;
        this.r1 = new C2553Yo();
        this.s1 = new C4708hT1();
        this.v1 = new C6222n70(1000L);
        this.w1 = new C6222n70(1000L);
        this.y1 = -2305843009213693952L;
        this.z1 = new C3844eE1();
        this.A1 = -1L;
        this.B1 = new AtomicInteger(0);
        BF2 bf2 = new BF2();
        bf2.a = -2305843009213693952L;
        this.C1 = bf2;
        this.D1 = new C8810wm1();
        this.E1 = new float[8];
        float[] fArr = new float[15];
        for (int i = 0; i < 15; i++) {
            fArr[i] = Float.NaN;
        }
        this.G1 = fArr;
        float[] fArr2 = new float[15];
        for (int i2 = 0; i2 < 15; i2++) {
            fArr2[i2] = Float.NaN;
        }
        this.H1 = fArr2;
        this.J1 = new C6183mz1();
        this.U1 = Executors.newSingleThreadExecutor(new ThreadFactoryC2989b3(16));
        this.d4 = 1;
        this.V1 = new C6222n70(2000L);
        this.X1 = new ConcurrentLinkedQueue();
        this.Y1 = new AtomicLong(0L);
        this.d2 = true;
        this.g2 = -1L;
        this.k2 = 48000L;
        this.l2 = Long.MIN_VALUE;
        this.m2 = Long.MIN_VALUE;
        this.n2 = -120.0f;
        this.o2 = new C6222n70(2000L);
        this.p2 = new C6222n70(300L);
        this.t2 = new C5465kI0();
        this.y2 = Float.NaN;
        this.z2 = new StringBuilder();
        this.B2 = Float.NaN;
        this.D2 = -1L;
        this.F2 = new AtomicLong(0L);
        this.G2 = new A70();
        this.H2 = new C1253Mb(this, 5);
        this.I2 = new C5491kO2(this, 3);
        this.J2 = new C9009xX1(this, 15);
        this.K2 = new LW1(new SV2(), 3);
        this.O2 = -2305843009213693952L;
        this.P2 = new C6222n70(1000L);
        this.Q2 = new C6222n70(1000L);
        this.R2 = new C6222n70(1000L);
        this.T2 = new AtomicInteger(0);
        this.U2 = new AtomicLong(0L);
        this.e4 = 1;
        this.X2 = new AtomicInteger(0);
        this.Y2 = new AtomicInteger(0);
        this.Z2 = Long.MIN_VALUE;
        this.a3 = true;
        this.e3 = new C5300jg1(this.J0);
        this.f3 = new AudioTimestamp();
        this.h3 = new C1223Lt1();
        this.i3 = new C4140fL1();
        this.j3 = new C0379Dq0(this.J0);
        this.k3 = new C4535gp();
        C6222n70[] c6222n70Arr = new C6222n70[3];
        for (int i3 = 0; i3 < 3; i3++) {
            c6222n70Arr[i3] = new C6222n70(1000L);
        }
        this.l3 = c6222n70Arr;
        this.m3 = new C6222n70(2000L);
        this.o3 = new AtomicBoolean(false);
        this.r3 = new AtomicInteger(0);
        this.s3 = new C6838pQ1(this.O0);
        this.t3 = new C4153fO2(this);
        this.w3 = new AudioTimestamp();
        this.A3 = true;
        this.G3 = 24000L;
        this.J3 = new ReentrantLock();
        this.f4 = 1;
        this.S3 = new C5491kO2(this, 4);
        this.Z3 = SK2.S;
    }

    public static String B(AudioDeviceInfo audioDeviceInfo) {
        Object nu1;
        Object nu2;
        String str = null;
        try {
            CharSequence productName = audioDeviceInfo.getProductName();
            nu1 = productName != null ? productName.toString() : null;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        boolean z = nu1 instanceof NU1;
        Object obj = nu1;
        if (z) {
            obj = null;
        }
        String str2 = (String) obj;
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                nu2 = audioDeviceInfo.getAddress();
            } catch (Throwable th2) {
                nu2 = new NU1(th2);
            }
            str = (String) (nu2 instanceof NU1 ? null : nu2);
        }
        List list = AbstractC0286Ct.a;
        int type = audioDeviceInfo.getType();
        if (str2 == null) {
            str2 = "";
        }
        if (str == null) {
            str = "";
        }
        return AbstractC5868ln2.U(Integer.toHexString((type + "|" + str2 + "|" + str).hashCode()), 8, '0');
    }

    public static void C(AO2 ao2) {
        ao2.getClass();
        ao2.B = System.currentTimeMillis();
        ao2.A = true;
    }

    public static void D0(AO2 ao2, String str, String str2, boolean z, int i) {
        long j;
        String str3;
        String str4 = (i & 2) != 0 ? "" : str2;
        boolean z2 = (i & 4) != 0 ? false : z;
        if (ao2.M2) {
            ao2.U(str, str4);
            return;
        }
        if (ao2.l0(250L)) {
            try {
                if (ao2.f4 == 3 && !ao2.O3) {
                    ao2.f4 = 1;
                    ao2.L3++;
                    int i2 = ao2.L3;
                    ao2.s2 = null;
                    ao2.r2 = null;
                    ao2.K3 = false;
                    long jNanoTime = System.nanoTime();
                    if (z2) {
                        C5465kI0 c5465kI0 = ao2.t2;
                        long j2 = ao2.N3 / 1000000;
                        j = jNanoTime;
                        long j3 = ao2.x2;
                        c5465kI0.c = j2;
                        c5465kI0.d = jNanoTime / 1000000;
                        c5465kI0.f = j2;
                        c5465kI0.e = j3;
                        ao2.A2 = j / 1000000;
                        ao2.B2 = ao2.y2;
                        synchronized (ao2.z2) {
                            ao2.z2.setLength(0);
                        }
                    } else {
                        j = jNanoTime;
                        ao2.t2.c = -2305843009213693952L;
                    }
                    ao2.u2 = z2;
                    try {
                        AudioTrack audioTrack = ao2.N0;
                        if (audioTrack != null) {
                            audioTrack.play();
                        }
                    } catch (Throwable unused) {
                    }
                    long j4 = (j - ao2.N3) / 1000000;
                    long j5 = j;
                    ao2.B3 = j5;
                    long jC = AbstractC9316yf3.c(ao2.C3 - ao2.F3, 0L);
                    ao2.J3.unlock();
                    C2020Tk2 c2020Tk2 = ao2.P3;
                    if (c2020Tk2 != null) {
                        c2020Tk2.g(null);
                    }
                    if (!ao2.a1) {
                        try {
                            ao2.k1.a(j5);
                        } catch (Throwable th) {
                            ao2.p("detector", th);
                        }
                    }
                    if (ao2.L3 == i2) {
                        ao2.E3 = true;
                    }
                    synchronized (ao2.r1) {
                        C2553Yo c2553Yo = ao2.r1;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        str3 = str4;
                        c2553Yo.c = Math.max(c2553Yo.c, c2553Yo.a + jCurrentTimeMillis);
                        c2553Yo.d = jCurrentTimeMillis;
                        c2553Yo.f = false;
                    }
                    ao2.n3 = true;
                    ao2.q3 = true;
                    N0(Ac3.j(j4, (jC * 1000) / ((long) ao2.O0), str, "") + str3);
                    ao2.o0(str, false);
                    return;
                }
                ao2.J3.unlock();
            } catch (Throwable th2) {
                ao2.J3.unlock();
                throw th2;
            }
        }
    }

    public static float E0(int i, byte[] bArr) {
        if (i < 2) {
            return 0.0f;
        }
        int i2 = 0;
        double d = 0.0d;
        int i3 = 0;
        while (true) {
            int i4 = i2 + 1;
            if (i4 >= i) {
                break;
            }
            int i5 = (bArr[i4] << 8) | (bArr[i2] & 255);
            d += (double) (i5 * i5);
            i3++;
            i2 += 2;
        }
        if (i3 == 0) {
            return 0.0f;
        }
        return AbstractC9316yf3.h((float) (Math.sqrt(d / ((double) i3)) / 32768.0d), 0.0f, 1.0f);
    }

    public static void N0(String str) {
        try {
            AbstractC3806e6.c(str);
        } catch (Throwable unused) {
        }
    }

    public static EnumC9064xj S(int i) {
        if (i == 1) {
            return EnumC9064xj.R;
        }
        if (i == 2) {
            return EnumC9064xj.Q;
        }
        if (i == 3 || i == 4) {
            return EnumC9064xj.P;
        }
        if (i == 7 || i == 26) {
            return EnumC9064xj.O;
        }
        return null;
    }

    public static String T0(C7416rb c7416rb, float f) {
        boolean z = c7416rb.P;
        String str = z ? "enter" : "leave";
        String str2 = Float.isNaN(f) ? "-" : String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        String str3 = z ? " - her pauses came to nothing; the transcriber's words alone stop her now" : " - back to the fast path";
        StringBuilder sbB = AbstractC2868ab2.b("BARGE words_only ", str, " why=");
        sbB.append((String) c7416rb.Q);
        sbB.append(" ");
        return AbstractC1329Mu.j(sbB, (String) c7416rb.R, " music_vol=", str2, str3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public static final Object a(AO2 ao2, int i, InterfaceC4174fU interfaceC4174fU) {
        C6027mO2 c6027mO2;
        long jCurrentTimeMillis;
        int i2;
        String str;
        AO2 ao3 = ao2;
        ao2.getClass();
        if (interfaceC4174fU instanceof C6027mO2) {
            c6027mO2 = (C6027mO2) interfaceC4174fU;
            int i3 = c6027mO2.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c6027mO2.W = i3 - Integer.MIN_VALUE;
            } else {
                c6027mO2 = new C6027mO2(ao2, interfaceC4174fU);
            }
        } else {
            c6027mO2 = new C6027mO2(ao2, interfaceC4174fU);
        }
        Object obj = c6027mO2.U;
        XU xu = XU.O;
        int i4 = c6027mO2.W;
        UG2 ug2 = UG2.a;
        try {
            if (i4 == 0) {
                Gg3.i(obj);
                if (ao3.x.b() == 2) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                    i2 = i;
                }
                return ug2;
            }
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jCurrentTimeMillis = c6027mO2.T;
            int i5 = c6027mO2.S;
            AO2 ao4 = c6027mO2.R;
            Gg3.i(obj);
            i2 = i5;
            ao3 = ao4;
            File file = AbstractC3806e6.a;
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            int iB = ao3.x.b();
            if (iB == 1) {
                str = "IDLE";
            } else if (iB == 2) {
                str = "PENDING";
            } else {
                if (iB != 3) {
                    throw null;
                }
                str = "ON";
            }
            AbstractC3806e6.c("AUDIO bt_voice line waited_ms=" + jCurrentTimeMillis2 + " link=" + str.toLowerCase(Locale.ROOT) + " bt_voice=" + ao3.v);
        } catch (Throwable unused) {
        }
        while (ao3.v && ao3.x.b() == 2 && !ao3.G0(i2)) {
            ao3.z(i2);
            if (!ao3.v || ao3.x.b() != 2) {
                break;
                break;
            }
            if (System.currentTimeMillis() - jCurrentTimeMillis > 3500) {
                ao3.y(i2, "wait_bound", false, false);
                break;
            }
            c6027mO2.R = ao3;
            c6027mO2.S = i2;
            c6027mO2.T = jCurrentTimeMillis;
            c6027mO2.W = 1;
            if (R03.b(20L, c6027mO2) == xu) {
                return xu;
            }
        }
        return ug2;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01b2 A[Catch: all -> 0x01ae, TRY_ENTER, TryCatch #6 {all -> 0x01ae, blocks: (B:79:0x010a, B:87:0x012d, B:104:0x01b2, B:106:0x01b6, B:109:0x01bb, B:111:0x01c2, B:113:0x01c6, B:117:0x01ce, B:120:0x01d7, B:142:0x0240, B:147:0x025c, B:123:0x01df, B:126:0x01e6), top: B:241:0x010a }] */
    /* JADX WARN: Code duplicated, block: B:106:0x01b6 A[Catch: all -> 0x01ae, TryCatch #6 {all -> 0x01ae, blocks: (B:79:0x010a, B:87:0x012d, B:104:0x01b2, B:106:0x01b6, B:109:0x01bb, B:111:0x01c2, B:113:0x01c6, B:117:0x01ce, B:120:0x01d7, B:142:0x0240, B:147:0x025c, B:123:0x01df, B:126:0x01e6), top: B:241:0x010a }] */
    /* JADX WARN: Code duplicated, block: B:119:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:129:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:131:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:133:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:134:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:136:0x0201  */
    /* JADX WARN: Code duplicated, block: B:137:0x0208  */
    /* JADX WARN: Code duplicated, block: B:139:0x020b  */
    /* JADX WARN: Code duplicated, block: B:140:0x0212  */
    /* JADX WARN: Code duplicated, block: B:142:0x0240 A[Catch: all -> 0x01ae, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x01ae, blocks: (B:79:0x010a, B:87:0x012d, B:104:0x01b2, B:106:0x01b6, B:109:0x01bb, B:111:0x01c2, B:113:0x01c6, B:117:0x01ce, B:120:0x01d7, B:142:0x0240, B:147:0x025c, B:123:0x01df, B:126:0x01e6), top: B:241:0x010a }] */
    /* JADX WARN: Code duplicated, block: B:146:0x025a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:149:0x0265  */
    /* JADX WARN: Code duplicated, block: B:152:0x026e  */
    /* JADX WARN: Code duplicated, block: B:154:0x0273  */
    /* JADX WARN: Code duplicated, block: B:155:0x027a  */
    /* JADX WARN: Code duplicated, block: B:157:0x027d  */
    /* JADX WARN: Code duplicated, block: B:158:0x0284  */
    /* JADX WARN: Code duplicated, block: B:160:0x0287  */
    /* JADX WARN: Code duplicated, block: B:161:0x028e  */
    /* JADX WARN: Code duplicated, block: B:165:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:168:0x02cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:170:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:177:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:178:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:181:0x02ee A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:184:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:191:0x0362  */
    /* JADX WARN: Code duplicated, block: B:196:0x0379  */
    /* JADX WARN: Code duplicated, block: B:197:0x037c  */
    /* JADX WARN: Code duplicated, block: B:199:0x03b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:200:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:201:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:239:0x03f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x010a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00be  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d9  */
    /* JADX WARN: Instruction removed from duplicated block: B:197:0x037c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:200:0x03b2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:201:0x03cc, please report this as an issue */
    public static final void b(AO2 ao2, int i) throws Throwable {
        Long l;
        int i2;
        C9615zm2 c9615zm2;
        Object nu1;
        int i3;
        boolean z;
        int i4;
        long jNanoTime;
        boolean z2;
        boolean z3;
        boolean z4;
        int i5;
        InterfaceC0035Ai0 interfaceC0035Ai0;
        long jM;
        int iC;
        Object nu2;
        Object obj;
        C9615zm2 c9615zm3;
        String str;
        LS1 ls1;
        long j;
        Long lValueOf;
        Integer numValueOf;
        Long lValueOf2;
        Long lValueOf3;
        Integer numValueOf2;
        Long lValueOf4;
        C6563oO2 c6563oO2;
        Long lValueOf5;
        Integer numValueOf3;
        Long lValueOf6;
        int i6 = 2;
        int i7 = 3;
        if (!ao2.l0(250L)) {
            return;
        }
        try {
            YM ym = ao2.r2;
            if (ym != null && ao2.f4 == 3 && i == ao2.L3 && !ao2.O3) {
                long jNanoTime2 = System.nanoTime() / 1000000;
                boolean z5 = ao2.M2;
                if (!ym.a) {
                    c9615zm2 = null;
                    i2 = 0;
                    if (i2 != 0) {
                        ao2.J3.unlock();
                        if (i2 != 0) {
                            AbstractC3999ep.d(i2);
                            if (c9615zm2 != null) {
                                lValueOf5 = Long.valueOf(c9615zm2.a);
                            } else {
                                lValueOf5 = null;
                            }
                            if (c9615zm2 != null) {
                                numValueOf3 = Integer.valueOf(c9615zm2.d);
                            } else {
                                numValueOf3 = null;
                            }
                            if (c9615zm2 != null) {
                                lValueOf6 = Long.valueOf(c9615zm2.e);
                            } else {
                                lValueOf6 = null;
                            }
                            N0("BARGE words wait extended ms=1500 his_ms=" + lValueOf5 + " reads=" + numValueOf3 + " read_age_ms=" + lValueOf6 + " - no fresh reading of his clip");
                            ao2.j(1500L, new C6563oO2(ao2, i, i7));
                            return;
                        }
                        return;
                    }
                    z = ym.a;
                    int i8 = ao2.P1;
                    long jNanoTime3 = (System.nanoTime() - ao2.O1) / 1000000;
                    if (z) {
                        if (ym.g) {
                            i4 = 1;
                        } else {
                            i4 = 1;
                        }
                        if (i4 == 1) {
                            jNanoTime = (System.nanoTime() - ao2.N3) / 1000000;
                            z2 = ao2.K3;
                            z3 = ym.d;
                            z4 = ym.a;
                            i5 = ym.f;
                            interfaceC0035Ai0 = ao2.s2;
                            l = null;
                            ao2.s2 = null;
                            if (i4 == 2) {
                                jM = 0;
                            } else {
                                jM = 0;
                            }
                            ao2.J3.unlock();
                            if (i2 != 0) {
                                AbstractC3999ep.d(i2);
                                if (c9615zm2 != null) {
                                    lValueOf = Long.valueOf(c9615zm2.a);
                                } else {
                                    lValueOf = null;
                                }
                                if (c9615zm2 != null) {
                                    numValueOf = Integer.valueOf(c9615zm2.d);
                                } else {
                                    numValueOf = null;
                                }
                                if (c9615zm2 != null) {
                                    lValueOf2 = Long.valueOf(c9615zm2.e);
                                } else {
                                    lValueOf2 = null;
                                }
                                N0("BARGE words wait extended ms=1500 his_ms=" + lValueOf + " reads=" + numValueOf + " read_age_ms=" + lValueOf2 + " - no fresh reading of his clip");
                                ao2.j(1500L, new C6563oO2(ao2, i, 3));
                            }
                            iC = AbstractC0094Ax.C(i4);
                            if (iC == 1) {
                                if (z3) {
                                    N0("BARGE words kept=false commit_ms=" + jNanoTime + " then=cut why=words_timeout");
                                    ao2.J0(interfaceC0035Ai0);
                                    return;
                                }
                                ao2.Q(jM, z2);
                                ao2.f.k(Float.valueOf(0.0f));
                                N0("BARGE cut by=local commit_ms=" + jNanoTime + "");
                                synchronized (ao2.s1) {
                                    ao2.s1.f++;
                                    return;
                                }
                            }
                            if (iC != 2) {
                                return;
                            }
                            if (!z4) {
                                D0(ao2, "no_words", null, true, 2);
                                return;
                            }
                            nu2 = AbstractC3999ep.c(i5);
                            if (nu2 instanceof NU1) {
                                obj = null;
                            } else {
                                obj = nu2;
                            }
                            c9615zm3 = (C9615zm2) obj;
                            if (!z5) {
                                j = c9615zm3.a;
                                if (j >= 2000) {
                                    N0("BARGE words kept=false commit_ms=" + jNanoTime + " then=cut why=still_talking his_ms=" + Long.valueOf(j) + " words=" + Integer.valueOf(c9615zm3.c) + " own_db=" + String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c9615zm3.b)}, 1)) + " reads=" + Integer.valueOf(c9615zm3.d));
                                    ao2.J0(interfaceC0035Ai0);
                                    return;
                                }
                            }
                            LS1 ls2 = AbstractC3999ep.a;
                            if (i5 > 0) {
                                ((C1954Su0) ls1.O).r = "resumed";
                                ((C1954Su0) ls1.O).q = i5;
                            }
                            if (c9615zm3 == null) {
                                str = "";
                            } else {
                                str = " his_ms=" + c9615zm3.a + " words=" + c9615zm3.c + " reads=" + c9615zm3.d + " read_age_ms=" + c9615zm3.e;
                            }
                            D0(ao2, "words_timeout", str, false, 4);
                            return;
                        }
                        ao2.J3.unlock();
                        if (i2 == 0) {
                            return;
                        }
                        AbstractC3999ep.d(i2);
                        if (c9615zm2 != null) {
                            lValueOf3 = Long.valueOf(c9615zm2.a);
                        } else {
                            lValueOf3 = null;
                        }
                        if (c9615zm2 != null) {
                            numValueOf2 = Integer.valueOf(c9615zm2.d);
                        } else {
                            numValueOf2 = null;
                        }
                        if (c9615zm2 != null) {
                            lValueOf4 = Long.valueOf(c9615zm2.e);
                        } else {
                            lValueOf4 = null;
                        }
                        N0("BARGE words wait extended ms=1500 his_ms=" + lValueOf3 + " reads=" + numValueOf2 + " read_age_ms=" + lValueOf4 + " - no fresh reading of his clip");
                        c6563oO2 = new C6563oO2(ao2, i, i7);
                    } else {
                        if (ym.g) {
                            i4 = 1;
                        } else {
                            i4 = 1;
                        }
                        if (i4 == 1) {
                            jNanoTime = (System.nanoTime() - ao2.N3) / 1000000;
                            z2 = ao2.K3;
                            z3 = ym.d;
                            z4 = ym.a;
                            i5 = ym.f;
                            interfaceC0035Ai0 = ao2.s2;
                            l = null;
                            ao2.s2 = null;
                            if (i4 == 2) {
                                jM = 0;
                            } else {
                                jM = 0;
                            }
                            ao2.J3.unlock();
                            if (i2 != 0) {
                                AbstractC3999ep.d(i2);
                                if (c9615zm2 != null) {
                                    lValueOf = Long.valueOf(c9615zm2.a);
                                } else {
                                    lValueOf = null;
                                }
                                if (c9615zm2 != null) {
                                    numValueOf = Integer.valueOf(c9615zm2.d);
                                } else {
                                    numValueOf = null;
                                }
                                if (c9615zm2 != null) {
                                    lValueOf2 = Long.valueOf(c9615zm2.e);
                                } else {
                                    lValueOf2 = null;
                                }
                                N0("BARGE words wait extended ms=1500 his_ms=" + lValueOf + " reads=" + numValueOf + " read_age_ms=" + lValueOf2 + " - no fresh reading of his clip");
                                ao2.j(1500L, new C6563oO2(ao2, i, 3));
                            }
                            iC = AbstractC0094Ax.C(i4);
                            if (iC == 1) {
                                if (z3) {
                                    N0("BARGE words kept=false commit_ms=" + jNanoTime + " then=cut why=words_timeout");
                                    ao2.J0(interfaceC0035Ai0);
                                    return;
                                }
                                ao2.Q(jM, z2);
                                ao2.f.k(Float.valueOf(0.0f));
                                N0("BARGE cut by=local commit_ms=" + jNanoTime + "");
                                synchronized (ao2.s1) {
                                    ao2.s1.f++;
                                    return;
                                }
                            }
                            if (iC != 2) {
                                return;
                            }
                            if (!z4) {
                                D0(ao2, "no_words", null, true, 2);
                                return;
                            }
                            nu2 = AbstractC3999ep.c(i5);
                            if (nu2 instanceof NU1) {
                                obj = null;
                            } else {
                                obj = nu2;
                            }
                            c9615zm3 = (C9615zm2) obj;
                            if (!z5) {
                                j = c9615zm3.a;
                                if (j >= 2000) {
                                    N0("BARGE words kept=false commit_ms=" + jNanoTime + " then=cut why=still_talking his_ms=" + Long.valueOf(j) + " words=" + Integer.valueOf(c9615zm3.c) + " own_db=" + String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c9615zm3.b)}, 1)) + " reads=" + Integer.valueOf(c9615zm3.d));
                                    ao2.J0(interfaceC0035Ai0);
                                    return;
                                }
                            }
                            LS1 ls3 = AbstractC3999ep.a;
                            if (i5 > 0) {
                                ((C1954Su0) ls1.O).r = "resumed";
                                ((C1954Su0) ls1.O).q = i5;
                            }
                            if (c9615zm3 == null) {
                                str = "";
                            } else {
                                str = " his_ms=" + c9615zm3.a + " words=" + c9615zm3.c + " reads=" + c9615zm3.d + " read_age_ms=" + c9615zm3.e;
                            }
                            D0(ao2, "words_timeout", str, false, 4);
                            return;
                        }
                        ao2.J3.unlock();
                        if (i2 == 0) {
                            return;
                        }
                        AbstractC3999ep.d(i2);
                        if (c9615zm2 != null) {
                            lValueOf3 = Long.valueOf(c9615zm2.a);
                        } else {
                            lValueOf3 = null;
                        }
                        if (c9615zm2 != null) {
                            numValueOf2 = Integer.valueOf(c9615zm2.d);
                        } else {
                            numValueOf2 = null;
                        }
                        if (c9615zm2 != null) {
                            lValueOf4 = Long.valueOf(c9615zm2.e);
                        } else {
                            lValueOf4 = null;
                        }
                        N0("BARGE words wait extended ms=1500 his_ms=" + lValueOf3 + " reads=" + numValueOf2 + " read_age_ms=" + lValueOf4 + " - no fresh reading of his clip");
                        c6563oO2 = new C6563oO2(ao2, i, i7);
                    }
                    ao2.j(1500L, c6563oO2);
                    return;
                }
                try {
                    if (ym.h || z5) {
                        c9615zm2 = null;
                        i2 = 0;
                    } else {
                        try {
                            LS1 ls4 = AbstractC3999ep.a;
                            nu1 = AbstractC3999ep.c(ym.f);
                        } catch (Throwable th) {
                            nu1 = new NU1(th);
                        }
                        if (nu1 instanceof NU1) {
                            nu1 = null;
                        }
                        C9615zm2 c9615zm4 = (C9615zm2) nu1;
                        boolean z6 = c9615zm4 != null && c9615zm4.a >= 2000 && c9615zm4.b >= -22.0f && c9615zm4.c < 3 && (i3 = c9615zm4.d) >= 0 && (i3 == 0 || c9615zm4.e > 500);
                        if (!ym.g || ym.j || !ym.a || ym.d || ym.h || !z6 || jNanoTime2 - ym.e < ym.c) {
                            c9615zm2 = null;
                            i2 = 0;
                        } else {
                            ym.h = true;
                            i2 = ym.f;
                            c9615zm2 = c9615zm4;
                        }
                    }
                    if (i2 != 0) {
                        ao2.J3.unlock();
                        if (i2 != 0) {
                            AbstractC3999ep.d(i2);
                            if (c9615zm2 != null) {
                                lValueOf5 = Long.valueOf(c9615zm2.a);
                            } else {
                                lValueOf5 = null;
                            }
                            if (c9615zm2 != null) {
                                numValueOf3 = Integer.valueOf(c9615zm2.d);
                            } else {
                                numValueOf3 = null;
                            }
                            if (c9615zm2 != null) {
                                lValueOf6 = Long.valueOf(c9615zm2.e);
                            } else {
                                lValueOf6 = null;
                            }
                            N0("BARGE words wait extended ms=1500 his_ms=" + lValueOf5 + " reads=" + numValueOf3 + " read_age_ms=" + lValueOf6 + " - no fresh reading of his clip");
                            ao2.j(1500L, new C6563oO2(ao2, i, i7));
                            return;
                        }
                        return;
                    }
                    try {
                        z = ym.a;
                        int i9 = ao2.P1;
                        long jNanoTime4 = (System.nanoTime() - ao2.O1) / 1000000;
                        if (z || z5 || i9 >= 1 || 0 > jNanoTime4 || jNanoTime4 > 400) {
                            if (ym.g || ym.j) {
                                i4 = 1;
                            } else {
                                long j2 = jNanoTime2 - ym.e;
                                if (ym.a) {
                                    if (j2 < ym.c + ((!ym.h || ym.i) ? 0L : 1500L)) {
                                        i4 = 1;
                                    } else {
                                        ym.j = true;
                                        i4 = ym.d ? 2 : 3;
                                    }
                                } else if (j2 < ym.b) {
                                    i4 = 1;
                                } else {
                                    ym.j = true;
                                }
                            }
                            if (i4 == 1) {
                                ao2.J3.unlock();
                                if (i2 == 0) {
                                    return;
                                }
                                AbstractC3999ep.d(i2);
                                if (c9615zm2 != null) {
                                    lValueOf3 = Long.valueOf(c9615zm2.a);
                                } else {
                                    lValueOf3 = null;
                                }
                                if (c9615zm2 != null) {
                                    numValueOf2 = Integer.valueOf(c9615zm2.d);
                                } else {
                                    numValueOf2 = null;
                                }
                                if (c9615zm2 != null) {
                                    lValueOf4 = Long.valueOf(c9615zm2.e);
                                } else {
                                    lValueOf4 = null;
                                }
                                N0("BARGE words wait extended ms=1500 his_ms=" + lValueOf3 + " reads=" + numValueOf2 + " read_age_ms=" + lValueOf4 + " - no fresh reading of his clip");
                                c6563oO2 = new C6563oO2(ao2, i, i7);
                            } else {
                                jNanoTime = (System.nanoTime() - ao2.N3) / 1000000;
                                z2 = ao2.K3;
                                z3 = ym.d;
                                z4 = ym.a;
                                i5 = ym.f;
                                interfaceC0035Ai0 = ao2.s2;
                                l = null;
                                try {
                                    ao2.s2 = null;
                                    if (i4 == 2 || z3) {
                                        jM = 0;
                                    } else {
                                        ao2.O3 = true;
                                        jM = ao2.M();
                                    }
                                    ao2.J3.unlock();
                                    if (i2 != 0) {
                                        AbstractC3999ep.d(i2);
                                        if (c9615zm2 != null) {
                                            lValueOf = Long.valueOf(c9615zm2.a);
                                        } else {
                                            lValueOf = null;
                                        }
                                        if (c9615zm2 != null) {
                                            numValueOf = Integer.valueOf(c9615zm2.d);
                                        } else {
                                            numValueOf = null;
                                        }
                                        if (c9615zm2 != null) {
                                            lValueOf2 = Long.valueOf(c9615zm2.e);
                                        } else {
                                            lValueOf2 = null;
                                        }
                                        N0("BARGE words wait extended ms=1500 his_ms=" + lValueOf + " reads=" + numValueOf + " read_age_ms=" + lValueOf2 + " - no fresh reading of his clip");
                                        ao2.j(1500L, new C6563oO2(ao2, i, 3));
                                    }
                                    iC = AbstractC0094Ax.C(i4);
                                    if (iC == 1) {
                                        if (z3) {
                                            N0("BARGE words kept=false commit_ms=" + jNanoTime + " then=cut why=words_timeout");
                                            ao2.J0(interfaceC0035Ai0);
                                            return;
                                        }
                                        ao2.Q(jM, z2);
                                        ao2.f.k(Float.valueOf(0.0f));
                                        N0("BARGE cut by=local commit_ms=" + jNanoTime + "");
                                        synchronized (ao2.s1) {
                                            ao2.s1.f++;
                                        }
                                        return;
                                    }
                                    if (iC != 2) {
                                        return;
                                    }
                                    if (!z4) {
                                        D0(ao2, "no_words", null, true, 2);
                                        return;
                                    }
                                    try {
                                        nu2 = AbstractC3999ep.c(i5);
                                    } catch (Throwable th2) {
                                        nu2 = new NU1(th2);
                                    }
                                    if (nu2 instanceof NU1) {
                                        obj = null;
                                    } else {
                                        obj = nu2;
                                    }
                                    c9615zm3 = (C9615zm2) obj;
                                    if (!z5 && c9615zm3 != null) {
                                        j = c9615zm3.a;
                                        if (j >= 2000 && c9615zm3.c >= 3 && c9615zm3.b >= -22.0f) {
                                            N0("BARGE words kept=false commit_ms=" + jNanoTime + " then=cut why=still_talking his_ms=" + Long.valueOf(j) + " words=" + Integer.valueOf(c9615zm3.c) + " own_db=" + String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c9615zm3.b)}, 1)) + " reads=" + Integer.valueOf(c9615zm3.d));
                                            ao2.J0(interfaceC0035Ai0);
                                            return;
                                        }
                                    }
                                    LS1 ls5 = AbstractC3999ep.a;
                                    if (i5 > 0 && (ls1 = AbstractC3999ep.a) != null) {
                                        ((C1954Su0) ls1.O).r = "resumed";
                                        ((C1954Su0) ls1.O).q = i5;
                                    }
                                    if (c9615zm3 == null) {
                                        str = "";
                                    } else {
                                        str = " his_ms=" + c9615zm3.a + " words=" + c9615zm3.c + " reads=" + c9615zm3.d + " read_age_ms=" + c9615zm3.e;
                                    }
                                    D0(ao2, "words_timeout", str, false, 4);
                                    return;
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                        } else {
                            ao2.P1++;
                            ao2.J3.unlock();
                            N0("BARGE words wait extended ms=1250 why=still_talking n=" + ao2.P1 + " - his voice is on the clean mic");
                            ao2.j(1250L, new C6563oO2(ao2, i, i6));
                            if (i2 == 0) {
                                return;
                            }
                            AbstractC3999ep.d(i2);
                            N0("BARGE words wait extended ms=1500 his_ms=" + (c9615zm2 != null ? Long.valueOf(c9615zm2.a) : null) + " reads=" + (c9615zm2 != null ? Integer.valueOf(c9615zm2.d) : null) + " read_age_ms=" + (c9615zm2 != null ? Long.valueOf(c9615zm2.e) : null) + " - no fresh reading of his clip");
                            c6563oO2 = new C6563oO2(ao2, i, i7);
                        }
                        ao2.j(1500L, c6563oO2);
                        return;
                    } catch (Throwable th4) {
                        th = th4;
                        l = null;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    l = null;
                    c9615zm2 = null;
                    i2 = 0;
                }
                ao2.J3.unlock();
                if (i2 != 0) {
                    AbstractC3999ep.d(i2);
                    N0("BARGE words wait extended ms=1500 his_ms=" + (c9615zm2 != null ? Long.valueOf(c9615zm2.a) : l) + " reads=" + (c9615zm2 != null ? Integer.valueOf(c9615zm2.d) : l) + " read_age_ms=" + (c9615zm2 != null ? Long.valueOf(c9615zm2.e) : l) + " - no fresh reading of his clip");
                    ao2.j(1500L, new C6563oO2(ao2, i, 3));
                }
                throw th;
            }
            ao2.J3.unlock();
        } catch (Throwable th6) {
            th = th6;
            l = null;
            i2 = 0;
            c9615zm2 = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002c  */
    public static final void c(AO2 ao2, int i, long j) {
        char c;
        char c2;
        boolean z;
        char c3;
        char c4 = 1;
        if (ao2.l0(250L)) {
            try {
                YM ym = ao2.r2;
                if (ym == null || ao2.f4 != 3 || i != ao2.L3 || ao2.O3) {
                    c = 0;
                } else {
                    if (ym.f != 0) {
                        LS1 ls1 = AbstractC3999ep.a;
                        if (AbstractC3999ep.f == ym.f) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    long jNanoTime = System.nanoTime() / 1000000;
                    if (!ym.g || ym.j || !ym.a || ym.d || z || jNanoTime - ym.e < 1000) {
                        c3 = 1;
                    } else {
                        ym.j = true;
                        c3 = 3;
                    }
                    c4 = c3;
                    c = 1;
                }
                ao2.J3.unlock();
                char c5 = c4;
                c4 = c;
                c2 = c5;
            } catch (Throwable th) {
                ao2.J3.unlock();
                throw th;
            }
        } else {
            c2 = 1;
        }
        if (c4 == 0) {
            return;
        }
        if (c2 == 3) {
            D0(ao2, "no_speech", null, false, 6);
        } else {
            ao2.j(AbstractC9316yf3.c(j, 1L), new C6563oO2(ao2, i, 5));
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x030c  */
    /* JADX WARN: Code duplicated, block: B:106:0x032d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0349  */
    /* JADX WARN: Code duplicated, block: B:112:0x035e  */
    /* JADX WARN: Code duplicated, block: B:113:0x0367  */
    /* JADX WARN: Code duplicated, block: B:115:0x0374  */
    /* JADX WARN: Code duplicated, block: B:116:0x0379  */
    /* JADX WARN: Code duplicated, block: B:118:0x038d  */
    /* JADX WARN: Code duplicated, block: B:121:0x0398  */
    /* JADX WARN: Code duplicated, block: B:140:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:143:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:398:0x08a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:431:0x02f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:432:0x02ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:433:0x02a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:434:0x02fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:435:0x02d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:436:0x0303 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX WARN: Code duplicated, block: B:84:0x0296  */
    /* JADX WARN: Code duplicated, block: B:86:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:90:0x02af  */
    /* JADX WARN: Code duplicated, block: B:93:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:98:0x02f6  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:355:0x082f -> B:356:0x0837). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public static final java.lang.Object d(defpackage.AO2 r46, defpackage.WU r47, int r48, defpackage.C2020Tk2 r49, defpackage.InterfaceC4174fU r50) {
        /*
            Method dump skipped, instruction units count: 2240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AO2.d(AO2, WU, int, Tk2, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object e(AO2 ao2, int i, InterfaceC4174fU interfaceC4174fU) {
        C7634sO2 c7634sO2;
        AO2 ao3;
        C4696hQ1 c4696hQ1;
        long j;
        long jCurrentTimeMillis;
        Object nu1;
        ao2.getClass();
        if (interfaceC4174fU instanceof C7634sO2) {
            c7634sO2 = (C7634sO2) interfaceC4174fU;
            int i2 = c7634sO2.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7634sO2.W = i2 - Integer.MIN_VALUE;
            } else {
                c7634sO2 = new C7634sO2(ao2, interfaceC4174fU);
            }
        } else {
            c7634sO2 = new C7634sO2(ao2, interfaceC4174fU);
        }
        Object obj = c7634sO2.U;
        XU xu = XU.O;
        int i3 = c7634sO2.W;
        UG2 ug2 = UG2.a;
        try {
            if (i3 == 0) {
                Gg3.i(obj);
                if (!ao2.m0 && ao2.b0() && !ao2.X3) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    ao2.X(i, "turn");
                    if (ao2.m0) {
                        ao3 = ao2;
                        c4696hQ1 = new C4696hQ1();
                        j = jCurrentTimeMillis2;
                    }
                }
                return ug2;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c7634sO2.T;
            c4696hQ1 = c7634sO2.S;
            AO2 ao4 = c7634sO2.R;
            Gg3.i(obj);
            ao3 = ao4;
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("COMM in force=" + c4696hQ1.O + " after " + jCurrentTimeMillis + " ms");
        } catch (Throwable unused) {
        }
        while (System.currentTimeMillis() - j < 300) {
            try {
                nu1 = Boolean.valueOf(ao3.E0.getMode() == 3);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj2 = Boolean.TRUE;
            if (nu1 instanceof NU1) {
                nu1 = obj2;
            }
            boolean zBooleanValue = ((Boolean) nu1).booleanValue();
            c4696hQ1.O = zBooleanValue;
            if (zBooleanValue) {
                break;
            }
            c7634sO2.R = ao3;
            c7634sO2.S = c4696hQ1;
            c7634sO2.T = j;
            c7634sO2.W = 1;
            if (R03.b(10L, c7634sO2) == xu) {
                return xu;
            }
        }
        jCurrentTimeMillis = System.currentTimeMillis() - j;
        return ug2;
    }

    public static long e0(AudioTrack audioTrack) {
        try {
            return ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static final void f(AO2 ao2, byte[] bArr, int i, AudioTrack audioTrack, boolean z) {
        boolean timestamp;
        C6034mQ1 c6034mQ1;
        int i2;
        boolean z2;
        long j;
        long j2;
        Object nu1;
        AO2 ao3 = ao2;
        ao2.getClass();
        if (i <= 0 || audioTrack == null) {
            return;
        }
        ao3.z0(true);
        int i3 = i / 2;
        long jNanoTime = System.nanoTime();
        try {
            timestamp = audioTrack.getTimestamp(ao3.w3);
        } catch (Throwable unused) {
            timestamp = false;
        }
        long jE0 = e0(audioTrack);
        C6838pQ1 c6838pQ1 = ao3.s3;
        AudioTimestamp audioTimestamp = ao3.w3;
        long j3 = audioTimestamp.framePosition;
        long j4 = audioTimestamp.nanoTime;
        C4153fO2 c4153fO2 = ao3.t3;
        int i4 = (i3 * 2) / 2;
        if (i4 <= 0) {
            c6838pQ1.getClass();
            i2 = i3;
            j2 = jNanoTime;
        } else {
            C6034mQ1 c6034mQ2 = c6838pQ1.c;
            long j5 = c6034mQ2.b;
            int i5 = i4 * 2;
            int i6 = i5 / 2;
            C6570oQ1 c6570oQ1 = c6838pQ1.d;
            if (i6 <= 0) {
                c6570oQ1.getClass();
                c6034mQ1 = c6034mQ2;
                i2 = i3;
                z2 = timestamp;
                j = jE0;
            } else {
                if (j5 != c6570oQ1.Q) {
                    c6570oQ1.P = j5;
                    c6570oQ1.Q = j5;
                }
                int i7 = c6570oQ1.O;
                int i8 = i6 - i7;
                if (i8 < 0) {
                    i8 = 0;
                }
                long j6 = ((long) i8) + j5;
                int i9 = i8 * 2;
                int i10 = i6 - i8;
                int i11 = i9;
                while (i10 > 0) {
                    C6034mQ1 c6034mQ3 = c6034mQ2;
                    int i12 = (int) (j6 % ((long) i7));
                    int iMin = Math.min(i10, i7 - i12);
                    int i13 = i3;
                    int i14 = iMin * 2;
                    System.arraycopy(bArr, i11, (byte[]) c6570oQ1.R, i12 * 2, i14);
                    j6 += (long) iMin;
                    i11 += i14;
                    i10 -= iMin;
                    c6034mQ2 = c6034mQ3;
                    timestamp = timestamp;
                    jE0 = jE0;
                    i3 = i13;
                }
                c6034mQ1 = c6034mQ2;
                i2 = i3;
                z2 = timestamp;
                j = jE0;
                long j7 = ((long) i6) + j5;
                c6570oQ1.Q = j7;
                c6570oQ1.P = Math.max(c6570oQ1.P, j7 - ((long) i7));
            }
            long j8 = j;
            j2 = jNanoTime;
            long jA = c6838pQ1.c.a(j5, j, z2, j3, j4, j2, i4, z);
            C6034mQ1 c6034mQ4 = c6034mQ1;
            boolean z3 = c6034mQ4.j;
            if (i4 > 0) {
                long j9 = i4;
                c6034mQ4.b += j9;
                c6034mQ4.l += j9;
            }
            jNanoTime = z3 ? jA : c6838pQ1.h + jA;
            long j10 = c6838pQ1.e;
            if (j10 == -2305843009213693952L) {
                AO2 ao4 = c4153fO2.O;
                if (!ao4.a1) {
                    try {
                        ao4.k1.h(bArr, 0, i5, ao4.O0, jNanoTime);
                    } catch (Throwable th) {
                        ao4.p("detector", th);
                    }
                }
            } else {
                if (!z3 && c6838pQ1.g == -2305843009213693952L) {
                    c6838pQ1.g = jA - (((j5 - j10) * 1000000000) / ((long) c6838pQ1.a));
                }
                if (z3) {
                    c6838pQ1.c(j5, jNanoTime, true, c4153fO2);
                } else if (c6838pQ1.b(j2, j8)) {
                    c6838pQ1.c(j5, jNanoTime, false, c4153fO2);
                }
            }
            ao3 = ao2;
        }
        (ao3.s3.c.j ? ao3.X2 : ao3.Y2).incrementAndGet();
        ao2.p0();
        if (ao3.a3) {
            ao3.a3 = false;
            ao3.Z2 = (jNanoTime - j2) / 1000000;
        }
        ao3.H3 = j2;
        if (ao3.b2) {
            if (ao3.l2 == Long.MAX_VALUE) {
                ao3.l2 = jNanoTime;
            }
            ao3.m2 = ((((long) i2) * 1000000000) / ((long) ao3.O0)) + jNanoTime + 300000000;
        }
        synchronized (ao3.r1) {
            C2553Yo c2553Yo = ao3.r1;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis > c2553Yo.e) {
                c2553Yo.e = jCurrentTimeMillis;
            }
        }
        try {
            nu1 = Integer.valueOf(audioTrack.getUnderrunCount());
        } catch (Throwable th2) {
            nu1 = new NU1(th2);
        }
        Object objValueOf = Integer.valueOf(ao3.x3);
        if (nu1 instanceof NU1) {
            nu1 = objValueOf;
        }
        ao3.x3 = ((Number) nu1).intValue();
    }

    public static final void g(AO2 ao2, AudioTrack audioTrack) {
        if (audioTrack == null) {
            ao2.getClass();
            return;
        }
        if (ao2.g2 < 0 || ao2.d2) {
            return;
        }
        long jE0 = e0(audioTrack);
        if (jE0 < ao2.g2) {
            ao2.g2 = 0L;
        }
        ao2.c2 = ao2.f2 + AbstractC9316yf3.j(Math.max(((jE0 - ao2.g2) * 2) - ao2.i2, ao2.h2 - ao2.k2), 0L, ao2.h2);
    }

    public static final void h(AO2 ao2, int i) {
        boolean z;
        boolean z2;
        Object nu1;
        Object nu2;
        if (ao2.G0(i) && ao2.d0 > ao2.e0) {
            synchronized (ao2.q0) {
                z = true;
                z2 = ao2.m0 && ao2.b0 == i;
            }
            try {
                if (z2) {
                    ao2.j0("stale playback", false);
                    AbstractC3806e6.c("AUDIO stale playback: communication mode still held, a route asked for after the stop began - withdrawn");
                } else {
                    if (Build.VERSION.SDK_INT < 31) {
                        return;
                    }
                    synchronized (ao2.q0) {
                        if (ao2.m0 || ao2.c0 != i || ao2.X3) {
                            return;
                        }
                        try {
                            nu1 = Integer.valueOf(ao2.E0.getMode());
                        } catch (Throwable th) {
                            nu1 = new NU1(th);
                        }
                        if (nu1 instanceof NU1) {
                            nu1 = 0;
                        }
                        int iIntValue = ((Number) nu1).intValue();
                        List list = AbstractC0286Ct.a;
                        switch (iIntValue) {
                            case 1:
                            case 2:
                            case 4:
                            case 5:
                            case 6:
                                break;
                            case 3:
                            default:
                                z = false;
                                break;
                        }
                        if (z) {
                            return;
                        }
                        Object obj = null;
                        try {
                            AudioDeviceInfo communicationDevice = ao2.E0.getCommunicationDevice();
                            nu2 = communicationDevice != null ? Integer.valueOf(communicationDevice.getType()) : null;
                        } catch (Throwable th2) {
                            nu2 = new NU1(th2);
                        }
                        if (!(nu2 instanceof NU1)) {
                            obj = nu2;
                        }
                        Integer num = (Integer) obj;
                        if (iIntValue != 3 && (num == null || !AbstractC0286Ct.b.contains(num))) {
                            return;
                        }
                        try {
                            ao2.E0.clearCommunicationDevice();
                        } catch (Throwable unused) {
                        }
                        try {
                            ao2.E0.setMode(0);
                        } catch (Throwable unused2) {
                        }
                        AbstractC3806e6.c("AUDIO stale playback: a route asked for after the stop - withdrawn");
                    }
                }
            } catch (Throwable unused3) {
            }
        }
    }

    public static C8796wj k(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            EnumC9064xj enumC9064xjS = S(((Number) it.next()).intValue());
            if (enumC9064xjS != null) {
                arrayList2.add(enumC9064xjS);
            }
        }
        Set setT0 = AbstractC6552oM.t0(arrayList2);
        return new C8796wj(setT0.contains(EnumC9064xj.O), setT0.contains(EnumC9064xj.P), setT0.contains(EnumC9064xj.Q), setT0.contains(EnumC9064xj.R));
    }

    public static float m0(float[] fArr) {
        float f = Float.NaN;
        for (float f2 : fArr) {
            if (!Float.isNaN(f2) && (Float.isNaN(f) || f2 > f)) {
                f = f2;
            }
        }
        return f;
    }

    public final void A(int i) {
        int i2;
        long jLongValue;
        if (i != 9 && i != 8) {
            this.S = 0;
            return;
        }
        if (i == 8) {
            i2 = this.S;
            this.S = i2 + 1;
        } else {
            i2 = 0;
        }
        List list = AbstractC0286Ct.a;
        if (AbstractC0182Bt.a[AbstractC0094Ax.C(i)] == 1) {
            Long l = (Long) AbstractC6552oM.L(i2 >= 0 ? i2 : 0, AbstractC0286Ct.a);
            jLongValue = l != null ? l.longValue() : 120000L;
        } else {
            jLongValue = 10000;
        }
        this.B = System.currentTimeMillis() + jLongValue;
        this.A = true;
    }

    public final void A0() {
        try {
            this.j1.a.i(AbstractC2894ag3.b(Looper.myLooper(), Looper.getMainLooper()) ? 0L : 50L);
        } catch (Throwable unused) {
        }
    }

    public final float B0(long j) {
        try {
            return C4337g5.e(this.j1.a, j - 1100000000, j - 100000000);
        } catch (Throwable unused) {
            return Float.NaN;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    public final String C0() {
        boolean z;
        if (AbstractC3999ep.a()) {
            return null;
        }
        if (this.Y3) {
            boolean z2 = ((SV2) this.K2.P).a;
            boolean zA = AbstractC3999ep.a();
            if (!z2 || zA) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        A70 a70 = this.G2;
        if (z && !a70.c) {
            return "flagged";
        }
        if (a70.b > 0) {
            return "carried";
        }
        return null;
    }

    public final void D() {
        if (this.b) {
            return;
        }
        if (this.X0 != (this.Z0 != null)) {
            this.f0 = true;
        }
    }

    public final void E(AudioDeviceInfo audioDeviceInfo, boolean z) {
        boolean z2;
        int i;
        int i2;
        int i3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strB = B(audioDeviceInfo);
        if (this.v) {
            this.x.c(jCurrentTimeMillis, z);
            if (z) {
                return;
            }
            C9372yt c9372yt = this.x;
            synchronized (c9372yt) {
                i3 = c9372yt.n;
            }
            F("media", i3, strB);
            return;
        }
        if (d0()) {
            return;
        }
        C9640zt c9640zt = this.U;
        synchronized (c9640zt) {
            try {
                z2 = false;
                if (!strB.equals(c9640zt.c)) {
                    c9640zt.c = strB;
                    c9640zt.d = 0;
                    c9640zt.e = Long.MIN_VALUE;
                }
                if (z) {
                    c9640zt.d = 0;
                    c9640zt.e = Long.MIN_VALUE;
                } else {
                    int i4 = c9640zt.d;
                    if (i4 <= 0 || jCurrentTimeMillis - c9640zt.e >= c9640zt.b) {
                        int i5 = i4 + 1;
                        c9640zt.d = i5;
                        c9640zt.e = jCurrentTimeMillis;
                        z2 = i5 == c9640zt.a;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z2) {
            if (z) {
                return;
            }
            C9640zt c9640zt2 = this.U;
            synchronized (c9640zt2) {
                i = c9640zt2.d;
            }
            F("normal", i, strB);
            return;
        }
        this.V = strB;
        this.W = true;
        try {
            File file = AbstractC3806e6.a;
            C9640zt c9640zt3 = this.U;
            synchronized (c9640zt3) {
                i2 = c9640zt3.d;
            }
            List list = AbstractC0286Ct.a;
            AbstractC3806e6.c("AUDIO bt_voice failed why=refused mode=normal n=" + i2 + " dev=" + strB + " type=" + AbstractC0286Ct.e(Integer.valueOf(audioDeviceInfo.getType())) + " - her voice on the media link for this session, never the loudspeaker");
        } catch (Throwable unused) {
        }
    }

    public final void F(String str, int i, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.X < 10000) {
            return;
        }
        this.X = jCurrentTimeMillis;
        try {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("AUDIO bt_voice refused mode=" + str + " n=" + i + " dev=" + str2);
        } catch (Throwable unused) {
        }
    }

    public final void F0() {
        boolean z;
        Object next;
        boolean communicationDevice;
        try {
            int i = Build.VERSION.SDK_INT;
            EnumC9064xj enumC9064xj = EnumC9064xj.Q;
            EnumC9064xj enumC9064xj2 = EnumC9064xj.R;
            EnumC9064xj enumC9064xj3 = EnumC9064xj.O;
            if (i < 31) {
                boolean z2 = this.m;
                if (G()) {
                    enumC9064xj = enumC9064xj3;
                } else if (z2) {
                    enumC9064xj = enumC9064xj2;
                }
                if (enumC9064xj == enumC9064xj3) {
                    this.E0.startBluetoothSco();
                    this.E0.setBluetoothScoOn(true);
                } else {
                    if (this.E0.isBluetoothScoOn()) {
                        try {
                            this.E0.stopBluetoothSco();
                        } catch (Throwable unused) {
                        }
                        this.E0.setBluetoothScoOn(false);
                    }
                    this.E0.setSpeakerphoneOn(enumC9064xj != enumC9064xj2);
                }
                enumC9064xj.toString();
                return;
            }
            List availableCommunicationDevices = this.E0.getAvailableCommunicationDevices();
            boolean z3 = this.m;
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(availableCommunicationDevices, 10));
            Iterator it = availableCommunicationDevices.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((AudioDeviceInfo) it.next()).getType()));
            }
            C8796wj c8796wjK = k(arrayList);
            if (c8796wjK.a) {
                enumC9064xj = enumC9064xj3;
            } else if (c8796wjK.b) {
                enumC9064xj = EnumC9064xj.P;
            } else {
                boolean z4 = c8796wjK.d;
                if ((z3 && z4) || (!c8796wjK.c && z4)) {
                    enumC9064xj = enumC9064xj2;
                }
            }
            if (this.v && enumC9064xj != enumC9064xj3) {
                if (this.y == null) {
                    this.y = "left";
                }
                enumC9064xj.toString();
                return;
            }
            Iterator it2 = availableCommunicationDevices.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (S(((AudioDeviceInfo) next).getType()) != enumC9064xj);
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) next;
            z = enumC9064xj == enumC9064xj3 && audioDeviceInfo != null;
            if (audioDeviceInfo != null) {
                try {
                    this.d0 = System.nanoTime();
                    communicationDevice = this.E0.setCommunicationDevice(audioDeviceInfo);
                } catch (Exception unused2) {
                    if (!z) {
                        try {
                            this.E0.setSpeakerphoneOn(true ^ this.m);
                            return;
                        } catch (Exception unused3) {
                            return;
                        }
                    } else {
                        if (this.v) {
                            this.x.c(System.currentTimeMillis(), false);
                            return;
                        }
                        return;
                    }
                }
            } else {
                communicationDevice = false;
            }
            if (z && audioDeviceInfo != null) {
                E(audioDeviceInfo, communicationDevice);
            }
            if (!communicationDevice && !z) {
                this.E0.setSpeakerphoneOn(!this.m);
            }
            if (audioDeviceInfo != null) {
                audioDeviceInfo.getType();
            }
            enumC9064xj.toString();
        } catch (Exception unused4) {
            z = false;
        }
    }

    public final boolean G() {
        AudioManager audioManager = this.E0;
        if (!audioManager.isBluetoothScoAvailableOffCall()) {
            return false;
        }
        for (AudioDeviceInfo audioDeviceInfo : audioManager.getDevices(2)) {
            if (audioDeviceInfo.getType() == 7 || audioDeviceInfo.getType() == 26) {
                return true;
            }
        }
        return false;
    }

    public final boolean G0(int i) {
        return i != this.Z.get();
    }

    public final AudioTrack H() {
        int minBufferSize = AudioTrack.getMinBufferSize(this.O0, 4, 2);
        AudioAttributes.Builder builder = new AudioAttributes.Builder();
        if (d0()) {
            builder.setUsage(1);
            builder.setContentType(1);
            if (Build.VERSION.SDK_INT >= 29) {
                builder.setAllowedCapturePolicy(1);
            }
        } else {
            builder.setUsage(2);
            builder.setContentType(1);
        }
        AudioTrack audioTrackBuild = new AudioTrack.Builder().setAudioAttributes(builder.build()).setAudioFormat(new AudioFormat.Builder().setSampleRate(this.O0).setEncoding(2).setChannelMask(4).build()).setBufferSizeInBytes(Math.max(minBufferSize, this.O0 * 2)).setTransferMode(1).build();
        audioTrackBuild.setVolume(Math.min(this.n, 1.0f));
        audioTrackBuild.play();
        return audioTrackBuild;
    }

    public final void H0() {
        byte[] bArr;
        C7176qg1 c7176qg1 = C7176qg1.a;
        synchronized (c7176qg1) {
            try {
                C8791wi<short[]> c8791wi = C7176qg1.c;
                if (c8791wi.isEmpty()) {
                    bArr = null;
                } else if (System.currentTimeMillis() - C7176qg1.h > 20000) {
                    synchronized (c7176qg1) {
                        c8791wi.clear();
                        C7176qg1.d = 0;
                        c7176qg1.d();
                        bArr = null;
                    }
                } else {
                    bArr = new byte[C7176qg1.d * 2];
                    int i = 0;
                    for (short[] sArr : c8791wi) {
                        for (short s : sArr) {
                            int i2 = i + 1;
                            bArr[i] = (byte) (s & 255);
                            i += 2;
                            bArr[i2] = (byte) ((s >> 8) & 255);
                        }
                    }
                    C7176qg1 c7176qg2 = C7176qg1.a;
                    C7176qg1.c.clear();
                    C7176qg1.d = 0;
                    c7176qg2.d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bArr == null) {
            C7176qg1.j = 0;
        } else {
            int i3 = 0;
            while (i3 < bArr.length) {
                int iMin = Math.min(i3 + 3200, bArr.length);
                byte[] bArrR = AbstractC0450Ei.r(bArr, i3, iMin);
                if (!this.o && SystemClock.elapsedRealtime() >= O63.b) {
                    this.d.k(bArrR);
                }
                i3 = iMin;
            }
            int length = ((bArr.length / 2) * 1000) / 16000;
            C7176qg1.j = length;
            AtomicInteger atomicInteger = AbstractC5733lI0.a;
            AbstractC5733lI0.c("t2.7", "preroll-flushed ms=" + length);
        }
        if (this.X3) {
            return;
        }
        if (this.b) {
            if (this.I0 != null) {
                return;
            }
            C4636hB1 c4636hB1 = AbstractC5033ig1.a;
            C4766hg1 c4766hg1C = AbstractC5033ig1.c("voice-manager", new C4153fO2(this));
            this.I0 = c4766hg1C;
            if (c4766hg1C != null) {
                if (this.m0) {
                    F0();
                    return;
                }
                return;
            }
        }
        C2020Tk2 c2020Tk2 = this.H0;
        if (c2020Tk2 == null || !c2020Tk2.c()) {
            int i4 = this.J0;
            int iMax = Math.max(AudioRecord.getMinBufferSize(i4, 16, 2), (i4 / 10) * 2);
            C2020Tk2 c2020Tk3 = this.i1;
            AudioRecord audioRecordS0 = s0(iMax);
            if (audioRecordS0 == null) {
                C2020Tk2 c2020Tk2F = AbstractC5030if3.f(this.k, null, 0, new C8706wO2(this, iMax, c2020Tk3, null), 3);
                this.H0 = c2020Tk2F;
                this.i1 = c2020Tk2F;
            } else {
                w(audioRecordS0);
                C2020Tk2 c2020Tk2F2 = AbstractC5030if3.f(this.k, null, 0, new C8974xO2(this, iMax, c2020Tk3, null), 3);
                this.H0 = c2020Tk2F2;
                this.i1 = c2020Tk2F2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0047  */
    public final C5911ly1 I(long j) {
        C5911ly1 c5911ly1C;
        int i;
        try {
            c5911ly1C = this.j1.a.c((int) AbstractC9316yf3.j(((System.nanoTime() - j) / 1000000) + 100, 20L, 3000L));
        } catch (Throwable unused) {
            c5911ly1C = null;
        }
        if (c5911ly1C == null) {
            return null;
        }
        byte[] bArr = (byte[]) c5911ly1C.P;
        int length = bArr.length / 2;
        Object obj = c5911ly1C.O;
        long jLongValue = ((Number) obj).longValue();
        if (length <= 0) {
            i = 0;
        } else if (jLongValue <= j) {
            i = length;
        } else {
            long j2 = jLongValue - (((long) length) * 62500);
            if (j <= j2) {
                i = 0;
            } else {
                i = AbstractC9316yf3.i((int) ((j - j2) / 62500), 0, length);
            }
        }
        return new C5911ly1(obj, i >= length ? new byte[0] : AbstractC0450Ei.r(bArr, i * 2, length * 2));
    }

    /* JADX WARN: Type inference failed for: r4v37, types: [hO2] */
    public final void I0() {
        int iIncrementAndGet;
        Object nu1;
        Object nu2;
        Object nu3;
        if (this.N0 != null) {
            return;
        }
        synchronized (this.a0) {
            iIncrementAndGet = this.Z.incrementAndGet();
        }
        boolean z = this.X3;
        O(null);
        this.v = false;
        this.w = null;
        this.x.a();
        this.y = null;
        this.z = null;
        this.A = false;
        this.C = false;
        this.D = false;
        this.E = 0;
        this.F = false;
        this.G = 0L;
        this.H = 0L;
        this.I = true;
        this.N = false;
        this.O = 0L;
        this.P = false;
        this.Q = false;
        this.R = 0L;
        this.S = 0;
        this.V = null;
        this.W = false;
        if (this.l) {
            C8836wt c8836wtX = x("start");
            this.v = c8836wtX.a();
            this.w = c8836wtX.a() ? c8836wtX.b : null;
            if (c8836wtX.a()) {
                this.C = true;
            }
            A(c8836wtX.a);
        }
        this.t = this.l && !this.X0 && !this.v && q0();
        this.u.a();
        C7191qj1.S = this.S3;
        if (this.l) {
            C6831pO2 c6831pO2 = this.K;
            Object nu4 = UG2.a;
            if (c6831pO2 == null) {
                try {
                    AudioDeviceInfo[] devices = this.E0.getDevices(3);
                    ArrayList arrayList = new ArrayList(devices.length);
                    for (AudioDeviceInfo audioDeviceInfo : devices) {
                        arrayList.add(Integer.valueOf(audioDeviceInfo.getId()));
                    }
                    nu1 = AbstractC6552oM.t0(arrayList);
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                Object obj = V50.O;
                if (nu1 instanceof NU1) {
                    nu1 = obj;
                }
                this.T = (Set) nu1;
                C6831pO2 c6831pO3 = new C6831pO2(this, 0);
                try {
                    this.E0.registerAudioDeviceCallback(c6831pO3, null);
                    nu2 = nu4;
                } catch (Throwable th2) {
                    nu2 = new NU1(th2);
                }
                if (!(nu2 instanceof NU1)) {
                    this.K = c6831pO3;
                }
            }
            if (this.J == null && Build.VERSION.SDK_INT >= 31) {
                ?? r4 = new AudioManager.OnCommunicationDeviceChangedListener() { // from class: hO2
                    @Override // android.media.AudioManager.OnCommunicationDeviceChangedListener
                    public final void onCommunicationDeviceChanged(AudioDeviceInfo audioDeviceInfo2) {
                        AO2 ao2 = this.a;
                        ao2.x.d(System.currentTimeMillis(), audioDeviceInfo2 != null ? Integer.valueOf(audioDeviceInfo2.getType()) : null);
                        ao2.F = true;
                    }
                };
                try {
                    this.E0.addOnCommunicationDeviceChangedListener(new ExecutorC6112mi(2), r4);
                } catch (Throwable th3) {
                    nu4 = new NU1(th3);
                }
                if (!(nu4 instanceof NU1)) {
                    this.J = r4;
                }
            }
            if (this.L == null) {
                Context context = this.a;
                SharedPreferencesOnSharedPreferenceChangeListenerC0478Ep sharedPreferencesOnSharedPreferenceChangeListenerC0478Ep = new SharedPreferencesOnSharedPreferenceChangeListenerC0478Ep(new C8918xA2(this, 8), 1);
                try {
                    context.getApplicationContext().getSharedPreferences("maya_bt_voice", 0).registerOnSharedPreferenceChangeListener(sharedPreferencesOnSharedPreferenceChangeListenerC0478Ep);
                    nu3 = sharedPreferencesOnSharedPreferenceChangeListenerC0478Ep;
                } catch (Throwable th4) {
                    nu3 = new NU1(th4);
                }
                boolean z2 = nu3 instanceof NU1;
                Object obj2 = nu3;
                if (z2) {
                    obj2 = null;
                }
                this.L = (SharedPreferences.OnSharedPreferenceChangeListener) obj2;
            }
        }
        if (b0() && !z && L()) {
            X(-1, "session");
        }
        if (this.v && !this.m0 && !z) {
            this.v = false;
            this.x.a();
            try {
                AbstractC3806e6.c("AUDIO bt_voice fallback to=media why=comm_refused at=start");
            } catch (Throwable unused) {
            }
        }
        if (this.v && this.F0 != null) {
            D();
        }
        this.N0 = H();
        S0(this.N0);
        this.A3 = true;
        this.e2 = this.Y1.get();
        this.d2 = true;
        if (this.m0) {
            F0();
        }
        if (this.c != null) {
            AudioTrack audioTrack = this.N0;
            this.T0 = AbstractC5030if3.d(audioTrack != null ? audioTrack.getAudioSessionId() : 0);
        }
        C4889i80 c4889i80 = this.U0;
        if (c4889i80 == null) {
            C4889i80 c4889i81 = new C4889i80(Executors.newSingleThreadExecutor(new GQ(this, 3)));
            this.U0 = c4889i81;
            c4889i80 = c4889i81;
        }
        C2020Tk2 c2020Tk2F = AbstractC5030if3.f(this.k, c4889i80, 0, new C9242yO2(this, iIncrementAndGet, null), 2);
        c2020Tk2F.U(new C8438vO2(this, iIncrementAndGet, 1));
        this.R0 = c2020Tk2F;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00df  */
    public final C5223jO2 J(C1721Qo c1721Qo) {
        long j;
        C5911ly1 c5911ly1C;
        float f;
        float f2;
        String str;
        long jMax;
        long j2 = this.m1.c;
        if (j2 > 0) {
            j = j2 * 1000000;
        } else {
            j = c1721Qo.a;
            long j3 = this.h3.c;
            if (j3 != Long.MIN_VALUE) {
                j = j3;
            }
        }
        long j4 = j - 100000000;
        String str2 = "decider";
        if (this.k1.c()) {
            try {
                c5911ly1C = this.j1.a.c(1600);
            } catch (Throwable unused) {
                c5911ly1C = null;
            }
            int i = c5911ly1C == null ? 0 : C1799Rh1.i(0.0f, 14, (byte[]) c5911ly1C.P);
            if (c5911ly1C == null || i <= 0) {
                f2 = Float.NaN;
                f = Float.NaN;
            } else {
                Number number = (Number) c5911ly1C.O;
                long jLongValue = number.longValue() - (((long) i) * 1000000);
                float fB0 = B0(jLongValue);
                float fF0 = f0();
                float fMax = (Float.isNaN(fF0) || Float.isNaN(fB0)) ? -45.0f : Math.max(-45.0f, (fF0 - fB0) + 10.0f);
                Object obj = c5911ly1C.P;
                if (fMax > -45.0f && (i = C1799Rh1.i(fMax, 12, (byte[]) obj)) > 0) {
                    jLongValue = number.longValue() - (((long) i) * 1000000);
                    fB0 = B0(jLongValue);
                }
                if (i <= 0) {
                    str2 = "residue";
                } else if (jLongValue < j && fB0 < 20.0f) {
                    str2 = "untrusted";
                } else if (jLongValue < j) {
                    long jLongValue2 = number.longValue() - ((((long) ((byte[]) obj).length) / 2) * 62500);
                    f = fMax;
                    f2 = fB0;
                    str = "clean";
                    j = jLongValue;
                    jMax = Math.max(jLongValue - 100000000, jLongValue2);
                }
                f = fMax;
                f2 = fB0;
            }
            jMax = j4;
            str = str2;
        } else {
            f2 = Float.NaN;
            f = Float.NaN;
            jMax = j4;
            str = str2;
        }
        return new C5223jO2(j, jMax, str, f2, f);
    }

    public final void J0(InterfaceC0035Ai0 interfaceC0035Ai0) {
        if (interfaceC0035Ai0 == null) {
            interfaceC0035Ai0 = this.S2;
        }
        if (interfaceC0035Ai0 != null) {
            interfaceC0035Ai0.a();
        } else {
            Y();
        }
    }

    public final void K(AudioRecord audioRecord) {
        if (this.F0 == audioRecord) {
            this.F0 = null;
        }
        if (this.j0 == audioRecord) {
            Q0();
        }
        P();
        try {
            audioRecord.stop();
        } catch (Throwable unused) {
        }
        try {
            audioRecord.release();
        } catch (Throwable unused2) {
        }
    }

    public final void K0() {
        this.y0.b();
        AbstractC3172bi3.a = false;
        AbstractC3172bi3.b = 0L;
        AbstractC3172bi3.c = 0L;
        AbstractC3172bi3.d = 0L;
        C2657Zo c2657Zo = this.z0;
        c2657Zo.c = false;
        c2657Zo.b = 0;
        c2657Zo.a = 0.05f;
        synchronized (this.C0) {
            this.C0.clear();
        }
        this.D0 = false;
        C4636hB1 c4636hB1 = AbstractC5033ig1.a;
        AbstractC5033ig1.b(this.I0);
        this.I0 = null;
        C2020Tk2 c2020Tk2 = this.H0;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        this.H0 = null;
        P();
        Q0();
        this.f0 = false;
        AudioRecord audioRecord = this.F0;
        if (audioRecord != null) {
            try {
                audioRecord.stop();
            } catch (Throwable unused) {
            }
            try {
                audioRecord.release();
            } catch (Throwable unused2) {
            }
        }
        this.F0 = null;
    }

    public final boolean L() {
        EnumC9064xj enumC9064xj;
        try {
            if (Build.VERSION.SDK_INT < 31) {
                return G();
            }
            List availableCommunicationDevices = this.E0.getAvailableCommunicationDevices();
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(availableCommunicationDevices, 10));
            Iterator it = availableCommunicationDevices.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((AudioDeviceInfo) it.next()).getType()));
            }
            boolean z = this.m;
            C8796wj c8796wjK = k(arrayList);
            boolean z2 = c8796wjK.a;
            EnumC9064xj enumC9064xj2 = EnumC9064xj.O;
            if (z2) {
                enumC9064xj = enumC9064xj2;
            } else if (c8796wjK.b) {
                enumC9064xj = EnumC9064xj.P;
            } else {
                EnumC9064xj enumC9064xj3 = EnumC9064xj.R;
                boolean z3 = c8796wjK.d;
                if (z && z3) {
                    enumC9064xj = enumC9064xj3;
                } else {
                    enumC9064xj = EnumC9064xj.Q;
                    if (!c8796wjK.c && z3) {
                        enumC9064xj = enumC9064xj3;
                    }
                }
            }
            return enumC9064xj == enumC9064xj2;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x010b A[Catch: all -> 0x0121, TRY_LEAVE, TryCatch #0 {all -> 0x0121, blocks: (B:59:0x0105, B:60:0x010b), top: B:79:0x00ef }] */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x010b, please report this as an issue */
    public final void L0() {
        AudioTrack audioTrack;
        Object nu1;
        synchronized (this.a0) {
            this.Z.incrementAndGet();
        }
        this.e0 = System.nanoTime();
        v();
        this.s = false;
        this.v0 = 0L;
        C1563Pa1 c1563Pa1 = this.T0;
        if (c1563Pa1 != null) {
            EnvironmentalReverb environmentalReverb = (EnvironmentalReverb) c1563Pa1.P;
            try {
                environmentalReverb.setEnabled(false);
            } catch (Throwable unused) {
            }
            try {
                environmentalReverb.release();
            } catch (Throwable unused2) {
            }
        }
        this.T0 = null;
        C6547oK2 c6547oK2 = this.c;
        if (c6547oK2 != null) {
            Arrays.fill(c6547oK2.c, 0.0f);
            c6547oK2.e = 0;
            c6547oK2.g = 0.0f;
        }
        C2020Tk2 c2020Tk2 = this.R0;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        this.R0 = null;
        this.e2 = this.Y1.get();
        this.d2 = true;
        this.P0.clear();
        this.Q0.set(0);
        this.X1.clear();
        this.Z1 = true;
        R0();
        synchronized (this.a0) {
            audioTrack = this.N0;
            this.N0 = null;
        }
        if (audioTrack != null) {
            try {
                audioTrack.stop();
            } catch (Throwable unused3) {
            }
            try {
                audioTrack.release();
            } catch (Throwable unused4) {
            }
        }
        this.r0 = 0;
        C6831pO2 c6831pO2 = this.K;
        AudioManager audioManager = this.E0;
        if (c6831pO2 != null) {
            try {
                audioManager.unregisterAudioDeviceCallback(c6831pO2);
            } catch (Throwable unused5) {
            }
        }
        this.K = null;
        if (Build.VERSION.SDK_INT >= 31) {
            C4689hO2 c4689hO2 = this.J;
            AudioManager.OnCommunicationDeviceChangedListener onCommunicationDeviceChangedListenerG = CS1.q(c4689hO2) ? CS1.g(c4689hO2) : null;
            if (onCommunicationDeviceChangedListenerG != null) {
                try {
                    audioManager.removeOnCommunicationDeviceChangedListener(onCommunicationDeviceChangedListenerG);
                } catch (Throwable unused6) {
                }
            }
        }
        this.J = null;
        Context context = this.a;
        SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = this.L;
        if (onSharedPreferenceChangeListener != null) {
            try {
                context.getApplicationContext().getSharedPreferences("maya_bt_voice", 0).unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            } catch (Throwable unused7) {
            }
        }
        this.L = null;
        this.x.a();
        this.v = false;
        this.y = null;
        this.z = null;
        this.A = false;
        j0("stop", false);
        if (!this.Y || Build.VERSION.SDK_INT < 31) {
            return;
        }
        try {
            nu1 = Integer.valueOf(this.E0.getMode());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = -9;
        }
        int iIntValue = ((Number) nu1).intValue();
        try {
            if (!this.X3) {
                List list = AbstractC0286Ct.a;
                switch (iIntValue) {
                    case 1:
                    case 2:
                    case 4:
                    case 5:
                    case 6:
                        File file = AbstractC3806e6.a;
                        AbstractC3806e6.c("AUDIO stop: withdrawal held - a call owns the audio system (mode=" + iIntValue + ")");
                        break;
                    case 3:
                    default:
                        this.Y = false;
                        try {
                            this.E0.clearCommunicationDevice();
                            break;
                        } catch (Throwable unused8) {
                        }
                        try {
                            this.E0.setMode(0);
                            break;
                        } catch (Throwable unused9) {
                        }
                        if (iIntValue != 3) {
                            return;
                        } else {
                            AbstractC3806e6.c("AUDIO stop: mode read in_communication - ours withdrawn (a call or another app's stays)");
                        }
                        break;
                }
            } else {
                File file2 = AbstractC3806e6.a;
                AbstractC3806e6.c("AUDIO stop: withdrawal held - a call owns the audio system (mode=" + iIntValue + ")");
            }
        } catch (Throwable unused10) {
        }
    }

    public final long M() {
        this.K3 = false;
        this.s = false;
        this.v0 = 0L;
        this.e2 = this.Y1.get();
        this.d2 = true;
        this.W2 = this.Y1.get();
        this.P0.clear();
        this.Q0.set(0);
        this.X1.clear();
        this.Z1 = true;
        C6547oK2 c6547oK2 = this.c;
        if (c6547oK2 != null) {
            Arrays.fill(c6547oK2.c, 0.0f);
            c6547oK2.e = 0;
            c6547oK2.g = 0.0f;
        }
        long jNanoTime = System.nanoTime();
        AudioTrack audioTrack = this.N0;
        if (audioTrack != null) {
            try {
                audioTrack.pause();
            } catch (Throwable unused) {
            }
            try {
                audioTrack.flush();
            } catch (Throwable unused2) {
            }
            try {
                audioTrack.play();
            } catch (Throwable unused3) {
            }
        }
        this.A3 = true;
        return jNanoTime;
    }

    public final boolean M0(long j) {
        long j2 = this.l2;
        return j2 != Long.MAX_VALUE && j2 != Long.MIN_VALUE && j >= j2 && j <= this.m2;
    }

    public final void N(InterfaceC0035Ai0 interfaceC0035Ai0) {
        int i = this.O0;
        AtomicLong atomicLong = this.U2;
        AtomicInteger atomicInteger = this.T2;
        atomicInteger.incrementAndGet();
        try {
            interfaceC0035Ai0.a();
        } finally {
            if (atomicInteger.decrementAndGet() == 0) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet > 0) {
                    N0("BARGE cut tail_dropped_ms=" + ((andSet * 1000) / (((long) i) * 2)));
                }
            }
        }
    }

    public final int O(String str) {
        int i;
        Object nu1;
        String str2;
        Object nu2;
        int i2 = 2;
        int i3 = 1;
        this.V0 = EnumC4483gd1.ON_AEC3;
        if (this.W0 == null) {
            Context context = this.a;
            SharedPreferencesOnSharedPreferenceChangeListenerC0478Ep sharedPreferencesOnSharedPreferenceChangeListenerC0478Ep = new SharedPreferencesOnSharedPreferenceChangeListenerC0478Ep(new C5491kO2(this, i3), i2);
            try {
                context.getApplicationContext().getSharedPreferences("maya_media_barge", 0).registerOnSharedPreferenceChangeListener(sharedPreferencesOnSharedPreferenceChangeListenerC0478Ep);
                nu2 = sharedPreferencesOnSharedPreferenceChangeListenerC0478Ep;
            } catch (Throwable th) {
                nu2 = new NU1(th);
            }
            boolean z = nu2 instanceof NU1;
            Object obj = nu2;
            if (z) {
                obj = null;
            }
            this.W0 = (SharedPreferences.OnSharedPreferenceChangeListener) obj;
        }
        boolean zQ0 = q0();
        List list = AbstractC5019id1.a;
        EnumC4483gd1 enumC4483gd1 = this.V0;
        boolean z2 = this.l;
        boolean z3 = this.b;
        if (enumC4483gd1 == EnumC4483gd1.OFF) {
            i = 2;
        } else if (!z2) {
            i = 3;
        } else if (z3) {
            i = 5;
        } else {
            i = !zQ0 ? 4 : 1;
        }
        this.X0 = i == 1;
        this.Y0 = true;
        this.b1 = zQ0;
        if (this.l) {
            EnumC4483gd1 enumC4483gd2 = this.V0;
            boolean z4 = i == 1;
            StringBuilder sb = new StringBuilder("BARGE route mode=");
            sb.append(enumC4483gd2.O);
            sb.append(" taken=");
            sb.append(z4);
            sb.append(" why=");
            switch (i) {
                case 1:
                    str2 = "own_speaker";
                    break;
                case 2:
                    str2 = "setting_off";
                    break;
                case 3:
                    str2 = "not_media_mode";
                    break;
                case 4:
                    str2 = "external_output";
                    break;
                case 5:
                    str2 = "shared_mic";
                    break;
                case 6:
                    str2 = "echo_probe";
                    break;
                default:
                    throw null;
            }
            sb.append(str2);
            N0(sb.toString() + (str != null ? " at=".concat(str) : ""));
        }
        if (this.X0) {
            if (this.e1 == null) {
                C6831pO2 c6831pO2 = new C6831pO2(this, i3);
                try {
                    this.E0.registerAudioDeviceCallback(c6831pO2, null);
                    nu1 = UG2.a;
                } catch (Throwable th2) {
                    nu1 = new NU1(th2);
                }
                if (!(nu1 instanceof NU1)) {
                    this.e1 = c6831pO2;
                }
            }
            LS1 ls1 = AbstractC3999ep.a;
            AbstractC3999ep.b = this.H2;
            AbstractC3999ep.g = this.I2;
            AbstractC3999ep.h = this.J2;
            if (!this.L2) {
                this.L2 = true;
                AbstractC5030if3.f(this.k, AbstractC5651l00.b, 0, new C7902tO2(this, null), 2);
            }
        } else {
            C6831pO2 c6831pO3 = this.e1;
            if (c6831pO3 != null) {
                this.e1 = null;
                try {
                    this.E0.unregisterAudioDeviceCallback(c6831pO3);
                } catch (Throwable unused) {
                }
            }
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0019  */
    public final void O0(AudioRecord audioRecord, String str) {
        Integer numValueOf;
        Object nu1;
        Object nu2;
        Object nu3;
        Object nu4;
        AudioDeviceInfo routedDevice;
        Integer num = null;
        if (audioRecord != null) {
            try {
                AudioDeviceInfo routedDevice2 = audioRecord.getRoutedDevice();
                if (routedDevice2 != null) {
                    numValueOf = Integer.valueOf(routedDevice2.getType());
                } else {
                    numValueOf = null;
                }
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
        } else {
            numValueOf = null;
        }
        nu1 = numValueOf;
        boolean z = nu1 instanceof NU1;
        Object obj = nu1;
        if (z) {
            obj = null;
        }
        Integer num2 = (Integer) obj;
        try {
            AudioTrack audioTrack = this.N0;
            nu2 = (audioTrack == null || (routedDevice = audioTrack.getRoutedDevice()) == null) ? null : Integer.valueOf(routedDevice.getType());
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        boolean z2 = nu2 instanceof NU1;
        Object obj2 = nu2;
        if (z2) {
            obj2 = null;
        }
        Integer num3 = (Integer) obj2;
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                AudioDeviceInfo communicationDevice = this.E0.getCommunicationDevice();
                nu3 = communicationDevice != null ? Integer.valueOf(communicationDevice.getType()) : null;
            } catch (Throwable th3) {
                nu3 = new NU1(th3);
            }
            num = (Integer) (nu3 instanceof NU1 ? null : nu3);
        }
        try {
            nu4 = Integer.valueOf(this.E0.getMode());
        } catch (Throwable th4) {
            nu4 = new NU1(th4);
        }
        boolean z3 = nu4 instanceof NU1;
        Object obj3 = nu4;
        if (z3) {
            obj3 = -9;
        }
        int iIntValue = ((Number) obj3).intValue();
        List list = AbstractC0286Ct.a;
        boolean z4 = this.v;
        String strE = AbstractC0286Ct.e(num3);
        String strE2 = AbstractC0286Ct.e(num2);
        String strE3 = AbstractC0286Ct.e(num);
        int i = (num2 == null || !AbstractC0286Ct.b.contains(num2)) ? 0 : 1;
        StringBuilder sbN = AbstractC0094Ax.n("AUDIO route at=", str, " out=", strE, " mic=");
        AbstractC0707Gu0.p(sbN, strE2, " comm=", strE3, " mode=");
        AbstractC0094Ax.x(sbN, iIntValue, " bt_voice=", z4 ? 1 : 0, " mic_on_link=");
        sbN.append(i);
        String string = sbN.toString();
        String strI0 = AbstractC5868ln2.i0(string, " out=", string);
        if (str.equals("start") || !strI0.equals(this.h0)) {
            this.h0 = strI0;
            try {
                AbstractC3806e6.c(string);
            } catch (Throwable unused) {
            }
        }
    }

    public final void P() {
        AcousticEchoCanceler acousticEchoCanceler = this.K0;
        if (acousticEchoCanceler != null) {
            acousticEchoCanceler.release();
        }
        this.K0 = null;
        NoiseSuppressor noiseSuppressor = this.L0;
        if (noiseSuppressor != null) {
            noiseSuppressor.release();
        }
        this.L0 = null;
        AutomaticGainControl automaticGainControl = this.M0;
        if (automaticGainControl != null) {
            automaticGainControl.release();
        }
        this.M0 = null;
    }

    public final long P0() {
        AudioTrack audioTrack;
        long jC = (!this.M2 || this.K3 || (audioTrack = this.N0) == null) ? this.F3 : AbstractC9316yf3.c(e0(audioTrack) - this.D3, 0L);
        return (((((long) this.Q0.get()) / 2) + AbstractC9316yf3.c(this.C3 - jC, 0L)) * 1000) / ((long) this.O0);
    }

    public final void Q(long j, boolean z) {
        if (!this.X0 || this.a1) {
            return;
        }
        try {
            C7814t40 c7814t40 = this.k1;
            c7814t40.b(j);
            if (z) {
                c7814t40.a(j);
            }
        } catch (Throwable th) {
            p("detector", th);
        }
    }

    public final void Q0() {
        C4421gO2 c4421gO2 = this.i0;
        if (!(c4421gO2 instanceof AudioRouting.OnRoutingChangedListener)) {
            c4421gO2 = null;
        }
        AudioRecord audioRecord = this.j0;
        this.i0 = null;
        this.j0 = null;
        if (c4421gO2 == null || audioRecord == null) {
            return;
        }
        try {
            audioRecord.removeOnRoutingChangedListener(c4421gO2);
        } catch (Throwable unused) {
        }
    }

    public final void R(int i) {
        try {
            C7814t40 c7814t40 = this.k1;
            long j = i;
            c7814t40.a.c(4, j);
            C5139j5 c5139j5 = c7814t40.b;
            if (c5139j5.b()) {
                try {
                    c5139j5.a.b.e(4, j);
                } catch (Throwable th) {
                    c5139j5.a("threw ".concat(th.getClass().getSimpleName()));
                }
            }
        } catch (Throwable th2) {
            p("detector", th2);
        }
    }

    public final void R0() {
        C4421gO2 c4421gO2 = this.k0;
        if (!(c4421gO2 instanceof AudioRouting.OnRoutingChangedListener)) {
            c4421gO2 = null;
        }
        AudioTrack audioTrack = this.l0;
        this.k0 = null;
        this.l0 = null;
        if (c4421gO2 == null || audioTrack == null) {
            return;
        }
        try {
            audioTrack.removeOnRoutingChangedListener(c4421gO2);
        } catch (Throwable unused) {
        }
    }

    public final void S0(AudioTrack audioTrack) {
        Object nu1;
        R0();
        if (audioTrack == null) {
            return;
        }
        C4421gO2 c4421gO2 = new C4421gO2(this, 1);
        try {
            audioTrack.addOnRoutingChangedListener(c4421gO2, new Handler(Looper.getMainLooper()));
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (!(nu1 instanceof NU1)) {
            this.k0 = c4421gO2;
            this.l0 = audioTrack;
        }
    }

    public final void T(String str) {
        if (this.D2 < 0) {
            return;
        }
        this.D2 = -1L;
        N0("BARGE late drop ended why=" + str + " dropped_ms=" + ((this.F2.getAndSet(0L) * 1000) / (((long) this.O0) * 2)));
    }

    public final void U(String str, String str2) {
        LS1 ls1;
        if (l0(250L)) {
            try {
                if (this.f4 == 3 && !this.O3 && this.M2) {
                    this.f4 = 1;
                    this.M2 = false;
                    this.L3++;
                    YM ym = this.r2;
                    int i = ym != null ? ym.f : 0;
                    this.s2 = null;
                    this.r2 = null;
                    this.t2.c = -2305843009213693952L;
                    this.u2 = false;
                    long jNanoTime = (System.nanoTime() - this.N3) / 1000000;
                    this.J3.unlock();
                    C2020Tk2 c2020Tk2 = this.P3;
                    if (c2020Tk2 != null) {
                        c2020Tk2.g(null);
                    }
                    if (!str.equals("own_voice") && !str.equals("other_voice")) {
                        LS1 ls2 = AbstractC3999ep.a;
                        if (i > 0 && (ls1 = AbstractC3999ep.a) != null) {
                            ((C1954Su0) ls1.O).r = "resumed";
                            ((C1954Su0) ls1.O).q = i;
                        }
                    }
                    synchronized (this.r1) {
                        C2553Yo c2553Yo = this.r1;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        c2553Yo.c = Math.max(c2553Yo.c, c2553Yo.a + jCurrentTimeMillis);
                        c2553Yo.d = jCurrentTimeMillis;
                        c2553Yo.f = false;
                    }
                    this.n3 = true;
                    this.q3 = true;
                    if (C4708hT1.r.contains(str)) {
                        synchronized (this.s1) {
                            this.s1.l++;
                        }
                    }
                    StringBuilder sbM = AbstractC0094Ax.m("BARGE listen end why=", str, " listen_ms=", jNanoTime);
                    sbM.append(" - she never stopped");
                    sbM.append(str2);
                    N0(sbM.toString());
                    o0(str, true);
                    return;
                }
                this.J3.unlock();
            } catch (Throwable th) {
                this.J3.unlock();
                throw th;
            }
        }
    }

    public final boolean U0() {
        return ((SV2) this.K2.P).a && AbstractC3999ep.a() && this.k1.c();
    }

    public final void V(boolean z) {
        if (z) {
            this.A1 = this.v2;
        }
        this.v2++;
        if (this.D2 >= 0) {
            T("boundary");
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0230  */
    /* JADX WARN: Code duplicated, block: B:122:0x04a3 A[PHI: r1
  0x04a3: PHI (r1v12 AO2) = (r1v3 AO2), (r1v7 AO2), (r1v7 AO2) binds: [B:121:0x04a1, B:134:0x05b4, B:132:0x05b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:163:0x0649 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x064b  */
    /* JADX WARN: Code duplicated, block: B:165:0x064e  */
    /* JADX WARN: Code duplicated, block: B:168:0x065f  */
    /* JADX WARN: Code duplicated, block: B:169:0x066e  */
    /* JADX WARN: Code duplicated, block: B:178:0x06a9  */
    public final void V0() throws Throwable {
        long j;
        int i;
        int i2;
        boolean z;
        String strH;
        String strD;
        int i3;
        Object nu1;
        Object nu2;
        String str;
        String string;
        Object nu3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z2;
        boolean z3;
        C7416rb c7416rb;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int andSet = this.r3.getAndSet(0);
        for (int i13 = 0; i13 < andSet; i13++) {
            this.k3.f++;
        }
        synchronized (this.s1) {
            C4708hT1 c4708hT1 = this.s1;
            j = ((long) this.k3.b) * 10;
            int i14 = c4708hT1.l;
            int i15 = c4708hT1.m;
            int i16 = i14 + i15;
            int i17 = c4708hT1.c + i14 + c4708hT1.d + i15;
            int i18 = c4708hT1.o;
            i = i17 + i18;
            i2 = c4708hT1.f;
            z = c4708hT1.i > 0 || i16 >= (i12 = c4708hT1.a) || (c4708hT1.n != null && c4708hT1.b + i18 >= i12);
        }
        int i19 = this.k1.a.s;
        long j2 = this.k1.a.g.l;
        int i20 = this.I3;
        int i21 = this.s3.l;
        int andSet2 = this.X2.getAndSet(0);
        int andSet3 = this.Y2.getAndSet(0);
        int i22 = i20 - this.d3;
        boolean z4 = z;
        String strValueOf = this.Z2 == Long.MIN_VALUE ? "-" : String.valueOf(this.Z2);
        String str2 = this.k1.a.r ? String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(this.k1.a.q)}, 1)) : "-";
        int i23 = i19 - this.b3;
        long j3 = j2 - this.c3;
        long j4 = this.u3;
        C6838pQ1 c6838pQ1 = this.s3;
        long j5 = c6838pQ1.i / 1000000;
        int i24 = i21 - this.v3;
        long j6 = c6838pQ1.c.h / 1000000;
        C5300jg1 c5300jg1 = this.e3;
        long j7 = c5300jg1.d;
        long j8 = c5300jg1.e / 1000000;
        c5300jg1.d = 0L;
        c5300jg1.e = 0L;
        StringBuilder sbA = AbstractC2868ab2.a(j7, " mic_late=", " mic_late_ms=");
        sbA.append(j8);
        String string2 = sbA.toString();
        int i25 = this.s3.c.o;
        int i26 = this.W1;
        String str3 = this.k1.c() ? "aec3" : "band";
        C7814t40 c7814t40 = this.k1;
        if (c7814t40.j != null) {
            strH = AbstractC1329Mu.h(" pitch=off:", c7814t40.j);
        } else {
            C1959Sv1 c1959Sv1 = c7814t40.h;
            int i27 = c1959Sv1.G;
            int i28 = c1959Sv1.H;
            int i29 = c1959Sv1.I;
            StringBuilder sbK = AbstractC1329Mu.k(i27, i28, "pitch_frames=", " pitch_flagged=", " pitch_fired=");
            sbK.append(i29);
            String string3 = sbK.toString();
            c1959Sv1.G = 0;
            c1959Sv1.H = 0;
            c1959Sv1.I = 0;
            strH = AbstractC1329Mu.h(" ", string3);
        }
        String str4 = strH;
        if (this.k1.c()) {
            C5139j5 c5139j5 = this.j1;
            strD = c5139j5.b() ? c5139j5.d() : "";
        } else {
            strD = "";
        }
        String str5 = strD;
        synchronized (this.r1) {
            i3 = this.r1.g;
        }
        try {
            nu1 = Integer.valueOf(this.E0.getStreamMaxVolume(3));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        boolean z5 = nu1 instanceof NU1;
        Object obj = nu1;
        if (z5) {
            obj = -1;
        }
        int iIntValue = ((Number) obj).intValue();
        try {
            nu2 = (String) this.Z3.a();
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        boolean z6 = nu2 instanceof NU1;
        Object obj2 = nu2;
        if (z6) {
            obj2 = "-";
        }
        CharSequence charSequence = (CharSequence) obj2;
        boolean zO = AbstractC8011tn2.o(charSequence);
        CharSequence charSequence2 = charSequence;
        if (zO) {
            charSequence2 = "-";
        }
        String strReplace = ((String) charSequence2).replace(' ', '_');
        synchronized (this.s1) {
            try {
                String str6 = this.s1.n;
                String str7 = null;
                if (AbstractC3999ep.a()) {
                    str = null;
                } else {
                    A70 a70 = this.G2;
                    C4708hT1 c4708hT2 = this.s1;
                    int i30 = c4708hT2.b;
                    boolean z7 = i30 >= c4708hT2.a || (c4708hT2.i > 0 && c4708hT2.q == 0);
                    int i31 = c4708hT2.o;
                    String str8 = "rearmed";
                    int i32 = a70.a;
                    if (z7) {
                        int i33 = a70.b;
                        a70.b = i32;
                        if (i33 <= 0) {
                            str8 = "armed";
                        }
                    } else if (!AbstractC2894ag3.b(str6, "carried") || i30 + i31 < 2) {
                        int i34 = a70.b;
                        if (i34 > 0) {
                            int i35 = i34 - 1;
                            a70.b = i35;
                            if (i35 == 0) {
                                str8 = "ended";
                            } else {
                                str8 = null;
                            }
                        } else {
                            str8 = null;
                        }
                    } else {
                        a70.b = i32;
                    }
                    str = str8;
                }
                C4708hT1 c4708hT3 = this.s1;
                int i36 = c4708hT3.e;
                int i37 = c4708hT3.b;
                int i38 = c4708hT3.c;
                int i39 = c4708hT3.d;
                int i40 = c4708hT3.f;
                int i41 = i37 >= 2 ? 1 : 0;
                int i42 = c4708hT3.g;
                int i43 = c4708hT3.h;
                boolean z8 = ((SV2) this.K2.P).a;
                boolean zU0 = U0();
                C4708hT1 c4708hT4 = this.s1;
                String str9 = str;
                int i44 = c4708hT4.j;
                int i45 = c4708hT4.k;
                int i46 = c4708hT4.l;
                int i47 = c4708hT4.m;
                int i48 = c4708hT4.i;
                if (str6 == null) {
                    str6 = "-";
                }
                try {
                    String str10 = " reply_pauses=" + i36 + " cries=" + i37 + " false_commits=" + i38 + " dips=" + i39 + " cuts=" + i40 + " escalated=" + i41 + " esc_refused=" + i42 + " loud_refused=" + i43 + " words_only=" + (z8 ? 1 : 0) + " wo_applies=" + (zU0 ? 1 : 0) + " listens=" + i44 + " listen_cuts=" + i45 + " listen_empty=" + i46 + " listen_blind=" + i47 + " escalations=" + i48 + " esc_start=" + str6 + " would_stops=" + c4708hT4.o + " retracted=" + c4708hT4.q + " carry_left=" + this.G2.b;
                    AO2 ao2 = this;
                    ao2.s1.a(C0());
                    if (str9 != null) {
                        A70 a71 = ao2.G2;
                        int i49 = a71.b;
                        int i50 = a71.a;
                        StringBuilder sbL = AbstractC1329Mu.l("BARGE carry ", i49, str9, " left=", " replies=");
                        sbL.append(i50);
                        sbL.append(" - the escalated bar goes on to her next replies");
                        N0(sbL.toString());
                    }
                    int i51 = i3 - ao2.t1;
                    int i52 = ao2.f1;
                    float f = ao2.n;
                    Locale locale = Locale.ROOT;
                    String str11 = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
                    boolean z9 = ao2.b1;
                    C7814t40 c7814t41 = ao2.k1;
                    String str12 = str10 + " grace_proven=" + i51 + " music_vol=" + i52 + "/" + iIntValue + " track_vol=" + str11 + " own_speaker=" + (z9 ? 1 : 0) + " voice=" + strReplace + " delay_follows=" + c7814t41.d + " delay_refused=" + c7814t41.e + " blind_refused=" + ao2.u1 + " pitch_refused=" + ao2.x1 + " reply_ends=" + ao2.B1.getAndSet(0);
                    ao2.u1 = 0;
                    ao2.x1 = 0;
                    ao2.t1 = i3;
                    StringBuilder sbK2 = AbstractC1329Mu.k(andSet2, andSet3, " ref_ts=", " ref_fb=", " rebases=");
                    AbstractC0094Ax.s(i22, " lead_ms=", strValueOf, " delay_ms=", sbK2);
                    NK.i(i23, str2, " stale_cuts=", " dropped_ref=", sbK2);
                    sbK2.append(j3);
                    PU1.h(sbK2, " place_err_ms=", j4, " restart_ms=");
                    sbK2.append(j5);
                    sbK2.append(" held_deadline=");
                    sbK2.append(i24);
                    sbK2.append(" latency_ms=");
                    sbK2.append(j6);
                    sbK2.append((Object) string2);
                    sbK2.append(" ref_stalls=");
                    sbK2.append(i25);
                    sbK2.append(" short=");
                    sbK2.append(i26);
                    AbstractC0707Gu0.p(sbK2, " front=", str3, str4, str5);
                    sbK2.append(str12);
                    String string4 = sbK2.toString();
                    ao2.W1 = 0;
                    ao2.u3 = 0L;
                    ao2.v3 = i21;
                    ao2.b3 = i19;
                    ao2.c3 = j2;
                    ao2.d3 = i20;
                    C4535gp c4535gp = ao2.k3;
                    if (c4535gp.a == 0) {
                        z3 = true;
                    } else {
                        EnumC4483gd1 enumC4483gd1 = ao2.V0;
                        c4535gp.getClass();
                        int iOrdinal = enumC4483gd1.ordinal();
                        if (iOrdinal == 2 || iOrdinal == 3) {
                            int i53 = c4535gp.a;
                            int i54 = c4535gp.b;
                            int i55 = c4535gp.c;
                            int i56 = c4535gp.d;
                            int i57 = c4535gp.e;
                            int i58 = c4535gp.f;
                            int i59 = c4535gp.g;
                            String str13 = String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c4535gp.h)}, 1));
                            int i60 = c4535gp.i;
                            int i61 = c4535gp.k;
                            int i62 = c4535gp.l;
                            int i63 = c4535gp.m;
                            StringBuilder sbK3 = AbstractC1329Mu.k(i53, i54, "BARGE on turn frames=", " ref_frames=", " pauses=");
                            AbstractC0094Ax.x(sbK3, i55, " commits=", i56, " resumes=");
                            AbstractC0094Ax.x(sbK3, i57, " deadlines=", i58, " max_bands=");
                            AbstractC0094Ax.s(i59, " max_excess=", str13, " calibrating=", sbK3);
                            AbstractC0094Ax.x(sbK3, i60, " no_ref=", i61, " grace=");
                            sbK3.append(i62);
                            sbK3.append(" far=");
                            sbK3.append(i63);
                            sbK3.append(string4);
                            string = sbK3.toString();
                        } else {
                            int i64 = c4535gp.a;
                            int i65 = c4535gp.b;
                            int i66 = c4535gp.c;
                            int i67 = c4535gp.d;
                            int i68 = c4535gp.e;
                            int i69 = c4535gp.g;
                            String str14 = String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c4535gp.h)}, 1));
                            int i70 = c4535gp.j;
                            int i71 = c4535gp.i;
                            int i72 = c4535gp.k;
                            int i73 = c4535gp.l;
                            int i74 = c4535gp.m;
                            StringBuilder sbK4 = AbstractC1329Mu.k(i64, i65, "BARGE shadow turn frames=", " ref_frames=", " would_pause=");
                            AbstractC0094Ax.x(sbK4, i66, " would_commit=", i67, " would_resume=");
                            AbstractC0094Ax.x(sbK4, i68, " max_bands=", i69, " max_excess=");
                            NK.i(i70, str14, " lines_dropped=", " calibrating=", sbK4);
                            AbstractC0094Ax.x(sbK4, i71, " no_ref=", i72, " grace=");
                            sbK4.append(i73);
                            sbK4.append(" far=");
                            sbK4.append(i74);
                            sbK4.append(string4);
                            string = sbK4.toString();
                        }
                        N0(string);
                        ao2 = this;
                        EnumC4483gd1 enumC4483gd2 = ao2.V0;
                        enumC4483gd2.getClass();
                        if ((enumC4483gd2 == EnumC4483gd1.ON || enumC4483gd2 == EnumC4483gd1.ON_AEC3) && ao2.Y3) {
                            LW1 lw1 = ao2.K2;
                            try {
                                nu3 = Integer.valueOf(ao2.E0.getStreamMaxVolume(3));
                            } catch (Throwable th3) {
                                nu3 = new NU1(th3);
                            }
                            boolean z10 = nu3 instanceof NU1;
                            Object obj3 = nu3;
                            if (z10) {
                                obj3 = -1;
                            }
                            int iIntValue2 = ((Number) obj3).intValue();
                            int i75 = ao2.f1;
                            float f2 = (iIntValue2 <= 0 || i75 < 0) ? Float.NaN : i75 / iIntValue2;
                            String strC = C0715Gw0.c((SV2) lw1.P);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (j < 2000) {
                                c7416rb = null;
                                z3 = true;
                            } else {
                                SV2 sv2 = (SV2) lw1.P;
                                boolean z11 = sv2.a;
                                int i76 = sv2.c;
                                if (z11) {
                                    if (Float.isNaN(f2)) {
                                        if (z4) {
                                            i9 = 1;
                                            i10 = 0;
                                        } else {
                                            i9 = 1;
                                            i10 = sv2.d + 1;
                                        }
                                        i11 = 10 << AbstractC9316yf3.i(i76 - i9, 0, 2);
                                        if (i10 >= i11) {
                                            c7416rb = lw1.H("clean_turns", AbstractC1258Mc0.h(i10, i11, "clean=", " need="));
                                        } else {
                                            lw1.P = LW1.y(lw1, sv2, 0L, 0, i10, 0, null, 54);
                                            c7416rb = null;
                                        }
                                    } else {
                                        float f3 = sv2.e;
                                        if (Float.isNaN(f3) || f2 > f3 - 0.2f) {
                                            if (z4) {
                                                i9 = 1;
                                                i10 = 0;
                                            } else {
                                                i9 = 1;
                                                i10 = sv2.d + 1;
                                            }
                                            i11 = 10 << AbstractC9316yf3.i(i76 - i9, 0, 2);
                                            if (i10 >= i11) {
                                                c7416rb = lw1.H("clean_turns", AbstractC1258Mc0.h(i10, i11, "clean=", " need="));
                                            } else {
                                                lw1.P = LW1.y(lw1, sv2, 0L, 0, i10, 0, null, 54);
                                                c7416rb = null;
                                            }
                                        } else {
                                            c7416rb = lw1.H("volume_down", AbstractC1258Mc0.j("vol=", AbstractC0094Ax.e((int) (f2 * 100.0f), "%"), " entry_vol=", AbstractC0094Ax.e((int) (f3 * 100.0f), "%")));
                                        }
                                    }
                                    z3 = true;
                                } else {
                                    List listM0 = AbstractC6552oM.m0(6, AbstractC6552oM.d0(new RV2(i, i2, z4), sv2.g));
                                    int i77 = sv2.f + 1;
                                    if (i76 <= 0 || i77 < 100) {
                                        i4 = i77;
                                        i5 = i76;
                                    } else {
                                        i5 = 0;
                                        i4 = 0;
                                    }
                                    if (listM0.size() >= 2) {
                                        if (listM0.isEmpty()) {
                                            i7 = 2;
                                            i6 = 0;
                                        } else {
                                            Iterator it = listM0.iterator();
                                            i6 = 0;
                                            while (it.hasNext()) {
                                                if (((RV2) it.next()).c && (i6 = i6 + 1) < 0) {
                                                    AbstractC6820pM.p();
                                                    throw null;
                                                }
                                            }
                                            i7 = 2;
                                        }
                                        if (i6 < i7) {
                                            z2 = false;
                                        } else {
                                            Iterator it2 = listM0.iterator();
                                            int i78 = 0;
                                            while (it2.hasNext()) {
                                                i78 += ((RV2) it2.next()).a;
                                            }
                                            Iterator it3 = listM0.iterator();
                                            int i79 = 0;
                                            while (it3.hasNext()) {
                                                i79 += ((RV2) it3.next()).b;
                                            }
                                            if (i78 >= Math.max(1, i79) * 3) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                        }
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        if (listM0.isEmpty()) {
                                            i8 = 0;
                                        } else {
                                            Iterator it4 = listM0.iterator();
                                            i8 = 0;
                                            while (it4.hasNext()) {
                                                if (((RV2) it4.next()).c && (i8 = i8 + 1) < 0) {
                                                    AbstractC6820pM.p();
                                                    throw null;
                                                }
                                            }
                                        }
                                        Iterator it5 = listM0.iterator();
                                        int i80 = 0;
                                        while (it5.hasNext()) {
                                            i80 += ((RV2) it5.next()).a;
                                        }
                                        Iterator it6 = listM0.iterator();
                                        int i81 = 0;
                                        while (it6.hasNext()) {
                                            i81 += ((RV2) it6.next()).b;
                                        }
                                        int i82 = i5 + 1;
                                        lw1.P = new SV2(true, jCurrentTimeMillis, i82, 0, f2, 0, Q50.O);
                                        int size = listM0.size();
                                        StringBuilder sbK5 = AbstractC1329Mu.k(i8, i80, "escalated=", " false=", " cuts=");
                                        AbstractC0094Ax.x(sbK5, i81, " window=", size, " entries=");
                                        sbK5.append(i82);
                                        z3 = true;
                                        c7416rb = new C7416rb("stutter", sbK5.toString(), true);
                                    } else {
                                        z3 = true;
                                        lw1.P = LW1.y(lw1, sv2, 0L, i5, 0, i4, listM0, 10);
                                        c7416rb = null;
                                    }
                                }
                            }
                            if (c7416rb != null) {
                                N0(T0(c7416rb, f2));
                            }
                            if (!C0715Gw0.c((SV2) lw1.P).equals(strC)) {
                                try {
                                    ao2.a.getApplicationContext().getSharedPreferences("maya_barge_words_only", 0).edit().putString("state", C0715Gw0.c((SV2) lw1.P)).apply();
                                } catch (Throwable unused) {
                                }
                            }
                        } else {
                            z3 = true;
                        }
                    }
                    C5139j5 c5139j6 = ao2.j1;
                    C4535gp c4535gp2 = c5139j6.e;
                    if (c5139j6.b()) {
                        try {
                            c5139j6.d.d();
                            C6302nQ1 c6302nQ1 = c5139j6.f;
                            c6302nQ1.i = 0;
                            c6302nQ1.j = -2305843009213693952L;
                            c6302nQ1.e = Long.MIN_VALUE;
                            if (c4535gp2.a != 0) {
                                z3 = false;
                            }
                            String strA = z3 ? null : Ac3.a(c4535gp2, c5139j6.d());
                            c4535gp2.c();
                            str7 = strA;
                        } catch (Throwable th4) {
                            c5139j6.a("turn threw ".concat(th4.getClass().getSimpleName()));
                        }
                    }
                    if (str7 != null) {
                        N0(str7);
                    }
                    ao2.k3.c();
                    C6302nQ1 c6302nQ2 = ao2.n1;
                    c6302nQ2.i = 0;
                    c6302nQ2.j = -2305843009213693952L;
                    c6302nQ2.e = Long.MIN_VALUE;
                    ao2.q1 = false;
                } catch (Throwable th5) {
                    th = th5;
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        }
    }

    public final void W(byte[] bArr) {
        if (this.q) {
            return;
        }
        if (this.T2.get() > 0) {
            this.U2.addAndGet(bArr.length);
            return;
        }
        long j = this.v2;
        if (j == this.D2) {
            if (System.currentTimeMillis() - this.E2 < 20000) {
                this.F2.addAndGet(bArr.length);
                return;
            }
            T("deadline");
        }
        this.w2 = j;
        if (!this.X0 || bArr.length <= 4800) {
            this.P0.add(bArr);
        } else {
            int i = 0;
            while (i < bArr.length) {
                int iMin = Math.min(4800, bArr.length - i) + i;
                this.P0.add(AbstractC0450Ei.r(bArr, i, iMin));
                i = iMin;
            }
        }
        this.Q0.addAndGet(bArr.length);
        this.Y1.addAndGet(bArr.length);
    }

    public final void X(int i, String str) {
        boolean z;
        Object nu1;
        boolean zBooleanValue;
        EnumC9064xj enumC9064xj;
        Object next;
        if (i == -1 || !G0(i)) {
            if (System.currentTimeMillis() < C7191qj1.R) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.R3 > 10000) {
                    this.R3 = jCurrentTimeMillis;
                    try {
                        File file = AbstractC3806e6.a;
                        AbstractC3806e6.c("COMM held back (" + str + ") - a system screen was opened");
                    } catch (Throwable unused) {
                    }
                }
                i("held back: ".concat(str));
                return;
            }
            if (!this.v) {
                String str2 = this.V;
                if (str2 != null && Build.VERSION.SDK_INT >= 31) {
                    try {
                        List availableCommunicationDevices = this.E0.getAvailableCommunicationDevices();
                        boolean z2 = this.m;
                        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(availableCommunicationDevices, 10));
                        Iterator it = availableCommunicationDevices.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Integer.valueOf(((AudioDeviceInfo) it.next()).getType()));
                        }
                        C8796wj c8796wjK = k(arrayList);
                        boolean z3 = c8796wjK.a;
                        EnumC9064xj enumC9064xj2 = EnumC9064xj.O;
                        if (z3) {
                            enumC9064xj = enumC9064xj2;
                        } else if (c8796wjK.b) {
                            enumC9064xj = EnumC9064xj.P;
                        } else {
                            EnumC9064xj enumC9064xj3 = EnumC9064xj.R;
                            boolean z4 = c8796wjK.d;
                            if (z2 && z4) {
                                enumC9064xj = enumC9064xj3;
                            } else {
                                enumC9064xj = EnumC9064xj.Q;
                                if (!c8796wjK.c && z4) {
                                    enumC9064xj = enumC9064xj3;
                                }
                            }
                        }
                        Iterator it2 = availableCommunicationDevices.iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (S(((AudioDeviceInfo) next).getType()) != enumC9064xj2);
                        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) next;
                        nu1 = Boolean.valueOf(enumC9064xj == enumC9064xj2 && audioDeviceInfo != null && AbstractC2894ag3.b(B(audioDeviceInfo), str2));
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    Object obj = Boolean.FALSE;
                    if (nu1 instanceof NU1) {
                        nu1 = obj;
                    }
                    zBooleanValue = ((Boolean) nu1).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                    i("bt refused: ".concat(str));
                    return;
                }
            }
            synchronized (this.q0) {
                if (!this.m0 && b0() && !this.X3) {
                    if (i == -1 || !G0(i)) {
                        int i2 = i == -1 ? this.Z.get() : i;
                        this.Y = true;
                        this.c0 = i2;
                        this.d0 = System.nanoTime();
                        try {
                            this.E0.setMode(3);
                            z = false;
                        } catch (Exception unused2) {
                            z = true;
                        }
                        if (!z) {
                            this.m0 = true;
                            this.b0 = i2;
                            this.n0 = System.currentTimeMillis();
                            this.o0 = 0.0f;
                        }
                        if (z) {
                            i("comm refused: ".concat(str));
                            return;
                        }
                        if (i == -1 || !G0(i)) {
                            this.Q3 = L();
                            if (this.v) {
                                C9372yt c9372yt = this.x;
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                synchronized (c9372yt) {
                                    c9372yt.d = 2;
                                    c9372yt.e = jCurrentTimeMillis2;
                                    c9372yt.f = jCurrentTimeMillis2;
                                    c9372yt.g = true;
                                    c9372yt.h = false;
                                    c9372yt.n = 0;
                                    c9372yt.i = -1L;
                                    c9372yt.j = -1L;
                                    c9372yt.l = 0;
                                    c9372yt.m = false;
                                }
                            }
                            F0();
                            if (this.W) {
                                this.W = false;
                                j0("bt refused: ".concat(str), true);
                                return;
                            }
                            if (this.r0 != 0) {
                                i("comm on: ".concat(str));
                            }
                            if (i == -1 || !G0(i)) {
                                C2020Tk2 c2020Tk2 = this.S0;
                                if (c2020Tk2 == null || !c2020Tk2.c()) {
                                    this.S0 = AbstractC5030if3.f(this.k, null, 0, new C9510zO2(this, null), 3);
                                }
                                try {
                                    File file2 = AbstractC3806e6.a;
                                    AbstractC3806e6.c("COMM on (" + str + ") pinned=" + this.Q3 + (this.v ? " bt_voice=true" : ""));
                                } catch (Throwable unused3) {
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void Y() {
        long jNanoTime;
        boolean zK0 = k0();
        try {
            boolean z = this.K3;
            InterfaceC0035Ai0 interfaceC0035Ai0 = this.s2;
            this.s2 = null;
            this.r2 = null;
            this.t2.c = -2305843009213693952L;
            this.u2 = false;
            if (this.f4 != 3 || this.O3) {
                if (this.f4 == 2) {
                    this.f4 = 1;
                    this.L3++;
                    this.q3 = true;
                    this.n3 = true;
                }
                jNanoTime = -1;
            } else {
                this.O3 = true;
                jNanoTime = (System.nanoTime() - this.N3) / 1000000;
            }
            long jM = M();
            if (zK0) {
                this.J3.unlock();
            }
            Q(jM, z);
            this.f.k(Float.valueOf(0.0f));
            if (jNanoTime >= 0) {
                N0("BARGE cut by=engine commit_ms=" + jNanoTime + "");
                synchronized (this.s1) {
                    this.s1.f++;
                }
            }
            if (interfaceC0035Ai0 != null) {
                interfaceC0035Ai0.a();
            }
        } catch (Throwable th) {
            if (zK0) {
                this.J3.unlock();
            }
            throw th;
        }
    }

    public final void Z(float f, int i, byte[] bArr) {
        int i2;
        long j;
        int i3 = 2;
        this.g.k(Float.valueOf(f));
        this.W3 = System.currentTimeMillis();
        CI2 ci2 = this.y0;
        boolean z = DI2.g.d;
        if (ci2.d != z) {
            ci2.d = z;
            if (!z) {
                ci2.k = true;
            }
        }
        CI2 ci3 = this.y0;
        long j2 = ci3.f;
        C5491kO2 c5491kO2 = new C5491kO2(this, i3);
        if (i <= 0) {
            j = j2;
            i2 = 1;
        } else {
            long jC = AbstractC9316yf3.c(i / 32, 1L);
            float fMax = Math.max(0.012f, ci3.l * 3.0f);
            float fMax2 = Math.max(0.008f, ci3.l * 1.8f);
            if (ci3.g) {
                if (f >= fMax2) {
                    ci3.i = 0L;
                } else {
                    long j3 = ci3.i + jC;
                    ci3.i = j3;
                    if (!ci3.j && j3 >= ci3.b) {
                        ci3.j = true;
                        ci3.g = false;
                        ci3.h = 0L;
                        i2 = 3;
                    }
                }
                i2 = 1;
            } else {
                if (f >= fMax) {
                    long j4 = ci3.h + jC;
                    ci3.h = j4;
                    if (j4 >= 150) {
                        ci3.g = true;
                        ci3.i = 0L;
                        ci3.j = false;
                        i2 = 2;
                    }
                } else {
                    ci3.h = 0L;
                    ci3.i += jC;
                    float f2 = ci3.l;
                    ci3.l = AbstractC9316yf3.h(f < f2 ? AbstractC6494o8.c(f, f2, 0.25f, f2) : AbstractC6494o8.c(f, f2, 0.02f, f2), 0.002f, 0.08f);
                }
                i2 = 1;
            }
            if (ci3.d) {
                if (ci3.g) {
                    j = j2;
                } else {
                    j = j2;
                    if (ci3.i >= ci3.a) {
                        if (ci3.e) {
                            ci3.e = false;
                        }
                        byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
                        C8791wi c8791wi = ci3.m;
                        c8791wi.h(bArrCopyOf);
                        ci3.n += i;
                        int i4 = ci3.c * 32;
                        while (ci3.n > i4 && (!c8791wi.isEmpty())) {
                            byte[] bArr2 = (byte[]) c8791wi.first();
                            int i5 = ((ci3.n - i4) + 1) & (-2);
                            if (bArr2.length <= i5) {
                                c8791wi.o();
                                ci3.n -= bArr2.length;
                            } else {
                                c8791wi.set(0, AbstractC0450Ei.r(bArr2, i5, bArr2.length));
                                ci3.n -= i5;
                            }
                        }
                        ci3.f += jC;
                    }
                }
                if (!ci3.e) {
                    ci3.e = true;
                    ci3.a(c5491kO2);
                }
                c5491kO2.k(Arrays.copyOf(bArr, i));
            } else {
                if (ci3.k) {
                    ci3.a(c5491kO2);
                }
                ci3.e = true;
                c5491kO2.k(Arrays.copyOf(bArr, i));
                j = j2;
            }
        }
        long j5 = this.y0.f - j;
        if (j5 > 0) {
            AtomicInteger atomicInteger = AbstractC5733lI0.a;
            if (j5 > 0) {
                AbstractC5733lI0.i.addAndGet(j5);
            }
        }
        int iC = AbstractC0094Ax.C(i2);
        if (iC == 0) {
            AbstractC3172bi3.c = this.W3;
        } else if (iC == 1) {
            long j6 = this.W3;
            AbstractC3172bi3.a = true;
            AbstractC3172bi3.c = j6;
        } else if (iC == 2) {
            long j7 = this.W3;
            AbstractC3172bi3.a = false;
            AbstractC3172bi3.b = j7;
            AbstractC3172bi3.c = j7;
        }
        int iC2 = AbstractC0094Ax.C(i2);
        if (iC2 == 1) {
            this.T3 = true;
            AbstractC5733lI0.c("vad", "speech-start");
        } else {
            if (iC2 != 2) {
                return;
            }
            this.T3 = false;
            AbstractC5733lI0.c("vad", "speech-end");
            AbstractC5733lI0.h.set(SystemClock.elapsedRealtime());
            try {
                this.j.a();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:165:0x0260  */
    public final void a0(int i, byte[] bArr) {
        int playbackHeadPosition;
        boolean z;
        boolean z2;
        List<byte[]> listQ0;
        String str;
        C5553kd1 c5553kd1;
        int i2;
        int i3;
        C5911ly1 c5911ly1C;
        boolean z3;
        boolean z4;
        boolean z5;
        int i4 = 5;
        int i5 = 0;
        boolean z6 = SystemClock.elapsedRealtime() < O63.b;
        if (z6 != this.p) {
            this.p = z6;
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c(z6 ? "MIC held for a Voice Guardian sample — nothing sent to Maya" : "MIC back after the Voice Guardian sample");
        }
        if (this.o || z6) {
            this.g.k(Float.valueOf(0.0f));
            InterfaceC0139Bi0 interfaceC0139Bi0 = this.e;
            if (interfaceC0139Bi0 != null) {
                interfaceC0139Bi0.k(Integer.valueOf(i));
                return;
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i0()) {
            AbstractC3172bi3.d = jCurrentTimeMillis;
        }
        if (jCurrentTimeMillis < this.w0) {
            AbstractC5733lI0.a(((long) i) / 32);
            this.g.k(Float.valueOf(0.0f));
            return;
        }
        if (t0()) {
            AbstractC5733lI0.a(((long) i) / 32);
            this.g.k(Float.valueOf(0.0f));
            return;
        }
        try {
            AudioTrack audioTrack = this.N0;
            playbackHeadPosition = audioTrack != null ? audioTrack.getPlaybackHeadPosition() : 0;
        } catch (Throwable unused) {
        }
        int i6 = playbackHeadPosition - this.s0;
        this.s0 = playbackHeadPosition;
        boolean z7 = i6 >= 600;
        if (z7) {
            this.u0 = jCurrentTimeMillis;
            this.t0++;
        } else {
            this.t0 = 0;
        }
        boolean z8 = this.s || jCurrentTimeMillis - this.v0 < 800 || jCurrentTimeMillis - this.u0 < 350;
        if (this.D0 && !z8) {
            C2657Zo c2657Zo = this.z0;
            c2657Zo.c = false;
            c2657Zo.b = 0;
            c2657Zo.e = 0;
            synchronized (this.C0) {
                this.C0.clear();
            }
            if (this.X0) {
                if (this.f4 == 2) {
                    t(50L, -1, "window");
                }
                if (this.f4 == 3 && l0(50L)) {
                    try {
                        if (this.f4 == 3) {
                            this.f4 = 1;
                            this.M2 = false;
                            this.L3++;
                            this.r2 = null;
                            this.s2 = null;
                        }
                        this.J3.unlock();
                    } catch (Throwable th) {
                        this.J3.unlock();
                        throw th;
                    }
                }
                if (this.u2 && l0(50L)) {
                    try {
                        this.t2.c = -2305843009213693952L;
                        this.u2 = false;
                        this.C2 = (System.nanoTime() / 1000000) + 1000;
                        this.J3.unlock();
                        z4 = true;
                    } catch (Throwable th2) {
                        this.J3.unlock();
                        throw th2;
                    }
                } else {
                    z4 = false;
                }
                try {
                    this.m1.d();
                } catch (Throwable th3) {
                    p("decider", th3);
                }
                this.q3 = false;
                this.j3.b.clear();
                C1223Lt1 c1223Lt1 = this.h3;
                c1223Lt1.c = Long.MIN_VALUE;
                c1223Lt1.d = Long.MIN_VALUE;
                this.p3 = false;
                synchronized (this.C1) {
                    BF2 bf2 = this.C1;
                    long jNanoTime = System.nanoTime() / 1000000;
                    if (z4) {
                        bf2.a = jNanoTime + 1000;
                        bf2.b = false;
                        z5 = true;
                    } else {
                        bf2.getClass();
                        z5 = false;
                    }
                }
                if (!z5) {
                    V0();
                }
            }
        }
        this.D0 = z8;
        float fE0 = E0(i, bArr);
        if (this.X0 && z8 && jCurrentTimeMillis - this.c4 >= 480) {
            C6388nj2 c6388nj2 = C6388nj2.a;
            if (C6388nj2.f != null) {
                InterfaceC0139Bi0 interfaceC0139Bi1 = AbstractC7753sq0.a;
                this.c4 = jCurrentTimeMillis;
                try {
                    c5911ly1C = this.j1.a.c(975);
                } catch (Throwable unused2) {
                    c5911ly1C = null;
                }
                if (c5911ly1C != null) {
                    long jNanoTime2 = System.nanoTime();
                    if (jNanoTime2 - ((Number) c5911ly1C.O).longValue() <= 300000000) {
                        try {
                            C6388nj2 c6388nj3 = C6388nj2.a;
                            byte[] bArr2 = (byte[]) c5911ly1C.P;
                            boolean zM0 = M0(jNanoTime2);
                            C5491kO2 c5491kO2 = new C5491kO2(this, i4);
                            if (C6388nj2.f != null) {
                                InterfaceC0139Bi0 interfaceC0139Bi2 = AbstractC7753sq0.a;
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3 && !zM0 && bArr2.length >= 31200) {
                                float[] fArr = new float[15600];
                                int length = (bArr2.length / 2) - 15600;
                                for (int i7 = 15600; i5 < i7; i7 = 15600) {
                                    int i8 = (length + i5) * 2;
                                    fArr[i5] = ((short) ((bArr2[i8] & 255) | (bArr2[i8 + 1] << 8))) / 32768.0f;
                                    i5++;
                                }
                                Future futureB = C6388nj2.b(0L, fArr);
                                if (futureB != null) {
                                    C6388nj2.j.execute(new RunnableC0934Iz(futureB, jCurrentTimeMillis, c5491kO2));
                                }
                            }
                        } catch (Throwable unused3) {
                        }
                    }
                }
            }
        }
        if (this.X0 && n(bArr, i, fE0, z8)) {
            return;
        }
        boolean z9 = this.v && this.m0 && this.x.b() == 3;
        long jMax = this.n0;
        if (z9) {
            jMax = Math.max(jMax, this.R);
        }
        if (z8 && b0()) {
            if (this.m0) {
                if (jCurrentTimeMillis - jMax >= (this.l ? 2500L : 700L)) {
                    z = false;
                }
            }
            z = true;
        } else {
            z = false;
        }
        if (this.l && z && this.m0 && z7) {
            this.o0 = Math.max(this.o0, fE0);
        }
        if ((this.r || z) && z8) {
            boolean z10 = this.t || z9;
            if (this.l && z10 && this.K0 != null && this.t0 >= 3 && (i2 = (c5553kd1 = this.u).a) == 1) {
                if (i2 != 1) {
                    i3 = 1;
                } else {
                    int i9 = c5553kd1.b + 1;
                    c5553kd1.b = i9;
                    if (fE0 > 0.01f) {
                        c5553kd1.c++;
                    }
                    if (i9 >= 15) {
                        float f = c5553kd1.c / i9;
                        if (f <= 0.34f) {
                            c5553kd1.a = 2;
                            c5553kd1.d = f;
                        } else if (f >= 0.67f) {
                            c5553kd1.a = 3;
                            c5553kd1.d = f;
                        }
                        c5553kd1.b = 0;
                        c5553kd1.c = 0;
                        i2 = c5553kd1.a;
                    }
                    i3 = 1;
                }
                if (i2 != i3) {
                    try {
                        File file2 = AbstractC3806e6.a;
                        AbstractC3806e6.c((this.v ? "ECHO bt_voice: her voice at the earbuds' mic is " : "ECHO media mode: her voice at the mic is ") + (i2 == 2 ? "cancelled by the phone - she can be interrupted" : "NOT cancelled on this phone - mic stays shut while she speaks") + " loud_share=" + String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(this.u.d)}, 1)) + (this.v ? " lift=1 echo_peak=" + String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(this.o0)}, 1)) : ""));
                    } catch (Throwable unused4) {
                    }
                }
            }
            List list = AbstractC0286Ct.a;
            boolean z11 = (this.K0 != null) && !z && (!this.l || ((this.t || z9) && (this.u.a == 2)));
            C3197bp c3197bp = this.A0;
            C3197bp c3197bp2 = (c3197bp == null || c3197bp.a == null || c3197bp.b) ? null : c3197bp;
            G80 g80 = c3197bp2 == null ? null : new G80(c3197bp2, this, bArr, i, 3);
            float f2 = this.l ? this.o0 * 3.0f : 0.0f;
            if (z11) {
                C2657Zo c2657Zo2 = this.z0;
                float f3 = fE0 < f2 ? 0.0f : fE0;
                if (!c2657Zo2.c) {
                    if (f3 <= Math.max(0.015f, c2657Zo2.a * 4.0f)) {
                        int i10 = c2657Zo2.b;
                        if (i10 >= 2) {
                            c2657Zo2.e = i10;
                        }
                        c2657Zo2.b = 0;
                    } else {
                        int i11 = c2657Zo2.b + 1;
                        c2657Zo2.b = i11;
                        if (i11 >= 2 && (g80 == null || i11 >= 25 || ((Boolean) g80.a()).booleanValue())) {
                            c2657Zo2.c = true;
                            c2657Zo2.d = g80 == null ? 1 : c2657Zo2.b >= 25 ? 3 : 2;
                        }
                    }
                    z2 = false;
                }
                z2 = true;
            } else {
                z2 = false;
            }
            if (z11) {
                C2657Zo c2657Zo3 = this.z0;
                int i12 = c2657Zo3.e;
                c2657Zo3.e = 0;
                if (i12 > 0 && jCurrentTimeMillis - this.B0 > 2000) {
                    this.B0 = jCurrentTimeMillis;
                    try {
                        File file3 = AbstractC3806e6.a;
                        AbstractC3806e6.c("BARGE not a voice: loud for " + (i12 * 100) + " ms while she spoke - she carries on (best speech prob " + String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c3197bp2 != null ? c3197bp2.e : -1.0f)}, 1)) + ")");
                    } catch (Throwable unused5) {
                    }
                }
            }
            if (!z2) {
                if (z11) {
                    synchronized (this.C0) {
                        try {
                            if (this.z0.b != 0) {
                                this.C0.h(Arrays.copyOf(bArr, i));
                                while (true) {
                                    C8791wi c8791wi = this.C0;
                                    if (c8791wi.Q <= 5) {
                                        break;
                                    } else {
                                        c8791wi.o();
                                    }
                                }
                            } else {
                                this.C0.clear();
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
                AbstractC5733lI0.a(((long) i) / 32);
                this.g.k(Float.valueOf(0.0f));
                return;
            }
            synchronized (this.C0) {
                if (this.C0.isEmpty()) {
                    listQ0 = null;
                } else {
                    listQ0 = AbstractC6552oM.q0(this.C0);
                    this.C0.clear();
                }
            }
            if (listQ0 != null) {
                AbstractC5733lI0.c("vad", "barge-in");
                try {
                    File file4 = AbstractC3806e6.a;
                    int i13 = this.z0.d;
                    if (i13 == 1) {
                        str = "LEVEL";
                    } else if (i13 == 2) {
                        str = "SPEECH";
                    } else {
                        if (i13 != 3) {
                            throw null;
                        }
                        str = "LOUD_ANYWAY";
                    }
                    AbstractC3806e6.c("BARGE open by=" + str.toLowerCase(Locale.ROOT) + " after_ms=" + ((listQ0.size() + 1) * 100) + " best_speech_prob=" + String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c3197bp2 != null ? c3197bp2.e : -1.0f)}, 1)) + (this.l ? " media comm_ms=" + (System.currentTimeMillis() - this.n0) + " echo_peak=" + String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(this.o0)}, 1)) + " level=" + String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(fE0)}, 1)) : ""));
                } catch (Throwable unused6) {
                }
                for (byte[] bArr3 : listQ0) {
                    Z(E0(bArr3.length, bArr3), bArr3.length, bArr3);
                }
            }
        } else if (!z8) {
            C2657Zo c2657Zo4 = this.z0;
            float f4 = c2657Zo4.a;
            float f5 = fE0 < f4 ? fE0 : (f4 * 1.02f) + 1.0E-4f;
            c2657Zo4.a = f5;
            c2657Zo4.a = AbstractC9316yf3.h(f5, 5.0E-4f, 0.05f);
        }
        Z(fE0, i, bArr);
    }

    public final boolean b0() {
        return !d0() || this.t;
    }

    public final long c0() {
        return Math.max(this.u0, this.v0);
    }

    public final boolean d0() {
        return this.l && !this.v;
    }

    public final float f0() {
        float fM0 = m0(this.H1);
        float f = this.D1.c;
        if (f <= -120.0f) {
            f = Float.NaN;
        }
        if (Float.isNaN(fM0)) {
            return f;
        }
        return Float.isNaN(f) ? fM0 : Math.max(fM0, f);
    }

    public final boolean g0(long j, String str) {
        Object nu1;
        InterfaceC0659Gi0 interfaceC0659Gi0 = this.V2;
        if (interfaceC0659Gi0 == null) {
            return false;
        }
        try {
            nu1 = (Boolean) interfaceC0659Gi0.i(str, Long.valueOf(j), Boolean.valueOf(this.e4 == 2));
            nu1.getClass();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    public final boolean h0(InterfaceC0035Ai0 interfaceC0035Ai0) {
        boolean z;
        if (!this.X0 || this.f4 != 3 || !k0()) {
            return false;
        }
        try {
            YM ym = this.r2;
            if (ym != null && this.f4 == 3 && !this.O3 && !(z = ym.j)) {
                if (ym.g && !z && !ym.a) {
                    ym.j = true;
                }
                this.s2 = interfaceC0035Ai0;
                this.J3.unlock();
                N0("BARGE engine interruption held - waiting for his words");
                return true;
            }
            this.J3.unlock();
            return false;
        } catch (Throwable th) {
            this.J3.unlock();
            throw th;
        }
    }

    public final void i(String str) {
        Object nu1;
        EnumC9064xj enumC9064xj;
        Object nu2;
        String str2;
        List listI;
        int iIndexOf;
        boolean z;
        boolean z2;
        AudioTrack audioTrack = this.N0;
        if (audioTrack == null) {
            return;
        }
        try {
            nu1 = AbstractC0450Ei.Q(this.E0.getDevices(2));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Q50.O;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        List list = (List) nu1;
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((AudioDeviceInfo) it.next()).getType()));
        }
        Set set = AbstractC8546vn1.a;
        boolean zD0 = d0();
        boolean z3 = this.m0;
        boolean z4 = this.X3;
        boolean z5 = this.m;
        AudioDeviceInfo audioDeviceInfo = null;
        if (z4 || zD0 || z3) {
            enumC9064xj = null;
        } else {
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    } else {
                        if (AbstractC8546vn1.a.contains(Integer.valueOf(((Number) it2.next()).intValue()))) {
                            z = true;
                            break;
                        }
                    }
                }
            } else {
                z = false;
                break;
            }
            if (!arrayList.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z2 = false;
                        break;
                    } else {
                        if (AbstractC8546vn1.b.contains(Integer.valueOf(((Number) it3.next()).intValue()))) {
                            z2 = true;
                            break;
                        }
                    }
                }
            } else {
                z2 = false;
                break;
            }
            boolean zContains = arrayList.contains(2);
            boolean zContains2 = arrayList.contains(1);
            if (z) {
                enumC9064xj = EnumC9064xj.O;
            } else if (z2) {
                enumC9064xj = EnumC9064xj.P;
            } else {
                enumC9064xj = EnumC9064xj.R;
                if (!z5 || !zContains2) {
                    EnumC9064xj enumC9064xj2 = EnumC9064xj.Q;
                    if (zContains || !zContains2) {
                        enumC9064xj = enumC9064xj2;
                    }
                }
            }
        }
        if (enumC9064xj != null) {
            Set set2 = AbstractC8546vn1.a;
            int iOrdinal = enumC9064xj.ordinal();
            if (iOrdinal == 0) {
                listI = AbstractC6820pM.i(26, 27, 8, 23);
            } else if (iOrdinal == 1) {
                listI = AbstractC6820pM.i(3, 4, 22);
            } else if (iOrdinal == 2) {
                listI = Collections.singletonList(2);
            } else {
                if (iOrdinal != 3) {
                    throw new C6288nN();
                }
                listI = Collections.singletonList(1);
            }
            Iterator it4 = listI.iterator();
            do {
                if (!it4.hasNext()) {
                    iIndexOf = -1;
                    break;
                }
                iIndexOf = arrayList.indexOf(Integer.valueOf(((Number) it4.next()).intValue()));
            } while (iIndexOf < 0);
            audioDeviceInfo = (AudioDeviceInfo) AbstractC6552oM.L(iIndexOf, list);
        }
        int id = audioDeviceInfo != null ? audioDeviceInfo.getId() : 0;
        if (id == this.r0) {
            return;
        }
        try {
            nu2 = Boolean.valueOf(audioTrack.setPreferredDevice(audioDeviceInfo));
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        Object obj2 = Boolean.FALSE;
        if (nu2 instanceof NU1) {
            nu2 = obj2;
        }
        boolean zBooleanValue = ((Boolean) nu2).booleanValue();
        if (zBooleanValue) {
            this.r0 = id;
        }
        try {
            File file = AbstractC3806e6.a;
            if (audioDeviceInfo != null) {
                str2 = "COMM pin to=" + enumC9064xj + " type=" + audioDeviceInfo.getType() + " ok=" + zBooleanValue + " (" + str + ")";
            } else {
                str2 = "COMM pin cleared want=" + enumC9064xj + " ok=" + zBooleanValue + " (" + str + ")";
            }
            AbstractC3806e6.c(str2);
        } catch (Throwable unused) {
        }
    }

    public final boolean i0() {
        return this.s || System.currentTimeMillis() - this.v0 < 600 || System.currentTimeMillis() - this.u0 < 350;
    }

    public final void j(long j, InterfaceC0035Ai0 interfaceC0035Ai0) {
        C2020Tk2 c2020Tk2 = this.P3;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        this.P3 = AbstractC5030if3.f(this.k, null, 0, new C5759lO2(j, interfaceC0035Ai0, null), 3);
    }

    public final void j0(String str, boolean z) {
        synchronized (this.q0) {
            if (this.m0) {
                this.m0 = false;
                long jCurrentTimeMillis = System.currentTimeMillis() - this.n0;
                this.x.a();
                if (z) {
                    i(str);
                }
                C2020Tk2 c2020Tk2 = this.S0;
                if (c2020Tk2 != null) {
                    c2020Tk2.g(null);
                }
                this.S0 = null;
                try {
                    int i = Build.VERSION.SDK_INT;
                    AudioManager audioManager = this.E0;
                    if (i >= 31) {
                        audioManager.clearCommunicationDevice();
                    } else {
                        if (audioManager.isBluetoothScoOn()) {
                            audioManager.setBluetoothScoOn(false);
                            audioManager.stopBluetoothSco();
                        }
                        audioManager.setSpeakerphoneOn(false);
                    }
                } catch (Exception unused) {
                }
                try {
                    this.E0.setMode(0);
                } catch (Exception unused2) {
                }
                try {
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c("COMM off (" + str + ") held_ms=" + jCurrentTimeMillis);
                } catch (Throwable unused3) {
                }
            }
        }
    }

    public final boolean k0() {
        return AbstractC2894ag3.b(Looper.myLooper(), Looper.getMainLooper()) ? this.J3.tryLock() : l0(100L);
    }

    /* JADX WARN: Code duplicated, block: B:182:0x0378  */
    /* JADX WARN: Code duplicated, block: B:224:0x048e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c8  */
    public final boolean l(int i, C1721Qo c1721Qo, float f, boolean z, long j) {
        C1721Qo c1721Qo2;
        float f2;
        long j2;
        boolean zO;
        boolean z2;
        String str;
        boolean z3;
        float fMax;
        String str2;
        float f3;
        C5915lz1 c5915lz1;
        boolean z4;
        int i2;
        String str3;
        String str4;
        int i3;
        String str5;
        if (this.M2 && this.f4 == 3) {
            this.q3 = true;
            return false;
        }
        if (i != 2 || c1721Qo == null) {
            this = this;
            c1721Qo2 = c1721Qo;
            f2 = f;
            j2 = j;
        } else {
            long j3 = c1721Qo.a / 1000000;
            synchronized (this.s1) {
                C4708hT1 c4708hT1 = this.s1;
                z3 = c4708hT1.b >= c4708hT1.a || c4708hT1.n != null;
            }
            boolean z5 = !AbstractC3999ep.a() || this.J1.b(j3) < 250 || f < 0.5f;
            boolean zI = this.k1.i(c1721Qo.a);
            float fM0 = m0(this.G1);
            boolean z6 = zI && u0(fM0);
            C6183mz1 c6183mz1 = this.J1;
            float fF0 = f0();
            boolean zM0 = M0(c1721Qo.a);
            boolean zC = this.k1.c();
            if (zC) {
                fMax = c6183mz1.f;
                if (z5) {
                    float f4 = c6183mz1.h;
                    if (!Float.isNaN(f4)) {
                        fMax = Math.max(fMax, f4);
                    }
                }
            } else {
                fMax = c6183mz1.a;
            }
            float f5 = c6183mz1.k;
            if (!zC || Float.isNaN(f5)) {
                str2 = "base";
            } else {
                float f6 = c6183mz1.j;
                if (Float.isNaN(f6) || Float.isNaN(fF0) || fF0 < f6 || f5 <= fMax) {
                    str2 = "base";
                } else {
                    str2 = "loud";
                    fMax = f5;
                }
            }
            if (z3) {
                f3 = -20.0f;
                if (-20.0f > fMax) {
                    str2 = "escalated";
                } else {
                    f3 = fMax;
                }
            } else {
                f3 = fMax;
            }
            String str6 = zM0 ? "tag" : (Float.isNaN(fF0) || fF0 < c6183mz1.c) ? "0" : "1";
            int i4 = zC ? c6183mz1.g : c6183mz1.b;
            int i5 = zC ? c6183mz1.i : 0;
            long jB = c6183mz1.b(j3);
            int iA = C6183mz1.a(fM0, str6, jB, i4, i5, f3);
            int i6 = (!str6.equals("0") || i5 <= 0) ? i4 : i5;
            String str7 = zC ? "aec3" : "band";
            C5915lz1 c5915lz2 = new C5915lz1(iA, fM0, fF0, jB, str6, f3, i6, str7, str2, f3 == fMax ? iA : C6183mz1.a(fM0, str6, jB, i4, i5, fMax));
            if (!z6 || iA == 1) {
                if (zI && !z6 && iA != 1) {
                    v0("ask", fM0, fF0, j);
                }
                c5915lz1 = c5915lz2;
            } else {
                int i7 = i6;
                if (this.w1.a(j)) {
                    if (iA == 1) {
                        str5 = "ALLOW";
                    } else if (iA == 2) {
                        str5 = "QUIET";
                    } else {
                        if (iA != 3) {
                            throw null;
                        }
                        str5 = "SHORT";
                    }
                    Locale locale = Locale.ROOT;
                    String lowerCase = str5.toLowerCase(locale);
                    String strJ = this.k1.j();
                    String str8 = String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(fM0)}, 1));
                    String str9 = String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(fF0)}, 1));
                    String str10 = String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f3)}, 1));
                    StringBuilder sbN = AbstractC0094Ax.n("BARGE pitch at=pause was=", lowerCase, strJ, " est_db=", str8);
                    AbstractC0707Gu0.p(sbN, " her_db=", str9, " gate_db=", str10);
                    PU1.h(sbN, " run_ms=", jB, " bar=");
                    sbN.append(str2);
                    N0(sbN.toString());
                }
                C5915lz1 c5915lz3 = new C5915lz1(1, fM0, fF0, jB, str6, f3, i7, str7, str2, 1);
                z6 = z6;
                c5915lz1 = c5915lz3;
            }
            this.N1 = z6;
            if (!z6 && c5915lz1.a == 1 && this.k1.c() && AbstractC3999ep.a() && !z5) {
                c1721Qo2 = c1721Qo;
                float fB0 = B0(c1721Qo2.a - (this.J1.b(j3) * 1000000));
                synchronized (this.r1) {
                    i3 = this.r1.g;
                }
                if (i3 > 0 && !Float.isNaN(fB0) && fB0 < 6.0f) {
                    this.u1++;
                    this.q3 = true;
                    if (!this.v1.a(j)) {
                        return false;
                    }
                    Locale locale2 = Locale.ROOT;
                    String str11 = String.format(locale2, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(fB0)}, 1));
                    String str12 = String.format(locale2, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c5915lz1.b)}, 1));
                    String str13 = String.format(locale2, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c5915lz1.c)}, 1));
                    StringBuilder sbN2 = AbstractC0094Ax.n("BARGE blind at=pause removed_db=", str11, " est_db=", str12, " her_db=");
                    sbN2.append(str13);
                    sbN2.append(" - the canceller is not taking her off");
                    N0(sbN2.toString());
                    return false;
                }
            } else {
                c1721Qo2 = c1721Qo;
            }
            j2 = j;
            int iC = AbstractC0094Ax.C(c5915lz1.a);
            if (iC == 0) {
                this.L1 = c5915lz1;
                if (AbstractC2894ag3.b(c5915lz1.h, "aec3") && c5915lz1.a == 1) {
                    float f7 = c5915lz1.b;
                    if (Float.isNaN(f7) || f7 < c5915lz1.f || c5915lz1.d < 250) {
                        f2 = f;
                    } else {
                        f2 = f;
                        z4 = f2 >= 0.5f;
                    }
                } else {
                    f2 = f;
                }
                this.M1 = z4;
            } else {
                if (iC == 1) {
                    this.k3.m++;
                    this.q3 = true;
                    synchronized (this.s1) {
                        C4708hT1 c4708hT2 = this.s1;
                        String str14 = c5915lz1.i;
                        c4708hT2.getClass();
                        if (str14.equals("escalated")) {
                            c4708hT2.g++;
                        } else if (str14.equals("loud")) {
                            c4708hT2.h++;
                        }
                        if (AbstractC2894ag3.b(c5915lz1.i, "escalated") && c5915lz1.j == 1) {
                            C4708hT1 c4708hT3 = this.s1;
                            if (c4708hT3.b >= 2 || (str4 = c4708hT3.n) == null || j2 - c4708hT3.p < 2500) {
                                str4 = null;
                            } else {
                                c4708hT3.p = j2;
                                c4708hT3.o++;
                            }
                        } else {
                            str4 = null;
                        }
                    }
                    if (str4 != null && this.R2.a(j2)) {
                        float f8 = c5915lz1.b;
                        Locale locale3 = Locale.ROOT;
                        String str15 = String.format(locale3, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f8)}, 1));
                        String str16 = String.format(locale3, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c5915lz1.f)}, 1));
                        String str17 = String.format(locale3, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c5915lz1.c)}, 1));
                        StringBuilder sbN3 = AbstractC0094Ax.n("BARGE escalated held by=", str4, " est_db=", str15, " gate_db=");
                        sbN3.append(str16);
                        sbN3.append(" her_db=");
                        sbN3.append(str17);
                        sbN3.append(" - a stop she would have made, not made");
                        N0(sbN3.toString());
                    }
                    if (!this.o2.a(j2)) {
                        return false;
                    }
                    float fLog10 = -120.0f;
                    float f9 = -120.0f;
                    for (float f10 : this.E1) {
                        if (f10 > f9) {
                            f9 = f10;
                        }
                    }
                    float f11 = c5915lz1.b;
                    C8810wm1 c8810wm1 = this.D1;
                    float f12 = c8810wm1.c;
                    if (f12 <= -120.0f) {
                        fLog10 = f9;
                    } else if (f9 > f12) {
                        double dPow = Math.pow(10.0d, ((double) f9) / 10.0d) - Math.pow(10.0d, ((double) c8810wm1.c) / 10.0d);
                        fLog10 = dPow <= 0.0d ? -120.0f : (float) (Math.log10(dPow) * 10.0d);
                    }
                    N0(Ac3.d("pause", f11, f9, f12, "bands", Float.valueOf(fLog10), Float.valueOf(c5915lz1.f), c5915lz1.h) + " bar=" + c5915lz1.i);
                    return false;
                }
                if (iC == 2) {
                    this.W1++;
                    this.q3 = true;
                    if (!this.V1.a(j2)) {
                        return false;
                    }
                    N0(AbstractC3708dj.l(new StringBuilder("BARGE short at=pause need_ms="), c5915lz1.g, Ac3.e(c5915lz1, false)) + " bar=" + c5915lz1.i);
                    return false;
                }
                f2 = f;
            }
            if (U0()) {
                float fB1 = B0(c1721Qo2.a - (this.J1.b(j3) * 1000000));
                if (!Float.isNaN(fB1) && fB1 >= 20.0f) {
                    if (!z) {
                        return false;
                    }
                    boolean zQ = q(c1721Qo2, f2, fB1);
                    if (!zQ) {
                        this.q3 = true;
                    }
                    return zQ;
                }
                this.q3 = true;
                if (j2 - this.O2 >= 2500) {
                    this.O2 = j2;
                    synchronized (this.s1) {
                        this.s1.m++;
                    }
                }
                if (!this.P2.a(j2)) {
                    return false;
                }
                if (Float.isNaN(fB1)) {
                    str3 = "-";
                    i2 = 1;
                } else {
                    i2 = 1;
                    str3 = String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(fB1)}, 1));
                }
                Locale locale4 = Locale.ROOT;
                String str18 = String.format(locale4, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(20.0f)}, i2));
                String str19 = String.format(locale4, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c5915lz1.b)}, i2));
                String str20 = String.format(locale4, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c5915lz1.c)}, i2));
                StringBuilder sbN4 = AbstractC0094Ax.n("BARGE listen refused why=blind removed_db=", str3, " need_db=", str18, " est_db=");
                sbN4.append(str19);
                sbN4.append(" her_db=");
                sbN4.append(str20);
                sbN4.append(" - she plays on");
                N0(sbN4.toString());
                return false;
            }
        }
        if (i == 3) {
            C8810wm1 c8810wm2 = this.D1;
            float f13 = this.n2;
            int i8 = f13 >= c8810wm2.a || (this.N1 && f13 >= -40.0f) ? 1 : ((this.M1 && this.k1.c()) && AbstractC3999ep.a()) ? 2 : 3;
            if (i8 == 3) {
                this.k3.m++;
                if (this.p2.a(j2)) {
                    float f14 = this.n2;
                    C8810wm1 c8810wm3 = this.D1;
                    N0(Ac3.d("commit", f14, f14, c8810wm3.c, "clean", null, Float.valueOf(c8810wm3.a), null));
                }
                if (!this.t(50L, -1, "far")) {
                    return false;
                }
                this.k3.a(4);
                return false;
            }
            this.d4 = i8;
        }
        int iC2 = AbstractC0094Ax.C(i);
        if (iC2 == 0) {
            return false;
        }
        if (iC2 == 1) {
            zO = c1721Qo2 != null && z && this.r(c1721Qo2, f2);
        } else if (iC2 == 2) {
            zO = o();
        } else {
            if (iC2 != 3) {
                throw new C6288nN();
            }
            zO = this.t(50L, -1, "decider");
        }
        if (zO) {
            this.k3.a(i);
            z2 = true;
        } else {
            z2 = true;
            this.q3 = true;
            if (this.m3.a(j2)) {
                int i9 = this.f4;
                if (i9 == 1) {
                    str = "NONE";
                } else if (i9 == 2) {
                    str = "PAUSED";
                } else {
                    if (i9 != 3) {
                        throw null;
                    }
                    str = "COMMITTED";
                }
                N0("BARGE ignored action=" + AbstractC3708dj.r(i) + " state=" + str.toLowerCase(Locale.ROOT));
            }
        }
        if (zO && i == 3) {
            return z2;
        }
        return false;
    }

    public final boolean l0(long j) {
        try {
            return this.J3.tryLock(j, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            return false;
        }
    }

    public final void m() throws Throwable {
        boolean zA;
        int i;
        synchronized (this.C1) {
            zA = this.C1.a(System.nanoTime() / 1000000, true);
        }
        if (zA) {
            V0();
        }
        try {
            this.k1.k();
        } catch (Throwable unused) {
        }
        C5139j5 c5139j5 = this.j1;
        String str = this.Z0;
        if (c5139j5.b()) {
            c5139j5.d = new C2345Wo(AbstractC5019id1.b(str));
            if (c5139j5.b()) {
                try {
                    C4337g5 c4337g5 = c5139j5.a;
                    c4337g5.getClass();
                    if (AbstractC2894ag3.b(str, "recognition")) {
                        i = 119;
                    } else {
                        i = AbstractC2894ag3.b(str, "unprocessed") ? 60 : 79;
                    }
                    c4337g5.b.e(6, i);
                } catch (Throwable th) {
                    c5139j5.a("threw ".concat(th.getClass().getSimpleName()));
                }
            }
            C6302nQ1 c6302nQ1 = c5139j5.f;
            c6302nQ1.i = 0;
            c6302nQ1.j = -2305843009213693952L;
            c6302nQ1.e = Long.MIN_VALUE;
            c5139j5.h.clear();
        }
        this.l1 = false;
        List list = AbstractC5019id1.a;
        this.m1 = new C2345Wo(AbstractC5019id1.b(this.Z0));
        if (this.X0 && this.Z0 != null) {
            String str2 = this.Z0;
            int iA = AbstractC5019id1.a(this.Z0);
            long j = this.r1.a;
            String strG = Ac3.g(this.D1.a);
            String strG2 = Ac3.g(this.J1.a);
            C6183mz1 c6183mz1 = this.J1;
            int i2 = c6183mz1.b;
            String strG3 = Ac3.g(c6183mz1.c);
            String strG4 = Ac3.g(this.J1.f);
            C6183mz1 c6183mz2 = this.J1;
            int i3 = c6183mz2.g;
            String strG5 = Ac3.g(c6183mz2.h);
            this.j1.a.getClass();
            int i4 = C4605h5.D.A;
            int i5 = this.J1.i;
            String strG6 = Ac3.g(-40.0f);
            StringBuilder sbL = AbstractC1329Mu.l("BARGE decider source=", iA, str2, " clean_floor_ms=", " grace_ms=");
            sbL.append(j);
            sbL.append(" near_dbfs=");
            sbL.append(strG);
            sbL.append(" pause_near_dbfs=");
            sbL.append(strG2);
            sbL.append(" loud_evidence_ms=");
            sbL.append(i2);
            AbstractC0707Gu0.p(sbL, " loud_dbfs=", strG3, " aec3_pause_near_dbfs=", strG4);
            sbL.append(" aec3_loud_evidence_ms=");
            sbL.append(i3);
            sbL.append(" aec3_live_pause_near_dbfs=");
            sbL.append(strG5);
            sbL.append(" dtln_idle_tail_ms=");
            sbL.append(i4);
            sbL.append(" aec3_quiet_evidence_ms=");
            sbL.append(i5);
            sbL.append(" pitch=on pitch_clean_dbfs=");
            sbL.append(strG6);
            N0(sbL.toString());
        }
        C6302nQ1 c6302nQ2 = this.n1;
        c6302nQ2.i = 0;
        c6302nQ2.j = -2305843009213693952L;
        c6302nQ2.e = Long.MIN_VALUE;
        C8810wm1 c8810wm1 = this.D1;
        c8810wm1.c = -120.0f;
        c8810wm1.d = Long.MIN_VALUE;
        AbstractC0450Ei.w(this.G1, Float.NaN);
        AbstractC0450Ei.w(this.H1, Float.NaN);
        C6183mz1 c6183mz3 = this.J1;
        c6183mz3.l = -2305843009213693952L;
        c6183mz3.m = -2305843009213693952L;
        this.L1 = null;
        this.o1 = -1L;
        this.q1 = false;
        this.q3 = false;
        this.n3 = false;
        this.j3.b.clear();
        C1223Lt1 c1223Lt1 = this.h3;
        c1223Lt1.c = Long.MIN_VALUE;
        c1223Lt1.d = Long.MIN_VALUE;
        C4140fL1 c4140fL1 = this.i3;
        c4140fL1.e = 0;
        c4140fL1.f = 0;
        this.k3.c();
        this.p3 = false;
        this.g3 = null;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00eb  */
    /* JADX WARN: Type inference failed for: r2v5, types: [byte[], java.lang.Cloneable] */
    public final boolean n(byte[] bArr, int i, float f, boolean z) {
        boolean z2;
        char c;
        Object nu1;
        boolean z3;
        boolean z4 = this.f4 == 3;
        boolean z5 = z4 && this.O3;
        if (z5) {
            long j = this.Y1.get() - this.W2;
            int i2 = this.O0;
            if (i2 <= 0 || j < (((long) i2) * 600) / 1000) {
                z2 = false;
            } else {
                if (l0(50L)) {
                    try {
                        if (this.f4 == 3 && this.O3) {
                            long j2 = this.Y1.get() - this.W2;
                            int i3 = this.O0;
                            if (i3 <= 0 || j2 < (((long) i3) * 600) / 1000) {
                                this.J3.unlock();
                                z3 = false;
                            } else {
                                this.f4 = 1;
                                this.M2 = false;
                                this.L3++;
                                this.r2 = null;
                                this.s2 = null;
                                long jNanoTime = (System.nanoTime() - this.N3) / 1000000;
                                this.J3.unlock();
                                C2020Tk2 c2020Tk2 = this.P3;
                                if (c2020Tk2 != null) {
                                    c2020Tk2.g(null);
                                }
                                this.S1 = null;
                                this.q3 = true;
                                this.n3 = true;
                                synchronized (this.r1) {
                                    C2553Yo c2553Yo = this.r1;
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    c2553Yo.c = Math.max(c2553Yo.c, c2553Yo.a + jCurrentTimeMillis);
                                    c2553Yo.d = jCurrentTimeMillis;
                                    c2553Yo.f = true;
                                }
                                synchronized (this.s1) {
                                    C4708hT1 c4708hT1 = this.s1;
                                    String strC0 = C0();
                                    c4708hT1.b = 0;
                                    c4708hT1.n = strC0;
                                }
                                N0("BARGE commit over why=new_reply after_commit_ms=" + jNanoTime);
                                z3 = true;
                            }
                        } else {
                            z3 = this.f4 == 1;
                            this.J3.unlock();
                        }
                    } catch (Throwable th) {
                        this.J3.unlock();
                        throw th;
                    }
                } else {
                    z3 = false;
                }
                if (z3) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
        } else {
            z2 = false;
        }
        if (!z4 || (z5 && z2)) {
            c = z ? (char) 2 : (char) 3;
        } else {
            c = 1;
        }
        if (c == 1 && this.M2 && !this.O3) {
            C5911ly1 c5911ly1I = I(this.N2);
            if (c5911ly1I != null) {
                Number number = (Number) c5911ly1I.O;
                if (number.longValue() > this.N2) {
                    this.N2 = number.longValue();
                }
                byte[] bArr2 = (byte[]) c5911ly1I.P;
                if (!(bArr2.length == 0)) {
                    Z(E0(bArr2.length, bArr2), bArr2.length, bArr2);
                }
            }
            return true;
        }
        if (c != 1) {
            if (c == 3) {
                return false;
            }
            AbstractC5733lI0.a(((long) i) / 32);
            this.g.k(Float.valueOf(0.0f));
            return true;
        }
        Z(f, i, bArr);
        ByteArrayOutputStream byteArrayOutputStream = this.S1;
        if (byteArrayOutputStream != null) {
            byteArrayOutputStream.write(bArr, 0, i);
            if (byteArrayOutputStream.size() >= (((long) this.J0) * 2000) / 1000) {
                ?? byteArray = byteArrayOutputStream.toByteArray();
                this.S1 = null;
                int i4 = this.R1;
                try {
                    nu1 = this.U1.submit(new CallableC7155qc0(this, byteArray, 1));
                } catch (Throwable th2) {
                    nu1 = new NU1(th2);
                }
                this.T1 = (Future) (nu1 instanceof NU1 ? null : nu1);
                N0("BARGE speaker early seq=" + i4 + " plain_ms=" + ((((long) byteArray.length) * 1000) / (((long) this.J0) * 2)));
            }
        }
        return true;
    }

    public final void n0(String str, String str2) {
        try {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("MIC " + str + " failed — giving up");
        } catch (Throwable unused) {
        }
        this.g.k(Float.valueOf(0.0f));
        try {
            this.h.k(str2);
        } catch (Throwable unused2) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:136:0x026b  */
    /* JADX WARN: Code duplicated, block: B:96:0x018c  */
    public final boolean o() {
        int iIncrementAndGet;
        Object nu1;
        Object nu2;
        int i;
        long j;
        long j2;
        byte[] bArr;
        ArrayList<byte[]> arrayListC;
        String str;
        String str2;
        int i2;
        int i3;
        int i4 = 0;
        if (!l0(50L)) {
            return false;
        }
        long jNanoTime = System.nanoTime();
        try {
            if (this.f4 != 2) {
                this.J3.unlock();
                return false;
            }
            this.f4 = 3;
            this.M2 = false;
            this.N3 = jNanoTime;
            this.O3 = false;
            long j3 = (jNanoTime - this.M3) / 1000000;
            this.L3++;
            int i5 = this.L3;
            boolean zA = AbstractC3999ep.a();
            YM ym = new YM(zA);
            LS1 ls1 = AbstractC3999ep.a;
            if (ls1 == null) {
                iIncrementAndGet = 0;
            } else {
                iIncrementAndGet = AbstractC3999ep.e.incrementAndGet();
                ((C1954Su0) ls1.O).m = iIncrementAndGet;
            }
            ym.e = jNanoTime / 1000000;
            ym.f = iIncrementAndGet;
            ym.g = true;
            ym.j = false;
            ym.h = false;
            ym.i = false;
            this.r2 = ym;
            this.P1 = 0;
            this.x2 = this.w2;
            C5915lz1 c5915lz1 = this.L1;
            this.y2 = c5915lz1 != null ? c5915lz1.b : Float.NaN;
            long j4 = this.w2;
            long j5 = this.A1;
            int i6 = (j5 >= 0 && j4 == j5 && this.v2 == j5 + 1) ? 1 : 0;
            long jP0 = P0();
            boolean z = !zA && i6 != 0 && 0 <= jP0 && jP0 < 500;
            this.t2.c = -2305843009213693952L;
            this.u2 = false;
            this.C2 = 0L;
            this.b4 = 0;
            this.T1 = null;
            this.R1 = iIncrementAndGet;
            try {
                C9238yN2 c9238yN2 = C9238yN2.a;
                nu1 = Boolean.valueOf(C9238yN2.F() && C9238yN2.y());
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj;
            }
            this.S1 = ((Boolean) nu1).booleanValue() ? new ByteArrayOutputStream() : null;
            this.s2 = null;
            this.J3.unlock();
            try {
                C9238yN2 c9238yN3 = C9238yN2.a;
                nu2 = Boolean.valueOf((C9238yN2.F() && C9238yN2.y() && !AbstractC2894ag3.b(C9238yN2.J(), "everyone")) ? false : true);
            } catch (Throwable th2) {
                nu2 = new NU1(th2);
            }
            Object obj2 = Boolean.FALSE;
            if (nu2 instanceof NU1) {
                nu2 = obj2;
            }
            boolean zBooleanValue = ((Boolean) nu2).booleanValue();
            if (!z) {
                if (ym.a && !ym.d && zBooleanValue) {
                    j(1000L, new C6295nO2(this, i5, ym, i4));
                } else {
                    j(ym.a(), new C6563oO2(this, i5, i4));
                }
            }
            int i7 = this.d4;
            this.d4 = 1;
            this.e4 = i7;
            C4140fL1 c4140fL1 = this.i3;
            C0275Cq0 c0275Cq0 = (C0275Cq0) this.j3.b.k();
            long j6 = c0275Cq0 != null ? c0275Cq0.a : -1L;
            long jNanoTime2 = System.nanoTime();
            int i8 = c4140fL1.e;
            int i9 = 0;
            float f = 0.0f;
            while (i9 < i8) {
                long j7 = c4140fL1.c[i9];
                if (j6 > j7 || j7 > jNanoTime2) {
                    i3 = 1;
                } else {
                    float f2 = c4140fL1.d[i9];
                    if (f2 >= 0.0f) {
                        f += f2;
                        i3 = 1;
                        i4++;
                    } else {
                        i3 = 1;
                    }
                }
                i9 += i3;
            }
            float f3 = i4 == 0 ? -1.0f : f / i4;
            long j8 = this.M3 + 300000000;
            if (i7 == 2 || this.k1.c()) {
                C0275Cq0 c0275Cq1 = (C0275Cq0) this.j3.b.k();
                i = i5;
                long j9 = c0275Cq1 != null ? c0275Cq1.a : -1L;
                j = 0;
                if (0 > j9 || j9 >= j8) {
                    i6 = i6;
                    z = z;
                    j2 = jP0;
                    bArr = null;
                } else {
                    C4337g5 c4337g5 = this.j1.a;
                    if (c4337g5.G.tryLock()) {
                        try {
                            if (c4337g5.i != null || c4337g5.F == Long.MIN_VALUE) {
                                j2 = jP0;
                                bArr = null;
                            } else {
                                long jG = c4337g5.b.g(j9);
                                long jG2 = c4337g5.b.g(j8);
                                if (jG2 > jG) {
                                    j2 = jP0;
                                    if (jG >= c4337g5.E && jG2 <= c4337g5.F) {
                                        int i10 = (int) (jG2 - jG);
                                        bArr = new byte[i10 * 2];
                                        int i11 = 0;
                                        while (i11 < i10) {
                                            int i12 = i6;
                                            boolean z2 = z;
                                            long j10 = (((long) i11) + jG) % 64000;
                                            long j11 = jG;
                                            short s = c4337g5.D[(int) (j10 + ((((j10 ^ 64000) & ((-j10) | j10)) >> 63) & 64000))];
                                            int i13 = i11 * 2;
                                            bArr[i13] = (byte) (s & 255);
                                            bArr[i13 + 1] = (byte) (s >> 8);
                                            i11++;
                                            i6 = i12;
                                            z = z2;
                                            jG = j11;
                                        }
                                        i6 = i6;
                                        z = z;
                                    }
                                } else {
                                    j2 = jP0;
                                }
                                bArr = null;
                            }
                            c4337g5.G.unlock();
                        } catch (Throwable th3) {
                            c4337g5.G.unlock();
                            throw th3;
                        }
                    } else {
                        i6 = i6;
                        z = z;
                        j2 = jP0;
                        bArr = null;
                    }
                }
                if (bArr != null) {
                    this.j3.d(j8);
                    arrayListC = AbstractC6552oM.c0(this.j3.c(Long.MIN_VALUE), Collections.singletonList(bArr));
                    this.Q1 = bArr.length;
                    str = "cleaned";
                } else {
                    arrayListC = this.j3.c(Long.MIN_VALUE);
                    str = "raw";
                }
            } else {
                arrayListC = this.j3.c(Long.MIN_VALUE);
                str = "onset";
                i6 = i6;
                z = z;
                j2 = jP0;
                i = i5;
                j = 0;
            }
            if (!str.equals("cleaned")) {
                this.Q1 = 0;
            }
            Iterator it = arrayListC.iterator();
            long length = j;
            while (it.hasNext()) {
                length += ((long) ((byte[]) it.next()).length) / 2;
            }
            long j12 = (length * 1000) / ((long) this.J0);
            AbstractC5733lI0.c("vad", "barge-in");
            String strH = Ac3.h(this.m1.b);
            StringBuilder sbL = AbstractC0094Ax.l("BARGE commit pause_ms=", j3, " preroll=", str);
            sbL.append(" sent_ms=");
            sbL.append(j12);
            sbL.append(strH);
            String string = sbL.toString();
            String str3 = ym.a ? "words" : "engine";
            String strG = Ac3.g(this.n2);
            String strB = AbstractC2951au1.b(i7);
            String strM = f3 < 0.0f ? "-" : Ac3.m(f3);
            if (this.k1.c()) {
                float f4 = this.j1.a.k;
                str2 = " erle_db=" + ((Object) (Float.isNaN(f4) ? "-" : Ac3.g(f4)));
            } else {
                str2 = "";
            }
            StringBuilder sbC = AbstractC2868ab2.c(string, " wait=", str3, " clean_db=", strG);
            AbstractC0707Gu0.p(sbC, " by=", strB, " silero_mean=", strM);
            NK.i(i6, str2, " gen_done=", " left_ms=", sbC);
            long j13 = j2;
            sbC.append(j13);
            N0(sbC.toString());
            for (byte[] bArr2 : arrayListC) {
                Z(E0(bArr2.length, bArr2), bArr2.length, bArr2);
            }
            if (z) {
                if (l0(50L)) {
                    try {
                        YM ym2 = this.r2;
                        if (ym2 == null) {
                            this.J3.unlock();
                            i2 = i;
                        } else {
                            if (this.f4 != 3 || this.O3) {
                                i2 = i;
                            } else {
                                i2 = i;
                                if (i2 == this.L3 && ym2.g && !ym2.j && !ym2.a) {
                                    ym2.j = true;
                                    boolean z3 = this.K3;
                                    this.s2 = null;
                                    this.O3 = true;
                                    this.t2.c = -2305843009213693952L;
                                    this.u2 = false;
                                    long jM = M();
                                    this.J3.unlock();
                                    C2020Tk2 c2020Tk2 = this.P3;
                                    if (c2020Tk2 != null) {
                                        c2020Tk2.g(null);
                                    }
                                    Q(jM, z3);
                                    this.f.k(Float.valueOf(0.0f));
                                    this.B1.incrementAndGet();
                                    N0("BARGE reply ended at=commit left_ms=" + j13 + " gen_done=1 - her reply was over, the turn is his");
                                }
                            }
                            this.J3.unlock();
                        }
                    } catch (Throwable th4) {
                        this.J3.unlock();
                        throw th4;
                    }
                } else {
                    i2 = i;
                }
                j(ym.a(), new C6563oO2(this, i2, 1));
                return true;
            }
            return true;
        } catch (Throwable th5) {
            this.J3.unlock();
            throw th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0043 A[Catch: all -> 0x0066, TryCatch #0 {all -> 0x0066, blocks: (B:4:0x0005, B:7:0x0016, B:11:0x0029, B:15:0x0032, B:20:0x003c, B:22:0x0043, B:28:0x006a, B:8:0x001c, B:10:0x0024), top: B:37:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0063  */
    /* JADX WARN: Code duplicated, block: B:27:0x0068  */
    /* JADX WARN: Code duplicated, block: B:30:0x009a  */
    public final void o0(String str, boolean z) {
        String str2;
        String str3;
        synchronized (this.s1) {
            try {
                C4708hT1 c4708hT1 = this.s1;
                c4708hT1.getClass();
                boolean z2 = false;
                if (!C4708hT1.r.contains(str)) {
                    if (C4708hT1.s.contains(str)) {
                        c4708hT1.d++;
                    }
                    if (z2) {
                        C4708hT1 c4708hT2 = this.s1;
                        int i = c4708hT2.b;
                        int i2 = c4708hT2.c;
                        int i3 = c4708hT2.d;
                        String str4 = String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(-20.0f)}, 1));
                        if (z) {
                            str3 = " listen=1 - two listens of this reply came to nothing";
                        } else {
                            str3 = " - this reply stopped twice for nothing";
                        }
                        str2 = "BARGE escalate cries=" + i + " false=" + i2 + " dips=" + i3 + " bar_db=" + str4 + " why=" + str + str3;
                    } else {
                        str2 = null;
                    }
                } else if (!z) {
                    c4708hT1.c++;
                }
                int i4 = c4708hT1.b;
                int i5 = c4708hT1.a;
                boolean z3 = i4 >= i5;
                int i6 = i4 + 1;
                c4708hT1.b = i6;
                if (!z3 && i6 >= i5) {
                    z2 = true;
                }
                if (z2) {
                    c4708hT1.i++;
                }
                if (z2) {
                    C4708hT1 c4708hT3 = this.s1;
                    int i7 = c4708hT3.b;
                    int i8 = c4708hT3.c;
                    int i9 = c4708hT3.d;
                    String str5 = String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(-20.0f)}, 1));
                    if (z) {
                        str3 = " listen=1 - two listens of this reply came to nothing";
                    } else {
                        str3 = " - this reply stopped twice for nothing";
                    }
                    str2 = "BARGE escalate cries=" + i7 + " false=" + i8 + " dips=" + i9 + " bar_db=" + str5 + " why=" + str + str3;
                } else {
                    str2 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (str2 != null) {
            N0(str2);
        }
    }

    public final void p(String str, Throwable th) {
        this.a1 = true;
        if (this.o3.compareAndSet(false, true)) {
            String simpleName = th.getClass().getSimpleName();
            String message = th.getMessage();
            String strP0 = message != null ? AbstractC5868ln2.p0(80, message) : null;
            StringBuilder sbN = AbstractC0094Ax.n("BARGE ", str, " threw ", simpleName, ": ");
            sbN.append(strP0);
            sbN.append(" - path off for this session, mic shut while she speaks");
            N0(sbN.toString());
        }
    }

    public final void p0() {
        long j = this.s3.k;
        if (j != -2305843009213693952L) {
            long jAbs = Math.abs(j) / 1000000;
            if (jAbs > this.u3) {
                this.u3 = jAbs;
            }
        }
        this.I3 = this.s3.c.e;
        this.D3 = this.s3.c.c;
        this.C3 = this.s3.c.b;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x011c  */
    public final boolean q(C1721Qo c1721Qo, float f, float f2) {
        int iIncrementAndGet;
        Object nu1;
        long length;
        int i;
        String str;
        int i2 = 1;
        if (this.N0 == null || !l0(50L)) {
            return false;
        }
        long jNanoTime = System.nanoTime();
        try {
            if (this.f4 != 1) {
                this.J3.unlock();
                return false;
            }
            this.f4 = 3;
            this.M2 = true;
            this.N3 = jNanoTime;
            this.O3 = false;
            this.L3++;
            int i3 = this.L3;
            YM ym = new YM(true);
            LS1 ls1 = AbstractC3999ep.a;
            LS1 ls2 = AbstractC3999ep.a;
            if (ls2 == null) {
                iIncrementAndGet = 0;
            } else {
                iIncrementAndGet = AbstractC3999ep.e.incrementAndGet();
                ((C1954Su0) ls2.O).m = iIncrementAndGet;
            }
            ym.e = jNanoTime / 1000000;
            ym.f = iIncrementAndGet;
            ym.g = true;
            ym.j = false;
            ym.h = false;
            ym.i = false;
            this.r2 = ym;
            this.P1 = 0;
            this.x2 = this.w2;
            C5915lz1 c5915lz1 = this.L1;
            this.y2 = c5915lz1 != null ? c5915lz1.b : Float.NaN;
            this.t2.c = -2305843009213693952L;
            this.u2 = false;
            this.C2 = 0L;
            this.b4 = 0;
            this.T1 = null;
            this.R1 = iIncrementAndGet;
            this.S1 = null;
            this.s2 = null;
            this.e4 = 2;
            this.J3.unlock();
            try {
                C9238yN2 c9238yN2 = C9238yN2.a;
                nu1 = Boolean.valueOf((C9238yN2.F() && C9238yN2.y() && !AbstractC2894ag3.b(C9238yN2.J(), "everyone")) ? false : true);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj;
            }
            if (((Boolean) nu1).booleanValue()) {
                j(1000L, new C6295nO2(this, i3, ym, i2));
            } else {
                j(ym.a(), new C6563oO2(this, i3, 4));
            }
            C5223jO2 c5223jO2J = J(c1721Qo);
            long j = c5223jO2J.b;
            this.N2 = j;
            C5911ly1 c5911ly1I = I(j);
            if (c5911ly1I != null) {
                this.N2 = Math.max(this.N2, ((Number) c5911ly1I.O).longValue());
                byte[] bArr = (byte[]) c5911ly1I.P;
                if (!(bArr.length == 0)) {
                    length = ((((long) bArr.length) / 2) * 1000) / ((long) this.J0);
                    Z(E0(bArr.length, bArr), bArr.length, bArr);
                } else {
                    length = 0;
                }
            } else {
                length = 0;
            }
            this.n3 = true;
            this.q3 = true;
            synchronized (this.s1) {
                C4708hT1 c4708hT1 = this.s1;
                c4708hT1.j++;
                i = c4708hT1.b;
            }
            C5915lz1 c5915lz2 = this.L1;
            long j2 = (jNanoTime - c5223jO2J.a) / 1000000;
            String str2 = c5223jO2J.c;
            String strG = Ac3.g(f2);
            String strG2 = c5915lz2 != null ? Ac3.g(c5915lz2.b) : "-";
            String strG3 = c5915lz2 != null ? Ac3.g(c5915lz2.c) : "-";
            String strM = Ac3.m(f);
            if (c5915lz2 == null || (str = c5915lz2.i) == null) {
                str = "-";
            }
            StringBuilder sbL = AbstractC0094Ax.l("BARGE listen onset_ms=", j2, " onset_by=", str2);
            AbstractC0707Gu0.p(sbL, " removed_db=", strG, " est_db=", strG2);
            AbstractC0707Gu0.p(sbL, " her_db=", strG3, " prob=", strM);
            PU1.h(sbL, " sent_ms=", length, " bar=");
            sbL.append(str);
            sbL.append(" cries=");
            sbL.append(i);
            sbL.append(" - she plays on, the words decide");
            N0(sbL.toString());
            return length > 0;
        } catch (Throwable th2) {
            this.J3.unlock();
            throw th2;
        }
    }

    public final boolean q0() {
        try {
            for (AudioDeviceInfo audioDeviceInfo : this.E0.getDevices(2)) {
                if (h4.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    public final boolean r(C1721Qo c1721Qo, float f) {
        String str;
        Integer numValueOf;
        AudioTrack audioTrack = this.N0;
        if (audioTrack == null || !l0(50L)) {
            return false;
        }
        long jNanoTime = System.nanoTime();
        try {
            if (this.f4 != 1) {
                this.J3.unlock();
                return false;
            }
            try {
                audioTrack.pause();
            } catch (Throwable unused) {
            }
            this.n2 = -120.0f;
            this.K3 = true;
            this.f4 = 2;
            this.M3 = jNanoTime;
            long length = 0;
            this.F3 = AbstractC9316yf3.c(e0(audioTrack) - this.D3, 0L);
            this.L3++;
            int i = this.L3;
            this.J3.unlock();
            try {
                this.k1.g(jNanoTime);
            } catch (Throwable th) {
                p("detector", th);
            }
            j(this.m1.a.v, new C6563oO2(this, i, 6));
            C5223jO2 c5223jO2J = J(c1721Qo);
            this.j3.d(c5223jO2J.b);
            synchronized (this.s1) {
                this.s1.e++;
            }
            long j = (jNanoTime - c5223jO2J.a) / 1000000;
            C0379Dq0 c0379Dq0 = this.j3;
            Iterator it = c0379Dq0.b.iterator();
            while (it.hasNext()) {
                length += ((long) ((C0275Cq0) it.next()).b.length) / 2;
            }
            long j2 = (length * 1000) / ((long) c0379Dq0.a);
            String str2 = this.m1.b;
            C5915lz1 c5915lz1 = this.L1;
            String strG = Ac3.g(c1721Qo.c);
            String strM = Ac3.m(f);
            String strH = Ac3.h(str2);
            String strE = c5915lz1 == null ? "" : Ac3.e(c5915lz1, true);
            StringBuilder sbA = AbstractC2868ab2.a(j, "BARGE pause onset_ms=", " bands=");
            AbstractC0094Ax.s(c1721Qo.b, " excess=", strG, " prob=", sbA);
            sbA.append(strM);
            sbA.append(" held_ms=");
            sbA.append(j2);
            String strH2 = NK.h(sbA, strH, strE);
            String str3 = c5223jO2J.c;
            String str4 = Float.isNaN(c5223jO2J.d) ? "-" : String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c5223jO2J.d)}, 1));
            String strH3 = this.N1 ? AbstractC1329Mu.h(" by_pitch=1", this.k1.j()) : "";
            String str5 = Float.isNaN(c5223jO2J.e) ? "-" : String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c5223jO2J.e)}, 1));
            C5915lz1 c5915lz2 = this.L1;
            if (c5915lz2 == null || (str = c5915lz2.i) == null) {
                str = "-";
            }
            synchronized (this.s1) {
                numValueOf = Integer.valueOf(this.s1.b);
            }
            StringBuilder sbC = AbstractC2868ab2.c(strH2, " onset_by=", str3, " echo_before_db=", str4);
            AbstractC0707Gu0.p(sbC, strH3, " onset_bar_db=", str5, " bar=");
            sbC.append(str);
            sbC.append(" cries=");
            sbC.append(numValueOf);
            N0(sbC.toString());
            return true;
        } catch (Throwable th2) {
            this.J3.unlock();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:154:0x0208  */
    /* JADX WARN: Code duplicated, block: B:168:0x0239  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [int] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.lang.StringBuilder] */
    public final void r0(String str) {
        String str2;
        boolean zBooleanValue;
        boolean z;
        int i;
        long j;
        ?? r10;
        long jNanoTime;
        long jM;
        boolean z2;
        int i2;
        char c;
        Object nu1;
        String string;
        Object nu2;
        Object nu3;
        boolean z3;
        int i3;
        if (this.X0) {
            long j2 = 0;
            boolean z4 = this.C2 != 0 && System.nanoTime() / 1000000 <= this.C2;
            if (this.f4 == 3 || this.u2 || z4) {
                int length = str.length();
                int i4 = 0;
                int i5 = 0;
                while (i4 < length) {
                    char cCharAt = str.charAt(i4);
                    if (cCharAt == '<' || cCharAt == '[') {
                        i5++;
                    } else if (cCharAt == '>' || cCharAt == ']') {
                        if (i5 > 0) {
                            i5--;
                        }
                    } else if (i5 == 0 && Character.isLetterOrDigit(cCharAt)) {
                        if (!this.u2 && this.f4 != 3) {
                            this.C2 = j2;
                            try {
                                InterfaceC0139Bi0 interfaceC0139Bi0 = this.a4;
                                nu3 = Boolean.valueOf(interfaceC0139Bi0 != null ? ((Boolean) interfaceC0139Bi0.k(str)).booleanValue() : false);
                            } catch (Throwable th) {
                                nu3 = new NU1(th);
                            }
                            Boolean bool = Boolean.FALSE;
                            boolean z5 = nu3 instanceof NU1;
                            Object obj = nu3;
                            if (z5) {
                                obj = bool;
                            }
                            boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                            N0("BARGE live_words own=" + (zBooleanValue2 ? 1 : 0) + " chars=" + str.length() + " state=after_window n=1");
                            if (zBooleanValue2) {
                                return;
                            }
                            x0("after_window", this.B2);
                            synchronized (this.C1) {
                                try {
                                    BF2 bf2 = this.C1;
                                    long j3 = bf2.a;
                                    if (j3 != -2305843009213693952L) {
                                        if (j3 != -2305843009213693952L) {
                                            bf2.b = true;
                                        }
                                        synchronized (this.s1) {
                                            C4708hT1 c4708hT1 = this.s1;
                                            int i6 = c4708hT1.c;
                                            if (i6 <= 0 || (i3 = c4708hT1.b) <= 0) {
                                                z3 = false;
                                            } else {
                                                c4708hT1.c = i6 - 1;
                                                c4708hT1.b = i3 - 1;
                                                c4708hT1.q++;
                                                z3 = true;
                                            }
                                        }
                                    } else {
                                        z3 = false;
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            if (z3) {
                                N0("BARGE late words proof why=after_window - the no-words commit was him, not counted as false");
                                return;
                            }
                            return;
                        }
                        if (!this.u2 || this.f4 == 3) {
                            str2 = null;
                            zBooleanValue = false;
                        } else {
                            synchronized (this.z2) {
                                try {
                                    if (this.z2.length() > 0) {
                                        this.z2.append(' ');
                                    }
                                    this.z2.append(str);
                                    string = this.z2.toString();
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                            }
                            try {
                                InterfaceC0139Bi0 interfaceC0139Bi1 = this.a4;
                                nu2 = Boolean.valueOf(interfaceC0139Bi1 != null ? ((Boolean) interfaceC0139Bi1.k(string)).booleanValue() : false);
                            } catch (Throwable th4) {
                                nu2 = new NU1(th4);
                            }
                            Boolean bool2 = Boolean.FALSE;
                            boolean z6 = nu2 instanceof NU1;
                            Object obj2 = nu2;
                            if (z6) {
                                obj2 = bool2;
                            }
                            zBooleanValue = ((Boolean) obj2).booleanValue();
                            str2 = string;
                        }
                        InterfaceC0139Bi0 interfaceC0139Bi2 = this.a4;
                        if (interfaceC0139Bi2 != null && this.b4 < 3) {
                            this.b4++;
                            try {
                                Boolean bool3 = (Boolean) interfaceC0139Bi2.k(str);
                                bool3.getClass();
                                nu1 = bool3;
                            } catch (Throwable th5) {
                                nu1 = new NU1(th5);
                            }
                            Boolean bool4 = Boolean.FALSE;
                            boolean z7 = nu1 instanceof NU1;
                            Object obj3 = nu1;
                            if (z7) {
                                obj3 = bool4;
                            }
                            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
                            int length2 = str.length();
                            String str3 = this.f4 == 3 ? "commit" : "late";
                            int i7 = this.b4;
                            StringBuilder sbK = AbstractC1329Mu.k(zBooleanValue3 ? 1 : 0, length2, "BARGE live_words own=", " chars=", " state=");
                            sbK.append(str3);
                            sbK.append(" n=");
                            sbK.append(i7);
                            N0(sbK.toString());
                        }
                        if (k0()) {
                            long jNanoTime2 = System.nanoTime() / 1000000;
                            try {
                                YM ym = this.r2;
                                if (ym == null || this.f4 != 3 || this.O3) {
                                    C5465kI0 c5465kI0 = this.t2;
                                    if (c5465kI0.c == -2305843009213693952L || str2 == null) {
                                        z = false;
                                        i = 1;
                                    } else {
                                        int iA = c5465kI0.a(jNanoTime2, str2, this.w2, zBooleanValue, P0());
                                        int iC = AbstractC0094Ax.C(iA);
                                        if (iC == 0) {
                                            z = false;
                                            this.u2 = false;
                                            i = iA;
                                        } else if (iC == 2 || iC == 3) {
                                            long j4 = jNanoTime2 - this.t2.f;
                                            boolean z8 = this.v2 == this.t2.e;
                                            if (z8) {
                                                this.F2.set(0L);
                                                this.E2 = System.currentTimeMillis();
                                                this.D2 = this.v2;
                                            }
                                            this.u2 = false;
                                            j = j4;
                                            r10 = z8;
                                            jNanoTime = -1;
                                            z = false;
                                            jM = 0;
                                            i = iA;
                                            z2 = false;
                                        } else {
                                            if (iC == 4 || iC == 5) {
                                                z = false;
                                                this.u2 = false;
                                            } else {
                                                z = false;
                                            }
                                            i = iA;
                                        }
                                    }
                                    z2 = z;
                                    r10 = z2;
                                    j = -1;
                                    jNanoTime = -1;
                                    jM = 0;
                                } else {
                                    if (!ym.g || ym.j || ym.a) {
                                        c = 1;
                                    } else {
                                        ym.j = true;
                                        c = 2;
                                    }
                                    if (c == 2) {
                                        jNanoTime = (System.nanoTime() - this.N3) / 1000000;
                                        z2 = this.K3;
                                        this.s2 = null;
                                        this.O3 = true;
                                        this.t2.c = -2305843009213693952L;
                                        this.u2 = false;
                                        jM = M();
                                        j = -1;
                                        z = false;
                                        r10 = 0;
                                        i = 1;
                                    } else {
                                        z = false;
                                        i = 1;
                                        z2 = z;
                                        r10 = z2;
                                        j = -1;
                                        jNanoTime = -1;
                                        jM = 0;
                                    }
                                }
                                this.J3.unlock();
                                if (jNanoTime >= 0) {
                                    Q(jM, z2);
                                    this.f.k(Float.valueOf(0.0f));
                                    N0("BARGE cut by=local commit_ms=" + jNanoTime + " why=".concat("words"));
                                    synchronized (this.s1) {
                                        this.s1.f++;
                                    }
                                    return;
                                }
                                if (j < 0) {
                                    if (i == 5 || i == 6) {
                                        StringBuilder sbM = AbstractC0094Ax.m("BARGE late words spent why=", AbstractC0707Gu0.d(i), " after_resume_ms=", jNanoTime2 - this.A2);
                                        sbM.append(" - her new reply is left alone");
                                        N0(sbM.toString());
                                        return;
                                    } else {
                                        if (i == 2 && zBooleanValue && this.Q2.a(jNanoTime2)) {
                                            N0("BARGE late words own=1 chars=" + (str2 != null ? str2.length() : z) + " - her own voice read back, not his");
                                            return;
                                        }
                                        return;
                                    }
                                }
                                N0(AbstractC2951au1.f(j, "BARGE cut by=local commit_ms=", " why=".concat("late_words")) + " late=" + AbstractC0707Gu0.d(i) + " after_resume_ms=" + (jNanoTime2 - this.A2) + " streaming=" + r10);
                                synchronized (this.s1) {
                                    C4708hT1 c4708hT2 = this.s1;
                                    c4708hT2.f++;
                                    int i8 = c4708hT2.c;
                                    if (i8 > 0 && (i2 = c4708hT2.b) > 0) {
                                        c4708hT2.c = i8 - 1;
                                        c4708hT2.b = i2 - 1;
                                        c4708hT2.q++;
                                    }
                                }
                                x0("late_words", this.B2);
                                Y();
                                return;
                            } catch (Throwable th6) {
                                this.J3.unlock();
                                throw th6;
                            }
                        }
                        return;
                    }
                    i4++;
                    j2 = j2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:157:0x0213  */
    /* JADX WARN: Code duplicated, block: B:195:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:313:0x04db  */
    /* JADX WARN: Code duplicated, block: B:379:0x060d  */
    /* JADX WARN: Code duplicated, block: B:384:0x0638  */
    /* JADX WARN: Code duplicated, block: B:392:0x0650  */
    /* JADX WARN: Code duplicated, block: B:395:0x0666  */
    /* JADX WARN: Code duplicated, block: B:396:0x0669  */
    /* JADX WARN: Code duplicated, block: B:400:0x067b  */
    /* JADX WARN: Code duplicated, block: B:403:0x0681  */
    /* JADX WARN: Code duplicated, block: B:406:0x069d  */
    /* JADX WARN: Code duplicated, block: B:409:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:411:0x06cc  */
    /* JADX WARN: Code duplicated, block: B:412:0x06cf  */
    /* JADX WARN: Code duplicated, block: B:424:0x0712  */
    /* JADX WARN: Code duplicated, block: B:432:0x072d  */
    /* JADX WARN: Code duplicated, block: B:445:0x076c  */
    /* JADX WARN: Code duplicated, block: B:447:0x0771 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:477:0x080f  */
    /* JADX WARN: Code duplicated, block: B:480:0x081b  */
    /* JADX WARN: Code duplicated, block: B:487:0x083a  */
    /* JADX WARN: Code duplicated, block: B:489:0x083e  */
    /* JADX WARN: Code duplicated, block: B:490:0x0843  */
    /* JADX WARN: Code duplicated, block: B:492:0x084b  */
    /* JADX WARN: Code duplicated, block: B:495:0x0857  */
    /* JADX WARN: Code duplicated, block: B:498:0x085e  */
    /* JADX WARN: Code duplicated, block: B:502:0x086e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:504:0x0872  */
    /* JADX WARN: Code duplicated, block: B:507:0x087d  */
    /* JADX WARN: Code duplicated, block: B:509:0x0880  */
    /* JADX WARN: Code duplicated, block: B:510:0x0882  */
    /* JADX WARN: Code duplicated, block: B:511:0x0884  */
    /* JADX WARN: Code duplicated, block: B:514:0x088f  */
    /* JADX WARN: Code duplicated, block: B:515:0x08e2  */
    /* JADX WARN: Code duplicated, block: B:517:0x08ed  */
    /* JADX WARN: Code duplicated, block: B:529:0x0931  */
    /* JADX WARN: Code duplicated, block: B:531:0x0937  */
    /* JADX WARN: Code duplicated, block: B:534:0x0953  */
    /* JADX WARN: Code duplicated, block: B:544:0x096a  */
    /* JADX WARN: Code duplicated, block: B:548:0x0973  */
    /* JADX WARN: Code duplicated, block: B:571:0x09d1  */
    /* JADX WARN: Code duplicated, block: B:573:0x09d4  */
    /* JADX WARN: Code duplicated, block: B:575:0x09db  */
    /* JADX WARN: Code duplicated, block: B:576:0x09de  */
    /* JADX WARN: Code duplicated, block: B:580:0x09eb  */
    /* JADX WARN: Code duplicated, block: B:627:0x090a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:629:0x08ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:630:0x0870 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:631:0x08fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x015c  */
    public final boolean s(long j, byte[] bArr, int i, int i2) throws Throwable {
        boolean zA;
        boolean z;
        String str;
        long j2;
        float fH;
        long j3;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        C0379Dq0 c0379Dq0;
        long j4;
        C0275Cq0 c0275Cq0;
        int i3;
        float f;
        boolean z6;
        long j5;
        boolean z7;
        boolean z8;
        long j6;
        long j7;
        String str2;
        Iterator it;
        boolean z9;
        boolean z10;
        float f2;
        C8810wm1 c8810wm1;
        long j8;
        float f3;
        C1721Qo c1721Qo;
        float fA;
        C1223Lt1 c1223Lt1;
        long j9;
        int iA;
        C1721Qo c1721QoA;
        char c;
        boolean z11;
        C6183mz1 c6183mz1;
        long j10;
        int i4;
        int iC;
        float f4;
        int iC2;
        char c2;
        long j11;
        int i5;
        boolean z12;
        float f5;
        String strValueOf;
        long j12;
        float fE;
        boolean z13;
        C0109Ba2 c0109Ba2;
        Object nu1;
        if (this.n3) {
            this.n3 = false;
            this.j3.b.clear();
        }
        if (this.q3) {
            this.q3 = false;
            try {
                this.m1.d();
            } catch (Throwable th) {
                p("decider", th);
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z14 = this.s || jCurrentTimeMillis - this.v0 < 800 || jCurrentTimeMillis - this.u0 < 350;
        synchronized (this.C1) {
            zA = this.C1.a(System.nanoTime() / 1000000, z14);
        }
        if (zA) {
            V0();
        }
        boolean z15 = this.o || SystemClock.elapsedRealtime() < O63.b || jCurrentTimeMillis < this.w0 || t0();
        EnumC4483gd1 enumC4483gd1 = this.V0;
        if (this.Z0 != null && enumC4483gd1 != EnumC4483gd1.OFF && !this.a1) {
            if (this.d1) {
                this.d1 = false;
                boolean zQ0 = q0();
                if (zQ0 != this.b1) {
                    this.b1 = zQ0;
                    N0("BARGE output own_speaker=" + zQ0);
                }
            }
            int i6 = this.g1 - 1;
            this.g1 = i6;
            if (i6 <= 0) {
                this.g1 = 5;
                try {
                    nu1 = Integer.valueOf(this.E0.getStreamVolume(3));
                } catch (Throwable th2) {
                    nu1 = new NU1(th2);
                }
                boolean z16 = nu1 instanceof NU1;
                Object obj = nu1;
                if (z16) {
                    obj = -1;
                }
                int iIntValue = ((Number) obj).intValue();
                if (iIntValue >= 0) {
                    int i7 = this.f1;
                    this.f1 = iIntValue;
                    if (i7 < 0) {
                        this.c1.incrementAndGet();
                    } else if (iIntValue != i7) {
                        N0("BARGE output music_volume=" + i7 + "->" + iIntValue);
                        int i8 = iIntValue > i7 ? 1 : -1;
                        while (i7 != iIntValue) {
                            i7 += i8;
                            List list = AbstractC5019id1.a;
                            R(AbstractC5019id1.c(i7, this.n, this.b1));
                        }
                    }
                }
            }
            int andSet = this.c1.getAndSet(0);
            for (int i9 = 0; i9 < andSet; i9++) {
                List list2 = AbstractC5019id1.a;
                R(AbstractC5019id1.c(this.f1, this.n, this.b1));
            }
        }
        boolean z17 = (z15 || this.Z0 == null || enumC4483gd1 == EnumC4483gd1.OFF || this.a1 || !this.b1) ? false : true;
        if (z17) {
            enumC4483gd1.getClass();
            if (enumC4483gd1 == EnumC4483gd1.ON || enumC4483gd1 == EnumC4483gd1.ON_AEC3) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        boolean z18 = this.k1.g;
        enumC4483gd1.getClass();
        EnumC4483gd1 enumC4483gd2 = EnumC4483gd1.ON_AEC3;
        if (z18 != (enumC4483gd1 == enumC4483gd2)) {
            this.k1.g = enumC4483gd1 == enumC4483gd2;
            this.q3 = true;
            C6183mz1 c6183mz2 = this.J1;
            c6183mz2.l = -2305843009213693952L;
            c6183mz2.m = -2305843009213693952L;
        }
        if (this.a1) {
            str = "broken";
        } else if (z15) {
            str = "mic";
        } else {
            str = !this.b1 ? "route" : "setting";
        }
        if (!z && this.f4 == 2) {
            t(50L, -1, str);
        }
        if (!z && this.M2 && this.f4 == 3 && !this.O3) {
            U(str, "");
        }
        boolean z19 = this.s || jCurrentTimeMillis - this.v0 < 800 || jCurrentTimeMillis - this.u0 < 350;
        AudioTrack audioTrack = this.N0;
        long jE0 = audioTrack != null ? e0(audioTrack) : -1L;
        long j13 = this.o1;
        if (jE0 != j13) {
            if (j13 < 0 || jE0 <= j13) {
                j2 = jCurrentTimeMillis;
            } else {
                j2 = jCurrentTimeMillis;
                this.p1 = j2;
            }
            this.o1 = jE0;
        } else {
            j2 = jCurrentTimeMillis;
        }
        boolean z20 = !this.K3 && (this.s || j2 - this.p1 < 150);
        if (i2 < 2) {
            fH = 0.0f;
        } else {
            int i10 = i + i2;
            double d = 0.0d;
            int i11 = i;
            int i12 = 0;
            while (true) {
                int i13 = i11 + 1;
                if (i13 >= i10) {
                    break;
                }
                int i14 = (bArr[i13] << 8) | (bArr[i11] & 255);
                d += (double) (i14 * i14);
                i12++;
                i11 += 2;
            }
            if (i12 == 0) {
                fH = 0.0f;
            } else {
                fH = AbstractC9316yf3.h((float) (Math.sqrt(d / ((double) i12)) / 32768.0d), 0.0f, 1.0f);
            }
        }
        boolean z21 = fH >= 0.03f;
        float fLog10 = fH <= 1.0E-6f ? -120.0f : (float) (Math.log10(fH) * 20.0d);
        float[] fArr = this.E1;
        int i15 = this.F1;
        fArr[i15] = fLog10;
        this.F1 = (i15 + 1) % fArr.length;
        if (this.f4 == 2) {
            long jNanoTime = System.nanoTime() - this.M3;
            List list3 = AbstractC5019id1.a;
            if (jNanoTime >= ((long) AbstractC5019id1.a(this.Z0)) * 1000000 && fLog10 > this.n2) {
                this.n2 = fLog10;
            }
        }
        int i16 = this.k1.a.s;
        if (i16 != this.q2) {
            this.q2 = i16;
            if (z20) {
                C6302nQ1 c6302nQ1 = this.n1;
                long jNanoTime2 = (System.nanoTime() / 1000000) + 1500;
                if (jNanoTime2 > c6302nQ1.e) {
                    c6302nQ1.e = jNanoTime2;
                }
            }
        }
        if (z && z19 && this.f4 != 3) {
            C0379Dq0 c0379Dq1 = this.j3;
            c0379Dq1.getClass();
            int i17 = i2 - (i2 & 1);
            if (i17 <= 0) {
                j3 = j;
            } else {
                j3 = j;
                c0379Dq1.b.h(new C0275Cq0(AbstractC0450Ei.r(bArr, i, i17 + i), j3));
            }
        } else {
            j3 = j;
        }
        if (z17) {
            boolean z22 = z19 || this.f4 != 1;
            if (z22) {
                C3197bp c3197bp = this.A0;
                if (c3197bp == null || c3197bp.a == null || c3197bp.b) {
                    c3197bp = null;
                }
                if (c3197bp != null) {
                    if (this.p3) {
                        f = fLog10;
                    } else {
                        c3197bp.g = 0;
                        try {
                            C0109Ba2 c0109Ba3 = c3197bp.a;
                            if (c0109Ba3 != null) {
                                f = fLog10;
                                try {
                                    Arrays.fill(c0109Ba3.b, 0.0f);
                                    Arrays.fill(c0109Ba3.c, 0.0f);
                                } catch (Throwable unused) {
                                }
                            } else {
                                f = fLog10;
                            }
                        } catch (Throwable unused2) {
                        }
                        C4140fL1 c4140fL1 = this.i3;
                        c4140fL1.e = 0;
                        c4140fL1.f = 0;
                        this.p3 = true;
                    }
                    C0109Ba2 c0109Ba4 = c3197bp.a;
                    if (c0109Ba4 != null && !c3197bp.b) {
                        int i18 = i + i2;
                        int i19 = i;
                        int i20 = 0;
                        while (true) {
                            int i21 = i19 + 1;
                            if (i21 >= i18) {
                                break;
                            }
                            int i22 = i18;
                            float[] fArr2 = c3197bp.f;
                            z2 = z19;
                            int i23 = c3197bp.g;
                            z3 = z;
                            int i24 = i23 + 1;
                            c3197bp.g = i24;
                            fArr2[i23] = ((bArr[i19] & 255) | (bArr[i21] << 8)) / 32768.0f;
                            i19 += 2;
                            int i25 = i20 + 1;
                            if (i24 == 512) {
                                c3197bp.g = 0;
                                try {
                                    float fA2 = c0109Ba4.a(fArr2, 0);
                                    C4140fL1 c4140fL2 = this.i3;
                                    long j14 = (((long) (i20 - 511)) * 62500) + j3;
                                    int i26 = c4140fL2.f;
                                    c0109Ba2 = c0109Ba4;
                                    c4140fL2.c[i26] = j14;
                                    c4140fL2.d[i26] = fA2;
                                    int i27 = c4140fL2.a;
                                    c4140fL2.f = (i26 + 1) % i27;
                                    int i28 = c4140fL2.e;
                                    if (i28 < i27) {
                                        c4140fL2.e = i28 + 1;
                                    }
                                } catch (Throwable unused3) {
                                    c3197bp.b = true;
                                }
                            } else {
                                c0109Ba2 = c0109Ba4;
                            }
                            i20 = i25;
                            i18 = i22;
                            c0109Ba4 = c0109Ba2;
                            z19 = z2;
                            z = z3;
                        }
                    }
                } else {
                    f = fLog10;
                }
                z2 = z19;
                z3 = z;
            } else {
                f = fLog10;
                z2 = z19;
                z3 = z;
                this.p3 = false;
            }
            this.j1.a.o = z22;
            this.k1.i = z22;
            try {
                boolean z23 = z22;
                List listF = this.k1.f(j, bArr, i, i2);
                if (listF.isEmpty()) {
                    z6 = false;
                } else {
                    C7814t40 c7814t40 = this.k1;
                    C7814t40 c7814t41 = c7814t40 instanceof InterfaceC8924xC0 ? c7814t40 : null;
                    boolean zC = c7814t40.c();
                    if (zC != this.K1) {
                        this.K1 = zC;
                        AbstractC0450Ei.w(this.G1, Float.NaN);
                        C6183mz1 c6183mz3 = this.J1;
                        c6183mz3.l = -2305843009213693952L;
                        c6183mz3.m = -2305843009213693952L;
                    }
                    this.G1[this.I1] = c7814t41 != null ? c7814t41.e() : Float.NaN;
                    this.H1[this.I1] = c7814t41 != null ? c7814t41.d() : Float.NaN;
                    int i29 = 15;
                    this.I1 = (this.I1 + 1) % 15;
                    long jNanoTime3 = System.nanoTime() / 1000000;
                    synchronized (this.r1) {
                        j5 = jNanoTime3;
                        z7 = j2 < this.r1.c;
                    }
                    if (z7 && z20 && this.k1.c()) {
                        long j15 = ((C1721Qo) listF.get(listF.size() - 1)).a;
                        synchronized (this.r1) {
                            j12 = this.r1.d;
                        }
                        long j16 = j2 - j12;
                        try {
                            fE = C4337g5.e(this.j1.a, j15 - (AbstractC9316yf3.j(j16, 0L, 400L) * 1000000), j15);
                        } catch (Throwable unused4) {
                            fE = Float.NaN;
                        }
                        synchronized (this.r1) {
                            C2553Yo c2553Yo = this.r1;
                            if (c2553Yo.f && j2 < c2553Yo.c && j2 - c2553Yo.d >= 700 && !Float.isNaN(fE) && fE >= 30.0f) {
                                c2553Yo.c = j2;
                                c2553Yo.g++;
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                        }
                        if (z13) {
                            StringBuilder sbL = AbstractC0094Ax.l("BARGE grace ended after_ms=", j16, " removed_db=", String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(fE)}, 1)));
                            sbL.append(" - her reference is in place");
                            N0(sbL.toString());
                            z8 = false;
                        } else {
                            z8 = z7;
                        }
                    } else {
                        z8 = z7;
                    }
                    if (this.k1.c()) {
                        this.j1.h.clear();
                        j6 = j2;
                        j7 = j5;
                    } else {
                        C5139j5 c5139j5 = this.j1;
                        C4140fL1 c4140fL3 = this.i3;
                        if (c5139j5.b()) {
                            try {
                                for (C1721Qo c1721Qo2 : c5139j5.h) {
                                    if (z23) {
                                        c5139j5.e.b(c1721Qo2);
                                    }
                                    int iA2 = c5139j5.f.a(c1721Qo2.a / 1000000, c1721Qo2.d, z20, z21);
                                    if (iA2 == 3) {
                                        c5139j5.e.k++;
                                    }
                                    c5139j5.f.getClass();
                                    C1721Qo c1721QoA2 = (iA2 == 1 || c1721Qo2.e) ? c1721Qo2 : C1721Qo.a(c1721Qo2, 0, 0.0f, true, i29);
                                    if (z8 && z20) {
                                        if (z23) {
                                            c5139j5.e.l++;
                                        }
                                        if (!c1721QoA2.e) {
                                            c1721QoA2 = C1721Qo.a(c1721QoA2, 0, 0.0f, true, i29);
                                        }
                                    }
                                    float fA3 = c4140fL3 != null ? c4140fL3.a(c1721Qo2.a) : -1.0f;
                                    j6 = j2;
                                    j7 = j5;
                                    try {
                                        int iC3 = c5139j5.d.c(c1721QoA2, fA3, j7);
                                        if (iC3 != 1) {
                                            if (z23) {
                                                c5139j5.e.a(iC3);
                                            }
                                            int iC4 = AbstractC0094Ax.C(iC3);
                                            if (c5139j5.g[iC4 != 1 ? iC4 != 2 ? (char) 2 : (char) 1 : (char) 0].a(j7)) {
                                                c5139j5.b.k(Ac3.b(iC3, c1721Qo2, fA3, c5139j5.a.t));
                                            } else {
                                                c5139j5.e.j++;
                                            }
                                        }
                                        j5 = j7;
                                        j2 = j6;
                                        i29 = 15;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            c5139j5.a("judge threw " + th.getClass().getSimpleName());
                                            c5139j5.h.clear();
                                            if (this.k1.g) {
                                                this.l1 = true;
                                                str2 = this.j1.c;
                                                if (str2 == null) {
                                                    str2 = "not running";
                                                }
                                                N0("BARGE canceller fallback why=" + Ac3.l(str2) + " front=band");
                                            }
                                            it = listF.iterator();
                                            z9 = true;
                                            z10 = false;
                                            while (it.hasNext()) {
                                                c1721Qo = (C1721Qo) it.next();
                                                if (c1721Qo.d) {
                                                    z9 = false;
                                                } else {
                                                    z9 = false;
                                                }
                                                fA = this.i3.a(c1721Qo.a);
                                                c1223Lt1 = this.h3;
                                                z20 = z20;
                                                j9 = c1721Qo.a;
                                                if (c1721Qo.b >= c1223Lt1.a) {
                                                    if (c1223Lt1.c != Long.MIN_VALUE) {
                                                        c1223Lt1.c = j9;
                                                    } else {
                                                        c1223Lt1.c = j9;
                                                    }
                                                    c1223Lt1.d = j9;
                                                }
                                                if (z23) {
                                                    this.k3.b(c1721Qo);
                                                }
                                                iA = this.n1.a(c1721Qo.a / 1000000, c1721Qo.d, z20, z21);
                                                if (iA == 3) {
                                                    this.k3.k++;
                                                    if (!this.q1) {
                                                        this.q1 = true;
                                                        int i30 = c1721Qo.b;
                                                        String str3 = String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c1721Qo.c)}, 1));
                                                        if (this.Z2 == Long.MIN_VALUE) {
                                                            strValueOf = "-";
                                                        } else {
                                                            strValueOf = String.valueOf(this.Z2);
                                                        }
                                                        StringBuilder sbK = AbstractC0094Ax.k("BARGE no_ref bands=", i30, " excess=", str3, " ref_lead_ms=");
                                                        sbK.append(strValueOf);
                                                        sbK.append(" - repaired");
                                                        N0(sbK.toString());
                                                        try {
                                                            this.k1.a(j7 * 1000000);
                                                        } catch (Throwable th4) {
                                                            p("detector", th4);
                                                        }
                                                    }
                                                }
                                                this.n1.getClass();
                                                if (iA != 1) {
                                                    c1721QoA = c1721Qo;
                                                } else {
                                                    c1721QoA = c1721Qo;
                                                }
                                                if (!z8) {
                                                }
                                                if (z20) {
                                                    c = 0;
                                                    z11 = false;
                                                } else {
                                                    c = 0;
                                                    z11 = false;
                                                }
                                                if (z11) {
                                                    j7 = j7;
                                                    z8 = z8;
                                                } else {
                                                    j7 = j7;
                                                    z8 = z8;
                                                }
                                                if (this.f4 != 1) {
                                                    this.O1 = System.nanoTime();
                                                }
                                                c6183mz1 = this.J1;
                                                j10 = c1721QoA.a / 1000000;
                                                i4 = c1721QoA.b;
                                                if (!(!c1721QoA.e)) {
                                                    it = it;
                                                    c6183mz1.getClass();
                                                } else if (i4 < c6183mz1.d) {
                                                    it = it;
                                                } else {
                                                    j11 = c6183mz1.m;
                                                    if (j11 != -2305843009213693952L) {
                                                        it = it;
                                                        if (j10 - j11 > c6183mz1.e) {
                                                        }
                                                        c6183mz1.m = j10;
                                                    } else {
                                                        it = it;
                                                    }
                                                    c6183mz1.l = j10;
                                                    c6183mz1.m = j10;
                                                }
                                                try {
                                                    iC = this.m1.c(c1721QoA, fA, j7);
                                                    if (iC != 1) {
                                                        if (z3) {
                                                            f4 = f;
                                                            if (l(iC, c1721Qo, fA, z2, j7)) {
                                                                f = f4;
                                                                z10 = true;
                                                            } else {
                                                                f = f4;
                                                            }
                                                        } else {
                                                            if (z23) {
                                                                this.k3.a(iC);
                                                            }
                                                            iC2 = AbstractC0094Ax.C(iC);
                                                            if (iC2 == 1) {
                                                                c2 = 0;
                                                            } else if (iC2 != 2) {
                                                                c2 = 2;
                                                            } else {
                                                                c2 = 1;
                                                            }
                                                            if (this.l3[c2].a(j7)) {
                                                                String strR = AbstractC3708dj.r(iC);
                                                                float f6 = c1721Qo.c;
                                                                Locale locale = Locale.ROOT;
                                                                String str4 = String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f6)}, 1));
                                                                String str5 = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fA)}, 1));
                                                                StringBuilder sbB = AbstractC2868ab2.b("BARGE shadow would=", strR, " bands=");
                                                                AbstractC0094Ax.s(c1721Qo.b, " excess=", str4, " prob=", sbB);
                                                                sbB.append(str5);
                                                                sbB.append(" ref=");
                                                                sbB.append(c1721Qo.d ? 1 : 0);
                                                                N0(sbB.toString());
                                                            } else {
                                                                this.k3.j++;
                                                            }
                                                        }
                                                    }
                                                    f4 = f;
                                                    f = f4;
                                                } catch (Throwable th5) {
                                                    p("decider", th5);
                                                }
                                            }
                                            boolean z24 = z20;
                                            f2 = f;
                                            if (z9) {
                                                c8810wm1 = this.D1;
                                                j8 = c8810wm1.d;
                                                if (j8 != Long.MIN_VALUE) {
                                                    f3 = c8810wm1.c;
                                                    if (f3 > -120.0f) {
                                                        c8810wm1.c = f3 - ((c8810wm1.b * AbstractC9316yf3.c(j6 - j8, 0L)) / 1000.0f);
                                                    }
                                                }
                                                c8810wm1.d = j6;
                                                if (f2 > c8810wm1.c) {
                                                    c8810wm1.c = f2;
                                                }
                                            }
                                            z6 = z10;
                                            if (z6) {
                                            }
                                            if (z3) {
                                                z5 = z4;
                                            } else {
                                                z5 = z4;
                                            }
                                            if (z3) {
                                                c0379Dq0 = this.j3;
                                                if (this.f4 == 2) {
                                                    j4 = 4000;
                                                } else {
                                                    j4 = 1900;
                                                }
                                                c0275Cq0 = (C0275Cq0) c0379Dq0.b.m();
                                                if (c0275Cq0 != null) {
                                                    c0379Dq0.d(((((((long) c0275Cq0.b.length) / 2) * 1000000000) / ((long) c0379Dq0.a)) + c0275Cq0.a) - (j4 * 1000000));
                                                }
                                            }
                                            return z5;
                                        } catch (Throwable th6) {
                                            c5139j5.h.clear();
                                            throw th6;
                                        }
                                    }
                                }
                                j6 = j2;
                                j7 = j5;
                            } catch (Throwable th7) {
                                th = th7;
                                j6 = j2;
                                j7 = j5;
                            }
                            c5139j5.h.clear();
                        } else {
                            c5139j5.h.clear();
                            j6 = j2;
                            j7 = j5;
                        }
                        if (this.k1.g && !this.l1) {
                            this.l1 = true;
                            str2 = this.j1.c;
                            if (str2 == null) {
                                str2 = "not running";
                            }
                            N0("BARGE canceller fallback why=" + Ac3.l(str2) + " front=band");
                        }
                    }
                    it = listF.iterator();
                    z9 = true;
                    z10 = false;
                    while (it.hasNext()) {
                        c1721Qo = (C1721Qo) it.next();
                        if (c1721Qo.d || c1721Qo.b > 1 || c1721Qo.e) {
                            z9 = false;
                        } else {
                            z9 = z9;
                        }
                        fA = this.i3.a(c1721Qo.a);
                        c1223Lt1 = this.h3;
                        z20 = z20;
                        j9 = c1721Qo.a;
                        if (c1721Qo.b >= c1223Lt1.a) {
                            if (c1223Lt1.c != Long.MIN_VALUE || j9 - c1223Lt1.d > c1223Lt1.b) {
                                c1223Lt1.c = j9;
                            }
                            c1223Lt1.d = j9;
                        }
                        if (z23) {
                            this.k3.b(c1721Qo);
                        }
                        iA = this.n1.a(c1721Qo.a / 1000000, c1721Qo.d, z20, z21);
                        if (iA == 3) {
                            this.k3.k++;
                            if (!this.q1) {
                                this.q1 = true;
                                int i31 = c1721Qo.b;
                                String str6 = String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c1721Qo.c)}, 1));
                                if (this.Z2 == Long.MIN_VALUE) {
                                    strValueOf = "-";
                                } else {
                                    strValueOf = String.valueOf(this.Z2);
                                }
                                StringBuilder sbK2 = AbstractC0094Ax.k("BARGE no_ref bands=", i31, " excess=", str6, " ref_lead_ms=");
                                sbK2.append(strValueOf);
                                sbK2.append(" - repaired");
                                N0(sbK2.toString());
                                this.k1.a(j7 * 1000000);
                            }
                        }
                        this.n1.getClass();
                        if (iA != 1 || c1721Qo.e) {
                            c1721QoA = c1721Qo;
                        } else {
                            c1721QoA = C1721Qo.a(c1721Qo, 0, 0.0f, true, 15);
                        }
                        if (!z8 && z20) {
                            if (z23) {
                                this.k3.l++;
                            }
                            if (!c1721QoA.e) {
                                c1721QoA = C1721Qo.a(c1721QoA, 0, 0.0f, true, 15);
                            }
                        }
                        if (z20 || this.f4 != 1 || c1721QoA.e || !this.k1.i(c1721Qo.a)) {
                            c = 0;
                        } else {
                            if (u0(m0(this.G1))) {
                                c = 0;
                                c1721QoA = C1721Qo.a(c1721QoA, Math.max(c1721QoA.b, 20), Math.max(c1721QoA.c, 30.0f), false, 25);
                            } else {
                                c = 0;
                                z11 = true;
                            }
                            if (z11 || !z3) {
                                j7 = j7;
                                z8 = z8;
                            } else {
                                C3844eE1 c3844eE1 = this.z1;
                                long j17 = c1721Qo.a / 1000000;
                                int i32 = c3844eE1.g;
                                long[] jArr = c3844eE1.e;
                                jArr[i32] = j17;
                                float[] fArr3 = c3844eE1.f;
                                fArr3[i32] = fA;
                                int i33 = 1;
                                int i34 = 32;
                                c3844eE1.g = (i32 + 1) % 32;
                                int i35 = c3844eE1.h;
                                if (i35 < 32) {
                                    c3844eE1.h = i35 + 1;
                                }
                                int i36 = c3844eE1.h;
                                long j18 = j7;
                                if (1 <= i36) {
                                    int i37 = 0;
                                    z12 = false;
                                    f5 = -1.0f;
                                    while (true) {
                                        int i38 = ((c3844eE1.g - i33) + i34) % i34;
                                        z8 = z8;
                                        if (jArr[i38] <= j17 - c3844eE1.a) {
                                            break;
                                        }
                                        i37++;
                                        float f7 = fArr3[i38];
                                        if (f7 >= 0.0f) {
                                            if (f7 > f5) {
                                                f5 = f7;
                                            }
                                            z12 = true;
                                        }
                                        if (i33 == i36) {
                                            break;
                                        }
                                        i33++;
                                        z8 = z8;
                                        i34 = 32;
                                    }
                                    i5 = i37;
                                } else {
                                    z8 = z8;
                                    i5 = 0;
                                    z12 = false;
                                    f5 = -1.0f;
                                }
                                if (i5 < c3844eE1.b || ((z12 && f5 < c3844eE1.c) || j17 - c3844eE1.i < c3844eE1.d)) {
                                    j7 = j18;
                                } else {
                                    c3844eE1.i = j17;
                                    c3844eE1.h = 0;
                                    j7 = j18;
                                    v0("vote", m0(this.G1), f0(), j7);
                                }
                            }
                            if (this.f4 != 1 && this.K3 && fA >= 0.6f) {
                                this.O1 = System.nanoTime();
                            }
                            c6183mz1 = this.J1;
                            j10 = c1721QoA.a / 1000000;
                            i4 = c1721QoA.b;
                            if (!(!c1721QoA.e)) {
                                it = it;
                                c6183mz1.getClass();
                            } else if (i4 < c6183mz1.d) {
                                it = it;
                            } else {
                                j11 = c6183mz1.m;
                                if (j11 != -2305843009213693952L) {
                                    it = it;
                                    if (j10 - j11 > c6183mz1.e) {
                                    }
                                    c6183mz1.m = j10;
                                } else {
                                    it = it;
                                }
                                c6183mz1.l = j10;
                                c6183mz1.m = j10;
                            }
                            iC = this.m1.c(c1721QoA, fA, j7);
                            if (iC != 1) {
                                if (z3) {
                                    if (z23) {
                                        this.k3.a(iC);
                                    }
                                    iC2 = AbstractC0094Ax.C(iC);
                                    if (iC2 == 1) {
                                        c2 = 0;
                                    } else if (iC2 != 2) {
                                        c2 = 2;
                                    } else {
                                        c2 = 1;
                                    }
                                    if (this.l3[c2].a(j7)) {
                                        String strR2 = AbstractC3708dj.r(iC);
                                        float f8 = c1721Qo.c;
                                        Locale locale2 = Locale.ROOT;
                                        String str7 = String.format(locale2, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f8)}, 1));
                                        String str8 = String.format(locale2, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fA)}, 1));
                                        StringBuilder sbB2 = AbstractC2868ab2.b("BARGE shadow would=", strR2, " bands=");
                                        AbstractC0094Ax.s(c1721Qo.b, " excess=", str7, " prob=", sbB2);
                                        sbB2.append(str8);
                                        sbB2.append(" ref=");
                                        sbB2.append(c1721Qo.d ? 1 : 0);
                                        N0(sbB2.toString());
                                    } else {
                                        this.k3.j++;
                                    }
                                } else {
                                    f4 = f;
                                    if (l(iC, c1721Qo, fA, z2, j7)) {
                                        f = f4;
                                        z10 = true;
                                    } else {
                                        f = f4;
                                    }
                                }
                            }
                            f4 = f;
                            f = f4;
                        }
                        z11 = false;
                        if (z11) {
                            j7 = j7;
                            z8 = z8;
                        } else {
                            j7 = j7;
                            z8 = z8;
                        }
                        if (this.f4 != 1) {
                            this.O1 = System.nanoTime();
                        }
                        c6183mz1 = this.J1;
                        j10 = c1721QoA.a / 1000000;
                        i4 = c1721QoA.b;
                        if (!(!c1721QoA.e)) {
                            it = it;
                            c6183mz1.getClass();
                        } else if (i4 < c6183mz1.d) {
                            it = it;
                        } else {
                            j11 = c6183mz1.m;
                            if (j11 != -2305843009213693952L) {
                                it = it;
                                if (j10 - j11 > c6183mz1.e) {
                                }
                                c6183mz1.m = j10;
                            } else {
                                it = it;
                            }
                            c6183mz1.l = j10;
                            c6183mz1.m = j10;
                        }
                        iC = this.m1.c(c1721QoA, fA, j7);
                        if (iC != 1) {
                            if (z3) {
                                if (z23) {
                                    this.k3.a(iC);
                                }
                                iC2 = AbstractC0094Ax.C(iC);
                                if (iC2 == 1) {
                                    c2 = 0;
                                } else if (iC2 != 2) {
                                    c2 = 2;
                                } else {
                                    c2 = 1;
                                }
                                if (this.l3[c2].a(j7)) {
                                    String strR3 = AbstractC3708dj.r(iC);
                                    float f9 = c1721Qo.c;
                                    Locale locale3 = Locale.ROOT;
                                    String str9 = String.format(locale3, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f9)}, 1));
                                    String str10 = String.format(locale3, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fA)}, 1));
                                    StringBuilder sbB3 = AbstractC2868ab2.b("BARGE shadow would=", strR3, " bands=");
                                    AbstractC0094Ax.s(c1721Qo.b, " excess=", str9, " prob=", sbB3);
                                    sbB3.append(str10);
                                    sbB3.append(" ref=");
                                    sbB3.append(c1721Qo.d ? 1 : 0);
                                    N0(sbB3.toString());
                                } else {
                                    this.k3.j++;
                                }
                            } else {
                                f4 = f;
                                if (l(iC, c1721Qo, fA, z2, j7)) {
                                    f = f4;
                                    z10 = true;
                                } else {
                                    f = f4;
                                }
                            }
                        }
                        f4 = f;
                        f = f4;
                    }
                    boolean z25 = z20;
                    f2 = f;
                    if (z9 && z25) {
                        c8810wm1 = this.D1;
                        j8 = c8810wm1.d;
                        if (j8 != Long.MIN_VALUE) {
                            f3 = c8810wm1.c;
                            if (f3 > -120.0f) {
                                c8810wm1.c = f3 - ((c8810wm1.b * AbstractC9316yf3.c(j6 - j8, 0L)) / 1000.0f);
                            }
                        }
                        c8810wm1.d = j6;
                        if (f2 > c8810wm1.c) {
                            c8810wm1.c = f2;
                        }
                    }
                    z6 = z10;
                }
            } catch (Throwable th8) {
                p("detector", th8);
            }
            z4 = z6;
            if (z3 || this.f4 != 2) {
                z5 = z4;
            } else {
                long jNanoTime4 = System.nanoTime() / 1000000;
                try {
                    C2345Wo c2345Wo = this.m1;
                    int iC5 = AbstractC0094Ax.C(c2345Wo.A);
                    if (iC5 == 1) {
                        long j19 = jNanoTime4 - c2345Wo.n;
                        C2449Xo c2449Xo = c2345Wo.a;
                        int iB = j19 >= (c2449Xo.v - c2449Xo.w) - c2345Wo.z ? c2345Wo.b(jNanoTime4) : 1;
                        i3 = iB;
                        if (i3 == 1 && l(i3, null, -1.0f, z2, jNanoTime4)) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                    } else if (iC5 == 2 && jNanoTime4 - c2345Wo.x >= c2345Wo.a.C) {
                        c2345Wo.g();
                    }
                    i3 = iB;
                } catch (Throwable th9) {
                    p("decider", th9);
                    i3 = 1;
                }
                if (i3 == 1) {
                    z5 = z4;
                } else {
                    z5 = z4;
                }
            }
            if (z3) {
                c0379Dq0 = this.j3;
                if (this.f4 == 2) {
                    j4 = 4000;
                } else {
                    j4 = 1900;
                }
                c0275Cq0 = (C0275Cq0) c0379Dq0.b.m();
                if (c0275Cq0 != null) {
                    c0379Dq0.d(((((((long) c0275Cq0.b.length) / 2) * 1000000000) / ((long) c0379Dq0.a)) + c0275Cq0.a) - (j4 * 1000000));
                }
            }
            return z5;
        }
        z2 = z19;
        z3 = z;
        if (z3) {
            z5 = z4;
        } else {
            z5 = z4;
        }
        if (z3) {
            c0379Dq0 = this.j3;
            if (this.f4 == 2) {
                j4 = 4000;
            } else {
                j4 = 1900;
            }
            c0275Cq0 = (C0275Cq0) c0379Dq0.b.m();
            if (c0275Cq0 != null) {
                c0379Dq0.d(((((((long) c0275Cq0.b.length) / 2) * 1000000000) / ((long) c0379Dq0.a)) + c0275Cq0.a) - (j4 * 1000000));
            }
        }
        return z5;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x00eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final AudioRecord s0(int i) {
        AudioRecord audioRecord;
        AudioRecord audioRecordBuild;
        int i2;
        int i3;
        AudioRecord audioRecord2 = null;
        if (!this.Y0) {
            O(null);
        }
        int i4 = 3;
        if (this.X0) {
            ArrayList arrayList = new ArrayList();
            Iterator it = AbstractC5019id1.a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    audioRecordBuild = null;
                    break;
                }
                EnumC4751hd1 enumC4751hd1 = (EnumC4751hd1) it.next();
                try {
                    AudioRecord.Builder builder = new AudioRecord.Builder();
                    int iOrdinal = enumC4751hd1.ordinal();
                    try {
                        try {
                            if (iOrdinal != 0) {
                                if (iOrdinal != 1) {
                                    throw new C6288nN();
                                }
                                i2 = 6;
                                audioRecordBuild = null;
                                String str = enumC4751hd1.O;
                                if (audioRecordBuild != null) {
                                    try {
                                        audioRecordBuild.release();
                                    } catch (Throwable unused) {
                                    }
                                }
                                arrayList.add(enumC4751hd1.O);
                                i4 = 3;
                            } else {
                                i2 = 1;
                            }
                            if (audioRecordBuild.getState() == 1) {
                                audioRecordBuild.startRecording();
                                if (audioRecordBuild.getRecordingState() == i4) {
                                    this.Z0 = enumC4751hd1.O;
                                    N0("BARGE mic source=" + enumC4751hd1.O + " privacy_sensitive=" + (i3 >= 30 ? "false" : "default") + " refused=" + (arrayList.isEmpty() ? "-" : AbstractC6552oM.Q(arrayList, ",", null, null, null, 62)));
                                    break;
                                }
                                try {
                                    audioRecordBuild.stop();
                                } catch (Throwable unused2) {
                                }
                                try {
                                    audioRecordBuild.release();
                                } catch (Throwable unused3) {
                                }
                                arrayList.add(enumC4751hd1.O);
                            } else {
                                try {
                                    audioRecordBuild.release();
                                } catch (Throwable unused4) {
                                }
                                arrayList.add(enumC4751hd1.O);
                            }
                        } catch (Throwable unused5) {
                            String str2 = enumC4751hd1.O;
                            if (audioRecordBuild != null) {
                                audioRecordBuild.release();
                            }
                            arrayList.add(enumC4751hd1.O);
                            i4 = 3;
                        }
                        AudioRecord.Builder bufferSizeInBytes = builder.setAudioSource(i2).setAudioFormat(new AudioFormat.Builder().setSampleRate(this.J0).setChannelMask(16).setEncoding(2).build()).setBufferSizeInBytes(i);
                        i3 = Build.VERSION.SDK_INT;
                        if (i3 >= 30) {
                            bufferSizeInBytes.setPrivacySensitive(false);
                        }
                        audioRecordBuild = bufferSizeInBytes.build();
                    } catch (Throwable unused6) {
                        audioRecordBuild = null;
                    }
                } catch (Throwable unused7) {
                }
            }
            if (audioRecordBuild != null) {
                return audioRecordBuild;
            }
            try {
                AbstractC3806e6.c("BARGE raw mic refused - the ordinary microphone this time, shut while she speaks");
            } catch (Throwable unused8) {
            }
        }
        this.Z0 = null;
        try {
            try {
                audioRecord = new AudioRecord(7, this.J0, 16, 2, i);
                try {
                    if (audioRecord.getState() != 1) {
                        audioRecord.getState();
                        audioRecord.release();
                    } else {
                        audioRecord.startRecording();
                        if (audioRecord.getRecordingState() != 3) {
                            audioRecord.getRecordingState();
                            try {
                                audioRecord.stop();
                            } catch (Throwable unused9) {
                            }
                            audioRecord.release();
                        } else {
                            audioRecord2 = audioRecord;
                        }
                    }
                } catch (Throwable unused10) {
                    if (audioRecord != null) {
                        audioRecord.release();
                    }
                }
            } catch (Throwable unused11) {
                audioRecord = null;
            }
        } catch (Throwable unused12) {
        }
        return audioRecord2;
    }

    public final boolean t(long j, int i, String str) {
        C2020Tk2 c2020Tk2;
        if (!l0(j)) {
            return false;
        }
        try {
            if (this.f4 == 2 && (i < 0 || i == this.L3)) {
                this.f4 = 1;
                this.L3++;
                int i2 = this.L3;
                this.K3 = false;
                long jNanoTime = System.nanoTime();
                try {
                    AudioTrack audioTrack = this.N0;
                    if (audioTrack != null) {
                        audioTrack.play();
                    }
                } catch (Throwable unused) {
                }
                long j2 = (jNanoTime - this.M3) / 1000000;
                this.B3 = jNanoTime;
                long jC = AbstractC9316yf3.c(this.C3 - this.F3, 0L);
                this.J3.unlock();
                if (!this.a1) {
                    try {
                        this.k1.a(jNanoTime);
                    } catch (Throwable th) {
                        p("detector", th);
                    }
                }
                if (this.L3 == i2) {
                    this.E3 = true;
                }
                if (i < 0 && (c2020Tk2 = this.P3) != null) {
                    c2020Tk2.g(null);
                }
                synchronized (this.r1) {
                    C2553Yo c2553Yo = this.r1;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    c2553Yo.c = Math.max(c2553Yo.c, c2553Yo.a + jCurrentTimeMillis);
                    c2553Yo.d = jCurrentTimeMillis;
                    c2553Yo.f = false;
                }
                this.n3 = true;
                if (!str.equals("decider")) {
                    this.q3 = true;
                }
                N0(Ac3.j(j2, (jC * 1000) / ((long) this.O0), str, str.equals("decider") ? this.m1.b : ""));
                o0(str, false);
                return true;
            }
            this.J3.unlock();
            return false;
        } catch (Throwable th2) {
            this.J3.unlock();
            throw th2;
        }
    }

    public final boolean t0() {
        long j = AbstractC1235Lw1.a.get();
        boolean z = false;
        if (j == 0) {
            return false;
        }
        boolean z2 = (this.T3 && System.currentTimeMillis() - this.W3 < 2000) || this.z0.c || this.f4 != 1;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (j > 0 && !z2 && jElapsedRealtime < j + 250) {
            z = true;
        }
        if (z != this.U3) {
            this.U3 = z;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z && jCurrentTimeMillis - this.V3 > 10000) {
                this.V3 = jCurrentTimeMillis;
                try {
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c("MIC held for a game sound (dice, pieces) - not sent, not a barge-in; playing=" + this.s);
                } catch (Throwable unused) {
                }
            }
        }
        return z;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:34:0x00bc A[Catch: all -> 0x0089, TryCatch #0 {all -> 0x0089, blocks: (B:10:0x0035, B:16:0x0059, B:20:0x008c, B:22:0x0092, B:26:0x00a2, B:42:0x00d6, B:29:0x00ab, B:34:0x00bc, B:32:0x00b4, B:35:0x00bf, B:38:0x00c9), top: B:46:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c7  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final EnumC2929ap u(int i, String str, byte[] bArr) {
        EnumC2929ap enumC2929ap = EnumC2929ap.UNSURE;
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int length = bArr.length / 2;
            float[] fArr = new float[length];
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = i2 * 2;
                fArr[i2] = ((short) ((bArr[i3 + 1] << 8) | (bArr[i3] & 255))) / 32768.0f;
            }
            try {
                float[] fArr2 = (float[]) C2912ak2.d.k(this.a).c(fArr).O;
                long length2 = (((long) fArr2.length) * 1000) / 16000;
                if (!(length2 >= 800)) {
                    N0("BARGE speaker verdict=skip why=short speech_ms=" + length2 + " clip_ms=" + (((long) bArr.length) / 32) + " skipped_ms=" + i + " from=" + str);
                    return EnumC2929ap.SKIP;
                }
                C7898tN2 c7898tN2B = C9238yN2.B(fArr2, true);
                int i4 = c7898tN2B.h;
                String strR = AbstractC7055qD2.r(i4);
                int iHashCode = strR.hashCode();
                EnumC2929ap enumC2929ap2 = EnumC2929ap.OTHER;
                float f = c7898tN2B.c;
                switch (iHashCode) {
                    case -1786897874:
                        if (!strR.equals("UNSURE") || Float.isNaN(f) || f >= 0.4f) {
                            enumC2929ap2 = enumC2929ap;
                        }
                        break;
                    case -1133340517:
                        if (strR.equals("IDENTIFIED")) {
                            enumC2929ap2 = EnumC2929ap.KNOWN;
                        } else {
                            enumC2929ap2 = enumC2929ap;
                        }
                        break;
                    case 2213685:
                        if (strR.equals("HELD")) {
                            enumC2929ap2 = EnumC2929ap.KNOWN;
                        } else {
                            enumC2929ap2 = enumC2929ap;
                        }
                        break;
                    case 645093329:
                        if (!strR.equals("NOT_ENROLLED")) {
                            enumC2929ap2 = enumC2929ap;
                        }
                        break;
                    default:
                        enumC2929ap2 = enumC2929ap;
                        break;
                }
                String str2 = enumC2929ap2.O;
                String strR2 = AbstractC7055qD2.r(i4);
                Locale locale = Locale.ROOT;
                N0("BARGE speaker verdict=" + str2 + " conf=" + strR2.toLowerCase(locale) + " score=" + String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1)) + " speech_ms=" + length2 + " ms=" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " skipped_ms=" + i + " from=" + str);
                return enumC2929ap2;
            } catch (Throwable th) {
                th = th;
                N0("BARGE speaker verdict=unsure why=".concat(th.getClass().getSimpleName()));
                return enumC2929ap;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean u0(float f) {
        return !(AbstractC3999ep.a() ^ true) || !this.k1.c() || Float.isNaN(f) || f >= -40.0f;
    }

    public final void v() {
        C2020Tk2 c2020Tk2 = this.P3;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        this.P3 = null;
        boolean zK0 = k0();
        try {
            if (this.f4 != 1) {
                this.L3++;
            }
            this.f4 = 1;
            this.M2 = false;
            this.K3 = false;
            this.s2 = null;
            this.r2 = null;
            this.t2.c = -2305843009213693952L;
            this.u2 = false;
            this.C2 = 0L;
            if (zK0) {
                this.J3.unlock();
            }
            T("teardown");
            this.q3 = true;
            this.n3 = true;
            C6831pO2 c6831pO2 = this.e1;
            if (c6831pO2 == null) {
                return;
            }
            this.e1 = null;
            try {
                this.E0.unregisterAudioDeviceCallback(c6831pO2);
            } catch (Throwable unused) {
            }
        } catch (Throwable th) {
            if (zK0) {
                this.J3.unlock();
            }
            throw th;
        }
    }

    public final void v0(String str, float f, float f2, long j) {
        if (j - this.y1 < 2500) {
            return;
        }
        this.y1 = j;
        this.x1++;
        String str2 = Float.isNaN(f) ? "-" : String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        String str3 = Float.isNaN(f2) ? "-" : String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f2)}, 1));
        String strJ = this.k1.j();
        String str4 = String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(-40.0f)}, 1));
        StringBuilder sbN = AbstractC0094Ax.n("BARGE pitch refused why=canceller_silent at=", str, " est_db=", str2, " her_db=");
        AbstractC0707Gu0.p(sbN, str3, strJ, " floor_db=", str4);
        sbN.append(" - she plays on");
        N0(sbN.toString());
    }

    public final void w(AudioRecord audioRecord) {
        Object nu1;
        int audioSessionId;
        this.F0 = audioRecord;
        AbstractC1028Jw1.c(audioRecord, "voice");
        if (this.Z0 == null && (audioSessionId = audioRecord.getAudioSessionId()) != 0) {
            try {
                AutomaticGainControl automaticGainControl = null;
                if (AcousticEchoCanceler.isAvailable()) {
                    AcousticEchoCanceler acousticEchoCancelerCreate = AcousticEchoCanceler.create(audioSessionId);
                    if (acousticEchoCancelerCreate != null) {
                        acousticEchoCancelerCreate.setEnabled(true);
                    } else {
                        acousticEchoCancelerCreate = null;
                    }
                    this.K0 = acousticEchoCancelerCreate;
                }
                if (NoiseSuppressor.isAvailable()) {
                    NoiseSuppressor noiseSuppressorCreate = NoiseSuppressor.create(audioSessionId);
                    if (noiseSuppressorCreate != null) {
                        noiseSuppressorCreate.setEnabled(true);
                    } else {
                        noiseSuppressorCreate = null;
                    }
                    this.L0 = noiseSuppressorCreate;
                }
                if (AutomaticGainControl.isAvailable()) {
                    AutomaticGainControl automaticGainControlCreate = AutomaticGainControl.create(audioSessionId);
                    if (automaticGainControlCreate != null) {
                        automaticGainControlCreate.setEnabled(true);
                        automaticGainControl = automaticGainControlCreate;
                    }
                    this.M0 = automaticGainControl;
                }
            } catch (Exception unused) {
            }
        }
        Q0();
        C4421gO2 c4421gO2 = new C4421gO2(this, 0);
        try {
            audioRecord.addOnRoutingChangedListener(c4421gO2, new Handler(Looper.getMainLooper()));
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (true ^ (nu1 instanceof NU1)) {
            this.i0 = c4421gO2;
            this.j0 = audioRecord;
        }
        if (this.m0) {
            F0();
        }
    }

    public final void w0() {
        C4889i80 c4889i80;
        AudioTrack audioTrack = this.N0;
        if (audioTrack == null || (c4889i80 = this.U0) == null || this.o || this.s || this.Q0.get() > 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.x0 < 4000) {
            return;
        }
        long jC0 = c0();
        if (jC0 > 0) {
            long j = jCurrentTimeMillis - jC0;
            if (0 <= j && j < 1500) {
                return;
            }
        }
        this.x0 = jCurrentTimeMillis;
        int i = this.Z.get();
        AbstractC5030if3.f(this.k, c4889i80, 0, new C8170uO2(this, i, audioTrack, null), 2).U(new C8438vO2(this, i, 0));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:75:0x0137  */
    /* JADX WARN: Code duplicated, block: B:76:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0140  */
    /* JADX WARN: Code duplicated, block: B:78:0x0148 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x014a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0152 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0154  */
    /* JADX WARN: Code duplicated, block: B:82:0x015c  */
    /* JADX WARN: Code duplicated, block: B:87:0x0176  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v51, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v0, types: [NU1] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /*  JADX ERROR: JadxRuntimeException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r9v5 java.lang.Object, still in use, count: 2, list:
          (r9v5 java.lang.Object) from 0x0133: PHI (r9 I:??) = (r9v2 java.lang.Object), (r9v5 java.lang.Object) binds: [B:72:0x0132, B:135:0x0133] A[DONT_GENERATE, DONT_INLINE]
          (r9v5 java.lang.Object) from 0x0121: CHECK_CAST (xt) (r9v5 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.processIfRequested(IfRegionVisitor.java:36)
        	at jadx.core.dex.visitors.regions.LoopRegionVisitor.visit(LoopRegionVisitor.java:56)
        */
    public final defpackage.C8836wt x(java.lang.String r20) {
        /*
            Method dump skipped, instruction units count: 544
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AO2.x(java.lang.String):wt");
    }

    public final void x0(String str, float f) {
        String str2;
        boolean z = !Float.isNaN(f) && f < -20.0f;
        synchronized (this.s1) {
            try {
                A70 a70 = this.G2;
                boolean z2 = a70.b > 0;
                a70.b = 0;
                boolean z3 = z && !a70.c;
                if (z3) {
                    a70.c = true;
                }
                if (!z2 && !z3) {
                    str2 = null;
                } else if (z2 && z3) {
                    str2 = "carry+flagged";
                } else {
                    str2 = z3 ? "flagged" : "carry";
                }
                if (str2 != null) {
                    if (AbstractC5868ln2.x(str2, "carry", false)) {
                        C4708hT1 c4708hT1 = this.s1;
                        if (AbstractC2894ag3.b(c4708hT1.n, "carried")) {
                            c4708hT1.n = null;
                        }
                    }
                    if (AbstractC5868ln2.x(str2, "flagged", false)) {
                        C4708hT1 c4708hT2 = this.s1;
                        if (AbstractC2894ag3.b(c4708hT2.n, "flagged")) {
                            c4708hT2.n = null;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (str2 != null) {
            String str3 = Float.isNaN(f) ? "-" : String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
            StringBuilder sbN = AbstractC0094Ax.n("BARGE carry dropped why=", str, " what=", str2, " est_db=");
            sbN.append(str3);
            sbN.append(" - the pause was him");
            N0(sbN.toString());
        }
    }

    public final void y(int i, String str, boolean z, boolean z2) {
        String str2;
        Object nu1;
        synchronized (this.a0) {
            if (this.v && !G0(i)) {
                C9104xt c9104xt = this.w;
                int i2 = 0;
                this.v = false;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = this.m0 ? jCurrentTimeMillis - this.n0 : -1L;
                this.x.a();
                this.E++;
                if (z2) {
                    this.D = true;
                }
                j0("bt_voice " + str, false);
                this.u.a();
                C0078At c0078At = this.M;
                c0078At.b = 0L;
                c0078At.c = false;
                this.R = 0L;
                this.N = false;
                if (this.N0 != null) {
                    y0(i);
                }
                if (z && c9104xt != null) {
                    Context context = this.a;
                    String str3 = c9104xt.b;
                    try {
                        List list = AbstractC0286Ct.a;
                        try {
                            nu1 = AbstractC0286Ct.b(jCurrentTimeMillis, context.getApplicationContext().getSharedPreferences("maya_bt_voice", 0).getString("failed_devices", null));
                        } catch (Throwable th) {
                            nu1 = new NU1(th);
                        }
                        R50 r50 = R50.O;
                        boolean z3 = nu1 instanceof NU1;
                        Object obj = nu1;
                        if (z3) {
                            obj = r50;
                        }
                        context.getApplicationContext().getSharedPreferences("maya_bt_voice", 0).edit().putString("failed_devices", AbstractC6552oM.Q(AbstractC0286Ct.c(jCurrentTimeMillis, str3, (Map) obj).entrySet(), ",", null, null, C9616zn.a0, 30)).apply();
                    } catch (Throwable unused) {
                    }
                }
                D();
                this.g0 = true;
                C(this);
                try {
                    File file = AbstractC3806e6.a;
                    if (z && c9104xt != null) {
                        i2 = 1;
                    }
                    boolean z4 = this.D;
                    if (c9104xt == null || (str2 = c9104xt.b) == null) {
                        str2 = "-";
                    }
                    AbstractC3806e6.c("AUDIO bt_voice fallback to=media why=" + str + " remembered=" + i2 + " gave_up=" + (z4 ? 1 : 0) + " dev=" + str2 + " held_ms=" + j + " n=" + this.E);
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void y0(int i) {
        Object nu1;
        boolean z;
        if (G0(i)) {
            return;
        }
        AudioTrack audioTrack = this.N0;
        C1563Pa1 c1563Pa1 = this.T0;
        if (c1563Pa1 != null) {
            EnvironmentalReverb environmentalReverb = (EnvironmentalReverb) c1563Pa1.P;
            try {
                environmentalReverb.setEnabled(false);
            } catch (Throwable unused) {
            }
            try {
                environmentalReverb.release();
            } catch (Throwable unused2) {
            }
        }
        this.T0 = null;
        R0();
        if (audioTrack != null) {
            try {
                audioTrack.pause();
            } catch (Throwable unused3) {
            }
        }
        try {
            nu1 = H();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        AudioTrack audioTrack2 = (AudioTrack) (nu1 instanceof NU1 ? null : nu1);
        synchronized (this.a0) {
            if (G0(i) || this.N0 != audioTrack) {
                z = false;
            } else {
                this.N0 = audioTrack2;
                z = true;
            }
        }
        if (!z) {
            if (audioTrack2 != null) {
                try {
                    audioTrack2.release();
                } catch (Throwable unused4) {
                }
            }
            try {
                AbstractC3806e6.c("AUDIO track rebuild dropped - playback stopped meanwhile");
                return;
            } catch (Throwable unused5) {
                return;
            }
        }
        if (audioTrack != null) {
            try {
                audioTrack.release();
            } catch (Throwable unused6) {
            }
        }
        if (audioTrack2 == null) {
            OU1.a(nu1);
            return;
        }
        S0(audioTrack2);
        this.g0 = true;
        this.A3 = true;
        if (this.r0 != 0) {
            this.r0 = 0;
            i("track rebuilt");
        }
        this.e2 = -1L;
        this.d2 = true;
        if (this.X0 && !this.a1 && !this.K3) {
            try {
                this.k1.b(System.nanoTime());
            } catch (Throwable th2) {
                p("detector", th2);
            }
        }
        if (this.c != null) {
            this.T0 = AbstractC5030if3.d(audioTrack2.getAudioSessionId());
        }
    }

    /* JADX WARN: Code duplicated, block: B:153:0x01da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x01dc A[Catch: all -> 0x0163, TRY_ENTER, TRY_LEAVE, TryCatch #2 {, blocks: (B:101:0x0138, B:106:0x0141, B:111:0x015c, B:117:0x0168, B:121:0x0173, B:124:0x017b, B:127:0x018e, B:129:0x0198, B:131:0x019e, B:137:0x01a7, B:139:0x01ab, B:141:0x01b5, B:146:0x01bd, B:148:0x01c4, B:150:0x01d4, B:154:0x01dc, B:157:0x01e1, B:159:0x01e9, B:160:0x01eb, B:162:0x01f5, B:109:0x0148), top: B:243:0x0138 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x01e1 A[Catch: all -> 0x0163, TRY_ENTER, TryCatch #2 {, blocks: (B:101:0x0138, B:106:0x0141, B:111:0x015c, B:117:0x0168, B:121:0x0173, B:124:0x017b, B:127:0x018e, B:129:0x0198, B:131:0x019e, B:137:0x01a7, B:139:0x01ab, B:141:0x01b5, B:146:0x01bd, B:148:0x01c4, B:150:0x01d4, B:154:0x01dc, B:157:0x01e1, B:159:0x01e9, B:160:0x01eb, B:162:0x01f5, B:109:0x0148), top: B:243:0x0138 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x01e9 A[Catch: all -> 0x0163, TryCatch #2 {, blocks: (B:101:0x0138, B:106:0x0141, B:111:0x015c, B:117:0x0168, B:121:0x0173, B:124:0x017b, B:127:0x018e, B:129:0x0198, B:131:0x019e, B:137:0x01a7, B:139:0x01ab, B:141:0x01b5, B:146:0x01bd, B:148:0x01c4, B:150:0x01d4, B:154:0x01dc, B:157:0x01e1, B:159:0x01e9, B:160:0x01eb, B:162:0x01f5, B:109:0x0148), top: B:243:0x0138 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x01f5 A[Catch: all -> 0x0163, TRY_LEAVE, TryCatch #2 {, blocks: (B:101:0x0138, B:106:0x0141, B:111:0x015c, B:117:0x0168, B:121:0x0173, B:124:0x017b, B:127:0x018e, B:129:0x0198, B:131:0x019e, B:137:0x01a7, B:139:0x01ab, B:141:0x01b5, B:146:0x01bd, B:148:0x01c4, B:150:0x01d4, B:154:0x01dc, B:157:0x01e1, B:159:0x01e9, B:160:0x01eb, B:162:0x01f5, B:109:0x0148), top: B:243:0x0138 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x01fa A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:207:0x029b  */
    public final void z(int i) {
        Object nu1;
        boolean z;
        Object nu2;
        Integer num;
        int i2;
        long j;
        int i3;
        String str;
        String str2;
        int i4;
        boolean z2;
        int i5;
        String str3;
        Object nu3;
        boolean z3;
        if (G0(i)) {
            return;
        }
        String str4 = this.y;
        if (str4 != null) {
            this.y = null;
            y(i, str4, false, false);
            return;
        }
        if (!this.v || this.x.b() == 1) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = this.x.b() == 2 ? 100L : 1000L;
        if (this.F || jCurrentTimeMillis - this.G >= j2) {
            boolean z4 = this.F;
            this.F = false;
            this.G = jCurrentTimeMillis;
            try {
                nu1 = Integer.valueOf(this.E0.getMode());
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = 0;
            }
            int iIntValue = ((Number) nu1).intValue();
            List list = AbstractC0286Ct.a;
            boolean z5 = this.X3;
            boolean z6 = this.m0;
            if (!z5) {
                switch (iIntValue) {
                    case 1:
                    case 2:
                    case 4:
                    case 5:
                    case 6:
                        z = true;
                        break;
                    case 3:
                        if (!z6) {
                            z = true;
                            break;
                        }
                    default:
                        z = false;
                        break;
                }
            } else {
                z = true;
            }
            if (z) {
                C9372yt c9372yt = this.x;
                synchronized (c9372yt) {
                    try {
                        if (c9372yt.d == 1) {
                            return;
                        }
                        if (c9372yt.j < 0) {
                            c9372yt.j = jCurrentTimeMillis;
                        }
                        c9372yt.i = -1L;
                        c9372yt.m = false;
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            C9104xt c9104xt = this.w;
            if (Build.VERSION.SDK_INT >= 31 && c9104xt != null && (z4 || jCurrentTimeMillis - this.H >= 2000)) {
                this.H = jCurrentTimeMillis;
                try {
                    List availableCommunicationDevices = this.E0.getAvailableCommunicationDevices();
                    if (availableCommunicationDevices.isEmpty()) {
                        z3 = false;
                    } else {
                        Iterator it = availableCommunicationDevices.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) it.next();
                                if (audioDeviceInfo.getType() == c9104xt.a && AbstractC2894ag3.b(B(audioDeviceInfo), c9104xt.b)) {
                                    z3 = true;
                                }
                            } else {
                                z3 = false;
                            }
                        }
                    }
                    nu3 = Boolean.valueOf(z3);
                } catch (Throwable th3) {
                    nu3 = new NU1(th3);
                }
                Object obj = Boolean.TRUE;
                if (nu3 instanceof NU1) {
                    nu3 = obj;
                }
                this.I = ((Boolean) nu3).booleanValue();
            }
            if (Build.VERSION.SDK_INT >= 31) {
                try {
                    AudioDeviceInfo communicationDevice = this.E0.getCommunicationDevice();
                    nu2 = communicationDevice != null ? Integer.valueOf(communicationDevice.getType()) : null;
                } catch (Throwable th4) {
                    nu2 = new NU1(th4);
                }
                num = (Integer) (nu2 instanceof NU1 ? null : nu2);
            } else {
                num = null;
            }
            C9372yt c9372yt2 = this.x;
            boolean z7 = this.I;
            synchronized (c9372yt2) {
                if (c9372yt2.d != 1) {
                    long j3 = c9372yt2.j;
                    if (j3 >= 0) {
                        long jC = AbstractC9316yf3.c(jCurrentTimeMillis - j3, 0L);
                        c9372yt2.e += jC;
                        c9372yt2.f += jC;
                        c9372yt2.j = -1L;
                    }
                    if (z7) {
                        boolean z8 = num != null && AbstractC0286Ct.b.contains(num);
                        if (c9372yt2.d != 2) {
                            c9372yt2.d(jCurrentTimeMillis, num);
                            int i6 = c9372yt2.l;
                            if (i6 >= 3) {
                                long[] jArr = c9372yt2.k;
                                if (jArr[i6 - 1] - jArr[0] <= 6000) {
                                    c9372yt2.d = 1;
                                    i2 = 8;
                                } else if (z8) {
                                    c9372yt2.i = -1L;
                                } else {
                                    if (c9372yt2.i < 0) {
                                        c9372yt2.i = jCurrentTimeMillis;
                                    }
                                    if (jCurrentTimeMillis - c9372yt2.i >= c9372yt2.c) {
                                        c9372yt2.d = 1;
                                        i2 = 7;
                                    }
                                }
                            } else if (z8) {
                                c9372yt2.i = -1L;
                            } else {
                                if (c9372yt2.i < 0) {
                                    c9372yt2.i = jCurrentTimeMillis;
                                }
                                if (jCurrentTimeMillis - c9372yt2.i >= c9372yt2.c) {
                                    c9372yt2.d = 1;
                                    i2 = 7;
                                }
                            }
                        } else if (z8) {
                            c9372yt2.d = 3;
                            c9372yt2.o = jCurrentTimeMillis - c9372yt2.e;
                            c9372yt2.i = -1L;
                            c9372yt2.l = 0;
                            c9372yt2.m = true;
                            i2 = 3;
                        } else if (jCurrentTimeMillis - c9372yt2.e >= c9372yt2.a) {
                            c9372yt2.d = 1;
                            i2 = (c9372yt2.h || c9372yt2.n <= 0) ? 6 : 5;
                        } else if (c9372yt2.g || jCurrentTimeMillis - c9372yt2.f < c9372yt2.b) {
                            i2 = 2;
                        } else {
                            c9372yt2.f = jCurrentTimeMillis;
                            i2 = 4;
                        }
                    } else {
                        c9372yt2.d = 1;
                        i2 = 9;
                    }
                }
                i2 = 1;
            }
            switch (AbstractC0094Ax.C(i2)) {
                case 2:
                    try {
                        File file = AbstractC3806e6.a;
                        C9372yt c9372yt3 = this.x;
                        synchronized (c9372yt3) {
                            j = c9372yt3.o;
                        }
                        C9372yt c9372yt4 = this.x;
                        synchronized (c9372yt4) {
                            i3 = c9372yt4.n;
                        }
                        if (c9104xt == null || (str = c9104xt.b) == null) {
                            str = "-";
                        }
                        AbstractC3806e6.c("AUDIO bt_voice on waited_ms=" + j + " refusals=" + i3 + " dev=" + str + " type=" + AbstractC0286Ct.e(num));
                    } catch (Throwable unused) {
                    }
                    this.R = jCurrentTimeMillis;
                    this.o0 = 0.0f;
                    this.g0 = true;
                    this.O = jCurrentTimeMillis + 500;
                    this.N = true;
                    return;
                case 3:
                    if (G0(i)) {
                        return;
                    }
                    F0();
                    return;
                case 4:
                case 5:
                case 6:
                case 7:
                    try {
                        File file2 = AbstractC3806e6.a;
                        String strC = AbstractC3708dj.c(i2);
                        C9372yt c9372yt5 = this.x;
                        synchronized (c9372yt5) {
                            i5 = c9372yt5.n;
                        }
                        if (c9104xt == null || (str3 = c9104xt.b) == null) {
                            str3 = "-";
                        }
                        AbstractC3806e6.c("AUDIO bt_voice failed why=" + strC + " refusals=" + i5 + " dev=" + str3 + " comm=" + AbstractC0286Ct.e(num) + (i2 == 6 ? " would_remember=1" : ""));
                    } catch (Throwable unused2) {
                    }
                    String strC2 = AbstractC3708dj.c(i2);
                    List list2 = AbstractC0286Ct.a;
                    if (i2 != 5) {
                        i4 = 8;
                        if (i2 != 8) {
                            z2 = false;
                        }
                        y(i, strC2, z2, i2 != 6 || i2 == 7 || i2 == i4);
                        return;
                    }
                    i4 = 8;
                    z2 = true;
                    y(i, strC2, z2, i2 != 6 || i2 == 7 || i2 == i4);
                    return;
                case 8:
                    try {
                        File file3 = AbstractC3806e6.a;
                        if (c9104xt == null || (str2 = c9104xt.b) == null) {
                            str2 = "-";
                        }
                        AbstractC3806e6.c("AUDIO bt_voice left dev=" + str2);
                        break;
                    } catch (Throwable unused3) {
                    }
                    y(i, AbstractC3708dj.c(i2), false, false);
                    return;
                default:
                    return;
            }
        }
    }

    public final void z0(boolean z) {
        long bufferSizeInFrames;
        Object nu1;
        int underrunCount;
        Object nu2;
        AudioTrack audioTrack = this.N0;
        boolean timestamp = false;
        if (this.A3 && z) {
            this.A3 = false;
            long jE0 = audioTrack != null ? e0(audioTrack) : 0L;
            if (audioTrack != null) {
                try {
                    bufferSizeInFrames = audioTrack.getBufferSizeInFrames();
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
            } else {
                bufferSizeInFrames = 0;
            }
            nu1 = Long.valueOf(bufferSizeInFrames);
            if (nu1 instanceof NU1) {
                nu1 = 0L;
            }
            long jLongValue = ((Number) nu1).longValue();
            if (jLongValue > 0) {
                this.G3 = jLongValue;
            }
            C6838pQ1 c6838pQ1 = this.s3;
            long jNanoTime = System.nanoTime();
            long j = this.G3;
            C6034mQ1 c6034mQ1 = c6838pQ1.c;
            c6034mQ1.b = 0L;
            c6034mQ1.c = jE0;
            c6034mQ1.f = jNanoTime;
            c6034mQ1.g = jE0;
            if (j > 0) {
                c6034mQ1.d = j;
            }
            c6034mQ1.k = jE0;
            c6034mQ1.l = 0L;
            c6034mQ1.m = jNanoTime;
            c6034mQ1.n = false;
            C6570oQ1 c6570oQ1 = c6838pQ1.d;
            c6570oQ1.P = 0L;
            c6570oQ1.Q = 0L;
            c6838pQ1.e = -2305843009213693952L;
            c6838pQ1.m = -2305843009213693952L;
            c6838pQ1.n = false;
            c6838pQ1.a(0L, jNanoTime);
            this.D3 = this.s3.c.c;
            this.C3 = 0L;
            this.E3 = false;
            if (audioTrack != null) {
                try {
                    underrunCount = audioTrack.getUnderrunCount();
                } catch (Throwable th2) {
                    nu2 = new NU1(th2);
                }
            } else {
                underrunCount = 0;
            }
            nu2 = Integer.valueOf(underrunCount);
            if (nu2 instanceof NU1) {
                nu2 = 0;
            }
            this.x3 = ((Number) nu2).intValue();
        }
        long j2 = this.B3;
        if (j2 != this.z3) {
            this.z3 = j2;
            if (!this.E3) {
                C6838pQ1 c6838pQ2 = this.s3;
                long jE1 = audioTrack != null ? e0(audioTrack) : 0L;
                C6034mQ1 c6034mQ2 = c6838pQ2.c;
                c6034mQ2.f = j2;
                if (jE1 != Long.MIN_VALUE) {
                    c6034mQ2.g = jE1;
                }
                c6838pQ2.a(c6034mQ2.b, j2);
            }
        }
        if (this.E3 && audioTrack != null && !this.A3) {
            this.E3 = false;
            C6838pQ1 c6838pQ3 = this.s3;
            long j3 = this.F3;
            long jNanoTime2 = System.nanoTime();
            long jE2 = e0(audioTrack);
            C6034mQ1 c6034mQ3 = c6838pQ3.c;
            c6034mQ3.f = jNanoTime2;
            if (jE2 != Long.MIN_VALUE) {
                c6034mQ3.g = jE2;
            }
            c6838pQ3.a(AbstractC9316yf3.f(j3, c6034mQ3.b), jNanoTime2);
        }
        if (this.s3.e == -2305843009213693952L || audioTrack == null || this.A3) {
            return;
        }
        try {
            timestamp = audioTrack.getTimestamp(this.w3);
        } catch (Throwable unused) {
        }
        boolean z2 = timestamp;
        C6838pQ1 c6838pQ4 = this.s3;
        long jE3 = e0(audioTrack);
        AudioTimestamp audioTimestamp = this.w3;
        long j4 = audioTimestamp.framePosition;
        long j5 = audioTimestamp.nanoTime;
        long jNanoTime3 = System.nanoTime();
        C4153fO2 c4153fO2 = this.t3;
        if (c6838pQ4.e != -2305843009213693952L) {
            C6034mQ1 c6034mQ4 = c6838pQ4.c;
            long j6 = c6034mQ4.b;
            long jA = c6034mQ4.a(j6, jE3, z2, j4, j5, jNanoTime3, 0, false);
            if (c6838pQ4.c.j) {
                c6838pQ4.c(j6, jA, true, c4153fO2);
            } else if (c6838pQ4.b(jNanoTime3, jE3)) {
                c6838pQ4.c(j6, jA + c6838pQ4.h, false, c4153fO2);
            }
        }
        p0();
    }
}
