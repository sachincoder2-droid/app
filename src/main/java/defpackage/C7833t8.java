package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;

/* JADX INFO: renamed from: t8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7833t8 implements InterfaceC0720Gx1 {
    public static final C7833t8 a = new C7833t8();
    public static final C2544Yl2 b;
    public static final C2544Yl2 c;
    public static final C8142uH2 d;
    public static final C2544Yl2 e;
    public static final C2544Yl2 f;
    public static final C3639dU g;
    public static final C0772Hk1 h;
    public static final Object i;
    public static WX j;
    public static int k;
    public static volatile long l;
    public static volatile String m;
    public static volatile int n;
    public static volatile long o;
    public static volatile long p;
    public static volatile long q;
    public static volatile boolean r;
    public static volatile boolean s;
    public static volatile C4888i8 t;

    static {
        C8678wH2 c8678wH2 = C8678wH2.a;
        C2544Yl2 c2544Yl2A = U63.a(c8678wH2);
        b = c2544Yl2A;
        c = c2544Yl2A;
        C8142uH2 c8142uH2 = new C8142uH2();
        c8142uH2.a = c8678wH2;
        d = c8142uH2;
        C2544Yl2 c2544Yl2A2 = U63.a(Boolean.FALSE);
        e = c2544Yl2A2;
        f = c2544Yl2A2;
        g = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
        h = AbstractC9162y53.a();
        i = new Object();
        m = "";
    }

    public static final AH2 c(int i2, Context context, String str, boolean z) {
        C2544Yl2 c2544Yl2;
        Boolean bool;
        AH2 c9482zH2 = (AH2) b.getValue();
        if (z || !AbstractC2894ag3.b(str, m) || SystemClock.elapsedRealtime() >= l || (c9482zH2 instanceof C8678wH2) || (!(c9482zH2 instanceof C9214yH2) && n < i2)) {
            C2544Yl2 c2544Yl3 = e;
            Boolean bool2 = Boolean.TRUE;
            c2544Yl3.getClass();
            c2544Yl3.j(null, bool2);
            try {
                try {
                    c9482zH2 = e(context, i2, str, c9482zH2);
                    c2544Yl3.j(null, Boolean.FALSE);
                } catch (Exception e2) {
                    File file = AbstractC3806e6.a;
                    String simpleName = e2.getClass().getSimpleName();
                    String message = e2.getMessage();
                    AbstractC3806e6.c("AGENTIC unlock threw " + simpleName + ": " + (message != null ? AbstractC5868ln2.p0(80, message) : null));
                    m = str;
                    n = i2;
                    l = SystemClock.elapsedRealtime() + 15000;
                    if (c9482zH2 instanceof C9214yH2) {
                        c2544Yl2 = e;
                        bool = Boolean.FALSE;
                    } else {
                        c9482zH2 = new C9482zH2(3);
                        C2544Yl2 c2544Yl4 = b;
                        c2544Yl4.getClass();
                        c2544Yl4.j(null, c9482zH2);
                        d.c(c9482zH2);
                        c2544Yl2 = e;
                        bool = Boolean.FALSE;
                    }
                    c2544Yl2.getClass();
                    c2544Yl2.j(null, bool);
                }
            } catch (Throwable th) {
                C2544Yl2 c2544Yl5 = e;
                Boolean bool3 = Boolean.FALSE;
                c2544Yl5.getClass();
                c2544Yl5.j(null, bool3);
                throw th;
            }
        }
        return c9482zH2;
    }

    /* JADX WARN: Code duplicated, block: B:132:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:139:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:140:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:143:0x0301  */
    /* JADX WARN: Code duplicated, block: B:14:0x0033  */
    /* JADX WARN: Code duplicated, block: B:184:0x0485  */
    /* JADX WARN: Code duplicated, block: B:186:0x048d  */
    /* JADX WARN: Code duplicated, block: B:187:0x049c  */
    /* JADX WARN: Code duplicated, block: B:189:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:207:0x052d  */
    /* JADX WARN: Code duplicated, block: B:210:0x0551  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v72, types: [int] */
    /* JADX WARN: Type inference failed for: r0v75 */
    /* JADX WARN: Type inference failed for: r0v87 */
    public static AH2 e(Context context, int i2, String str, AH2 ah2) {
        FA fa;
        NU1 nu1;
        String str2;
        int i3;
        KH2 kh2D;
        int i4;
        String str3;
        String str4;
        FA fa2;
        FA fa3;
        FA fa4;
        AH2 ah3;
        C9214yH2 c9214yH2;
        C3816e8 c3816e8;
        String strE;
        C7606sH2 c7606sH2;
        InterfaceC0139Bi0 interfaceC0139Bi0;
        Object nu2;
        Boolean bool;
        ?? BooleanValue;
        long j2;
        long j3;
        String str5;
        C7606sH2 c7606sH3;
        C3816e8 c3816e9;
        Long l2 = null;
        C9214yH2 c9214yH3 = ah2 instanceof C9214yH2 ? (C9214yH2) ah2 : null;
        if (c9214yH3 == null) {
            fa = null;
        } else {
            if (o <= 0) {
                c9214yH3 = null;
            }
            if (c9214yH3 != null) {
                fa = new FA(c9214yH3.a, p + (SystemClock.elapsedRealtime() - o), q);
            } else {
                fa = null;
            }
        }
        C8890x5 c8890x5H = h(context);
        BH2 bh2 = (BH2) c8890x5H.c;
        InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) c8890x5H.d;
        long j4 = ((C7338rH2) interfaceC0035Ai0.a()).b;
        try {
            ((C4888i8) bh2).b();
            nu1 = null;
            while (true) {
                int i5 = i3 + 1;
                kh2D = c8890x5H.D(str2, l2);
                IH2 ih2 = kh2D instanceof IH2 ? (IH2) kh2D : null;
                if (ih2 == null || ih2.a != 4) {
                    i4 = i5;
                } else {
                    long j5 = ih2.c;
                    if (j5 > 0) {
                        kh2D = c8890x5H.D(str2, Long.valueOf(j5));
                        i4 = i3 + 2;
                    } else {
                        i4 = i5;
                    }
                }
                if (i4 >= (i2 < 1 ? 1 : i2)) {
                    break;
                }
                long j6 = (!(kh2D instanceof JH2) || ((JH2) kh2D).a == 2) ? -1L : AbstractC8368v73.a[AbstractC9316yf3.i(i4 - 1, 0, 1)];
                if (j6 < 0) {
                    break;
                }
                ((InterfaceC0139Bi0) c8890x5H.f).k(Long.valueOf(j6));
                str2 = str2;
                l2 = null;
                i3 = i4;
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        C5911ly1 c5911ly1 = (C5911ly1) nu1;
        if (fa == null || (c7606sH3 = (C7606sH2) fa.c) == null || (c3816e9 = c7606sH3.a) == null || (str2 = c3816e9.b) == null) {
            if (c5911ly1 != null) {
                AbstractC9355yo2.m(c5911ly1.O);
            }
            str2 = "";
        }
        i3 = 0;
        HH2 hh2 = kh2D instanceof HH2 ? (HH2) kh2D : null;
        if (hh2 != null && hh2.d == null) {
            if (c5911ly1 != null) {
                AbstractC9355yo2.m(c5911ly1.O);
            }
            if (C8890x5.E(hh2, fa) == null) {
                i4++;
                kh2D = c8890x5H.D("", null);
            }
        }
        boolean z = kh2D instanceof HH2;
        InterfaceC0139Bi0 interfaceC0139Bi1 = (InterfaceC0139Bi0) c8890x5H.e;
        if (!z) {
            if (kh2D instanceof IH2) {
                IH2 ih3 = (IH2) kh2D;
                long j7 = ((C7338rH2) ((InterfaceC0035Ai0) c8890x5H.d).a()).b - j4;
                int i6 = ih3.a;
                String str6 = ih3.b;
                C8946xH2 c8946xH2 = new C8946xH2(i6, str6);
                if (AbstractC7055qD2.f(i6)) {
                    try {
                        ((C4888i8) bh2).b();
                    } catch (Throwable unused) {
                    }
                    String lowerCase = AbstractC7055qD2.o(ih3.a).toLowerCase(Locale.ROOT);
                    String strP0 = AbstractC5868ln2.p0(40, str6);
                    if (strP0.length() == 0) {
                        strP0 = "-";
                    }
                    String str7 = c5911ly1 != null ? "deleted" : "none";
                    StringBuilder sb = new StringBuilder("AGENTIC unlock refused reason=");
                    sb.append(lowerCase);
                    sb.append(" detail=");
                    sb.append((Object) strP0);
                    sb.append(" sealed_copy=");
                    NK.i(i4, str7, " attempts=", " ms=", sb);
                    sb.append(j7);
                    interfaceC0139Bi1.k(sb.toString());
                    fa3 = new FA(c8946xH2, 60000L);
                } else {
                    fa3 = c8890x5H.y(c5911ly1, fa, AbstractC6079mb1.e("refused reason=", AbstractC7055qD2.o(i6).toLowerCase(Locale.ROOT), str6.length() > 0 ? ":".concat(AbstractC5868ln2.p0(24, str6)) : ""), i4, j7);
                    if (fa3 == null) {
                        fa3 = new FA(c8946xH2, 30000L);
                    }
                }
                fa4 = fa3;
            } else {
                if (!(kh2D instanceof JH2)) {
                    throw new C6288nN();
                }
                JH2 jh2 = (JH2) kh2D;
                int i7 = jh2.a;
                if (i7 == 1) {
                    str3 = null;
                    str4 = "OFFLINE";
                } else if (i7 == 2) {
                    str3 = null;
                    str4 = "BUSY";
                } else {
                    if (i7 != 3) {
                        throw null;
                    }
                    str4 = "SERVER";
                    str3 = null;
                }
                FA faY = c8890x5H.y(c5911ly1, fa, "unreachable cause=".concat(str4.toLowerCase(Locale.ROOT)), i4, ((C7338rH2) ((InterfaceC0035Ai0) c8890x5H.d).a()).b - j4);
                if (faY == null) {
                    faY = new FA(new C9482zH2(jh2.a), 15000L);
                }
                fa2 = faY;
            }
            ah3 = (AH2) fa2.c;
            if (ah3 instanceof C9214yH2) {
                c9214yH2 = (C9214yH2) ah3;
                if (c9214yH2.b == 1) {
                    o = SystemClock.elapsedRealtime();
                    p = 0L;
                    q = fa2.b;
                } else if (o == 0) {
                    o = SystemClock.elapsedRealtime();
                    p = c9214yH2.c;
                    q = fa2.b;
                }
                C7606sH2 c7606sH4 = c9214yH2.a;
                H53 h53 = H53.P;
                h53.o(context, c7606sH4);
                h53.u(context, c7606sH4);
            } else {
                o = 0L;
                p = 0L;
                q = 0L;
            }
            m = str;
            n = i2;
            l = SystemClock.elapsedRealtime() + fa2.a;
            b.i(ah3);
            if (d.c(ah3)) {
                r = true;
                AbstractC3806e6.c("AGENTIC unlock lost while running -> handing the session to normal mode");
                GD0 gd0 = MayaForegroundService.T5;
                GD0.e(context);
            }
            return ah3;
        }
        HH2 hh3 = (HH2) kh2D;
        long j8 = ((C7338rH2) ((InterfaceC0035Ai0) c8890x5H.d).a()).b - j4;
        if (c5911ly1 != null) {
            AbstractC9355yo2.m(c5911ly1.O);
        }
        Object objE = C8890x5.E(hh3, fa);
        if (objE == null) {
            objE = new C3549d8(1, "no pack");
        }
        if (objE instanceof C3281c8) {
            C3281c8 c3281c8 = (C3281c8) objE;
            strE = hh3.d != null ? "wire" : "kept";
            c3816e8 = c3281c8.b;
        } else {
            C3549d8 c3549d8 = (C3549d8) objE;
            if (fa == null || (c7606sH2 = (C7606sH2) fa.c) == null || (c3816e8 = c7606sH2.a) == null) {
                if (c5911ly1 != null) {
                    AbstractC9355yo2.m(c5911ly1.O);
                }
                c3816e8 = null;
            }
            int i8 = c3549d8.b;
            if (c3816e8 == null) {
                String strB = AbstractC0094Ax.B(i8);
                Locale locale = Locale.ROOT;
                StringBuilder sbB = AbstractC2868ab2.b("AGENTIC unlock refused reason=rules_unusable detail=", strB.toLowerCase(locale), ":");
                NK.i(i4, c3549d8.c, " sealed_copy=none attempts=", " ms=", sbB);
                sbB.append(j8);
                interfaceC0139Bi1.k(sbB.toString());
                fa4 = new FA(new C8946xH2(5, AbstractC0094Ax.B(i8).toLowerCase(locale)), 30000L);
            } else {
                strE = AbstractC6079mb1.e("held(", AbstractC0094Ax.B(i8).toLowerCase(Locale.ROOT), ")");
            }
        }
        C3816e8 c3816e10 = c3816e8;
        String str8 = strE;
        C7606sH2 c7606sH5 = new C7606sH2(hh3.a, c3816e10, hh3.g, hh3.h, hh3.i);
        Long l3 = hh3.f;
        long j9 = l3 == null ? 259200000L : AbstractC9316yf3.j(l3.longValue(), 0L, 259200L) * 1000;
        List<byte[]> list = hh3.i;
        Map map = hh3.h;
        if (j9 > 0) {
            try {
                byte[] bArr = hh3.a;
                JSONObject jSONObject = new JSONObject();
                Iterator it = c3816e10.c.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Iterator it2 = it;
                    interfaceC0139Bi0 = interfaceC0139Bi1;
                    try {
                        jSONObject.put((String) entry.getKey(), (String) entry.getValue());
                        it = it2;
                        interfaceC0139Bi1 = interfaceC0139Bi0;
                    } catch (Throwable th2) {
                        th = th2;
                        nu2 = new NU1(th);
                        bool = Boolean.FALSE;
                        if (nu2 instanceof NU1) {
                            nu2 = bool;
                        }
                        BooleanValue = ((Boolean) nu2).booleanValue();
                        j2 = hh3.e;
                        if (j2 <= 0) {
                            j3 = 3600000;
                        } else {
                            j3 = AbstractC9316yf3.j(AbstractC9316yf3.f(j2, 86400L) * 1000, 60000L, 86400000L);
                        }
                        str5 = hh3.g;
                        if (str5.length() == 0) {
                            str5 = "-";
                        }
                        int size = map.size();
                        int size2 = list.size();
                        StringBuilder sb2 = new StringBuilder("AGENTIC unlock ok tier=");
                        sb2.append((Object) str5);
                        sb2.append(" rules=v");
                        sb2.append(c3816e10.a);
                        sb2.append("/");
                        AbstractC0707Gu0.p(sb2, c3816e10.b, " pack=", str8, " kid=");
                        sb2.append(c7606sH5.h);
                        sb2.append(" ttl_s=");
                        sb2.append(j3 / ((long) 1000));
                        PU1.h(sb2, " grace_h=", j9 / 3600000, " sealed=");
                        AbstractC0094Ax.x(sb2, BooleanValue, " packs=", size, " prev=");
                        AbstractC0094Ax.x(sb2, size2, " attempts=", i4, " ms=");
                        sb2.append(j8);
                        interfaceC0139Bi0.k(sb2.toString());
                        fa4 = new FA(new C9214yH2(c7606sH5, 1, 0L), j3, j9);
                        fa2 = fa4;
                        str3 = null;
                        ah3 = (AH2) fa2.c;
                        if (ah3 instanceof C9214yH2) {
                            c9214yH2 = (C9214yH2) ah3;
                            if (c9214yH2.b == 1) {
                                o = SystemClock.elapsedRealtime();
                                p = 0L;
                                q = fa2.b;
                            } else if (o == 0) {
                                o = SystemClock.elapsedRealtime();
                                p = c9214yH2.c;
                                q = fa2.b;
                            }
                            C7606sH2 c7606sH6 = c9214yH2.a;
                            H53 h54 = H53.P;
                            try {
                                h54.o(context, c7606sH6);
                            } catch (Exception e2) {
                                File file = AbstractC3806e6.a;
                                String simpleName = e2.getClass().getSimpleName();
                                String message = e2.getMessage();
                                AbstractC3806e6.c("AGENTIC key migration threw " + simpleName + ": " + (message != null ? AbstractC5868ln2.p0(80, message) : str3) + " - plaintext kept for the next unlock");
                            }
                            try {
                                h54.u(context, c7606sH6);
                            } catch (Exception e3) {
                                File file2 = AbstractC3806e6.a;
                                String simpleName2 = e3.getClass().getSimpleName();
                                String message2 = e3.getMessage();
                                AbstractC3806e6.c("AGENTIC key re-seal threw " + simpleName2 + ": " + (message2 != null ? AbstractC5868ln2.p0(80, message2) : str3) + " - stored key left as it was");
                            }
                        } else {
                            o = 0L;
                            p = 0L;
                            q = 0L;
                        }
                        m = str;
                        n = i2;
                        l = SystemClock.elapsedRealtime() + fa2.a;
                        b.i(ah3);
                        if (d.c(ah3)) {
                            r = true;
                            AbstractC3806e6.c("AGENTIC unlock lost while running -> handing the session to normal mode");
                            try {
                                GD0 gd1 = MayaForegroundService.T5;
                                GD0.e(context);
                            } catch (Throwable unused2) {
                            }
                        }
                        return ah3;
                    }
                }
                interfaceC0139Bi0 = interfaceC0139Bi1;
                jSONObject.toString();
                Arrays.copyOf(bArr, bArr.length);
                LinkedHashMap linkedHashMap = new LinkedHashMap(PU0.f(map.size()));
                for (Iterator it3 = map.entrySet().iterator(); it3.hasNext(); it3 = it3) {
                    Map.Entry entry2 = (Map.Entry) it3.next();
                    Object key = entry2.getKey();
                    byte[] bArr2 = (byte[]) entry2.getValue();
                    linkedHashMap.put(key, Arrays.copyOf(bArr2, bArr2.length));
                }
                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                for (byte[] bArr3 : list) {
                    arrayList.add(Arrays.copyOf(bArr3, bArr3.length));
                }
                bh2.getClass();
                nu2 = Boolean.FALSE;
            } catch (Throwable th3) {
                th = th3;
                interfaceC0139Bi0 = interfaceC0139Bi1;
            }
            bool = Boolean.FALSE;
            if (nu2 instanceof NU1) {
                nu2 = bool;
            }
            BooleanValue = ((Boolean) nu2).booleanValue();
        } else {
            interfaceC0139Bi0 = interfaceC0139Bi1;
            try {
                ((C4888i8) bh2).b();
            } catch (Throwable unused3) {
            }
            BooleanValue = 0;
        }
        j2 = hh3.e;
        if (j2 <= 0) {
            j3 = 3600000;
        } else {
            j3 = AbstractC9316yf3.j(AbstractC9316yf3.f(j2, 86400L) * 1000, 60000L, 86400000L);
        }
        str5 = hh3.g;
        if (str5.length() == 0) {
            str5 = "-";
        }
        int size3 = map.size();
        int size4 = list.size();
        StringBuilder sb3 = new StringBuilder("AGENTIC unlock ok tier=");
        sb3.append((Object) str5);
        sb3.append(" rules=v");
        sb3.append(c3816e10.a);
        sb3.append("/");
        AbstractC0707Gu0.p(sb3, c3816e10.b, " pack=", str8, " kid=");
        sb3.append(c7606sH5.h);
        sb3.append(" ttl_s=");
        sb3.append(j3 / ((long) 1000));
        PU1.h(sb3, " grace_h=", j9 / 3600000, " sealed=");
        AbstractC0094Ax.x(sb3, BooleanValue, " packs=", size3, " prev=");
        AbstractC0094Ax.x(sb3, size4, " attempts=", i4, " ms=");
        sb3.append(j8);
        interfaceC0139Bi0.k(sb3.toString());
        fa4 = new FA(new C9214yH2(c7606sH5, 1, 0L), j3, j9);
        fa2 = fa4;
        str3 = null;
        ah3 = (AH2) fa2.c;
        if (ah3 instanceof C9214yH2) {
            c9214yH2 = (C9214yH2) ah3;
            if (c9214yH2.b == 1) {
                o = SystemClock.elapsedRealtime();
                p = 0L;
                q = fa2.b;
            } else if (o == 0) {
                o = SystemClock.elapsedRealtime();
                p = c9214yH2.c;
                q = fa2.b;
            }
            C7606sH2 c7606sH7 = c9214yH2.a;
            H53 h55 = H53.P;
            h55.o(context, c7606sH7);
            h55.u(context, c7606sH7);
        } else {
            o = 0L;
            p = 0L;
            q = 0L;
        }
        m = str;
        n = i2;
        l = SystemClock.elapsedRealtime() + fa2.a;
        b.i(ah3);
        if (d.c(ah3)) {
            r = true;
            AbstractC3806e6.c("AGENTIC unlock lost while running -> handing the session to normal mode");
            GD0 gd2 = MayaForegroundService.T5;
            GD0.e(context);
        }
        return ah3;
    }

    public static Object g(int i2, int i3, long j2, InterfaceC4174fU interfaceC4174fU, Context context, boolean z) {
        C7833t8 c7833t8 = a;
        if ((i3 & 2) != 0) {
            i2 = 3;
        }
        int i4 = i2;
        boolean z2 = (i3 & 4) != 0 ? false : z;
        if ((i3 & 8) != 0) {
            int i5 = i4 < 1 ? 1 : i4;
            int i6 = 2;
            long j3 = 0;
            if (2 <= i5) {
                while (true) {
                    j3 += AbstractC8368v73.a[AbstractC9316yf3.i(i6 - 2, 0, 1)];
                    if (i6 == i5) {
                        break;
                    }
                    i6++;
                }
            }
            j2 = 3000 + (((long) i5) * 15000) + j3;
        }
        return c7833t8.f(i4, j2, interfaceC4174fU, context, z2);
    }

    public static C8890x5 h(Context context) {
        C4888i8 c4888i8 = t;
        if (c4888i8 == null) {
            c4888i8 = new C4888i8(context);
            t = c4888i8;
        }
        return new C8890x5(new C6762p8(context, 0), c4888i8, new E0(context, 10));
    }

    public static void i(Context context) {
        AbstractC5030if3.f(g, null, 0, new C7030q8(context.getApplicationContext(), null), 3);
    }

    public static VX j(int i2, Context context, String str, boolean z) {
        synchronized (i) {
            WX wx = j;
            if (wx != null) {
                if (!wx.c() || k < i2) {
                    wx = null;
                }
                if (wx != null) {
                    return wx;
                }
            }
            WX wxC = AbstractC5030if3.c(g, null, new C7297r8(context, i2, str, z, null), 3);
            j = wxC;
            k = i2;
            return wxC;
        }
    }

    @Override // defpackage.InterfaceC0720Gx1
    public final EnumC0616Fx1 a(String str) {
        return d.a(str);
    }

    @Override // defpackage.InterfaceC0720Gx1
    public final byte[] b(String str) {
        return d.b(str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(Context context, InterfaceC4174fU interfaceC4174fU) {
        C5154j8 c5154j8;
        if (interfaceC4174fU instanceof C5154j8) {
            c5154j8 = (C5154j8) interfaceC4174fU;
            int i2 = c5154j8.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5154j8.T = i2 - Integer.MIN_VALUE;
            } else {
                c5154j8 = new C5154j8(this, interfaceC4174fU);
            }
        } else {
            c5154j8 = new C5154j8(this, interfaceC4174fU);
        }
        Object obj = c5154j8.R;
        XU xu = XU.O;
        int i3 = c5154j8.T;
        try {
            if (i3 == 0) {
                Gg3.i(obj);
                C5422k8 c5422k8 = new C5422k8(AbstractC5030if3.c(g, null, new C5690l8(context, null), 3), null);
                c5154j8.T = 1;
                if (AbstractC6885pb3.q(6000L, c5422k8, c5154j8) == xu) {
                    return xu;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            File file = AbstractC3806e6.a;
            AbstractC0094Ax.v("AGENTIC unlock start: the sealed copy could not be looked at (", e3.getClass().getSimpleName(), ")");
        }
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0169 A[Catch: Exception -> 0x002f, CancellationException -> 0x0032, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x0032, Exception -> 0x002f, blocks: (B:12:0x002a, B:98:0x0165, B:100:0x0169, B:95:0x0145), top: B:113:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object f(int i2, long j2, InterfaceC4174fU interfaceC4174fU, Context context, boolean z) {
        C5958m8 c5958m8;
        AH2 ah2;
        Context applicationContext;
        long jElapsedRealtime;
        int i3;
        long j3;
        boolean z2;
        int i4;
        C7833t8 c7833t8;
        Object nu1;
        int i5;
        if (interfaceC4174fU instanceof C5958m8) {
            c5958m8 = (C5958m8) interfaceC4174fU;
            int i6 = c5958m8.Z;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c5958m8.Z = i6 - Integer.MIN_VALUE;
            } else {
                c5958m8 = new C5958m8(this, interfaceC4174fU);
            }
        } else {
            c5958m8 = new C5958m8(this, interfaceC4174fU);
        }
        Object objQ = c5958m8.X;
        XU xu = XU.O;
        int i7 = c5958m8.Z;
        try {
            if (i7 != 0) {
                if (i7 == 1) {
                    jElapsedRealtime = c5958m8.W;
                    j3 = c5958m8.V;
                    z2 = c5958m8.U;
                    i4 = c5958m8.T;
                    applicationContext = c5958m8.S;
                    c7833t8 = c5958m8.R;
                    Gg3.i(objQ);
                } else {
                    if (i7 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(objQ);
                }
                ah2 = (AH2) objQ;
                if (ah2 == null) {
                    ah2 = (AH2) b.getValue();
                }
                return ah2;
            }
            Gg3.i(objQ);
            applicationContext = context.getApplicationContext();
            jElapsedRealtime = SystemClock.elapsedRealtime();
            if (s || !(b.getValue() instanceof C8678wH2)) {
                i3 = i2;
                j3 = j2;
                z2 = z;
            } else {
                c5958m8.R = this;
                c5958m8.S = applicationContext;
                i3 = i2;
                c5958m8.T = i3;
                z2 = z;
                c5958m8.U = z2;
                j3 = j2;
                c5958m8.V = j3;
                c5958m8.W = jElapsedRealtime;
                c5958m8.Z = 1;
                if (d(applicationContext, c5958m8) == xu) {
                    return xu;
                }
            }
            i4 = i3;
            c7833t8 = this;
            AH2 ah3 = (AH2) b.getValue();
            c7833t8.getClass();
            String strC = K82.c(applicationContext);
            String str = "";
            String str2 = str;
            if (strC.length() != 0) {
                try {
                    nu1 = AbstractC6552oM.Q(AbstractC0450Ei.M(6, MessageDigest.getInstance("SHA-256").digest(strC.getBytes(SD.a))), "", null, null, G1.g0, 30);
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                Object obj = str;
                if (!(nu1 instanceof NU1)) {
                    obj = nu1;
                }
                str2 = (String) obj;
            }
            boolean z3 = ah3 instanceof C8678wH2;
            boolean z4 = (z3 || str2.equals(m)) ? false : true;
            boolean z5 = (ah3 instanceof C9482zH2) && i4 > n;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            long j4 = l;
            boolean z6 = z2 || z5;
            if (ah3 instanceof C9214yH2) {
                i5 = (z6 || z4 || jElapsedRealtime2 >= j4) ? 2 : 1;
            } else {
                i5 = (z6 || z4 || z3 || jElapsedRealtime2 >= j4) ? 3 : 4;
            }
            int iC = AbstractC0094Ax.C(i5);
            if (iC == 0) {
                return ah3;
            }
            if (iC == 1) {
                j(3, applicationContext, str2, z2 || z4);
                return ah3;
            }
            if (iC != 2) {
                if (iC == 3) {
                    return ah3;
                }
                throw new C6288nN();
            }
            VX vxJ = j(i4, applicationContext, str2, z2 || z5 || z4);
            long jC = AbstractC9316yf3.c(j3 - (SystemClock.elapsedRealtime() - jElapsedRealtime), 1L);
            C6226n8 c6226n8 = new C6226n8(vxJ, null);
            c5958m8.R = null;
            c5958m8.S = null;
            c5958m8.Z = 2;
            objQ = AbstractC6885pb3.q(jC, c6226n8, c5958m8);
            if (objQ == xu) {
                return xu;
            }
            ah2 = (AH2) objQ;
            if (ah2 == null) {
                ah2 = (AH2) b.getValue();
            }
            return ah2;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("AGENTIC unlock failed unexpectedly: ".concat(e3.getClass().getSimpleName()));
            ah2 = (AH2) b.getValue();
        }
    }
}
