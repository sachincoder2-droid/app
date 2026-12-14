package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.agentic.HunterSttNative;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: Su0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1954Su0 implements InterfaceC8130uE2 {
    public final LS1 A;
    public ByteArrayOutputStream B;
    public final C2642Zk0 C;
    public long D;
    public int E;
    public boolean F;
    public long G;
    public volatile ExecutorService H;
    public volatile ExecutorService I;
    public final AtomicBoolean J;
    public final MH0 K;
    public final RA0 L;
    public NH0 M;
    public final C0379Dq0 N;
    public long O;
    public int P;
    public List Q;
    public boolean R;
    public PV2 S;
    public final C7398rW2 T;
    public int U;
    public volatile boolean V;
    public volatile boolean W;
    public volatile boolean X;
    public final InterfaceC7594sE2 a;
    public final InterfaceC0139Bi0 b;
    public final InterfaceC0035Ai0 c;
    public final C0083Au0 d;
    public final Context e;
    public final HJ2 f;
    public final AN1 g;
    public long h;
    public final DU2 i;
    public long j;
    public long k;
    public C5911ly1 l;
    public volatile int m;
    public int n;
    public int o;
    public final C3731dp p;
    public volatile int q;
    public volatile String r;
    public volatile int s;
    public volatile long t;
    public volatile float u;
    public volatile int v;
    public volatile int w;
    public volatile long x;
    public volatile int y;
    public volatile int z;

    public C1954Su0(Context context, InterfaceC7594sE2 interfaceC7594sE2, InterfaceC0139Bi0 interfaceC0139Bi0, List list) {
        C1746Qu0 c1746Qu0 = C1746Qu0.W;
        Q50 q50 = Q50.O;
        C0683Go0 c0683Go0 = C0683Go0.Z;
        C0683Go0 c0683Go1 = C0683Go0.a0;
        C0683Go0 c0683Go2 = C0683Go0.b0;
        C0683Go0 c0683Go3 = C0683Go0.c0;
        this.a = interfaceC7594sE2;
        this.b = interfaceC0139Bi0;
        this.c = c1746Qu0;
        this.d = C0083Au0.o;
        this.e = context.getApplicationContext();
        this.f = new HJ2(new C9078xm1(), 15);
        this.g = new AN1(c0683Go0, c0683Go1);
        this.i = new DU2(c0683Go2, c0683Go3);
        this.p = new C3731dp();
        this.r = "";
        this.u = Float.NaN;
        this.z = -1;
        LS1 ls1 = new LS1(this);
        this.A = ls1;
        LS1 ls2 = AbstractC3999ep.a;
        AbstractC3999ep.a = ls1;
        this.B = new ByteArrayOutputStream();
        this.C = new C2642Zk0();
        this.H = Executors.newSingleThreadExecutor(new GQ("hunter-stt", 1));
        this.I = Executors.newSingleThreadExecutor(new GQ("hunter-stt-signal", 1));
        this.J = new AtomicBoolean(false);
        String str = (String) AbstractC6552oM.K(list);
        MH0 mh0 = (str == null || !AbstractC8011tn2.u(str.toLowerCase(Locale.ROOT), "bn", false)) ? MH0.O : MH0.P;
        this.K = mh0;
        this.L = new RA0(context.getApplicationContext(), mh0);
        this.M = new NH0(null, null, 0, 15, 0);
        this.N = new C0379Dq0(1, false);
        this.P = -1;
        this.Q = q50;
        this.T = new C7398rW2(c1746Qu0);
    }

    public static String i(float f, long j, long j2) {
        String str = Float.isNaN(f) ? "-" : String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        StringBuilder sbA = AbstractC2868ab2.a(j, "room_ms=", " his_ms=");
        sbA.append(j2);
        sbA.append(" own_db=");
        sbA.append(str);
        return sbA.toString();
    }

    public static C6950pq0 m(C6120mj2 c6120mj2, EnumC7218qq0 enumC7218qq0, boolean z) {
        if (!z) {
            return null;
        }
        float f = c6120mj2.d;
        Float fValueOf = Float.isNaN(f) ^ true ? Float.valueOf(f) : null;
        return new C6950pq0(1, enumC7218qq0, fValueOf != null ? fValueOf.floatValue() : 0.0f, 0, true, 0, 0.0f, 96);
    }

    @Override // defpackage.InterfaceC8130uE2
    public final boolean a() {
        return this.X;
    }

    /* JADX WARN: Code duplicated, block: B:142:0x029f A[Catch: all -> 0x029c, TRY_ENTER, TRY_LEAVE, TryCatch #11 {, blocks: (B:129:0x0275, B:131:0x0279, B:133:0x027f, B:135:0x0286, B:137:0x0294, B:142:0x029f, B:145:0x02a3, B:153:0x02c3, B:156:0x02db, B:158:0x02df, B:161:0x02e5, B:163:0x02eb, B:165:0x02fb, B:168:0x0306), top: B:276:0x0275 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x02a3 A[Catch: all -> 0x029c, TRY_ENTER, TryCatch #11 {, blocks: (B:129:0x0275, B:131:0x0279, B:133:0x027f, B:135:0x0286, B:137:0x0294, B:142:0x029f, B:145:0x02a3, B:153:0x02c3, B:156:0x02db, B:158:0x02df, B:161:0x02e5, B:163:0x02eb, B:165:0x02fb, B:168:0x0306), top: B:276:0x0275 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x02db A[Catch: all -> 0x029c, TRY_ENTER, TryCatch #11 {, blocks: (B:129:0x0275, B:131:0x0279, B:133:0x027f, B:135:0x0286, B:137:0x0294, B:142:0x029f, B:145:0x02a3, B:153:0x02c3, B:156:0x02db, B:158:0x02df, B:161:0x02e5, B:163:0x02eb, B:165:0x02fb, B:168:0x0306), top: B:276:0x0275 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x02df A[Catch: all -> 0x029c, TryCatch #11 {, blocks: (B:129:0x0275, B:131:0x0279, B:133:0x027f, B:135:0x0286, B:137:0x0294, B:142:0x029f, B:145:0x02a3, B:153:0x02c3, B:156:0x02db, B:158:0x02df, B:161:0x02e5, B:163:0x02eb, B:165:0x02fb, B:168:0x0306), top: B:276:0x0275 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x0306 A[Catch: all -> 0x029c, TRY_ENTER, TRY_LEAVE, TryCatch #11 {, blocks: (B:129:0x0275, B:131:0x0279, B:133:0x027f, B:135:0x0286, B:137:0x0294, B:142:0x029f, B:145:0x02a3, B:153:0x02c3, B:156:0x02db, B:158:0x02df, B:161:0x02e5, B:163:0x02eb, B:165:0x02fb, B:168:0x0306), top: B:276:0x0275 }] */
    @Override // defpackage.InterfaceC8130uE2
    public final boolean b(byte[] bArr) throws IOException {
        final C6120mj2 c6120mj2C;
        final String str;
        boolean z;
        Object c8701wN1;
        long j;
        C6120mj2 c6120mj2C2;
        int size;
        Object nu1;
        boolean z2;
        if (!this.X || this.V) {
            return false;
        }
        int i = this.q;
        if (i != 0) {
            this.q = 0;
            if (this.o == i) {
                HJ2 hj2 = this.f;
                if (hj2.f) {
                    hj2.a();
                    this.B = new ByteArrayOutputStream();
                    this.C.e();
                    this.g.a();
                    this.F = false;
                    this.E = 0;
                    this.o = 0;
                    this.h = 0L;
                    this.s = 0;
                    this.b.k("STT hunter clip dropped why=" + this.r + " seq=" + i);
                }
            }
        }
        int i2 = this.m;
        if (i2 != 0) {
            this.m = 0;
            HJ2 hj3 = this.f;
            boolean z3 = hj3.f;
            hj3.a();
            this.B = new ByteArrayOutputStream();
            this.C.e();
            this.g.a();
            this.F = false;
            this.E = 0;
            this.n = i2;
            this.o = 0;
            this.s = 0;
            DU2 du2 = this.i;
            synchronized (du2) {
                du2.f.clear();
                du2.h = 0L;
            }
            this.b.k("STT hunter fresh clip for a barge-in seq=" + i2 + " dropped_open=" + z3);
        }
        AbstractC3424cf3 abstractC3424cf3B = this.f.b(bArr);
        if (!abstractC3424cf3B.equals(EJ2.a)) {
            if (!(abstractC3424cf3B instanceof FJ2)) {
                try {
                    if (!(abstractC3424cf3B instanceof DJ2)) {
                        if (abstractC3424cf3B instanceof CJ2) {
                            this.s = 0;
                            CJ2 cj2 = (CJ2) abstractC3424cf3B;
                            this.B.write(cj2.a);
                            final byte[] byteArray = this.B.toByteArray();
                            this.B = new ByteArrayOutputStream();
                            C2642Zk0 c2642Zk0 = this.C;
                            byte[] bArr2 = cj2.a;
                            c2642Zk0.getClass();
                            try {
                                c6120mj2C = c2642Zk0.c(bArr2);
                            } catch (Throwable unused) {
                                c2642Zk0.e();
                                c6120mj2C = null;
                            }
                            AN1 an1 = this.g;
                            synchronized (an1) {
                                String str2 = an1.g;
                                str = (str2 == null || !an1.d || an1.f) ? null : str2;
                            }
                            this.g.a();
                            final int i3 = this.o;
                            this.o = 0;
                            final String strI = i(cj2.f, cj2.e, this.h);
                            this.h = 0L;
                            long j2 = cj2.b;
                            if (j2 >= 250) {
                                try {
                                    this.a.g(((CJ2) abstractC3424cf3B).d);
                                } catch (Throwable unused2) {
                                }
                                DU2 du3 = this.i;
                                long j3 = this.j;
                                long jLongValue = ((Number) this.c.a()).longValue();
                                long j4 = cj2.d;
                                final int iC = du3.c(byteArray, j3, jLongValue - j4, this.k, j4);
                                if (str != null) {
                                    final long j5 = cj2.b;
                                    final boolean z4 = false;
                                    final C6120mj2 c6120mj2 = c6120mj2C;
                                    this.H.execute(new Runnable() { // from class: Pu0
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C1850Ru0 c1850Ru0;
                                            C1850Ru0 c1850Ru1;
                                            C1954Su0 c1954Su0 = this.O;
                                            byte[] bArr3 = byteArray;
                                            long j6 = j5;
                                            String str3 = str;
                                            boolean z5 = z4;
                                            String str4 = strI;
                                            int i4 = i3;
                                            C6120mj2 c6120mj3 = c6120mj2;
                                            int i5 = iC;
                                            if (c1954Su0.V || c1954Su0.W) {
                                                return;
                                            }
                                            C5911ly1 c5911ly1 = c1954Su0.l;
                                            float f = (c5911ly1 == null || (c1850Ru1 = (C1850Ru0) c5911ly1.P) == null) ? Float.NaN : c1850Ru1.c;
                                            if (c5911ly1 != null && (c1850Ru0 = (C1850Ru0) c5911ly1.P) != null) {
                                                c1954Su0.g(c1850Ru0);
                                                c1954Su0.N.a(c1850Ru0.c, c1850Ru0.a, c1850Ru0.b);
                                            }
                                            c1954Su0.l = null;
                                            c1954Su0.b.k("STT hunter clip_ms=" + (bArr3.length / 32) + " speech_ms=" + j6 + " cut=false chars=" + str3.length() + " verdict=keep ms=0 waited_ms=0 end=" + (z5 ? "early" : "quiet") + " reused=true " + str4);
                                            C6536oI.Z(bArr3);
                                            if (AbstractC3999ep.b(i4, true, str3, new C3464cp(j6, Float.NaN, -1, bArr3))) {
                                                C3731dp c3731dp = c1954Su0.p;
                                                if (i4 > 0) {
                                                    c3731dp.O = i4;
                                                } else {
                                                    c3731dp.getClass();
                                                }
                                            }
                                            if (c1954Su0.p.c(i4, str3)) {
                                                c1954Su0.o(c6120mj3, str3);
                                                c1954Su0.T.D(str3);
                                                c1954Su0.i.e(f, i5, str3);
                                                c1954Su0.a.h(str3);
                                                return;
                                            }
                                            c1954Su0.i.b(i5);
                                            c1954Su0.b.k("STT hunter backchannel dropped seq=" + i4);
                                            if (c6120mj3 != null) {
                                                c1954Su0.k(c6120mj3, false);
                                            }
                                        }
                                    });
                                } else {
                                    final long j6 = cj2.b;
                                    final boolean z5 = cj2.c;
                                    final long jLongValue2 = ((Number) this.c.a()).longValue();
                                    this.H.execute(new Runnable() { // from class: Ou0
                                        /* JADX WARN: Code duplicated, block: B:108:0x0356 A[LOOP:4: B:106:0x0350->B:108:0x0356, LOOP_END] */
                                        /* JADX WARN: Code duplicated, block: B:111:0x0370  */
                                        /* JADX WARN: Code duplicated, block: B:113:0x0373  */
                                        /* JADX WARN: Code duplicated, block: B:114:0x0375  */
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i4;
                                            Iterator it;
                                            int iMax;
                                            boolean z6;
                                            C1954Su0 c1954Su0 = this.O;
                                            byte[] bArr3 = byteArray;
                                            int i5 = iC;
                                            long j7 = j6;
                                            boolean z7 = z5;
                                            long j8 = jLongValue2;
                                            String str3 = strI;
                                            int i6 = i3;
                                            C6120mj2 c6120mj3 = c6120mj2C;
                                            if (c1954Su0.V || c1954Su0.W) {
                                                return;
                                            }
                                            long jLongValue3 = ((Number) c1954Su0.c.a()).longValue();
                                            C1850Ru0 c1850Ru0L = c1954Su0.l(bArr3, true, null);
                                            if (c1850Ru0L == null) {
                                                c1954Su0.i.b(i5);
                                                return;
                                            }
                                            if (c1954Su0.V) {
                                                return;
                                            }
                                            int iD = Ue3.d(c1850Ru0L.a, c1850Ru0L.b, c1850Ru0L.c, c1954Su0.N.e());
                                            InterfaceC0139Bi0 interfaceC0139Bi0 = c1954Su0.b;
                                            int length = bArr3.length / 32;
                                            int length2 = c1850Ru0L.a.length();
                                            String str4 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c1850Ru0L.b)}, 1));
                                            String str5 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c1850Ru0L.c)}, 1));
                                            String str6 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c1850Ru0L.d)}, 1));
                                            Float fE = c1954Su0.N.e();
                                            String str7 = fE != null ? String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(fE.floatValue())}, 1)) : "-";
                                            int i7 = c1850Ru0L.e;
                                            boolean z8 = c1850Ru0L.f;
                                            String str8 = str7;
                                            String str9 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c1850Ru0L.g)}, 1));
                                            int i8 = c1850Ru0L.h;
                                            Object obj = c1954Su0.M.a;
                                            if (obj == null) {
                                                obj = "open";
                                            }
                                            Object obj2 = obj;
                                            boolean z9 = c1850Ru0L.i;
                                            int i9 = c1850Ru0L.j;
                                            String strI2 = AbstractC0707Gu0.i(iD);
                                            long jLongValue4 = ((Number) c1954Su0.c.a()).longValue() - jLongValue3;
                                            long j9 = jLongValue3 - j8;
                                            StringBuilder sb = new StringBuilder("STT hunter clip_ms=");
                                            sb.append(length);
                                            sb.append(" speech_ms=");
                                            sb.append(j7);
                                            sb.append(" cut=");
                                            sb.append(z7);
                                            sb.append(" chars=");
                                            sb.append(length2);
                                            AbstractC0707Gu0.p(sb, " conf=", str4, " level_db=", str5);
                                            AbstractC0707Gu0.p(sb, " gain_db=", str6, " typical_db=", str8);
                                            sb.append(" respelled=");
                                            sb.append(i7);
                                            sb.append(" bangla=");
                                            sb.append(z8);
                                            sb.append(" share=");
                                            sb.append(str9);
                                            sb.append(" tokens=");
                                            sb.append(i8);
                                            sb.append(" habit=");
                                            sb.append(obj2);
                                            sb.append(" lm=");
                                            sb.append(z9);
                                            sb.append(" names=");
                                            sb.append(i9);
                                            sb.append(" verdict=");
                                            sb.append(strI2);
                                            PU1.h(sb, " ms=", jLongValue4, " waited_ms=");
                                            sb.append(j9);
                                            sb.append(" end=quiet reused=false ");
                                            sb.append(str3);
                                            interfaceC0139Bi0.k(sb.toString());
                                            c1954Su0.g(c1850Ru0L);
                                            boolean z10 = false;
                                            boolean z11 = iD == 1;
                                            float f = c1850Ru0L.b;
                                            String str10 = c1850Ru0L.a;
                                            int i10 = 0;
                                            for (int i11 = 0; i11 < str10.length(); i11++) {
                                                if (!Qg3.j(str10.charAt(i11))) {
                                                    i10++;
                                                }
                                            }
                                            C3464cp c3464cp = new C3464cp(j7, f, i10, bArr3);
                                            LS1 ls1 = AbstractC3999ep.a;
                                            if (AbstractC3999ep.b(i6, z11, z11 ? c1850Ru0L.a : "", c3464cp)) {
                                                C3731dp c3731dp = c1954Su0.p;
                                                if (i6 > 0) {
                                                    c3731dp.O = i6;
                                                } else {
                                                    c3731dp.getClass();
                                                }
                                            }
                                            if (z11) {
                                                C6536oI.Z(bArr3);
                                                c1954Su0.N.a(c1850Ru0L.c, c1850Ru0L.a, c1850Ru0L.b);
                                                if (c1954Su0.p.c(i6, c1850Ru0L.a)) {
                                                    c1954Su0.o(c6120mj3, c1850Ru0L.a);
                                                    c1954Su0.T.D(c1850Ru0L.a);
                                                    c1954Su0.i.e(c1850Ru0L.c, i5, c1850Ru0L.a);
                                                    c1954Su0.a.h(c1850Ru0L.a);
                                                    return;
                                                }
                                                c1954Su0.i.b(i5);
                                                c1954Su0.b.k("STT hunter backchannel dropped seq=" + i6);
                                                if (c6120mj3 != null) {
                                                    c1954Su0.k(c6120mj3, false);
                                                    return;
                                                }
                                                return;
                                            }
                                            DU2 du4 = c1954Su0.i;
                                            boolean z12 = iD == 3 || !c1954Su0.R;
                                            float f2 = c1850Ru0L.c;
                                            Float fE2 = c1954Su0.N.e();
                                            synchronized (du4) {
                                                Iterator it2 = du4.f.iterator();
                                                int i12 = 0;
                                                while (true) {
                                                    if (!it2.hasNext()) {
                                                        i4 = -1;
                                                        break;
                                                    } else {
                                                        if (((C8998xU2) it2.next()).a == i5) {
                                                            i4 = i12;
                                                            break;
                                                        }
                                                        i12++;
                                                    }
                                                }
                                                if (i4 >= 0) {
                                                    C8998xU2 c8998xU2 = (C8998xU2) du4.f.get(i4);
                                                    if (du4.a(i4, c8998xU2, z12, f2, fE2)) {
                                                        c8998xU2.g = 3;
                                                        c8998xU2.i = f2;
                                                        c1954Su0.b.k("STT hunter unsure piece kept for the turn clip_ms=" + (bArr3.length / 32));
                                                    } else {
                                                        long j10 = du4.h;
                                                        byte[] bArr4 = ((C8998xU2) du4.f.remove(i4)).b;
                                                        du4.h = j10 - ((long) (bArr4 != null ? bArr4.length : 0));
                                                    }
                                                }
                                            }
                                            if (c6120mj3 != null) {
                                                InterfaceC0139Bi0 interfaceC0139Bi1 = AbstractC7753sq0.a;
                                                String str11 = c1850Ru0L.a;
                                                int i13 = c1954Su0.R ? c1850Ru0L.h : -1;
                                                List listD0 = AbstractC5868ln2.d0(str11.toLowerCase(Locale.ROOT), new char[]{' ', '\t', '\n', ',', '.', '!', '?'}, 0, 6);
                                                ArrayList arrayList = new ArrayList();
                                                for (Object obj3 : listD0) {
                                                    if (((String) obj3).length() > 0) {
                                                        arrayList.add(obj3);
                                                    }
                                                }
                                                if (!arrayList.isEmpty()) {
                                                    if (arrayList.isEmpty()) {
                                                        it = arrayList.iterator();
                                                        iMax = 0;
                                                        while (it.hasNext()) {
                                                            iMax += Math.max(1, Z42.e(LQ1.c(AbstractC7753sq0.d, (String) it.next())));
                                                        }
                                                        if (iMax >= (i13 == 0 ? 1 : 3)) {
                                                            z6 = true;
                                                        } else {
                                                            z6 = false;
                                                        }
                                                        z10 = z6;
                                                    } else {
                                                        Iterator it3 = arrayList.iterator();
                                                        while (true) {
                                                            if (!it3.hasNext()) {
                                                                it = arrayList.iterator();
                                                                iMax = 0;
                                                                while (it.hasNext()) {
                                                                    iMax += Math.max(1, Z42.e(LQ1.c(AbstractC7753sq0.d, (String) it.next())));
                                                                }
                                                                if (iMax >= (i13 == 0 ? 1 : 3)) {
                                                                    z6 = true;
                                                                } else {
                                                                    z6 = false;
                                                                }
                                                                z10 = z6;
                                                            } else if (!AbstractC7753sq0.c.e((String) it3.next())) {
                                                            }
                                                        }
                                                    }
                                                }
                                                InterfaceC0139Bi0 interfaceC0139Bi2 = AbstractC7753sq0.a;
                                                try {
                                                    c1954Su0.j(c6120mj3, i6, z10);
                                                } catch (Throwable unused3) {
                                                }
                                            }
                                        }
                                    });
                                }
                            } else {
                                AbstractC3999ep.b(i3, false, "", new C3464cp(j2, Float.NaN, 0, null));
                                if (c6120mj2C != null) {
                                    this.H.execute(new RunnableC6157mt(this, c6120mj2C, i3, 7));
                                }
                            }
                        }
                        return true;
                    }
                    DJ2 dj2 = (DJ2) abstractC3424cf3B;
                    this.B.write(dj2.a);
                    C2642Zk0 c2642Zk1 = this.C;
                    byte[] bArr3 = dj2.a;
                    c2642Zk1.getClass();
                    try {
                        if (c2642Zk1.d) {
                            c2642Zk1.a(bArr3);
                            c2642Zk1.d();
                        }
                    } catch (Throwable unused3) {
                        c2642Zk1.e();
                    }
                    long j7 = dj2.c;
                    this.h = j7;
                    if (this.o != 0) {
                        this.t = j7;
                        this.u = this.f.c();
                    }
                    if (dj2.c >= 350) {
                        long jLongValue3 = ((Number) this.c.a()).longValue();
                        if (!this.F || jLongValue3 - this.G >= 200) {
                            this.F = true;
                            this.G = jLongValue3;
                            try {
                                this.I.execute(new RunnableC1330Mu0(this, 3));
                            } catch (Throwable unused4) {
                            }
                        }
                    }
                    if (this.y != 0) {
                        if (this.y == this.o) {
                            this.E = 0;
                            this.z = this.B.size();
                        }
                        this.y = 0;
                    }
                    HJ2 hj4 = this.f;
                    if ((hj4.f ? hj4.h : 0L) < 200 && (size = this.B.size()) >= 22400 && size <= 384000 && size - this.E >= 28800 && this.J.compareAndSet(false, true)) {
                        this.E = size;
                        try {
                            this.H.execute(new RunnableC6157mt(this, this.B.toByteArray(), this.o, 8));
                            nu1 = UG2.a;
                        } catch (Throwable th) {
                            nu1 = new NU1(th);
                        }
                        if (OU1.a(nu1) != null) {
                            this.J.set(false);
                        }
                    }
                    AN1 an2 = this.g;
                    HJ2 hj5 = this.f;
                    boolean z6 = hj5.f;
                    long j8 = z6 ? hj5.i : 0L;
                    long j9 = z6 ? hj5.h : 0L;
                    synchronized (an2) {
                        if (an2.d) {
                            long j10 = an2.e;
                            if (j8 > j10) {
                                an2.f = true;
                                if (j8 - j10 >= 200) {
                                    int i4 = an2.c;
                                    boolean z7 = an2.h;
                                    an2.d = false;
                                    an2.g = null;
                                    an2.h = false;
                                    an2.i = 0;
                                    if (z7) {
                                        c8701wN1 = new C9237yN1(i4);
                                    } else {
                                        c8701wN1 = C8969xN1.a;
                                    }
                                } else {
                                    c8701wN1 = C8969xN1.a;
                                }
                            } else {
                                long jLongValue4 = ((Number) an2.a.a()).longValue();
                                z = an2.d;
                                if (!z || jLongValue4 <= 0 || j9 < jLongValue4 || j8 < 250) {
                                    String str3 = an2.g;
                                    if (z || an2.f || str3 == null || an2.i != an2.c || j9 < ((Number) an2.b.a()).longValue()) {
                                        c8701wN1 = C8969xN1.a;
                                    } else {
                                        an2.d = false;
                                        c8701wN1 = new C8701wN1(an2.c, str3);
                                    }
                                } else {
                                    int i5 = an2.c + 1;
                                    an2.c = i5;
                                    an2.d = true;
                                    an2.f = false;
                                    an2.g = null;
                                    an2.h = false;
                                    an2.i = 0;
                                    an2.e = j8;
                                    c8701wN1 = new C9505zN1(i5);
                                }
                            }
                        } else {
                            long jLongValue5 = ((Number) an2.a.a()).longValue();
                            z = an2.d;
                            if (z) {
                                String str4 = an2.g;
                                if (z) {
                                    c8701wN1 = C8969xN1.a;
                                } else {
                                    c8701wN1 = C8969xN1.a;
                                }
                            } else {
                                String str5 = an2.g;
                                if (z) {
                                    c8701wN1 = C8969xN1.a;
                                } else {
                                    c8701wN1 = C8969xN1.a;
                                }
                            }
                        }
                    }
                    if (!c8701wN1.equals(C8969xN1.a)) {
                        try {
                            if (c8701wN1 instanceof C9505zN1) {
                                final int i6 = ((C9505zN1) c8701wN1).a;
                                final byte[] byteArray2 = this.B.toByteArray();
                                final int i7 = this.o;
                                final long jLongValue6 = ((Number) this.c.a()).longValue();
                                this.H.execute(new Runnable() { // from class: Nu0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        boolean z8;
                                        int i8;
                                        C1954Su0 c1954Su0;
                                        C1954Su0 c1954Su1 = this.O;
                                        byte[] bArr4 = byteArray2;
                                        int i9 = i6;
                                        long j11 = jLongValue6;
                                        int i10 = i7;
                                        if (c1954Su1.V || c1954Su1.W) {
                                            return;
                                        }
                                        long jLongValue7 = ((Number) c1954Su1.c.a()).longValue();
                                        C1850Ru0 c1850Ru0L = c1954Su1.l(bArr4, true, null);
                                        if (c1850Ru0L == null || c1954Su1.V) {
                                            return;
                                        }
                                        int iD = Ue3.d(c1850Ru0L.a, c1850Ru0L.b, c1850Ru0L.c, c1954Su1.N.e());
                                        AN1 an3 = c1954Su1.g;
                                        String str6 = iD == 1 ? c1850Ru0L.a : null;
                                        synchronized (an3) {
                                            try {
                                                if (i9 == an3.c && an3.d && !an3.f) {
                                                    String string = str6 != null ? AbstractC5868ln2.s0(str6).toString() : null;
                                                    if (string == null) {
                                                        string = "";
                                                    }
                                                    if (string.length() != 0) {
                                                        an3.g = string;
                                                        an3.h = true;
                                                        z8 = true;
                                                    }
                                                }
                                                z8 = false;
                                            } catch (Throwable th2) {
                                                throw th2;
                                            }
                                        }
                                        if (z8) {
                                            c1954Su1.l = new C5911ly1(Integer.valueOf(i9), c1850Ru0L);
                                        }
                                        if (z8) {
                                            c1954Su1.T.getClass();
                                        }
                                        InterfaceC0139Bi0 interfaceC0139Bi0 = c1954Su1.b;
                                        int length = bArr4.length / 32;
                                        int length2 = c1850Ru0L.a.length();
                                        boolean z9 = c1850Ru0L.i;
                                        String strI2 = AbstractC0707Gu0.i(iD);
                                        long jLongValue8 = ((Number) c1954Su1.c.a()).longValue() - jLongValue7;
                                        StringBuilder sbK = AbstractC1329Mu.k(i9, length, "STT hunter quiet id=", " clip_ms=", " chars=");
                                        sbK.append(length2);
                                        sbK.append(" lm=");
                                        sbK.append(z9);
                                        sbK.append(" verdict=");
                                        sbK.append(strI2);
                                        sbK.append(" told=");
                                        sbK.append(z8);
                                        sbK.append(" ms=");
                                        sbK.append(jLongValue8);
                                        sbK.append(" waited_ms=");
                                        sbK.append(jLongValue7 - j11);
                                        interfaceC0139Bi0.k(sbK.toString());
                                        if (z8 && iD == 1) {
                                            C6536oI.Z(bArr4);
                                            LS1 ls1 = AbstractC3999ep.a;
                                            i8 = i10;
                                            if (AbstractC3999ep.b(i8, true, c1850Ru0L.a, new C3464cp(-1L, Float.NaN, -1, bArr4))) {
                                                c1954Su0 = c1954Su1;
                                                C3731dp c3731dp = c1954Su0.p;
                                                if (i8 > 0) {
                                                    c3731dp.O = i8;
                                                } else {
                                                    c3731dp.getClass();
                                                }
                                            }
                                            if (z8 || c1954Su0.W || !c1954Su0.p.c(i8, c1850Ru0L.a)) {
                                                return;
                                            }
                                            c1954Su0.a.c(i9, c1850Ru0L.a);
                                            return;
                                        }
                                        i8 = i10;
                                        c1954Su0 = c1954Su1;
                                        if (z8) {
                                        }
                                    }
                                });
                            } else if (c8701wN1 instanceof C9237yN1) {
                                this.H.execute(new RunnableC1330Mu0(this, 0));
                            } else if (c8701wN1 instanceof C8701wN1) {
                                C8701wN1 c8701wN2 = (C8701wN1) c8701wN1;
                                int i8 = c8701wN2.a;
                                final String str6 = c8701wN2.b;
                                final int i9 = this.o;
                                HJ2 hj6 = this.f;
                                boolean z8 = hj6.f;
                                long j11 = z8 ? hj6.h : 0L;
                                final String strI2 = i(hj6.c(), z8 ? hj6.k : 0L, z8 ? hj6.j : 0L);
                                HJ2 hj7 = this.f;
                                if (hj7.f) {
                                    long j12 = hj7.i;
                                    hj7.a();
                                    j = j12;
                                } else {
                                    j = 0;
                                }
                                this.o = 0;
                                this.s = 0;
                                final byte[] byteArray3 = this.B.toByteArray();
                                this.B = new ByteArrayOutputStream();
                                C2642Zk0 c2642Zk2 = this.C;
                                c2642Zk2.getClass();
                                try {
                                    c6120mj2C2 = c2642Zk2.c(null);
                                } catch (Throwable unused5) {
                                    c2642Zk2.e();
                                    c6120mj2C2 = null;
                                }
                                this.h = 0L;
                                this.g.a();
                                try {
                                    this.a.g(j11);
                                } catch (Throwable unused6) {
                                }
                                InterfaceC0139Bi0 interfaceC0139Bi0 = this.b;
                                StringBuilder sb = new StringBuilder("STT hunter early end id=");
                                sb.append(i8);
                                sb.append(" quiet_ms=");
                                sb.append(j11);
                                PU1.h(sb, " speech_ms=", j, " ");
                                sb.append(strI2);
                                interfaceC0139Bi0.k(sb.toString());
                                final int iC2 = this.i.c(byteArray3, this.j, ((Number) this.c.a()).longValue() - j11, this.k, j11);
                                final boolean z9 = true;
                                final long j13 = j;
                                final C6120mj2 c6120mj3 = c6120mj2C2;
                                this.H.execute(new Runnable() { // from class: Pu0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1850Ru0 c1850Ru0;
                                        C1850Ru0 c1850Ru1;
                                        C1954Su0 c1954Su0 = this.O;
                                        byte[] bArr4 = byteArray3;
                                        long j14 = j13;
                                        String str7 = str6;
                                        boolean z10 = z9;
                                        String str8 = strI2;
                                        int i10 = i9;
                                        C6120mj2 c6120mj4 = c6120mj3;
                                        int i11 = iC2;
                                        if (c1954Su0.V || c1954Su0.W) {
                                            return;
                                        }
                                        C5911ly1 c5911ly1 = c1954Su0.l;
                                        float f = (c5911ly1 == null || (c1850Ru1 = (C1850Ru0) c5911ly1.P) == null) ? Float.NaN : c1850Ru1.c;
                                        if (c5911ly1 != null && (c1850Ru0 = (C1850Ru0) c5911ly1.P) != null) {
                                            c1954Su0.g(c1850Ru0);
                                            c1954Su0.N.a(c1850Ru0.c, c1850Ru0.a, c1850Ru0.b);
                                        }
                                        c1954Su0.l = null;
                                        c1954Su0.b.k("STT hunter clip_ms=" + (bArr4.length / 32) + " speech_ms=" + j14 + " cut=false chars=" + str7.length() + " verdict=keep ms=0 waited_ms=0 end=" + (z10 ? "early" : "quiet") + " reused=true " + str8);
                                        C6536oI.Z(bArr4);
                                        if (AbstractC3999ep.b(i10, true, str7, new C3464cp(j14, Float.NaN, -1, bArr4))) {
                                            C3731dp c3731dp = c1954Su0.p;
                                            if (i10 > 0) {
                                                c3731dp.O = i10;
                                            } else {
                                                c3731dp.getClass();
                                            }
                                        }
                                        if (c1954Su0.p.c(i10, str7)) {
                                            c1954Su0.o(c6120mj4, str7);
                                            c1954Su0.T.D(str7);
                                            c1954Su0.i.e(f, i11, str7);
                                            c1954Su0.a.h(str7);
                                            return;
                                        }
                                        c1954Su0.i.b(i11);
                                        c1954Su0.b.k("STT hunter backchannel dropped seq=" + i10);
                                        if (c6120mj4 != null) {
                                            c1954Su0.k(c6120mj4, false);
                                        }
                                    }
                                });
                            }
                        } catch (Throwable unused7) {
                        }
                    }
                } catch (Throwable unused8) {
                }
                return true;
            }
            int i10 = this.n;
            this.o = i10;
            this.n = 0;
            if (i10 != 0) {
                LS1 ls1 = AbstractC3999ep.a;
                if (i10 > 0) {
                    AbstractC3999ep.f = i10;
                }
            }
            this.v = 0;
            this.w = 0;
            this.z = -1;
            HJ2 hj8 = this.f;
            this.t = hj8.f ? hj8.j : 0L;
            this.u = this.f.c();
            this.s = this.o;
            this.B = new ByteArrayOutputStream();
            FJ2 fj2 = (FJ2) abstractC3424cf3B;
            Iterator it = fj2.a.iterator();
            while (it.hasNext()) {
                this.B.write((byte[]) it.next());
            }
            C2642Zk0 c2642Zk3 = this.C;
            List list = fj2.a;
            c2642Zk3.getClass();
            try {
                c2642Zk3.e();
                C6388nj2 c6388nj2 = C6388nj2.a;
                if (C6388nj2.f != null) {
                    InterfaceC0139Bi0 interfaceC0139Bi1 = AbstractC7753sq0.a;
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    c2642Zk3.d = true;
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        c2642Zk3.a((byte[]) it2.next());
                    }
                    c2642Zk3.d();
                }
            } catch (Throwable unused9) {
                c2642Zk3.e();
            }
            long jLongValue7 = ((Number) this.c.a()).longValue();
            HJ2 hj9 = this.f;
            this.j = jLongValue7 - (hj9.f ? hj9.i : 0L);
            long size2 = this.B.size() / 32;
            HJ2 hj10 = this.f;
            boolean z10 = hj10.f;
            this.k = size2 - (z10 ? hj10.i : 0L);
            this.E = 0;
            this.F = false;
            this.h = z10 ? hj10.j : 0L;
            this.g.a();
        }
        return true;
    }

    @Override // defpackage.InterfaceC8130uE2
    public final void c() {
        this.V = false;
        this.W = false;
        this.U = 0;
        if (this.H.isShutdown()) {
            this.H = Executors.newSingleThreadExecutor(new GQ("hunter-stt", 1));
        }
        if (this.I.isShutdown()) {
            this.I = Executors.newSingleThreadExecutor(new GQ("hunter-stt-signal", 1));
        }
        this.H.execute(new RunnableC1330Mu0(this, 2));
    }

    @Override // defpackage.InterfaceC8130uE2
    public final void close() {
        int i = 1;
        this.V = true;
        this.X = false;
        LS1 ls1 = AbstractC3999ep.a;
        if (AbstractC3999ep.a == this.A) {
            AbstractC3999ep.a = null;
        }
        try {
            this.H.execute(new RunnableC1330Mu0(this, i));
        } catch (Throwable unused) {
        }
        try {
            this.H.shutdown();
        } catch (Throwable unused2) {
        }
        try {
            this.I.shutdownNow();
        } catch (Throwable unused3) {
        }
        HJ2 hj2 = this.f;
        hj2.a();
        C9078xm1 c9078xm1 = hj2.e;
        if (c9078xm1 != null) {
            c9078xm1.b();
            c9078xm1.j = Float.NaN;
            c9078xm1.k = 0L;
        }
        hj2.m = 0.005f;
        this.C.e();
        DU2 du2 = this.i;
        synchronized (du2) {
            du2.f.clear();
            du2.h = 0L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00c8  */
    @Override // defpackage.InterfaceC8130uE2
    public final boolean d(String str, C0317Da2 c0317Da2) throws Throwable {
        int i;
        int i2;
        AbstractC8785wg3 cu2;
        int i3;
        long jMin;
        Object nu1;
        CU2 cu3;
        int i4;
        DU2 du2 = this.i;
        synchronized (du2) {
            try {
                ArrayList arrayList = du2.f;
                ArrayList<C8998xU2> arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (true) {
                    i = 1;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((C8998xU2) next).g != 1) {
                        arrayList2.add(next);
                    }
                }
                AbstractC8159uM.w(du2.f, C5779lT2.X, true);
                Iterator it2 = du2.f.iterator();
                long j = 0;
                long length = 0;
                while (it2.hasNext()) {
                    byte[] bArr = ((C8998xU2) it2.next()).b;
                    length += (long) (bArr != null ? bArr.length : 0);
                }
                du2.h = length;
                if (arrayList2.isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator it3 = arrayList2.iterator();
                    int i5 = 0;
                    while (it3.hasNext()) {
                        if (((C8998xU2) it3.next()).g == 3 && (i5 = i5 + 1) < 0) {
                            AbstractC6820pM.p();
                            throw null;
                        }
                    }
                    i2 = i5;
                }
                if (((Boolean) du2.a.a()).booleanValue()) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : arrayList2) {
                        if (((C8998xU2) obj).g == 2) {
                            arrayList3.add(obj);
                        }
                    }
                    if (arrayList2.size() >= 2) {
                        try {
                            if (arrayList3.isEmpty()) {
                                cu2 = new CU2("single", arrayList2.size(), i2);
                            } else if (AbstractC6552oM.Q(arrayList3, " ", null, null, C5779lT2.Y, 30).equals(AbstractC5868ln2.s0(str).toString())) {
                                if (!arrayList2.isEmpty()) {
                                    Iterator it4 = arrayList2.iterator();
                                    while (true) {
                                        if (it4.hasNext()) {
                                            if (((C8998xU2) it4.next()).b == null) {
                                                cu2 = new CU2("cap", arrayList2.size(), i2);
                                            }
                                        }
                                    }
                                }
                                ArrayList arrayList4 = new ArrayList(arrayList2.size());
                                int i6 = 0;
                                for (C8998xU2 c8998xU2 : arrayList2) {
                                    int i7 = i6 + i;
                                    byte[] bArr2 = c8998xU2.b;
                                    if (bArr2 == null) {
                                        i7 = i7;
                                        i3 = i2;
                                    } else {
                                        C8998xU2 c8998xU3 = (C8998xU2) AbstractC6552oM.L(i7, arrayList2);
                                        if (c8998xU3 == null) {
                                            i3 = i2;
                                            jMin = j;
                                        } else {
                                            long j2 = c8998xU2.f;
                                            i3 = i2;
                                            jMin = j2 - Math.min(AbstractC9316yf3.c(j2, j), Math.max(100L, du2.d - c8998xU3.e));
                                        }
                                        arrayList4.add(new C9534zU2(AbstractC9316yf3.i((int) (((long) bArr2.length) - (jMin * ((long) 32))), 0, bArr2.length), c8998xU2.g == 3, bArr2));
                                    }
                                    j = 0;
                                    i6 = i7;
                                    i2 = i3;
                                    i = 1;
                                }
                                int i8 = i2;
                                Iterator it5 = arrayList4.iterator();
                                long j3 = 0;
                                while (it5.hasNext()) {
                                    j3 += (long) ((C9534zU2) it5.next()).b;
                                }
                                long j4 = j3 / ((long) 32);
                                long jD = du2.d(j4);
                                cu2 = jD > du2.e ? new CU2("slow", arrayList2.size(), i8) : new BU2(new AU2(arrayList4, arrayList2.size(), i8, AbstractC5868ln2.s0(str).toString(), j4, jD));
                            } else {
                                cu2 = new CU2("mismatch", arrayList2.size(), i2);
                            }
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } else {
                        cu2 = new CU2("single", arrayList2.size(), i2);
                    }
                } else {
                    du2.f.clear();
                    du2.h = 0L;
                    cu2 = new CU2("off", arrayList2.size(), i2);
                }
                if (!(cu2 instanceof CU2)) {
                    if (!(cu2 instanceof BU2)) {
                        throw new C6288nN();
                    }
                    AU2 au2 = ((BU2) cu2).a;
                    if (c0317Da2 == null) {
                        return false;
                    }
                    try {
                        this.H.execute(new RunnableC0934Iz(1, ((Number) this.c.a()).longValue(), this, au2, c0317Da2));
                        nu1 = UG2.a;
                    } catch (Throwable th2) {
                        nu1 = new NU1(th2);
                    }
                    return !(nu1 instanceof NU1);
                }
                if (c0317Da2 == null || (i4 = (cu3 = (CU2) cu2).b) < 2) {
                    return false;
                }
                InterfaceC0139Bi0 interfaceC0139Bi0 = this.b;
                int i9 = cu3.c;
                String str2 = cu3.a;
                StringBuilder sbK = AbstractC1329Mu.k(i4, i9, "STT turn=joined frags=", " unsure=", " why=");
                sbK.append(str2);
                sbK.append(" ms=0");
                interfaceC0139Bi0.k(sbK.toString());
                return false;
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    @Override // defpackage.InterfaceC8130uE2
    public final boolean e() {
        return false;
    }

    @Override // defpackage.InterfaceC8130uE2
    public final boolean f(int i) {
        AN1 an1 = this.g;
        synchronized (an1) {
            if (i == an1.c && an1.d) {
                an1.i = i;
            }
        }
        return true;
    }

    @Override // defpackage.InterfaceC8130uE2
    public final boolean flush() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x009c  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b6  */
    public final void g(C1850Ru0 c1850Ru0) {
        MH0 mh0;
        MH0 mh1;
        int i;
        NH0 nh0A;
        Float fE = this.N.e();
        boolean z = fE == null || c1850Ru0.c >= fE.floatValue() - 14.0f;
        NH0 nh0 = this.M;
        float f = c1850Ru0.g;
        if (c1850Ru0.h >= 12 && z) {
            MH0 mh2 = nh0.a;
            if (mh2 != null) {
                MH0 mh3 = MH0.P;
                if ((mh2 == mh3 ? MH0.O : mh3) != mh3 ? f >= 0.1f : f <= 0.92f) {
                    if (f <= 0.7f) {
                        mh3 = f < 0.3f ? MH0.O : null;
                    }
                    if (mh3 == mh2) {
                        nh0 = NH0.a(nh0, 0);
                    }
                } else {
                    int i2 = nh0.d + 1;
                    if (i2 >= 3) {
                        if (mh2 == mh3) {
                            mh3 = MH0.O;
                        }
                        nh0 = new NH0(mh3, null, 0, 14, 0);
                    } else {
                        nh0A = NH0.a(nh0, i2);
                        nh0 = nh0A;
                    }
                }
            } else {
                if (f > 0.7f) {
                    mh1 = MH0.P;
                } else {
                    if (f < 0.3f) {
                        mh1 = MH0.O;
                    } else {
                        mh0 = null;
                    }
                    if (mh0 != null) {
                        i = nh0.b == mh0 ? 1 + nh0.c : 1;
                        if (i >= (mh0 != MH0.P ? 5 : 3)) {
                            nh0A = new NH0(mh0, null, 0, 14, 0);
                        } else {
                            nh0A = new NH0(null, mh0, i, 9, 0);
                        }
                        nh0 = nh0A;
                    }
                }
                mh0 = mh1;
                if (mh0 != null) {
                    i = nh0.b == mh0 ? 1 + nh0.c : 1;
                    if (i >= (mh0 != MH0.P ? 5 : 3)) {
                        nh0A = new NH0(mh0, null, 0, 14, 0);
                    } else {
                        nh0A = new NH0(null, mh0, i, 9, 0);
                    }
                    nh0 = nh0A;
                }
            }
        }
        if (nh0.equals(this.M)) {
            return;
        }
        Object obj = this.M.a;
        MH0 mh4 = nh0.a;
        if (mh4 != obj) {
            if (obj == null) {
                obj = "open";
            }
            this.b.k("STT language habit " + obj + " -> " + (mh4 != null ? mh4 : "open"));
        }
        this.M = nh0;
        RA0 ra0 = this.L;
        SharedPreferences.Editor editorPutString = ((SharedPreferences) ra0.Q).edit().putString("session", ((MH0) ra0.P).name()).putString("habit", mh4 != null ? mh4.name() : null);
        MH0 mh5 = nh0.b;
        editorPutString.putString("seen", mh5 != null ? mh5.name() : null).putInt("agree", nh0.c).putInt("against", nh0.d).apply();
    }

    public final void h(String str) {
        if (this.V || this.W) {
            return;
        }
        this.W = true;
        this.X = false;
        DU2 du2 = this.i;
        synchronized (du2) {
            du2.f.clear();
            du2.h = 0L;
        }
        this.b.k("STT lost (hunter) cause=REFUSED reason=" + str);
        this.a.j(2, str);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    /* JADX WARN: Code duplicated, block: B:86:0x0150  */
    public final void j(C6120mj2 c6120mj2, int i, boolean z) {
        Object nu1;
        C6682oq0 c6682oq0;
        int i2;
        char c;
        String strQ;
        Boolean bool;
        String str;
        Object objValueOf;
        ArrayList arrayList;
        if (i != 0) {
            k(c6120mj2, z);
            return;
        }
        C6950pq0 c6950pq0A = C6120mj2.a(c6120mj2, false, false);
        if (c6950pq0A == null) {
            c6950pq0A = m(c6120mj2, EnumC7218qq0.R, z);
        }
        n("no_words", c6120mj2, c6950pq0A, z);
        if (c6950pq0A == null) {
            return;
        }
        try {
            nu1 = this.a.f();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        C7862tE2 c7862tE2 = (C7862tE2) nu1;
        long jLongValue = ((Number) this.c.a()).longValue();
        if (c7862tE2 == null) {
            c = 2;
        } else {
            InterfaceC0139Bi0 interfaceC0139Bi0 = AbstractC7753sq0.a;
            boolean z2 = c7862tE2.a;
            long j = c7862tE2.b;
            long j2 = this.D;
            long j3 = j2 == 0 ? -1L : jLongValue - j2;
            boolean z3 = c7862tE2.c;
            C6388nj2 c6388nj2 = C6388nj2.a;
            C6269nI0 c6269nI0 = C6388nj2.g;
            if (c6269nI0 == null || (c6682oq0 = c6269nI0.g) == null) {
                c6682oq0 = AbstractC7753sq0.b;
            }
            if (c6950pq0A.b == EnumC7218qq0.S || z2 || z3) {
                c = 2;
            } else {
                int iC = AbstractC0094Ax.C(c6950pq0A.a);
                if (iC != 0) {
                    if (iC != 1) {
                        throw new C6288nN();
                    }
                } else if (!c6950pq0A.e && ((i2 = c6950pq0A.d) < c6682oq0.c || (c6950pq0A.c < c6682oq0.b && i2 < c6682oq0.d))) {
                    c = 2;
                }
                if (j < 0 || j > c6682oq0.m || (0 <= j3 && j3 < c6682oq0.n)) {
                    c = 2;
                } else {
                    c = 1;
                }
            }
        }
        C3302cC2 c3302cC2 = C3302cC2.a;
        boolean z4 = C3302cC2.c("heardSoundsTurn", new C5911ly1[0]) == null;
        if (c != 1 || z4) {
            strQ = null;
        } else {
            AW2 aw2 = AbstractC7753sq0.e;
            synchronized (aw2) {
                try {
                    aw2.f(jLongValue);
                    ArrayList arrayList2 = (ArrayList) aw2.Q;
                    arrayList = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((C6146mq0) it.next()).a);
                    }
                    ((ArrayList) aw2.Q).clear();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            String strQ2 = AbstractC6552oM.Q(AbstractC6552oM.C(AbstractC6552oM.d0(c6950pq0A.a(), arrayList)), " ", null, null, null, 62);
            C3302cC2 c3302cC3 = C3302cC2.a;
            String strC = C3302cC2.c("heardSoundsTurn", new C5911ly1("sounds", strQ2));
            strQ = AbstractC6552oM.Q(AbstractC0450Ei.A(new String[]{strC, strC != null ? AbstractC7186qi1.a.a(strQ2, "", true, this.b) : null}), "\n\n", null, null, null, 62);
            if (strQ.length() == 0) {
                strQ = null;
            }
        }
        InterfaceC0139Bi0 interfaceC0139Bi1 = this.b;
        if (c == 1) {
            bool = null;
            str = "TURN";
        } else if (c == 2) {
            bool = null;
            str = "CARRY";
        } else {
            if (c != 3) {
                throw null;
            }
            str = "DROP";
            bool = null;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        long j4 = c7862tE2 != null ? c7862tE2.b : -2L;
        Boolean boolValueOf = c7862tE2 != null ? Boolean.valueOf(c7862tE2.a) : bool;
        Boolean boolValueOf2 = c7862tE2 != null ? Boolean.valueOf(c7862tE2.c) : bool;
        if (c == 1) {
            objValueOf = Boolean.valueOf(strQ != null);
        } else {
            objValueOf = "-";
        }
        StringBuilder sbM = AbstractC0094Ax.m("HASI only decision=", lowerCase, " her_ms=", j4);
        sbM.append(" speaking=");
        sbM.append(boolValueOf);
        sbM.append(" waiting=");
        sbM.append(boolValueOf2);
        sbM.append(" bundle=");
        sbM.append(objValueOf);
        interfaceC0139Bi1.k(sbM.toString());
        if (strQ != null) {
            this.D = jLongValue;
            this.a.i(strQ);
        } else if (c != 3) {
            AbstractC7753sq0.e.b(c6950pq0A, jLongValue);
        }
    }

    public final Object k(C6120mj2 c6120mj2, boolean z) {
        try {
            InterfaceC0139Bi0 interfaceC0139Bi0 = AbstractC7753sq0.a;
            C6950pq0 c6950pq0A = C6120mj2.a(c6120mj2, false, true);
            if (c6950pq0A == null) {
                c6950pq0A = m(c6120mj2, EnumC7218qq0.S, z);
            }
            n("over_her", c6120mj2, c6950pq0A, z);
            if (c6950pq0A != null) {
                AbstractC7753sq0.e.b(c6950pq0A, ((Number) this.c.a()).longValue());
            }
            return UG2.a;
        } catch (Throwable th) {
            return new NU1(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:186:0x0342 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:187:0x0344 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:193:0x037e  */
    /* JADX WARN: Code duplicated, block: B:195:0x0386  */
    /* JADX WARN: Code duplicated, block: B:197:0x038c A[PHI: r6 r7
  0x038c: PHI (r6v53 int) = (r6v42 int), (r6v49 int) binds: [B:196:0x038a, B:369:0x038c] A[DONT_GENERATE, DONT_INLINE]
  0x038c: PHI (r7v17 float) = (r7v8 float), (r7v15 float) binds: [B:196:0x038a, B:369:0x038c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:198:0x0391  */
    /* JADX WARN: Code duplicated, block: B:201:0x039b  */
    /* JADX WARN: Code duplicated, block: B:205:0x03b6 A[LOOP:15: B:199:0x0395->B:205:0x03b6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:208:0x03c1 A[PHI: r24
  0x03c1: PHI (r24v11 int) = (r24v8 int), (r24v9 int) binds: [B:207:0x03bf, B:367:0x03c1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:209:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:212:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:214:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:217:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:221:0x03f1 A[LOOP:14: B:210:0x03c8->B:221:0x03f1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:224:0x0427  */
    /* JADX WARN: Code duplicated, block: B:225:0x042a  */
    /* JADX WARN: Code duplicated, block: B:228:0x0431  */
    /* JADX WARN: Code duplicated, block: B:230:0x0441  */
    /* JADX WARN: Code duplicated, block: B:231:0x0446  */
    /* JADX WARN: Code duplicated, block: B:233:0x044f  */
    /* JADX WARN: Code duplicated, block: B:235:0x0455 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:270:0x0546  */
    /* JADX WARN: Code duplicated, block: B:274:0x0558  */
    /* JADX WARN: Code duplicated, block: B:275:0x0570  */
    /* JADX WARN: Code duplicated, block: B:277:0x0573  */
    /* JADX WARN: Code duplicated, block: B:279:0x0596  */
    /* JADX WARN: Code duplicated, block: B:282:0x059d  */
    /* JADX WARN: Code duplicated, block: B:284:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:300:0x05e4 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:306:0x0615  */
    /* JADX WARN: Code duplicated, block: B:311:0x062a  */
    /* JADX WARN: Code duplicated, block: B:317:0x0637  */
    /* JADX WARN: Code duplicated, block: B:358:0x0470 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:367:0x03c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:368:0x03b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:0x038c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:370:0x03b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00f4  */
    /* JADX WARN: Instruction removed from duplicated block: B:277:0x0573, please report this as an issue */
    public final C1850Ru0 l(byte[] bArr, boolean z, InterfaceC0139Bi0 interfaceC0139Bi0) {
        long j;
        float f;
        C5911ly1 c5911ly1;
        C1954Su0 c1954Su0;
        int[] iArrNativeRun;
        C0915Iu0 c0915Iu0;
        DU2 du2;
        long length;
        float fFloatValue;
        int iIntValue;
        boolean z2;
        C5911ly1 c5911ly2;
        C5911ly1 c5911ly3;
        int i;
        int i2;
        LH0 lh0;
        C0915Iu0 c0915Iu0A;
        int i3;
        Iterable iterable;
        C3736dq0 c3736dq0;
        C9220yJ0 c9220yJ0;
        C9220yJ0 c9220yJ1;
        float[] fArr;
        int i4;
        int i5;
        int i6;
        List listSubList;
        List listSubList2;
        String strQ;
        float f2;
        Iterator it;
        String str;
        int i7;
        int i8;
        Iterator it2;
        int iA;
        boolean z3;
        float fFloatValue2;
        float f3;
        C3718dl1 c3718dl1;
        boolean z4;
        int i9 = 1;
        if (this.O == 0) {
            return null;
        }
        long jLongValue = ((Number) this.c.a()).longValue();
        int length2 = bArr.length / 2;
        float[] fArr2 = new float[length2];
        for (int i10 = 0; i10 < length2; i10++) {
            int i11 = i10 * 2;
            fArr2[i10] = ((short) ((bArr[i11] & 255) | (bArr[i11 + 1] << 8))) / 32768.0f;
        }
        float fH = Ue3.h(fArr2);
        float fC = Ue3.c(fArr2, fH);
        if (fC != 1.0f) {
            for (int i12 = 0; i12 < length2; i12++) {
                fArr2[i12] = fArr2[i12] * fC;
            }
        }
        if (this.R) {
            float[] fArrNativeRunLogprobs = HunterSttNative.nativeRunLogprobs(this.O, fArr2);
            if (fArrNativeRunLogprobs != null) {
                if (interfaceC0139Bi0 != null) {
                    interfaceC0139Bi0.k(fArrNativeRunLogprobs);
                }
                long length3 = ((long) bArr.length) / ((long) 32);
                byte[] bArr2 = AbstractC1123Ku0.a;
                float fB = AbstractC1123Ku0.b(fArrNativeRunLogprobs, this.P, this.Q);
                int i13 = this.P;
                List list = this.Q;
                int i14 = i13 + 1;
                if (i13 <= 0 || fArrNativeRunLogprobs.length % i14 != 0) {
                    i = 1;
                    i2 = 0;
                } else {
                    int length4 = fArrNativeRunLogprobs.length / i14;
                    int i15 = -1;
                    int i16 = 0;
                    int i17 = 0;
                    while (i16 < length4) {
                        int i18 = length4;
                        int i19 = i9;
                        int i20 = 0;
                        while (i19 < i14) {
                            int i21 = i16 * i14;
                            if (fArrNativeRunLogprobs[i21 + i19] > fArrNativeRunLogprobs[i21 + i20]) {
                                i20 = i19;
                            }
                            i19++;
                            i14 = i14;
                        }
                        int i22 = i14;
                        if (i20 != i13 && i20 != i15 && !AbstractC1123Ku0.h((String) AbstractC6552oM.L(i20, list))) {
                            i17++;
                        }
                        i16++;
                        i15 = i20;
                        i9 = 1;
                        length4 = i18;
                        i14 = i22;
                    }
                    i = i9;
                    i2 = i17;
                }
                NH0 nh0 = this.M;
                MH0 mh0 = nh0.a;
                if (mh0 != null) {
                    if (nh0.d < i || i2 < 12) {
                        z4 = false;
                    } else {
                        MH0 mh1 = MH0.P;
                        if ((mh0 == mh1 ? MH0.O : mh1) != mh1 ? fB >= 0.1f : fB <= 0.92f) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                    }
                    if (z4) {
                        MH0 mh2 = MH0.P;
                        mh0 = mh0 == mh2 ? MH0.O : mh2;
                    }
                    lh0 = new LH0(mh0, true);
                } else if (i2 < 12) {
                    lh0 = new LH0(this.K, false);
                } else {
                    lh0 = new LH0(fB > 0.7f ? MH0.P : MH0.O, false);
                }
                byte[] bArr3 = AbstractC1123Ku0.a;
                int i23 = this.P;
                List list2 = this.Q;
                PV2 pv2 = z ? this.S : null;
                LW1 lw1 = z ? new LW1((C3718dl1) ((InterfaceC0035Ai0) this.T.Q).a(), 26) : null;
                boolean z5 = lh0.a == MH0.P;
                C1019Ju0 c1019Ju0 = new C1019Ju0(z5 ? (byte) 2 : (byte) 3, lh0.b ? 20.0f : 3.0f);
                C0915Iu0 c0915Iu0D = AbstractC1123Ku0.d(fArrNativeRunLogprobs, i23, list2, c1019Ju0);
                if (c0915Iu0D != null) {
                    C0915Iu0 c0915Iu0A2 = C0915Iu0.a(c0915Iu0D, null, z5, null, 0, 55);
                    if (pv2 == null) {
                        i2 = i2;
                        fB = fB;
                        f = fC;
                        j = jLongValue;
                        fArr2 = fArr2;
                    } else {
                        int i24 = i23 + 1;
                        float[] fArr3 = new float[i24];
                        f = fC;
                        int i25 = 0;
                        while (true) {
                            byte[] bArr4 = AbstractC1123Ku0.a;
                            if (i25 >= i24) {
                                break;
                            }
                            int i26 = i24;
                            long j2 = jLongValue;
                            fArr3[i25] = AbstractC1123Ku0.f((String) AbstractC6552oM.L(i25, list2)) == c1019Ju0.a ? c1019Ju0.b : 0.0f;
                            i25++;
                            i24 = i26;
                            jLongValue = j2;
                        }
                        j = jLongValue;
                        C8999xV c8999xVE = BV.e(fArrNativeRunLogprobs, i23, list2, pv2, fArr3, new C1018Ju(null, null, 1, false, 1));
                        if (c8999xVE == null) {
                            i2 = i2;
                            fB = fB;
                            fArr2 = fArr2;
                            c3736dq0 = null;
                        } else {
                            C9267yV c9267yV = (C9267yV) AbstractC6552oM.K(c8999xVE.a);
                            String str2 = c9267yV != null ? c9267yV.a : null;
                            if (str2 == null) {
                                str2 = "";
                            }
                            ArrayList arrayListE = C8289uq0.E(str2);
                            C3718dl1 c3718dl2 = (lw1 == null || (c3718dl1 = (C3718dl1) lw1.P) == null || c3718dl1.d <= 0) ? null : c3718dl1;
                            if (c3718dl2 != null && !arrayListE.isEmpty()) {
                                Iterator it3 = arrayListE.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        String str3 = (String) it3.next();
                                        int i27 = PV2.l;
                                        Iterator it4 = it3;
                                        if (!(pv2.c(Hg3.a(str3)) != null)) {
                                            C8999xV c8999xVE2 = BV.e(fArrNativeRunLogprobs, i23, list2, pv2, fArr3, new C1018Ju(c3718dl2, null, 0, false, 12));
                                            if (c8999xVE2 != null) {
                                                C9267yV c9267yV2 = (C9267yV) AbstractC6552oM.K(c8999xVE2.a);
                                                String str4 = c9267yV2 != null ? c9267yV2.a : null;
                                                if (str4 == null) {
                                                    str4 = "";
                                                }
                                                ArrayList arrayListE2 = C8289uq0.E(str4);
                                                if (!arrayListE.equals(arrayListE2) && !arrayListE.isEmpty() && !arrayListE2.isEmpty()) {
                                                    if (arrayListE.size() > 400 || arrayListE2.size() > 400) {
                                                        c9220yJ0 = new C9220yJ0(arrayListE, 0);
                                                    } else {
                                                        int size = arrayListE.size();
                                                        int size2 = arrayListE2.size();
                                                        int i28 = size + 1;
                                                        int[][] iArr = new int[i28][];
                                                        for (int i29 = 0; i29 < i28; i29++) {
                                                            iArr[i29] = new int[size2 + 1];
                                                        }
                                                        int i30 = -1;
                                                        for (int i31 = size - 1; i30 < i31; i31 += i30) {
                                                            int i32 = size2 - 1;
                                                            while (i30 < i32) {
                                                                iArr[i31][i32] = AbstractC2894ag3.b(arrayListE.get(i31), arrayListE2.get(i32)) ? iArr[i31 + 1][i32 + 1] + 1 : Math.max(iArr[i31 + 1][i32], iArr[i31][i32 + 1]);
                                                                i32--;
                                                                i30 = -1;
                                                            }
                                                        }
                                                        ArrayList arrayList = new ArrayList(size);
                                                        int i33 = 0;
                                                        int i34 = 0;
                                                        int i35 = 0;
                                                        while (true) {
                                                            if (i33 >= size && i34 >= size2) {
                                                                break;
                                                            }
                                                            if (i33 >= size || i34 >= size2) {
                                                                fArr = fArr2;
                                                                i4 = i33;
                                                                i5 = i34;
                                                                while (true) {
                                                                    if (i4 < size && i5 >= size2) {
                                                                        i2 = i2;
                                                                        break;
                                                                    }
                                                                    if (i4 >= size && i5 < size2) {
                                                                        i2 = i2;
                                                                        if (AbstractC2894ag3.b(arrayListE.get(i4), arrayListE2.get(i5))) {
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        i2 = i2;
                                                                    }
                                                                    i6 = i5;
                                                                    fB = fB;
                                                                    if (i6 < size2 || (i4 < size && iArr[i4 + 1][i6] >= iArr[i4][i6 + 1])) {
                                                                        i4++;
                                                                        i5 = i6;
                                                                    } else {
                                                                        i5 = i6 + 1;
                                                                    }
                                                                }
                                                                listSubList = arrayListE.subList(i33, i4);
                                                                listSubList2 = arrayListE2.subList(i34, i5);
                                                                strQ = AbstractC6552oM.Q(listSubList2, "", null, null, null, 62);
                                                                if (!listSubList.isEmpty()) {
                                                                    i34 = i5;
                                                                    f2 = fB;
                                                                } else if (!listSubList2.isEmpty()) {
                                                                    if (listSubList.isEmpty()) {
                                                                        i8 = i5;
                                                                        f2 = fB;
                                                                        if (listSubList2.isEmpty()) {
                                                                            i34 = i8;
                                                                            fFloatValue2 = Float.valueOf(Z93.m(Z93.i(Z93.g(AbstractC6552oM.Q(listSubList, "", null, null, null, 62))), Z93.i(Z93.g(strQ)))).floatValue();
                                                                            if (strQ.length() <= 4) {
                                                                                f3 = 0.75f;
                                                                            } else {
                                                                                f3 = 0.6f;
                                                                            }
                                                                            if (fFloatValue2 >= f3) {
                                                                                arrayList.addAll(listSubList2);
                                                                                i35++;
                                                                            }
                                                                        } else {
                                                                            it2 = listSubList2.iterator();
                                                                            while (true) {
                                                                                if (it2.hasNext()) {
                                                                                    iA = c3718dl2.a(0, (String) it2.next());
                                                                                    i34 = i8;
                                                                                    if (iA > 0 || !c3718dl2.c[iA]) {
                                                                                        z3 = false;
                                                                                    } else {
                                                                                        z3 = true;
                                                                                    }
                                                                                    if (!Boolean.valueOf(z3).booleanValue()) {
                                                                                        i8 = i34;
                                                                                    }
                                                                                } else {
                                                                                    i34 = i8;
                                                                                    fFloatValue2 = Float.valueOf(Z93.m(Z93.i(Z93.g(AbstractC6552oM.Q(listSubList, "", null, null, null, 62))), Z93.i(Z93.g(strQ)))).floatValue();
                                                                                    if (strQ.length() <= 4) {
                                                                                        f3 = 0.75f;
                                                                                    } else {
                                                                                        f3 = 0.6f;
                                                                                    }
                                                                                    if (fFloatValue2 >= f3) {
                                                                                        arrayList.addAll(listSubList2);
                                                                                        i35++;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        it = listSubList.iterator();
                                                                        while (true) {
                                                                            if (it.hasNext()) {
                                                                                str = (String) it.next();
                                                                                int i36 = PV2.l;
                                                                                i7 = i5;
                                                                                f2 = fB;
                                                                                if (pv2.c(Hg3.a(str)) != null) {
                                                                                    i34 = i7;
                                                                                } else {
                                                                                    fB = f2;
                                                                                    i5 = i7;
                                                                                }
                                                                            } else {
                                                                                i8 = i5;
                                                                                f2 = fB;
                                                                                if (listSubList2.isEmpty()) {
                                                                                    i34 = i8;
                                                                                    fFloatValue2 = Float.valueOf(Z93.m(Z93.i(Z93.g(AbstractC6552oM.Q(listSubList, "", null, null, null, 62))), Z93.i(Z93.g(strQ)))).floatValue();
                                                                                    if (strQ.length() <= 4) {
                                                                                        f3 = 0.75f;
                                                                                    } else {
                                                                                        f3 = 0.6f;
                                                                                    }
                                                                                    if (fFloatValue2 >= f3) {
                                                                                        arrayList.addAll(listSubList2);
                                                                                        i35++;
                                                                                    }
                                                                                } else {
                                                                                    it2 = listSubList2.iterator();
                                                                                    while (true) {
                                                                                        if (it2.hasNext()) {
                                                                                            iA = c3718dl2.a(0, (String) it2.next());
                                                                                            i34 = i8;
                                                                                            if (iA > 0) {
                                                                                                z3 = false;
                                                                                            } else {
                                                                                                z3 = false;
                                                                                            }
                                                                                            if (!Boolean.valueOf(z3).booleanValue()) {
                                                                                                i8 = i34;
                                                                                            }
                                                                                        } else {
                                                                                            i34 = i8;
                                                                                            fFloatValue2 = Float.valueOf(Z93.m(Z93.i(Z93.g(AbstractC6552oM.Q(listSubList, "", null, null, null, 62))), Z93.i(Z93.g(strQ)))).floatValue();
                                                                                            if (strQ.length() <= 4) {
                                                                                                f3 = 0.75f;
                                                                                            } else {
                                                                                                f3 = 0.6f;
                                                                                            }
                                                                                            if (fFloatValue2 >= f3) {
                                                                                                arrayList.addAll(listSubList2);
                                                                                                i35++;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    i33 = i4;
                                                                    fArr2 = fArr;
                                                                    i2 = i2;
                                                                    fB = f2;
                                                                } else {
                                                                    i34 = i5;
                                                                    f2 = fB;
                                                                }
                                                                arrayList.addAll(listSubList);
                                                                i33 = i4;
                                                                fArr2 = fArr;
                                                                i2 = i2;
                                                                fB = f2;
                                                            } else {
                                                                fArr = fArr2;
                                                                if (AbstractC2894ag3.b(arrayListE.get(i33), arrayListE2.get(i34))) {
                                                                    arrayList.add(arrayListE.get(i33));
                                                                    i33++;
                                                                    i34++;
                                                                    fArr2 = fArr;
                                                                } else {
                                                                    i4 = i33;
                                                                    i5 = i34;
                                                                    while (true) {
                                                                        if (i4 < size) {
                                                                            if (i4 >= size) {
                                                                                i2 = i2;
                                                                            } else {
                                                                                i2 = i2;
                                                                            }
                                                                            i6 = i5;
                                                                            fB = fB;
                                                                            if (i6 < size2) {
                                                                            }
                                                                            i4++;
                                                                            i5 = i6;
                                                                        } else {
                                                                            if (i4 >= size) {
                                                                                i2 = i2;
                                                                            } else {
                                                                                i2 = i2;
                                                                            }
                                                                            i6 = i5;
                                                                            fB = fB;
                                                                            if (i6 < size2) {
                                                                            }
                                                                            i4++;
                                                                            i5 = i6;
                                                                        }
                                                                    }
                                                                    listSubList = arrayListE.subList(i33, i4);
                                                                    listSubList2 = arrayListE2.subList(i34, i5);
                                                                    strQ = AbstractC6552oM.Q(listSubList2, "", null, null, null, 62);
                                                                    if (!listSubList.isEmpty()) {
                                                                        i34 = i5;
                                                                        f2 = fB;
                                                                    } else if (!listSubList2.isEmpty()) {
                                                                        if (listSubList.isEmpty()) {
                                                                            i8 = i5;
                                                                            f2 = fB;
                                                                            if (listSubList2.isEmpty()) {
                                                                                i34 = i8;
                                                                                fFloatValue2 = Float.valueOf(Z93.m(Z93.i(Z93.g(AbstractC6552oM.Q(listSubList, "", null, null, null, 62))), Z93.i(Z93.g(strQ)))).floatValue();
                                                                                if (strQ.length() <= 4) {
                                                                                    f3 = 0.75f;
                                                                                } else {
                                                                                    f3 = 0.6f;
                                                                                }
                                                                                if (fFloatValue2 >= f3) {
                                                                                    arrayList.addAll(listSubList2);
                                                                                    i35++;
                                                                                }
                                                                            } else {
                                                                                it2 = listSubList2.iterator();
                                                                                while (true) {
                                                                                    if (it2.hasNext()) {
                                                                                        iA = c3718dl2.a(0, (String) it2.next());
                                                                                        i34 = i8;
                                                                                        if (iA > 0) {
                                                                                            z3 = false;
                                                                                        } else {
                                                                                            z3 = false;
                                                                                        }
                                                                                        if (!Boolean.valueOf(z3).booleanValue()) {
                                                                                            i8 = i34;
                                                                                        }
                                                                                    } else {
                                                                                        i34 = i8;
                                                                                        fFloatValue2 = Float.valueOf(Z93.m(Z93.i(Z93.g(AbstractC6552oM.Q(listSubList, "", null, null, null, 62))), Z93.i(Z93.g(strQ)))).floatValue();
                                                                                        if (strQ.length() <= 4) {
                                                                                            f3 = 0.75f;
                                                                                        } else {
                                                                                            f3 = 0.6f;
                                                                                        }
                                                                                        if (fFloatValue2 >= f3) {
                                                                                            arrayList.addAll(listSubList2);
                                                                                            i35++;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            it = listSubList.iterator();
                                                                            while (true) {
                                                                                if (it.hasNext()) {
                                                                                    str = (String) it.next();
                                                                                    int i37 = PV2.l;
                                                                                    i7 = i5;
                                                                                    f2 = fB;
                                                                                    if (pv2.c(Hg3.a(str)) != null) {
                                                                                        i34 = i7;
                                                                                    } else {
                                                                                        fB = f2;
                                                                                        i5 = i7;
                                                                                    }
                                                                                } else {
                                                                                    i8 = i5;
                                                                                    f2 = fB;
                                                                                    if (listSubList2.isEmpty()) {
                                                                                        i34 = i8;
                                                                                        fFloatValue2 = Float.valueOf(Z93.m(Z93.i(Z93.g(AbstractC6552oM.Q(listSubList, "", null, null, null, 62))), Z93.i(Z93.g(strQ)))).floatValue();
                                                                                        if (strQ.length() <= 4) {
                                                                                            f3 = 0.75f;
                                                                                        } else {
                                                                                            f3 = 0.6f;
                                                                                        }
                                                                                        if (fFloatValue2 >= f3) {
                                                                                            arrayList.addAll(listSubList2);
                                                                                            i35++;
                                                                                        }
                                                                                    } else {
                                                                                        it2 = listSubList2.iterator();
                                                                                        while (true) {
                                                                                            if (it2.hasNext()) {
                                                                                                iA = c3718dl2.a(0, (String) it2.next());
                                                                                                i34 = i8;
                                                                                                if (iA > 0) {
                                                                                                    z3 = false;
                                                                                                } else {
                                                                                                    z3 = false;
                                                                                                }
                                                                                                if (!Boolean.valueOf(z3).booleanValue()) {
                                                                                                    i8 = i34;
                                                                                                }
                                                                                            } else {
                                                                                                i34 = i8;
                                                                                                fFloatValue2 = Float.valueOf(Z93.m(Z93.i(Z93.g(AbstractC6552oM.Q(listSubList, "", null, null, null, 62))), Z93.i(Z93.g(strQ)))).floatValue();
                                                                                                if (strQ.length() <= 4) {
                                                                                                    f3 = 0.75f;
                                                                                                } else {
                                                                                                    f3 = 0.6f;
                                                                                                }
                                                                                                if (fFloatValue2 >= f3) {
                                                                                                    arrayList.addAll(listSubList2);
                                                                                                    i35++;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        i33 = i4;
                                                                        fArr2 = fArr;
                                                                        i2 = i2;
                                                                        fB = f2;
                                                                    } else {
                                                                        i34 = i5;
                                                                        f2 = fB;
                                                                    }
                                                                    arrayList.addAll(listSubList);
                                                                    i33 = i4;
                                                                    fArr2 = fArr;
                                                                    i2 = i2;
                                                                    fB = f2;
                                                                }
                                                            }
                                                        }
                                                        c9220yJ1 = new C9220yJ0(arrayList, i35);
                                                        i2 = i2;
                                                        fB = fB;
                                                        fArr2 = fArr2;
                                                    }
                                                    List list3 = c9220yJ1.a;
                                                    i3 = c9220yJ1.b;
                                                    iterable = list3;
                                                    break;
                                                }
                                                c9220yJ0 = new C9220yJ0(arrayListE, 0);
                                                c9220yJ1 = c9220yJ0;
                                                List list4 = c9220yJ1.a;
                                                i3 = c9220yJ1.b;
                                                iterable = list4;
                                                break;
                                            }
                                        } else {
                                            it3 = it4;
                                        }
                                    }
                                    i2 = i2;
                                    fB = fB;
                                    fArr2 = fArr2;
                                    i3 = 0;
                                    iterable = arrayListE;
                                    break;
                                }
                            }
                            i2 = i2;
                            fB = fB;
                            fArr2 = fArr2;
                            i3 = 0;
                            iterable = arrayListE;
                            break;
                            ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(iterable, 10));
                            Iterator it5 = iterable.iterator();
                            while (it5.hasNext()) {
                                arrayList2.add(AbstractC1123Ku0.i((String) it5.next()));
                            }
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj : arrayList2) {
                                if (((String) obj).length() > 0) {
                                    arrayList3.add(obj);
                                }
                            }
                            c3736dq0 = new C3736dq0(AbstractC6552oM.Q(arrayList3, " ", null, null, null, 62), null, i3);
                        }
                        if (c3736dq0 != null) {
                            c3736dq0.getClass();
                            c0915Iu0A = C0915Iu0.a(c0915Iu0A2, c3736dq0.b, false, null, c3736dq0.a, 14);
                        }
                    }
                    c0915Iu0A = c0915Iu0A2;
                } else {
                    i2 = i2;
                    fB = fB;
                    f = fC;
                    j = jLongValue;
                    fArr2 = fArr2;
                    c0915Iu0A = null;
                }
                c5911ly1 = c0915Iu0A != null ? new C5911ly1(c0915Iu0A, new C5911ly1(Float.valueOf(fB), Integer.valueOf(i2))) : null;
                if (c5911ly1 != null || (c0915Iu0 = (C0915Iu0) c5911ly1.O) == null) {
                    c1954Su0 = this;
                    iArrNativeRun = HunterSttNative.nativeRun(c1954Su0.O, fArr2, c1954Su0.P);
                    if (iArrNativeRun != null) {
                        byte[] bArr5 = AbstractC1123Ku0.a;
                        c0915Iu0 = new C0915Iu0(AbstractC1123Ku0.c(iArrNativeRun, c1954Su0.Q), HunterSttNative.nativeLastConfidence(c1954Su0.O), 0, 60);
                    } else {
                        c0915Iu0 = null;
                    }
                } else {
                    c1954Su0 = this;
                }
                if (c0915Iu0 == null) {
                    int i38 = c1954Su0.U + 1;
                    c1954Su0.U = i38;
                    c1954Su0.b.k("STT hunter run failed (" + i38 + " in a row)");
                    if (c1954Su0.U >= 3) {
                        return null;
                    }
                    c1954Su0.h("model runs keep failing");
                    return null;
                }
                c1954Su0.U = 0;
                du2 = c1954Su0.i;
                length = ((long) bArr.length) / ((long) 32);
                long jLongValue2 = ((Number) c1954Su0.c.a()).longValue() - j;
                synchronized (du2) {
                    if (length < 1000 && jLongValue2 > 0) {
                        du2.i.h(Double.valueOf(jLongValue2 / length));
                        while (true) {
                            C8791wi c8791wi = du2.i;
                            if (c8791wi.Q <= 5) {
                                break;
                            }
                            c8791wi.o();
                        }
                    }
                }
                String str5 = c0915Iu0.a;
                float f4 = c0915Iu0.b;
                float fLog10 = (float) (Math.log10(Math.max(f, 1.0E-6f)) * ((double) 20));
                int i39 = c0915Iu0.c;
                boolean z6 = c0915Iu0.d;
                if (c5911ly1 != null || (c5911ly3 = (C5911ly1) c5911ly1.P) == null) {
                    fFloatValue = 0.0f;
                } else {
                    fFloatValue = ((Number) c5911ly3.O).floatValue();
                }
                if (c5911ly1 != null || (c5911ly2 = (C5911ly1) c5911ly1.P) == null) {
                    iIntValue = 0;
                } else {
                    iIntValue = ((Number) c5911ly2.P).intValue();
                }
                if (z || c5911ly1 == null || c1954Su0.S == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                c0915Iu0.getClass();
                return new C1850Ru0(str5, f4, fH, fLog10, i39, z6, fFloatValue, iIntValue, z2, null, c0915Iu0.e);
            }
            fH = fH;
            f = fC;
            j = jLongValue;
            fArr2 = fArr2;
        } else {
            fH = fH;
            j = jLongValue;
            fArr2 = fArr2;
            f = fC;
        }
        if (c5911ly1 != null) {
            c1954Su0 = this;
            iArrNativeRun = HunterSttNative.nativeRun(c1954Su0.O, fArr2, c1954Su0.P);
            if (iArrNativeRun != null) {
                byte[] bArr6 = AbstractC1123Ku0.a;
                c0915Iu0 = new C0915Iu0(AbstractC1123Ku0.c(iArrNativeRun, c1954Su0.Q), HunterSttNative.nativeLastConfidence(c1954Su0.O), 0, 60);
            } else {
                c0915Iu0 = null;
            }
        } else {
            c1954Su0 = this;
            iArrNativeRun = HunterSttNative.nativeRun(c1954Su0.O, fArr2, c1954Su0.P);
            if (iArrNativeRun != null) {
                byte[] bArr7 = AbstractC1123Ku0.a;
                c0915Iu0 = new C0915Iu0(AbstractC1123Ku0.c(iArrNativeRun, c1954Su0.Q), HunterSttNative.nativeLastConfidence(c1954Su0.O), 0, 60);
            } else {
                c0915Iu0 = null;
            }
        }
        if (c0915Iu0 == null) {
            int i310 = c1954Su0.U + 1;
            c1954Su0.U = i310;
            c1954Su0.b.k("STT hunter run failed (" + i310 + " in a row)");
            if (c1954Su0.U >= 3) {
                return null;
            }
            c1954Su0.h("model runs keep failing");
            return null;
        }
        c1954Su0.U = 0;
        du2 = c1954Su0.i;
        length = ((long) bArr.length) / ((long) 32);
        long jLongValue3 = ((Number) c1954Su0.c.a()).longValue() - j;
        synchronized (du2) {
            if (length < 1000) {
            }
            String str6 = c0915Iu0.a;
            float f5 = c0915Iu0.b;
            float fLog11 = (float) (Math.log10(Math.max(f, 1.0E-6f)) * ((double) 20));
            int i311 = c0915Iu0.c;
            boolean z7 = c0915Iu0.d;
            if (c5911ly1 != null) {
                fFloatValue = 0.0f;
            } else {
                fFloatValue = 0.0f;
            }
            if (c5911ly1 != null) {
                iIntValue = 0;
            } else {
                iIntValue = 0;
            }
            if (z) {
                z2 = false;
            } else {
                z2 = false;
            }
            c0915Iu0.getClass();
            return new C1850Ru0(str6, f5, fH, fLog11, i311, z7, fFloatValue, iIntValue, z2, null, c0915Iu0.e);
        }
    }

    public final void n(String str, C6120mj2 c6120mj2, C6950pq0 c6950pq0, boolean z) {
        String str2 = Float.isNaN(c6120mj2.d) ? "-" : String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c6120mj2.d)}, 1));
        String str3 = Float.isNaN(c6120mj2.e) ? "-" : String.format(Locale.ROOT, "%.3f", Arrays.copyOf(new Object[]{Float.valueOf(c6120mj2.e)}, 1));
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.b;
        long j = c6120mj2.b;
        int size = c6120mj2.a.size();
        int i = c6120mj2.c;
        C6388nj2 c6388nj2 = C6388nj2.a;
        int i2 = C6388nj2.i;
        Object obj = c6950pq0 == null ? "none" : c6950pq0;
        StringBuilder sbM = AbstractC0094Ax.m("HASI ", str, " clip_ms=", j);
        sbM.append(" windows=");
        sbM.append(size);
        sbM.append(" late=");
        sbM.append(i);
        sbM.append(" skipped=");
        sbM.append(i2);
        sbM.append(" best=");
        sbM.append(str2);
        sbM.append(" head=");
        sbM.append(str3);
        sbM.append(" stt_laugh=");
        sbM.append(z);
        sbM.append(" sound=");
        sbM.append(obj);
        interfaceC0139Bi0.k(sbM.toString());
        if ((c6950pq0 != null ? c6950pq0.a : 0) == 1) {
            try {
                InterfaceC0139Bi0 interfaceC0139Bi1 = AbstractC7753sq0.a;
                InterfaceC0139Bi0 interfaceC0139Bi2 = AbstractC7753sq0.a;
                if (interfaceC0139Bi2 != null) {
                    interfaceC0139Bi2.k(c6950pq0.b);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final void o(C6120mj2 c6120mj2, String str) {
        if (c6120mj2 != null) {
            InterfaceC0139Bi0 interfaceC0139Bi0 = AbstractC7753sq0.a;
            try {
                C6950pq0 c6950pq0A = C6120mj2.a(c6120mj2, true, false);
                if (c6950pq0A != null) {
                    AbstractC7753sq0.e.s(str, c6950pq0A, ((Number) this.c.a()).longValue());
                }
                n("words", c6120mj2, c6950pq0A, false);
            } catch (Throwable unused) {
            }
        }
    }
}
