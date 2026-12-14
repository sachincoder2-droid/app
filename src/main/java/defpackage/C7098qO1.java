package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.security.MessageDigest;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: qO1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C7098qO1 implements HS2, JS2 {
    public static final List x = Collections.singletonList(FM1.HTTP_1_1);
    public final AbstractC6106mg3 a;
    public final Random b;
    public final long c;
    public final long e;
    public final String f;
    public C4420gO1 g;
    public C6830pO1 h;
    public KS2 i;
    public LS2 j;
    public final C2584Yv2 k;
    public String l;
    public C5222jO1 m;
    public long p;
    public boolean q;
    public String s;
    public boolean t;
    public int u;
    public int v;
    public boolean w;
    public IS2 d = null;
    public final ArrayDeque n = new ArrayDeque();
    public final ArrayDeque o = new ArrayDeque();
    public int r = -1;

    public C7098qO1(C2688Zv2 c2688Zv2, LT1 lt1, AbstractC6106mg3 abstractC6106mg3, Random random, long j, long j2) {
        this.a = abstractC6106mg3;
        this.b = random;
        this.c = j;
        this.e = j2;
        this.k = c2688Zv2.f();
        String str = lt1.b;
        if (!"GET".equals(str)) {
            throw new IllegalArgumentException(AbstractC1329Mu.h("Request must be GET: ", str).toString());
        }
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        this.f = C7191qj1.B(bArr).a();
    }

    public final void a() {
        this.g.d();
    }

    public final void b(GU1 gu1, Z70 z70) {
        int i = gu1.R;
        if (i != 101) {
            StringBuilder sb = new StringBuilder("Expected HTTP 101 response but was '");
            sb.append(i);
            sb.append(' ');
            throw new ProtocolException(AbstractC6079mb1.g(sb, gu1.Q, '\''));
        }
        C2558Yp0 c2558Yp0 = gu1.T;
        String strD = c2558Yp0.d("Connection");
        if (strD == null) {
            strD = null;
        }
        if (!"Upgrade".equalsIgnoreCase(strD)) {
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + strD + '\'');
        }
        String strD2 = c2558Yp0.d("Upgrade");
        if (strD2 == null) {
            strD2 = null;
        }
        if (!"websocket".equalsIgnoreCase(strD2)) {
            throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + strD2 + '\'');
        }
        String strD3 = c2558Yp0.d("Sec-WebSocket-Accept");
        String str = strD3 != null ? strD3 : null;
        byte[] bytes = NK.h(new StringBuilder(), this.f, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").getBytes(SD.a);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        messageDigest.update(bytes, 0, bytes.length);
        String strA = new C1849Ru(messageDigest.digest()).a();
        if (AbstractC2894ag3.b(strA, str)) {
            if (z70 == null) {
                throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
            }
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + strA + "' but was '" + str + '\'');
    }

    public final boolean c(int i, String str) {
        String str2;
        synchronized (this) {
            C1849Ru c1849Ru = null;
            try {
                if (i < 1000 || i >= 5000) {
                    str2 = "Code must be in range [1000,5000): " + i;
                } else if ((1004 > i || i >= 1007) && (1015 > i || i >= 3000)) {
                    str2 = null;
                } else {
                    str2 = "Code " + i + " is reserved and may not be used.";
                }
                if (str2 != null) {
                    throw new IllegalArgumentException(str2.toString());
                }
                if (str != null) {
                    byte[] bytes = str.getBytes(SD.a);
                    c1849Ru = new C1849Ru(bytes);
                    c1849Ru.Q = str;
                    if (bytes.length > 123) {
                        throw new IllegalArgumentException("reason.size() > 123: ".concat(str).toString());
                    }
                }
                if (!this.t && !this.q) {
                    this.q = true;
                    this.o.add(new C6294nO1(i, c1849Ru));
                    h();
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(Exception exc, GU1 gu1) {
        synchronized (this) {
            if (this.t) {
                return;
            }
            this.t = true;
            C5222jO1 c5222jO1 = this.m;
            this.m = null;
            KS2 ks2 = this.i;
            this.i = null;
            LS2 ls2 = this.j;
            this.j = null;
            this.k.e();
            try {
                this.a.g(this, exc, gu1);
            } finally {
                if (c5222jO1 != null) {
                    AbstractC5471kJ2.d(c5222jO1);
                }
                if (ks2 != null) {
                    AbstractC5471kJ2.d(ks2);
                }
                if (ls2 != null) {
                    AbstractC5471kJ2.d(ls2);
                }
            }
        }
    }

    public final void e(String str, C5222jO1 c5222jO1) {
        IS2 is2 = this.d;
        synchronized (this) {
            try {
                this.l = str;
                this.m = c5222jO1;
                this.j = new LS2((C3082bO1) c5222jO1.P, this.b, is2.a, is2.c, this.e);
                this.h = new C6830pO1(this);
                long j = this.c;
                if (j != 0) {
                    long nanos = TimeUnit.MILLISECONDS.toNanos(j);
                    this.k.c(new C2258Vs0(str.concat(" ping"), this, nanos, 1), nanos);
                }
                if (!this.o.isEmpty()) {
                    h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.i = new KS2((C3349cO1) c5222jO1.O, this, is2.a, is2.e);
    }

    public final void f() {
        while (this.r == -1) {
            KS2 ks2 = this.i;
            ks2.d();
            if (ks2.W) {
                ks2.c();
            } else {
                int i = ks2.T;
                if (i != 1 && i != 2) {
                    byte[] bArr = AbstractC5471kJ2.a;
                    throw new ProtocolException("Unknown opcode: ".concat(Integer.toHexString(i)));
                }
                while (true) {
                    if (!ks2.S) {
                        long j = ks2.U;
                        C0702Gt c0702Gt = ks2.Z;
                        if (j > 0) {
                            ks2.O.n0(c0702Gt, j);
                        }
                        if (ks2.V) {
                            if (ks2.X) {
                                C0544Ff1 c0544Ff1 = ks2.a0;
                                if (c0544Ff1 == null) {
                                    c0544Ff1 = new C0544Ff1(ks2.R, 1);
                                    ks2.a0 = c0544Ff1;
                                }
                                C0702Gt c0702Gt2 = c0544Ff1.Q;
                                if (c0702Gt2.P != 0) {
                                    throw new IllegalArgumentException("Failed requirement.".toString());
                                }
                                Inflater inflater = (Inflater) c0544Ff1.R;
                                if (c0544Ff1.P) {
                                    inflater.reset();
                                }
                                c0702Gt2.S(c0702Gt);
                                c0702Gt2.s0(65535);
                                long bytesRead = inflater.getBytesRead() + c0702Gt2.P;
                                do {
                                    ((CA0) c0544Ff1.S).c(c0702Gt, Long.MAX_VALUE);
                                } while (inflater.getBytesRead() < bytesRead);
                            }
                            JS2 js2 = ks2.P;
                            if (i != 1) {
                                C7098qO1 c7098qO1 = (C7098qO1) js2;
                                c7098qO1.a.h(c7098qO1, c0702Gt.o(c0702Gt.P));
                                break;
                            } else {
                                C7098qO1 c7098qO2 = (C7098qO1) js2;
                                c7098qO2.a.i(c7098qO2, c0702Gt.Q());
                                break;
                            }
                        }
                        while (!ks2.S) {
                            ks2.d();
                            if (!ks2.W) {
                                break;
                            } else {
                                ks2.c();
                            }
                        }
                        if (ks2.T != 0) {
                            int i2 = ks2.T;
                            byte[] bArr2 = AbstractC5471kJ2.a;
                            throw new ProtocolException("Expected continuation opcode. Got: ".concat(Integer.toHexString(i2)));
                        }
                    } else {
                        throw new IOException("closed");
                    }
                }
            }
        }
    }

    public final synchronized long g() {
        return this.p;
    }

    public final void h() {
        byte[] bArr = AbstractC5471kJ2.a;
        C6830pO1 c6830pO1 = this.h;
        if (c6830pO1 != null) {
            this.k.c(c6830pO1, 0L);
        }
    }

    public final synchronized boolean i(int i, C1849Ru c1849Ru) {
        if (!this.t && !this.q) {
            long j = this.p;
            byte[] bArr = c1849Ru.O;
            if (((long) bArr.length) + j > 16777216) {
                c(1001, null);
                return false;
            }
            this.p = j + ((long) bArr.length);
            this.o.add(new C6562oO1(i, c1849Ru));
            h();
            return true;
        }
        return false;
    }

    public final boolean j(String str) {
        C1849Ru c1849Ru = new C1849Ru(str.getBytes(SD.a));
        c1849Ru.Q = str;
        return i(1, c1849Ru);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0076 A[Catch: all -> 0x007f, TRY_ENTER, TryCatch #3 {all -> 0x007f, blocks: (B:28:0x0076, B:31:0x0082, B:33:0x0086, B:34:0x008f, B:36:0x009c, B:39:0x00a0, B:40:0x00a1, B:41:0x00a2, B:43:0x00a6, B:73:0x0119, B:75:0x011d, B:84:0x0133, B:85:0x0135, B:61:0x00ce, B:65:0x00f3, B:66:0x00fc, B:62:0x00e2, B:67:0x00fd, B:69:0x0107, B:70:0x010e, B:86:0x0136, B:87:0x013b, B:72:0x0116, B:35:0x0090), top: B:102:0x0074, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0082 A[Catch: all -> 0x007f, TryCatch #3 {all -> 0x007f, blocks: (B:28:0x0076, B:31:0x0082, B:33:0x0086, B:34:0x008f, B:36:0x009c, B:39:0x00a0, B:40:0x00a1, B:41:0x00a2, B:43:0x00a6, B:73:0x0119, B:75:0x011d, B:84:0x0133, B:85:0x0135, B:61:0x00ce, B:65:0x00f3, B:66:0x00fc, B:62:0x00e2, B:67:0x00fd, B:69:0x0107, B:70:0x010e, B:86:0x0136, B:87:0x013b, B:72:0x0116, B:35:0x0090), top: B:102:0x0074, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0086 A[Catch: all -> 0x007f, TryCatch #3 {all -> 0x007f, blocks: (B:28:0x0076, B:31:0x0082, B:33:0x0086, B:34:0x008f, B:36:0x009c, B:39:0x00a0, B:40:0x00a1, B:41:0x00a2, B:43:0x00a6, B:73:0x0119, B:75:0x011d, B:84:0x0133, B:85:0x0135, B:61:0x00ce, B:65:0x00f3, B:66:0x00fc, B:62:0x00e2, B:67:0x00fd, B:69:0x0107, B:70:0x010e, B:86:0x0136, B:87:0x013b, B:72:0x0116, B:35:0x0090), top: B:102:0x0074, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a2 A[Catch: all -> 0x007f, TryCatch #3 {all -> 0x007f, blocks: (B:28:0x0076, B:31:0x0082, B:33:0x0086, B:34:0x008f, B:36:0x009c, B:39:0x00a0, B:40:0x00a1, B:41:0x00a2, B:43:0x00a6, B:73:0x0119, B:75:0x011d, B:84:0x0133, B:85:0x0135, B:61:0x00ce, B:65:0x00f3, B:66:0x00fc, B:62:0x00e2, B:67:0x00fd, B:69:0x0107, B:70:0x010e, B:86:0x0136, B:87:0x013b, B:72:0x0116, B:35:0x0090), top: B:102:0x0074, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a6 A[Catch: all -> 0x007f, TryCatch #3 {all -> 0x007f, blocks: (B:28:0x0076, B:31:0x0082, B:33:0x0086, B:34:0x008f, B:36:0x009c, B:39:0x00a0, B:40:0x00a1, B:41:0x00a2, B:43:0x00a6, B:73:0x0119, B:75:0x011d, B:84:0x0133, B:85:0x0135, B:61:0x00ce, B:65:0x00f3, B:66:0x00fc, B:62:0x00e2, B:67:0x00fd, B:69:0x0107, B:70:0x010e, B:86:0x0136, B:87:0x013b, B:72:0x0116, B:35:0x0090), top: B:102:0x0074, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e2 A[Catch: all -> 0x007f, TryCatch #3 {all -> 0x007f, blocks: (B:28:0x0076, B:31:0x0082, B:33:0x0086, B:34:0x008f, B:36:0x009c, B:39:0x00a0, B:40:0x00a1, B:41:0x00a2, B:43:0x00a6, B:73:0x0119, B:75:0x011d, B:84:0x0133, B:85:0x0135, B:61:0x00ce, B:65:0x00f3, B:66:0x00fc, B:62:0x00e2, B:67:0x00fd, B:69:0x0107, B:70:0x010e, B:86:0x0136, B:87:0x013b, B:72:0x0116, B:35:0x0090), top: B:102:0x0074, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f3 A[Catch: all -> 0x007f, TryCatch #3 {all -> 0x007f, blocks: (B:28:0x0076, B:31:0x0082, B:33:0x0086, B:34:0x008f, B:36:0x009c, B:39:0x00a0, B:40:0x00a1, B:41:0x00a2, B:43:0x00a6, B:73:0x0119, B:75:0x011d, B:84:0x0133, B:85:0x0135, B:61:0x00ce, B:65:0x00f3, B:66:0x00fc, B:62:0x00e2, B:67:0x00fd, B:69:0x0107, B:70:0x010e, B:86:0x0136, B:87:0x013b, B:72:0x0116, B:35:0x0090), top: B:102:0x0074, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0107 A[Catch: all -> 0x007f, TryCatch #3 {all -> 0x007f, blocks: (B:28:0x0076, B:31:0x0082, B:33:0x0086, B:34:0x008f, B:36:0x009c, B:39:0x00a0, B:40:0x00a1, B:41:0x00a2, B:43:0x00a6, B:73:0x0119, B:75:0x011d, B:84:0x0133, B:85:0x0135, B:61:0x00ce, B:65:0x00f3, B:66:0x00fc, B:62:0x00e2, B:67:0x00fd, B:69:0x0107, B:70:0x010e, B:86:0x0136, B:87:0x013b, B:72:0x0116, B:35:0x0090), top: B:102:0x0074, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x011d A[Catch: all -> 0x007f, TRY_LEAVE, TryCatch #3 {all -> 0x007f, blocks: (B:28:0x0076, B:31:0x0082, B:33:0x0086, B:34:0x008f, B:36:0x009c, B:39:0x00a0, B:40:0x00a1, B:41:0x00a2, B:43:0x00a6, B:73:0x0119, B:75:0x011d, B:84:0x0133, B:85:0x0135, B:61:0x00ce, B:65:0x00f3, B:66:0x00fc, B:62:0x00e2, B:67:0x00fd, B:69:0x0107, B:70:0x010e, B:86:0x0136, B:87:0x013b, B:72:0x0116, B:35:0x0090), top: B:102:0x0074, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0124  */
    /* JADX WARN: Code duplicated, block: B:79:0x0129  */
    /* JADX WARN: Code duplicated, block: B:81:0x012e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0136 A[Catch: all -> 0x007f, TryCatch #3 {all -> 0x007f, blocks: (B:28:0x0076, B:31:0x0082, B:33:0x0086, B:34:0x008f, B:36:0x009c, B:39:0x00a0, B:40:0x00a1, B:41:0x00a2, B:43:0x00a6, B:73:0x0119, B:75:0x011d, B:84:0x0133, B:85:0x0135, B:61:0x00ce, B:65:0x00f3, B:66:0x00fc, B:62:0x00e2, B:67:0x00fd, B:69:0x0107, B:70:0x010e, B:86:0x0136, B:87:0x013b, B:72:0x0116, B:35:0x0090), top: B:102:0x0074, inners: #0, #2 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:62:0x00e2, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    public final boolean k() {
        Object objPoll;
        String str;
        int i;
        ?? r4;
        ?? r8;
        ?? r7;
        int i2;
        C1849Ru c1849Ru;
        C1849Ru c1849RuO;
        C0702Gt c0702Gt;
        C6562oO1 c6562oO1;
        synchronized (this) {
            try {
                if (this.t) {
                    return false;
                }
                LS2 ls2 = this.j;
                Object objPoll2 = this.n.poll();
                String str2 = null;
                try {
                    if (objPoll2 == null) {
                        objPoll = this.o.poll();
                        if (objPoll instanceof C6294nO1) {
                            i = this.r;
                            str = this.s;
                            if (i != -1) {
                                C5222jO1 c5222jO1 = this.m;
                                this.m = null;
                                KS2 ks2 = this.i;
                                this.i = null;
                                LS2 ls3 = this.j;
                                this.j = null;
                                this.k.e();
                                r4 = c5222jO1;
                                r7 = ks2;
                                r8 = ls3;
                            } else {
                                long j = ((C6294nO1) objPoll).c;
                                this.k.c(new C6830pO1(this, this.l + " cancel"), TimeUnit.MILLISECONDS.toNanos(j));
                                r4 = 0;
                                r7 = 0;
                                r8 = 0;
                            }
                        } else {
                            if (objPoll == null) {
                                return false;
                            }
                            str = null;
                        }
                        if (objPoll2 != null) {
                            ls2.c(10, (C1849Ru) objPoll2);
                        } else if (objPoll instanceof C6562oO1) {
                            c6562oO1 = (C6562oO1) objPoll;
                            ls2.d(c6562oO1.a, c6562oO1.b);
                            synchronized (this) {
                                this.p -= (long) c6562oO1.b.d();
                            }
                        } else {
                            if (objPoll instanceof C6294nO1) {
                                throw new AssertionError();
                            }
                            C6294nO1 c6294nO1 = (C6294nO1) objPoll;
                            i2 = c6294nO1.a;
                            c1849Ru = c6294nO1.b;
                            c1849RuO = C1849Ru.R;
                            if (i2 == 0 || c1849Ru != null) {
                                if (i2 != 0) {
                                    if (i2 >= 1000 || i2 >= 5000) {
                                        str2 = "Code must be in range [1000,5000): " + i2;
                                    } else if ((1004 <= i2 && i2 < 1007) || (1015 <= i2 && i2 < 3000)) {
                                        str2 = "Code " + i2 + " is reserved and may not be used.";
                                    }
                                    if (str2 != null) {
                                        throw new IllegalArgumentException(str2.toString());
                                    }
                                }
                                c0702Gt = new C0702Gt();
                                c0702Gt.t0(i2);
                                if (c1849Ru != null) {
                                    c1849Ru.q(c0702Gt, c1849Ru.d());
                                }
                                c1849RuO = c0702Gt.o(c0702Gt.P);
                            }
                            try {
                                ls2.c(8, c1849RuO);
                                ls2.V = true;
                                if (r4 != 0) {
                                    this.a.e(this, i, str);
                                }
                            } catch (Throwable th) {
                                ls2.V = true;
                                throw th;
                            }
                        }
                        if (r4 != 0) {
                            AbstractC5471kJ2.d(r4);
                        }
                        if (r7 != 0) {
                            AbstractC5471kJ2.d(r7);
                        }
                        if (r8 != 0) {
                            AbstractC5471kJ2.d(r8);
                        }
                        return true;
                    }
                    objPoll = null;
                    str = null;
                    if (objPoll2 != null) {
                        ls2.c(10, (C1849Ru) objPoll2);
                    } else if (objPoll instanceof C6562oO1) {
                        c6562oO1 = (C6562oO1) objPoll;
                        ls2.d(c6562oO1.a, c6562oO1.b);
                        synchronized (this) {
                            this.p -= (long) c6562oO1.b.d();
                        }
                    } else {
                        if (objPoll instanceof C6294nO1) {
                            throw new AssertionError();
                        }
                        C6294nO1 c6294nO2 = (C6294nO1) objPoll;
                        i2 = c6294nO2.a;
                        c1849Ru = c6294nO2.b;
                        c1849RuO = C1849Ru.R;
                        if (i2 == 0) {
                            if (i2 != 0) {
                                if (i2 >= 1000) {
                                    str2 = "Code must be in range [1000,5000): " + i2;
                                } else {
                                    str2 = "Code must be in range [1000,5000): " + i2;
                                }
                                if (str2 != null) {
                                    throw new IllegalArgumentException(str2.toString());
                                }
                            }
                            c0702Gt = new C0702Gt();
                            c0702Gt.t0(i2);
                            if (c1849Ru != null) {
                                c1849Ru.q(c0702Gt, c1849Ru.d());
                            }
                            c1849RuO = c0702Gt.o(c0702Gt.P);
                        } else {
                            if (i2 != 0) {
                                if (i2 >= 1000) {
                                    str2 = "Code must be in range [1000,5000): " + i2;
                                } else {
                                    str2 = "Code must be in range [1000,5000): " + i2;
                                }
                                if (str2 != null) {
                                    throw new IllegalArgumentException(str2.toString());
                                }
                            }
                            c0702Gt = new C0702Gt();
                            c0702Gt.t0(i2);
                            if (c1849Ru != null) {
                                c1849Ru.q(c0702Gt, c1849Ru.d());
                            }
                            c1849RuO = c0702Gt.o(c0702Gt.P);
                        }
                        ls2.c(8, c1849RuO);
                        ls2.V = true;
                        if (r4 != 0) {
                            this.a.e(this, i, str);
                        }
                    }
                    if (r4 != 0) {
                        AbstractC5471kJ2.d(r4);
                    }
                    if (r7 != 0) {
                        AbstractC5471kJ2.d(r7);
                    }
                    if (r8 != 0) {
                        AbstractC5471kJ2.d(r8);
                    }
                    return true;
                } catch (Throwable th2) {
                    if (r4 != 0) {
                        AbstractC5471kJ2.d(r4);
                    }
                    if (r7 != 0) {
                        AbstractC5471kJ2.d(r7);
                    }
                    if (r8 != 0) {
                        AbstractC5471kJ2.d(r8);
                    }
                    throw th2;
                }
                String str3 = str;
                String str4 = str3;
                i = -1;
                r4 = str4;
                r7 = str3;
                r8 = str4;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
