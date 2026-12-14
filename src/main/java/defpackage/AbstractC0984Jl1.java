package defpackage;

import com.getmaya.android.agentic.ondevice.PocketTtsNative;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: Jl1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0984Jl1 {
    public static final Map a = PU0.g(new C5911ly1("text", 0), new C5911ly1("main", 1), new C5911ly1("flow", 2), new C5911ly1("decoder", 3));

    public static C1835Rq1 a(R60 r60, String str) {
        try {
            r60.d.k(str);
        } catch (Throwable unused) {
        }
        return new C1835Rq1(str);
    }

    public static C1627Pq1 b(long j, int i, String str) {
        String strNativeLastError = PocketTtsNative.nativeLastError(j);
        if (strNativeLastError == null) {
            strNativeLastError = "";
        }
        return new C1627Pq1(AbstractC1258Mc0.i(str, i, " ", " ", AbstractC5868ln2.p0(120, strNativeLastError)));
    }

    public static InterfaceC0776Hl1 c(S60 s60) {
        InterfaceC2043Tq1 c1627Pq1;
        String strLoad = PocketTtsNative.INSTANCE.load();
        if (strLoad != null) {
            return new C0568Fl1(new C1731Qq1(3, strLoad));
        }
        long jNativeNew = PocketTtsNative.nativeNew(2);
        if (jNativeNew == 0) {
            return new C0568Fl1(new C1627Pq1("no engine"));
        }
        try {
            if (s60 instanceof R60) {
                c1627Pq1 = f(jNativeNew, (R60) s60);
            } else {
                if (!(s60 instanceof Q60)) {
                    throw new C6288nN();
                }
                c1627Pq1 = d(jNativeNew, (Q60) s60);
            }
            if (c1627Pq1 == null) {
                P60 engine = s60.getEngine();
                int iNativeConfigure = PocketTtsNative.nativeConfigure(jNativeNew, 0.3f, -4.0f, -1, 1, 1, engine.a, engine.b, engine.c, 6);
                if (iNativeConfigure != 0) {
                    c1627Pq1 = b(jNativeNew, iNativeConfigure, "configure");
                } else {
                    int iNativeReady = PocketTtsNative.nativeReady(jNativeNew);
                    c1627Pq1 = iNativeReady != 0 ? b(jNativeNew, iNativeReady, "ready") : null;
                }
            }
        } catch (Throwable th) {
            c1627Pq1 = new C1627Pq1(th.getClass().getSimpleName());
        }
        if (c1627Pq1 == null) {
            return new C0672Gl1(new C0464El1(jNativeNew, s60.b(), s60.c()));
        }
        PocketTtsNative.nativeClose(jNativeNew);
        return new C0568Fl1(c1627Pq1);
    }

    public static InterfaceC2043Tq1 d(long j, Q60 q60) {
        for (String str : AbstractC1136Kx1.a) {
            String strE = e(q60, str);
            if (strE == null) {
                return new C1835Rq1(AbstractC3708dj.j(str, " is missing"));
            }
            int iNativeGraphFromFile = PocketTtsNative.nativeGraphFromFile(j, ((Number) PU0.d(str, a)).intValue(), strE);
            if (iNativeGraphFromFile != 0) {
                return b(j, iNativeGraphFromFile, str);
            }
        }
        String strE2 = e(q60, "tokenizer");
        if (strE2 == null) {
            return new C1835Rq1("the tokenizer is missing");
        }
        int iNativeTokenizerFromFile = PocketTtsNative.nativeTokenizerFromFile(j, strE2);
        if (iNativeTokenizerFromFile != 0) {
            return b(j, iNativeTokenizerFromFile, "tokenizer");
        }
        for (String str2 : AbstractC6552oM.j0(q60.a.f)) {
            String strE3 = e(q60, "voice/" + str2);
            if (strE3 == null) {
                return new C1835Rq1(AbstractC6079mb1.e("the ", str2, " voice is missing"));
            }
            int iNativeVoiceFromFile = PocketTtsNative.nativeVoiceFromFile(j, str2, strE3);
            if (iNativeVoiceFromFile <= 0) {
                return b(j, iNativeVoiceFromFile, "voice " + str2);
            }
        }
        return null;
    }

    public static final String e(Q60 q60, String str) {
        Object next;
        Iterator it = q60.a.c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC2894ag3.b(((C7058qE1) next).a, str));
        C7058qE1 c7058qE1 = (C7058qE1) next;
        if (c7058qE1 == null) {
            return null;
        }
        File file = new File(q60.b, c7058qE1.b);
        if (!file.isFile()) {
            file = null;
        }
        if (file != null) {
            return file.getAbsolutePath();
        }
        return null;
    }

    public static InterfaceC2043Tq1 f(long j, R60 r60) {
        if (!r60.b.isDirectory()) {
            return C1939Sq1.a;
        }
        A12 a12 = r60.a;
        String str = a12.a;
        InterfaceC0720Gx1 interfaceC0720Gx1 = r60.c;
        byte[] bArrB = interfaceC0720Gx1.b(str);
        if (bArrB == null) {
            return new C1419Nq1(interfaceC0720Gx1.a(a12.a));
        }
        try {
            for (String str2 : AbstractC1136Kx1.a) {
                InterfaceC2043Tq1 interfaceC2043Tq1G = g(j, r60, str2, bArrB);
                if (interfaceC2043Tq1G != null) {
                    Arrays.fill(bArrB, 0, bArrB.length, (byte) 0);
                    PocketTtsNative.nativeUnstage(j);
                    return interfaceC2043Tq1G;
                }
                int iNativeGraphFromStage = PocketTtsNative.nativeGraphFromStage(j, ((Number) PU0.d(str2, a)).intValue());
                if (iNativeGraphFromStage != 0) {
                    C1627Pq1 c1627Pq1B = b(j, iNativeGraphFromStage, str2);
                    Arrays.fill(bArrB, 0, bArrB.length, (byte) 0);
                    PocketTtsNative.nativeUnstage(j);
                    return c1627Pq1B;
                }
            }
            InterfaceC2043Tq1 interfaceC2043Tq1G2 = g(j, r60, "tokenizer", bArrB);
            if (interfaceC2043Tq1G2 != null) {
                Arrays.fill(bArrB, 0, bArrB.length, (byte) 0);
                PocketTtsNative.nativeUnstage(j);
                return interfaceC2043Tq1G2;
            }
            int iNativeTokenizerFromStage = PocketTtsNative.nativeTokenizerFromStage(j);
            if (iNativeTokenizerFromStage != 0) {
                C1627Pq1 c1627Pq1B2 = b(j, iNativeTokenizerFromStage, "tokenizer");
                Arrays.fill(bArrB, 0, bArrB.length, (byte) 0);
                PocketTtsNative.nativeUnstage(j);
                return c1627Pq1B2;
            }
            for (String str3 : AbstractC6552oM.j0(a12.g)) {
                InterfaceC2043Tq1 interfaceC2043Tq1G3 = g(j, r60, "voice/" + str3, bArrB);
                if (interfaceC2043Tq1G3 != null) {
                    Arrays.fill(bArrB, 0, bArrB.length, (byte) 0);
                    PocketTtsNative.nativeUnstage(j);
                    return interfaceC2043Tq1G3;
                }
                int iNativeVoiceFromStage = PocketTtsNative.nativeVoiceFromStage(j, str3);
                if (iNativeVoiceFromStage <= 0) {
                    C1627Pq1 c1627Pq1B3 = b(j, iNativeVoiceFromStage, "voice " + str3);
                    Arrays.fill(bArrB, 0, bArrB.length, (byte) 0);
                    PocketTtsNative.nativeUnstage(j);
                    return c1627Pq1B3;
                }
            }
            Arrays.fill(bArrB, 0, bArrB.length, (byte) 0);
            PocketTtsNative.nativeUnstage(j);
            return null;
        } catch (Throwable th) {
            Arrays.fill(bArrB, 0, bArrB.length, (byte) 0);
            PocketTtsNative.nativeUnstage(j);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0129  */
    /* JADX WARN: Code duplicated, block: B:60:0x0135  */
    /* JADX WARN: Code duplicated, block: B:61:0x0141  */
    /* JADX WARN: Instruction removed from duplicated block: B:61:0x0141, please report this as an issue */
    public static InterfaceC2043Tq1 g(long j, R60 r60, String str, byte[] bArr) {
        BufferedInputStream bufferedInputStream;
        Object nu1;
        C0512Ex1 c0512Ex1A = r60.a.a(str);
        if (c0512Ex1A == null) {
            return new C1835Rq1(AbstractC6079mb1.e("no ", str, " in the pack"));
        }
        File file = r60.b;
        String str2 = c0512Ex1A.b;
        File file2 = new File(file, str2);
        if (!file2.isFile()) {
            return a(r60, str2 + " is missing");
        }
        ByteBuffer byteBufferNativeStage = PocketTtsNative.nativeStage(j, c0512Ex1A.e);
        if (byteBufferNativeStage == null) {
            return new C1627Pq1("no memory for ".concat(str));
        }
        BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file2), 65536);
        try {
            bufferedInputStream = bufferedInputStream2;
            try {
                InterfaceC0408Dx1 interfaceC0408Dx1D = N53.d(bufferedInputStream2, bArr, r60.a.a + "/" + str, c0512Ex1A.e, new O2(byteBufferNativeStage, 21));
                AbstractC8254uh3.a(bufferedInputStream, null);
                if ((interfaceC0408Dx1D instanceof C0304Cx1) && byteBufferNativeStage.remaining() == 0) {
                    return null;
                }
                PocketTtsNative.nativeUnstage(j);
                C0200Bx1 c0200Bx1 = interfaceC0408Dx1D instanceof C0200Bx1 ? (C0200Bx1) interfaceC0408Dx1D : null;
                if (c0200Bx1 == null) {
                    return a(r60, str2 + " is short");
                }
                int i = c0200Bx1.a;
                int iC = AbstractC0094Ax.C(i);
                String str3 = c0200Bx1.b;
                switch (iC) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                        StringBuilder sbI = AbstractC6079mb1.i(str2, ": ");
                        sbI.append(AbstractC2951au1.n(i));
                        sbI.append(" ");
                        sbI.append(str3);
                        return a(r60, sbI.toString());
                    case 3:
                        try {
                            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                            FileInputStream fileInputStream = new FileInputStream(file2);
                            try {
                                byte[] bArr2 = new byte[65536];
                                while (true) {
                                    int i2 = fileInputStream.read(bArr2);
                                    if (i2 < 0) {
                                        AbstractC8254uh3.a(fileInputStream, null);
                                        nu1 = AbstractC0450Ei.D(messageDigest.digest(), "", null, null, C0880Il1.Q, 30);
                                        if (nu1 instanceof NU1) {
                                            nu1 = "";
                                        }
                                        if (((String) nu1).equals(c0512Ex1A.d)) {
                                            return new C1523Oq1(AbstractC3708dj.j(str2, " does not open with the key the server gave"));
                                        }
                                        return a(r60, str2 + " is not the pinned file");
                                    }
                                    messageDigest.update(bArr2, 0, i2);
                                    nu1 = new NU1(th);
                                    if (nu1 instanceof NU1) {
                                        nu1 = "";
                                    }
                                    if (((String) nu1).equals(c0512Ex1A.d)) {
                                        return new C1523Oq1(AbstractC3708dj.j(str2, " does not open with the key the server gave"));
                                    }
                                    return a(r60, str2 + " is not the pinned file");
                                }
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    AbstractC8254uh3.a(fileInputStream, th);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            nu1 = new NU1(th3);
                        }
                        break;
                    case 5:
                        return new C1627Pq1("no memory for ".concat(str));
                    case 7:
                        return new C1523Oq1(str3);
                    default:
                        throw new C6288nN();
                }
            } catch (Throwable th4) {
                th = th4;
                Throwable th5 = th;
                try {
                    throw th5;
                } catch (Throwable th6) {
                    AbstractC8254uh3.a(bufferedInputStream, th5);
                    throw th6;
                }
            }
        } catch (Throwable th7) {
            th = th7;
            bufferedInputStream = bufferedInputStream2;
        }
    }
}
