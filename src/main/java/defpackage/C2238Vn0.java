package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: Vn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2238Vn0 {
    public static final C2238Vn0 a = new C2238Vn0();
    public static final C3208br2 b = new C3208br2(C2618Ze0.h0);
    public static final C3639dU c = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
    public static final C2544Yl2 d;
    public static final C2544Yl2 e;
    public static final HashMap f;
    public static volatile C5911ly1 g;

    static {
        C2544Yl2 c2544Yl2A = U63.a(R50.O);
        d = c2544Yl2A;
        e = c2544Yl2A;
        f = new HashMap();
    }

    public static final void a(Context context, String str) {
        try {
            m(context, str).delete();
            File[] fileArrListFiles = l(context, str).listFiles();
            if (fileArrListFiles != null) {
                ArrayList arrayList = new ArrayList();
                for (File file : fileArrListFiles) {
                    if (AbstractC8011tn2.l(file.getName(), ".part", false)) {
                        arrayList.add(file);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((File) it.next()).delete();
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00f2  */
    public static final Boolean b(String str, File file, long j, String str2, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        File file2;
        Throwable th;
        long jG;
        Throwable th2;
        Throwable th3;
        File file3;
        Object nu1;
        if (str2.length() > 0 && file.isFile() && (j <= 0 || file.length() == j)) {
            try {
                nu1 = n(file);
            } catch (Throwable th4) {
                nu1 = new NU1(th4);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            if (AbstractC2894ag3.b(nu1, str2)) {
                return Boolean.FALSE;
            }
        }
        File file4 = new File(file.getParentFile(), AbstractC3708dj.j(file.getName(), ".part"));
        try {
            C4273fq1 c4273fq1 = (C4273fq1) b.getValue();
            KT1 kt1 = new KT1();
            kt1.f("https://getmaya.online/models/guardian/" + str);
            GU1 gu1F = c4273fq1.b(kt1.a()).f();
            int i = gu1F.R;
            try {
                try {
                    if (i == 404) {
                        throw new IOException("not-on-server");
                    }
                    try {
                        if (!gu1F.c()) {
                            throw new IOException("HTTP " + i);
                        }
                        C6026mO1 c6026mO1 = gu1F.U;
                        if (c6026mO1 == null) {
                            throw new IOException("empty body");
                        }
                        if (c6026mO1.g() > 0) {
                            try {
                                jG = c6026mO1.g();
                            } catch (Throwable th5) {
                                th = th5;
                                file2 = file4;
                            }
                        } else {
                            jG = j;
                        }
                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                        InputStream inputStreamC = c6026mO1.c();
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file4);
                            try {
                                byte[] bArr = new byte[65536];
                                int i2 = -1;
                                long j2 = 0;
                                while (true) {
                                    AbstractC7981tg3.g(interfaceC4174fU.h());
                                    int i3 = inputStreamC.read(bArr);
                                    if (i3 < 0) {
                                        break;
                                    }
                                    try {
                                        fileOutputStream.write(bArr, 0, i3);
                                        messageDigest.update(bArr, 0, i3);
                                        file3 = file4;
                                        j2 += (long) i3;
                                        if (jG > 0) {
                                            try {
                                                int i4 = AbstractC9316yf3.i((int) ((((long) 100) * j2) / jG), 0, 99);
                                                if (i4 != i2) {
                                                    interfaceC0139Bi0.k(new Integer(i4));
                                                    i2 = i4;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                th3 = th;
                                                file2 = file3;
                                                try {
                                                    throw th3;
                                                } catch (Throwable th7) {
                                                    try {
                                                        AbstractC8254uh3.a(fileOutputStream, th3);
                                                        throw th7;
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        th2 = th;
                                                        try {
                                                            throw th2;
                                                        } catch (Throwable th9) {
                                                            AbstractC8254uh3.a(inputStreamC, th2);
                                                            throw th9;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        file4 = file3;
                                    } catch (Throwable th10) {
                                        th = th10;
                                        file3 = file4;
                                    }
                                }
                                File file5 = file4;
                                try {
                                    AbstractC8254uh3.a(fileOutputStream, null);
                                    try {
                                        AbstractC8254uh3.a(inputStreamC, null);
                                        if (j2 <= 0) {
                                            throw new IOException("zero bytes");
                                        }
                                        try {
                                            if (j > 0 && j2 != j) {
                                                throw new IOException("size " + j2 + " != " + j);
                                            }
                                            String strD = AbstractC0450Ei.D(messageDigest.digest(), "", null, null, C3169bi0.o0, 30);
                                            if (str2.length() > 0 && !strD.equals(str2)) {
                                                throw new IOException("checksum");
                                            }
                                            file.delete();
                                            if (!file5.renameTo(file)) {
                                                throw new IOException("could not install");
                                            }
                                            AbstractC8254uh3.a(gu1F, null);
                                            file5.delete();
                                            return Boolean.TRUE;
                                        } catch (Throwable th11) {
                                            th = th11;
                                            file2 = file5;
                                        }
                                    } catch (Throwable th12) {
                                        th = th12;
                                        file2 = file5;
                                        th = th;
                                    }
                                } catch (Throwable th13) {
                                    th = th13;
                                    file2 = file5;
                                    th2 = th;
                                    throw th2;
                                }
                            } catch (Throwable th14) {
                                file2 = file4;
                                th3 = th14;
                            }
                        } catch (Throwable th15) {
                            th = th15;
                            file2 = file4;
                        }
                    } catch (Throwable th16) {
                        th = th16;
                        file2 = file4;
                    }
                    th = th;
                    try {
                        throw th;
                    } catch (Throwable th17) {
                        AbstractC8254uh3.a(gu1F, th);
                        throw th17;
                    }
                } catch (Throwable th18) {
                    th = th18;
                }
            } catch (Throwable th19) {
                th = th19;
                file2.delete();
                throw th;
            }
        } catch (Throwable th20) {
            th = th20;
            file2 = file4;
        }
    }

    public static final void c(String str, AbstractC1718Qn0 abstractC1718Qn0) {
        Map mapSingletonMap;
        C2544Yl2 c2544Yl2 = d;
        Map map = (Map) c2544Yl2.getValue();
        if (map.isEmpty()) {
            mapSingletonMap = Collections.singletonMap(str, abstractC1718Qn0);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(str, abstractC1718Qn0);
            mapSingletonMap = linkedHashMap;
        }
        c2544Yl2.j(null, mapSingletonMap);
    }

    public static long d(Context context, String str) {
        C0457Ej2 c0457Ej2 = C0561Fj2.g;
        C1185Lj2 c1185Lj2K = C0457Ej2.k(str);
        if (c1185Lj2K == null) {
            return 0L;
        }
        long jE = e(context, c1185Lj2K.a);
        long jE2 = e(context, c1185Lj2K.b);
        if (jE <= 0 || jE2 <= 0) {
            return 0L;
        }
        return jE + jE2;
    }

    public static final long e(Context context, String str) {
        Object nu1;
        try {
            AssetFileDescriptor assetFileDescriptorOpenFd = context.getAssets().openFd(str);
            try {
                long length = assetFileDescriptorOpenFd.getLength();
                AbstractC8254uh3.a(assetFileDescriptorOpenFd, null);
                nu1 = Long.valueOf(length);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(assetFileDescriptorOpenFd, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            nu1 = new NU1(th3);
        }
        if (OU1.a(nu1) != null) {
            try {
                InputStream inputStreamOpen = context.getAssets().open(str);
                try {
                    long jAvailable = inputStreamOpen.available();
                    AbstractC8254uh3.a(inputStreamOpen, null);
                    nu1 = Long.valueOf(jAvailable);
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        AbstractC8254uh3.a(inputStreamOpen, th4);
                        throw th5;
                    }
                }
            } catch (Throwable th6) {
                nu1 = new NU1(th6);
            }
        }
        if (nu1 instanceof NU1) {
            nu1 = -1L;
        }
        return ((Number) nu1).longValue();
    }

    public static ArrayList f(Context context) throws IOException {
        InputStream inputStreamOpen = context.getAssets().open("guardian/models.json");
        try {
            String str = new String(AbstractC9048xf3.g(inputStreamOpen), SD.a);
            AbstractC8254uh3.a(inputStreamOpen, null);
            return C2342Wn0.a(str);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8254uh3.a(inputStreamOpen, th);
                throw th2;
            }
        }
    }

    public static AbstractC1718Qn0 h(Context context, String str) {
        long length;
        if (k(context, str)) {
            length = new File(l(context, str), "cohort.bin").length() + new File(l(context, str), "model.tflite").length();
        } else {
            length = 0;
        }
        long jD = d(context, str);
        if (length > 0) {
            return new C1510On0(length, false);
        }
        return jD > 0 ? new C1510On0(jD, true) : C1614Pn0.a;
    }

    public static C2544Yl2 j() {
        return e;
    }

    public static boolean k(Context context, String str) {
        File file = new File(l(context, str), "model.tflite");
        return m(context, str).isFile() && file.isFile() && file.length() > 0 && new File(l(context, str), "cohort.bin").isFile();
    }

    public static File l(Context context, String str) {
        return new File(new File(context.getApplicationContext().getFilesDir(), "guardian_models"), str);
    }

    public static File m(Context context, String str) {
        return new File(l(context, str), ".ok");
    }

    public static String n(File file) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[65536];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i < 0) {
                    AbstractC8254uh3.a(fileInputStream, null);
                    return AbstractC0450Ei.D(messageDigest.digest(), "", null, null, C3169bi0.p0, 30);
                }
                messageDigest.update(bArr, 0, i);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8254uh3.a(fileInputStream, th);
                throw th2;
            }
        }
    }

    public final synchronized void g(String str) {
        SD0 sd0 = (SD0) f.get(str);
        if (sd0 != null) {
            sd0.g(null);
        }
    }

    public final synchronized SD0 i(Context context, String str) {
        HashMap map = f;
        SD0 sd0 = (SD0) map.get(str);
        if (sd0 != null) {
            if (!sd0.c()) {
                sd0 = null;
            }
            if (sd0 != null) {
                return sd0;
            }
        }
        C2020Tk2 c2020Tk2F = AbstractC5030if3.f(c, null, 0, new C1926Sn0(null, context.getApplicationContext(), str), 3);
        map.put(str, c2020Tk2F);
        return c2020Tk2F;
    }
}
