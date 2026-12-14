package defpackage;

import android.net.Uri;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class Ng3 {
    /* JADX WARN: Code duplicated, block: B:36:0x0082  */
    public static C1649Pw a(C0922Iw c0922Iw, C1649Pw c1649Pw) {
        boolean z;
        List<AbstractC2957aw> list = c1649Pw.b;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (((AbstractC2957aw) it.next()) instanceof C2269Vv) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC2957aw c2061Tv : list) {
            if (c2061Tv instanceof C1749Qv) {
                C1749Qv c1749Qv = (C1749Qv) c2061Tv;
                if (AbstractC2894ag3.b(c1749Qv.a, "ended")) {
                    String str = c0922Iw.a;
                    boolean z2 = c0922Iw.l;
                    c2061Tv = new C2061Tv("ended", str, c1749Qv.b, false, null, z2, z && !z2, 24);
                } else {
                    c2061Tv = null;
                }
            } else if (c0922Iw.l && ((c2061Tv instanceof C2269Vv) || (c2061Tv instanceof C2165Uv) || (c2061Tv instanceof C2373Wv) || (c2061Tv instanceof C2477Xv))) {
                c2061Tv = null;
            }
            if (c2061Tv != null) {
                arrayList.add(c2061Tv);
            }
        }
        return new C1649Pw(c1649Pw.a, arrayList, c1649Pw.c);
    }

    public static C1649Pw b(Jf3 jf3, Object obj, String str, String str2, boolean z) {
        ArrayList arrayListK = AbstractC6820pM.k(new C2269Vv(obj, "pc", str, "busy"), new C2685Zv("RING busy id=" + ((Object) (str.length() == 0 ? "-" : str)) + " (" + str2 + ")"));
        if (z && str.length() > 0) {
            arrayListK.add(new C2061Tv("refused", str, "busy", false, null, false, true, 56));
        }
        return new C1649Pw(jf3, arrayListK, 4);
    }

    public static final LinkedHashSet c(byte[] bArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bArr.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int i = objectInputStream.readInt();
                    for (int i2 = 0; i2 < i; i2++) {
                        linkedHashSet.add(new C5236jS(objectInputStream.readBoolean(), Uri.parse(objectInputStream.readUTF())));
                    }
                    AbstractC8254uh3.a(objectInputStream, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC8254uh3.a(objectInputStream, th);
                        throw th2;
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            AbstractC8254uh3.a(byteArrayInputStream, null);
            return linkedHashSet;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                AbstractC8254uh3.a(byteArrayInputStream, th3);
                throw th4;
            }
        }
    }

    public static C1649Pw d(C1233Lw c1233Lw, long j, C4561gv1 c4561gv1) {
        boolean z;
        boolean z2;
        C1233Lw c1233LwE;
        ArrayList arrayList;
        Long l;
        if (((Boolean) ((InterfaceC0035Ai0) c4561gv1.c).a()).booleanValue()) {
            return n(c1233Lw, "busy", "gsm call");
        }
        KV1 kv1 = c1233Lw.c;
        boolean z3 = kv1.f;
        int i = 4;
        boolean z4 = c1233Lw.g;
        C6437nw c6437nw = c1233Lw.b;
        String str = c1233Lw.a;
        if (z3) {
            z = false;
            z2 = false;
        } else {
            int iOrdinal = ((EnumC8134uF2) ((InterfaceC0139Bi0) c4561gv1.e).k(c6437nw.a)).ordinal();
            if (iOrdinal == 1) {
                return new C1649Pw(C1026Jw.a, Collections.singletonList(new C2685Zv(AbstractC6079mb1.e("RING refused id=", str, ": the sender is not this account's PC"))), i);
            }
            boolean z5 = iOrdinal == 2;
            if (!z4 || (l = kv1.e) == null) {
                z = z5;
                z2 = false;
            } else {
                Long l2 = (Long) ((InterfaceC0035Ai0) c4561gv1.a).a();
                if (l2 == null) {
                    z = z5;
                    z2 = true;
                } else {
                    long jLongValue = l2.longValue() - l.longValue();
                    long j2 = kv1.b;
                    if (jLongValue > j2) {
                        return n(c1233Lw, "stale", AbstractC3708dj.i(j2, "ms", AbstractC2868ab2.a(jLongValue, "age=", "ms ttl=")));
                    }
                    z = z5;
                    z2 = false;
                }
            }
        }
        if (z || z2) {
            ArrayList arrayList2 = new ArrayList();
            if (!z || c1233Lw.q) {
                c1233LwE = c1233Lw;
            } else {
                arrayList2.add(new C1957Sv(c6437nw.a));
                c1233LwE = C1233Lw.e(c1233Lw, null, null, false, 0L, false, 0L, false, false, false, 0L, false, 0L, null, 0L, true, 65535);
            }
            if (z2 && c1233Lw.p == 0) {
                arrayList = arrayList2;
                arrayList.add(C1853Rv.c);
                c1233LwE = C1233Lw.e(c1233LwE, null, null, false, 0L, false, 0L, false, false, false, 0L, false, 0L, null, j, false, 98303);
            } else {
                arrayList = arrayList2;
            }
            C1233Lw c1233Lw2 = c1233LwE;
            if (!arrayList.isEmpty()) {
                arrayList.add(new C2685Zv(AbstractC1258Mc0.j("RING checking id=", str, z2 ? " clock" : "", z ? " sender" : "")));
            }
            return new C1649Pw(c1233Lw2, arrayList, 4);
        }
        if (!((Boolean) ((InterfaceC0035Ai0) c4561gv1.d).a()).booleanValue()) {
            return n(c1233Lw, "error", "nothing to show it on (notifications off)");
        }
        ArrayList arrayList3 = new ArrayList();
        String str2 = kv1.c;
        if (str2.length() == 0) {
            str2 = "-";
        }
        String str3 = kv1.d;
        String str4 = str3.length() != 0 ? str3 : "-";
        String str5 = !z4 ? " via=push" : "";
        boolean z6 = kv1.f;
        arrayList3.add(new C2685Zv("RING shown id=" + str + " kind=" + ((Object) str2) + " persona=" + ((Object) str4) + " ring_sec=" + kv1.a + str5 + (z6 ? " local" : "")));
        arrayList3.add(new C2061Tv("shown", c1233Lw.a, null, false, kv1, kv1.f, false, 76));
        if (z4 && !z6) {
            arrayList3.add(new C2581Yv(c6437nw.a, str));
        }
        return new C1649Pw(C1233Lw.e(c1233Lw, null, null, true, j, false, 0L, false, false, false, 0L, false, 0L, null, 0L, false, 131023), arrayList3, 4);
    }

    public static C1649Pw e(C1233Lw c1233Lw, long j) {
        String str = c1233Lw.a;
        KV1 kv1 = c1233Lw.c;
        boolean z = kv1.f;
        C6437nw c6437nw = c1233Lw.b;
        return new C1649Pw(new C0922Iw(str, "ring", false, c6437nw, j, j, z, 6080), AbstractC6552oM.c0(AbstractC6820pM.i(new C2685Zv("RING picked up id=" + c1233Lw.a + " proto=" + c1233Lw.b.e + (kv1.f ? " local" : "")), new C2061Tv("connected", c1233Lw.a, null, false, null, kv1.f, false, 92)), z ? Q50.O : Collections.singletonList(new C2165Uv(c6437nw.a, str, "ring"))), 4);
    }

    public static List f(Object obj, String str, String str2, boolean z) {
        return z ? Q50.O : Collections.singletonList(new C2269Vv(obj, "pc", str, str2));
    }

    public static final int g(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        throw new IllegalArgumentException(AbstractC1329Mu.g("Could not convert ", i, " to BackoffPolicy"));
    }

    public static final int h(int i) {
        if (i == 0) {
            return 1;
        }
        int i2 = 2;
        if (i != 1) {
            if (i == 2) {
                return 3;
            }
            i2 = 4;
            if (i != 3) {
                if (i == 4) {
                    return 5;
                }
                if (Build.VERSION.SDK_INT < 30 || i != 5) {
                    throw new IllegalArgumentException(AbstractC1329Mu.g("Could not convert ", i, " to NetworkType"));
                }
                return 6;
            }
        }
        return i2;
    }

    public static final int i(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        throw new IllegalArgumentException(AbstractC1329Mu.g("Could not convert ", i, " to OutOfQuotaPolicy"));
    }

    public static final int j(int i) {
        if (i == 0) {
            return 1;
        }
        int i2 = 2;
        if (i != 1) {
            if (i == 2) {
                return 3;
            }
            i2 = 4;
            if (i != 3) {
                if (i == 4) {
                    return 5;
                }
                if (i == 5) {
                    return 6;
                }
                throw new IllegalArgumentException(AbstractC1329Mu.g("Could not convert ", i, " to State"));
            }
        }
        return i2;
    }

    public static C1649Pw k(C1233Lw c1233Lw, long j, C4561gv1 c4561gv1, boolean z) {
        Long l = c1233Lw.c.e;
        Long l2 = (Long) ((InterfaceC0035Ai0) c4561gv1.a).a();
        if (l != null && l2 != null) {
            long jLongValue = l2.longValue() - l.longValue();
            KV1 kv1 = c1233Lw.c;
            if (jLongValue > kv1.b) {
                C1649Pw c1649PwL = l(c1233Lw, "stale", true, true);
                return new C1649Pw(c1649PwL.a, AbstractC6552oM.c0(c1649PwL.b, Collections.singletonList(new C2685Zv("RING push ring's invite id=" + c1233Lw.a + " stale age=" + (l2.longValue() - l.longValue()) + "ms ttl=" + kv1.b + "ms" + (z ? " (judged late)" : "")))), c1649PwL.c);
            }
        }
        C1233Lw c1233LwE = C1233Lw.e(c1233Lw, null, null, false, 0L, false, 0L, false, false, false, 0L, false, 0L, null, 0L, false, 130815);
        int i = 4;
        InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) c4561gv1.b;
        boolean z2 = c1233LwE.k;
        String str = c1233LwE.a;
        if (z) {
            C2685Zv c2685Zv = new C2685Zv(AbstractC6079mb1.e("RING push ring's invite id=", str, " judged late: fresh"));
            if (!z2 || !((Boolean) interfaceC0035Ai0.a()).booleanValue()) {
                return new C1649Pw(c1233LwE, Collections.singletonList(c2685Zv), i);
            }
            C1649Pw c1649PwE = e(c1233LwE, j);
            return new C1649Pw(c1649PwE.a, AbstractC6552oM.c0(c1649PwE.b, Collections.singletonList(c2685Zv)), c1649PwE.c);
        }
        List listI = AbstractC6820pM.i(new C2581Yv(c1233LwE.b.a, str), new C2685Zv("RING push ring matched its invite id=".concat(str)));
        if (!z2 || !((Boolean) interfaceC0035Ai0.a()).booleanValue()) {
            return new C1649Pw(c1233LwE, listI, i);
        }
        C1649Pw c1649PwE2 = e(c1233LwE, j);
        return new C1649Pw(c1649PwE2.a, AbstractC6552oM.c0(c1649PwE2.b, listI), c1649PwE2.c);
    }

    public static C1649Pw l(C1233Lw c1233Lw, String str, boolean z, boolean z2) {
        C1026Jw c1026Jw = C1026Jw.a;
        Collection collectionF = z ? f(c1233Lw.b.a, c1233Lw.a, str, c1233Lw.c.f) : Q50.O;
        C2685Zv c2685Zv = new C2685Zv(AbstractC6079mb1.f("RING over id=", c1233Lw.a, " reason=", str, z2 ? " missed" : ""));
        boolean z3 = c1233Lw.c.f;
        return new C1649Pw(c1026Jw, AbstractC6552oM.c0(AbstractC6820pM.i(c2685Zv, new C2061Tv("ended", c1233Lw.a, str, z2, null, z3, z && !z3, 16)), collectionF), 4);
    }

    public static C6269nI0 m(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = C6269nI0.h;
        if (length < bArr2.length + 24) {
            throw new IllegalArgumentException(AbstractC1329Mu.g("too short (", bArr.length, " bytes)").toString());
        }
        int length2 = bArr2.length;
        for (int i = 0; i < length2; i++) {
            if (bArr[i] != C6269nI0.h[i]) {
                throw new IllegalArgumentException("not a laugh head".toString());
            }
        }
        byte[] bArr3 = C6269nI0.h;
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr, bArr3.length, bArr.length - bArr3.length).order(ByteOrder.LITTLE_ENDIAN);
        int i2 = byteBufferOrder.getInt();
        if (i2 != 2) {
            throw new IllegalArgumentException(AbstractC6494o8.j("version ", i2).toString());
        }
        int i3 = byteBufferOrder.getInt();
        int i4 = byteBufferOrder.getInt();
        int i5 = byteBufferOrder.getInt();
        if (1 > i3 || i3 >= 4097) {
            throw new IllegalArgumentException(AbstractC6494o8.j("dim ", i3).toString());
        }
        if (i4 != 0) {
            throw new IllegalArgumentException(AbstractC1329Mu.g("hidden ", i4, ": only a logistic head is read").toString());
        }
        if (1 > i5 || i5 >= 21) {
            throw new IllegalArgumentException(AbstractC6494o8.j("run ", i5).toString());
        }
        float f = byteBufferOrder.getFloat();
        float f2 = byteBufferOrder.getFloat();
        if (f <= 0.0f || f >= 1.0f || f2 < f) {
            throw new IllegalArgumentException(("bars " + f + " / " + f2).toString());
        }
        int i6 = (i3 + 1) * 4;
        if (byteBufferOrder.remaining() != i6) {
            throw new IllegalArgumentException((byteBufferOrder.remaining() + " bytes of weights, want " + i6).toString());
        }
        float[] fArr = new float[i3];
        for (int i7 = 0; i7 < i3; i7++) {
            fArr[i7] = byteBufferOrder.getFloat();
        }
        float f3 = byteBufferOrder.getFloat();
        for (int i8 = 0; i8 < i3; i8++) {
            float f4 = fArr[i8];
            if (Float.isInfinite(f4) || Float.isNaN(f4)) {
                throw new IllegalArgumentException("weights not finite".toString());
            }
        }
        if (!Float.isInfinite(f3) && !Float.isNaN(f3)) {
            return new C6269nI0(i3, i5, f, f2, fArr, f3);
        }
        throw new IllegalArgumentException("weights not finite".toString());
    }

    public static C1649Pw n(C1233Lw c1233Lw, String str, String str2) {
        C1026Jw c1026Jw = C1026Jw.a;
        Object obj = c1233Lw.b.a;
        KV1 kv1 = c1233Lw.c;
        boolean z = kv1.f;
        String str3 = c1233Lw.a;
        List listF = f(obj, str3, str, z);
        StringBuilder sbN = AbstractC0094Ax.n("RING refused id=", str3, " reason=", str, " ");
        sbN.append(str2);
        C2685Zv c2685Zv = new C2685Zv(sbN.toString());
        boolean z2 = kv1.f;
        return new C1649Pw(c1026Jw, AbstractC6552oM.c0(AbstractC6820pM.i(c2685Zv, new C2061Tv("refused", c1233Lw.a, str, false, null, z2, !z2, 24)), listF), 4);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0338  */
    /* JADX WARN: Code duplicated, block: B:129:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:130:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:133:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:18:0x0080  */
    /* JADX WARN: Code duplicated, block: B:20:0x0084  */
    /* JADX WARN: Code duplicated, block: B:23:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:24:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:263:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0720, code lost:
    
        if (defpackage.AbstractC2894ag3.b(r2.toString(), r1.toString()) != false) goto L210;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.C1649Pw o(defpackage.C1233Lw r78, defpackage.Hf3 r79, long r80, defpackage.C4561gv1 r82) {
        /*
            Method dump skipped, instruction units count: 1967
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.Ng3.o(Lw, Hf3, long, gv1):Pw");
    }

    public static C1649Pw p(C1233Lw c1233Lw, long j, C4561gv1 c4561gv1) {
        boolean z = c1233Lw.k;
        List list = null;
        int i = 6;
        KV1 kv1 = c1233Lw.c;
        if (!z) {
            if (!c1233Lw.m) {
                return j - c1233Lw.f > ((long) kv1.a) * 1000 ? l(c1233Lw, "no_answer", true, true) : new C1649Pw(c1233Lw, list, i);
            }
            if (j - c1233Lw.n > 60000) {
                return l(c1233Lw, c1233Lw.o.equals("relay") ? "relay_lost" : "error", true, true);
            }
            return new C1649Pw(c1233Lw, list, i);
        }
        boolean z2 = c1233Lw.g;
        if (z2 && ((Boolean) ((InterfaceC0035Ai0) c4561gv1.b).a()).booleanValue()) {
            return e(c1233Lw, j);
        }
        long j2 = j - c1233Lw.l;
        if (j2 <= 10000) {
            return new C1649Pw(c1233Lw, list, i);
        }
        String str = ((Boolean) ((InterfaceC0035Ai0) c4561gv1.b).a()).booleanValue() ? "invite" : "relay";
        C1233Lw c1233LwE = C1233Lw.e(c1233Lw, null, null, false, 0L, false, 0L, false, false, false, 0L, true, j, str, 0L, false, 99327);
        StringBuilder sb = new StringBuilder("RING answer failed id=");
        AbstractC0707Gu0.p(sb, c1233Lw.a, " why=", str, " invited=");
        sb.append(z2);
        sb.append(" waited=");
        sb.append(j2);
        sb.append("ms");
        return new C1649Pw(c1233LwE, AbstractC6820pM.i(new C2685Zv(sb.toString()), new C2061Tv("failed", c1233Lw.a, str, false, null, kv1.f, false, 88)), 4);
    }

    public static final int q(int i) {
        int iC = AbstractC0094Ax.C(i);
        if (iC == 0) {
            return 0;
        }
        if (iC == 1) {
            return 1;
        }
        if (iC == 2) {
            return 2;
        }
        if (iC == 3) {
            return 3;
        }
        if (iC == 4) {
            return 4;
        }
        if (iC == 5) {
            return 5;
        }
        throw new C6288nN();
    }

    public static final Object r(PU pu, Object obj, Object obj2, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        Object objJ;
        Object objE = AbstractC5957m73.e(pu, obj2);
        try {
            C0253Ck2 c0253Ck2 = new C0253Ck2(interfaceC4174fU, pu);
            if (interfaceC0555Fi0 instanceof AbstractC5337jp) {
                ZF2.d(2, interfaceC0555Fi0);
                objJ = interfaceC0555Fi0.j(obj, c0253Ck2);
            } else {
                objJ = AbstractC3162bg3.h(c0253Ck2, interfaceC0555Fi0, obj);
            }
            return objJ;
        } finally {
            AbstractC5957m73.b(pu, objE);
        }
    }
}
