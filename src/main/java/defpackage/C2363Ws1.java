package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: Ws1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2363Ws1 {
    public static final C2363Ws1 a = new C2363Ws1();
    public static final A12 b = ZO2.a;
    public static final List c = ZO2.b;
    public static volatile int d = -1;
    public static final C2544Yl2 e;
    public static final ZN1 f;
    public static final C3639dU g;
    public static volatile C2020Tk2 h;
    public static final Set i;
    public static volatile C8747wZ j;
    public static ConnectivityManager k;
    public static Context l;
    public static InterfaceC1635Ps1 m;

    static {
        C1323Ms1 c1323Ms1 = C1323Ms1.a;
        C2544Yl2 c2544Yl2A = U63.a(c1323Ms1);
        e = c2544Yl2A;
        f = new ZN1(c2544Yl2A);
        g = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
        i = Collections.newSetFromMap(new ConcurrentHashMap());
        m = c1323Ms1;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0264 A[Catch: CancellationException -> 0x00f2, IOException -> 0x0408, TRY_LEAVE, TryCatch #12 {IOException -> 0x0408, blocks: (B:107:0x025e, B:109:0x0264), top: B:243:0x025e }] */
    /* JADX WARN: Code duplicated, block: B:120:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:138:0x033c  */
    /* JADX WARN: Code duplicated, block: B:148:0x035c  */
    /* JADX WARN: Code duplicated, block: B:171:0x039e  */
    /* JADX WARN: Code duplicated, block: B:249:0x02eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24, types: [long] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26, types: [long] */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r1v53 */
    /* JADX WARN: Type inference failed for: r1v57 */
    /* JADX WARN: Type inference failed for: r1v58 */
    /* JADX WARN: Type inference failed for: r1v59 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v60 */
    /* JADX WARN: Type inference failed for: r1v61 */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24, types: [long] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27, types: [long] */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:120:0x02dc -> B:273:0x02e5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(android.content.Context r33, defpackage.InterfaceC4174fU r34) {
        /*
            Method dump skipped, instruction units count: 1316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C2363Ws1.a(android.content.Context, fU):java.lang.Object");
    }

    public static int b(InterfaceC9102xs1 interfaceC9102xs1, EnumC0616Fx1 enumC0616Fx1, ArrayList arrayList) {
        boolean z = interfaceC9102xs1 instanceof C8834ws1;
        EnumC0616Fx1 enumC0616Fx2 = EnumC0616Fx1.O;
        if (z && enumC0616Fx1 == enumC0616Fx2) {
            return -1;
        }
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            C9370ys1 c9370ys1 = (C9370ys1) it.next();
            if (c9370ys1.a instanceof C8834ws1) {
                if (enumC0616Fx1 == enumC0616Fx2) {
                    if (c9370ys1.b != EnumC0616Fx1.P) {
                    }
                }
                return i2;
            }
            i2++;
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001f  */
    public static boolean c(Context context, String str) {
        Object nu1;
        boolean z;
        Context applicationContext = context.getApplicationContext();
        try {
            C7345rJ1 c7345rJ1 = C7345rJ1.a;
            AbstractC5030if3.f(C7345rJ1.b, null, 0, new C6274nJ1("plain pack deleted", null), 3);
        } catch (Throwable unused) {
        }
        File fileM = m(applicationContext);
        if (AbstractC9028xb3.f(str)) {
            File file = new File(fileM, str);
            try {
                nu1 = Boolean.valueOf(AbstractC3946ed0.h(file));
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj;
            }
            if (!((Boolean) nu1).booleanValue() || file.exists()) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        if (z) {
            AbstractC0094Ax.d(0, applicationContext, "ondevice_voice").remove("speed.".concat(str)).remove("late.".concat(str)).apply();
        }
        s("TTS-LOCAL plain pack " + str + " deleted ok=" + z);
        return z;
    }

    public static ArrayList e(Context context, InterfaceC0720Gx1 interfaceC0720Gx1) {
        List<A12> list = c;
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        for (A12 a12 : list) {
            arrayList.add(new C9370ys1(j(p(context, a12), a12), interfaceC0720Gx1.a(a12.a)));
        }
        return arrayList;
    }

    public static A12 g() {
        A12 a12 = (A12) AbstractC6552oM.L(d, c);
        return a12 == null ? b : a12;
    }

    public static ArrayList h(Context context) {
        ArrayList arrayList = new ArrayList();
        for (C5911ly1 c5911ly1 : i(context)) {
            String str = (String) c5911ly1.O;
            File file = (File) c5911ly1.P;
            if (file.exists()) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (File file2 : fileArrListFiles) {
                        if (file2.isDirectory()) {
                            arrayList2.add(file2);
                        }
                    }
                    for (File file3 : AbstractC6552oM.k0(arrayList2, new C9086xo1(2))) {
                        arrayList.add(new C8030ts1(str, file3, n(file3)));
                    }
                } else if (file.exists()) {
                    arrayList.add(new C8030ts1(str, file, new C0284Cs1(AbstractC1329Mu.h("cannot list ", file.getName()))));
                }
            }
        }
        return arrayList;
    }

    public static ArrayList i(Context context) {
        Object nu1;
        File parentFile;
        File parentFile2;
        Context applicationContext = context.getApplicationContext();
        ArrayList arrayList = new ArrayList(2);
        try {
            nu1 = applicationContext.getExternalFilesDir(null);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        File file = (File) (nu1 instanceof NU1 ? null : nu1);
        if (file == null) {
            return arrayList;
        }
        arrayList.add(new C5911ly1("Android/data", new File(file, "voice-import")));
        File parentFile3 = file.getParentFile();
        if (parentFile3 != null && (parentFile = parentFile3.getParentFile()) != null && (parentFile2 = parentFile.getParentFile()) != null) {
            arrayList.add(new C5911ly1("Android/media", new File(new File(new File(parentFile2, "media"), applicationContext.getPackageName()), "voice-import")));
        }
        return arrayList;
    }

    public static InterfaceC9102xs1 j(File file, A12 a12) {
        Object nu1;
        boolean zIsDirectory = file.isDirectory();
        C8298us1 c8298us1 = C8298us1.a;
        if (!zIsDirectory) {
            return c8298us1;
        }
        List<C0512Ex1> list = a12.c;
        int i2 = 0;
        long length = 0;
        int i3 = 0;
        int i4 = 0;
        for (C0512Ex1 c0512Ex1 : list) {
            File file2 = new File(file, c0512Ex1.b);
            if (file2.isFile()) {
                i3++;
                length += file2.length();
                if (file2.length() != c0512Ex1.c) {
                    i4++;
                }
            }
        }
        try {
            File file3 = new File(file, ".verified");
            if (!file3.isFile()) {
                file3 = null;
            }
            nu1 = file3 != null ? AbstractC5868ln2.s0(AbstractC3946ed0.m(file3)).toString() : null;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        String str = (String) (nu1 instanceof NU1 ? null : nu1);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            int i5 = 0;
            for (File file4 : fileArrListFiles) {
                if (AbstractC8011tn2.l(file4.getName(), ".part", false)) {
                    i5++;
                }
            }
            i2 = i5;
        }
        if (i3 == 0 && i2 == 0 && str == null) {
            return c8298us1;
        }
        int size = list.size();
        String str2 = a12.h;
        if (i3 == size && i4 == 0 && AbstractC2894ag3.b(str, str2)) {
            return new C8834ws1(length);
        }
        return new C8566vs1(length, AbstractC2894ag3.b(str, str2) ? 2 : 1, i3 + " of " + list.size() + " files" + (i4 > 0 ? AbstractC1329Mu.g(", ", i4, " of the wrong size") : ""));
    }

    public static List l(File file) {
        C7325rE1 c7325rE1;
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return Q50.O;
        }
        ArrayList arrayList = new ArrayList();
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory() && !AbstractC8011tn2.l(file2.getName(), ".importing", false)) {
                arrayList.add(file2);
            }
        }
        List<File> listK0 = AbstractC6552oM.k0(arrayList, new C9086xo1(3));
        ArrayList arrayList2 = new ArrayList();
        for (File file3 : listK0) {
            InterfaceC0492Es1 interfaceC0492Es1N = n(file3);
            C0908Is1 c0908Is1 = null;
            C0388Ds1 c0388Ds1 = interfaceC0492Es1N instanceof C0388Ds1 ? (C0388Ds1) interfaceC0492Es1N : null;
            if (c0388Ds1 != null && (c7325rE1 = c0388Ds1.a) != null) {
                if (!AbstractC2894ag3.b(c7325rE1.a, file3.getName())) {
                    c7325rE1 = null;
                }
                if (c7325rE1 != null) {
                    c0908Is1 = new C0908Is1(c7325rE1, file3);
                }
            }
            if (c0908Is1 != null) {
                arrayList2.add(c0908Is1);
            }
        }
        return arrayList2;
    }

    public static File m(Context context) {
        return new File(new File(context.getApplicationContext().getFilesDir(), "voice_packs"), "plain");
    }

    public static InterfaceC0492Es1 n(File file) {
        C0076As1 c0076As1;
        Object nu1;
        boolean z;
        boolean zOptBoolean;
        InterfaceC1551Ox1 c1447Nx1;
        boolean zExists = file.exists();
        C0180Bs1 c0180Bs1 = C0180Bs1.a;
        if (!zExists || !file.isDirectory()) {
            return c0180Bs1;
        }
        File file2 = new File(file, "bundle.json");
        if (!file2.exists()) {
            return (!file.canRead() || file.listFiles() == null) ? new C0284Cs1(AbstractC1329Mu.h("cannot list ", file.getName())) : c0180Bs1;
        }
        long length = file2.length();
        C0076As1 c0076As2 = C0076As1.a;
        if (length > 65536) {
            return c0076As2;
        }
        try {
            try {
                JSONObject jSONObject = new JSONObject(AbstractC3946ed0.m(file2));
                if (AbstractC2894ag3.b(jSONObject.optString("schema"), "maya-voice-pack-plain-1")) {
                    String strOptString = jSONObject.optString("id");
                    if (AbstractC9028xb3.f(strOptString)) {
                        String strP0 = AbstractC5868ln2.p0(40, AbstractC5868ln2.s0(jSONObject.optString("label")).toString());
                        String str = strP0.length() == 0 ? strOptString : strP0;
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("files");
                        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0 && jSONArrayOptJSONArray.length() <= 64) {
                            ArrayList arrayList = new ArrayList();
                            int length2 = jSONArrayOptJSONArray.length();
                            int i2 = 0;
                            while (true) {
                                if (i2 >= length2) {
                                    c0076As1 = c0076As2;
                                    ArrayList arrayList2 = AbstractC1136Kx1.b;
                                    if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                                        Iterator it = arrayList2.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                String str2 = (String) it.next();
                                                if (!arrayList.isEmpty()) {
                                                    Iterator it2 = arrayList.iterator();
                                                    while (true) {
                                                        if (it2.hasNext()) {
                                                            if (AbstractC2894ag3.b(((C7058qE1) it2.next()).a, str2)) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            nu1 = null;
                                        }
                                    }
                                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("engine");
                                    int i3 = AbstractC9316yf3.i(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("max_tokens_per_chunk", 50) : 50, 8, 200);
                                    if (jSONObjectOptJSONObject != null) {
                                        z = false;
                                        zOptBoolean = jSONObjectOptJSONObject.optBoolean("pad_short_inputs", false);
                                    } else {
                                        z = false;
                                        zOptBoolean = false;
                                    }
                                    boolean zOptBoolean2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optBoolean("append_terminal_punctuation", z) : z;
                                    int iOptInt = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("sample_rate", 24000) : 24000;
                                    P60 p60 = new P60(i3, iOptInt, zOptBoolean, zOptBoolean2);
                                    if (iOptInt != 24000) {
                                        nu1 = null;
                                    } else {
                                        if (jSONObject.has("tone")) {
                                            try {
                                                c1447Nx1 = AbstractC6612oa3.e(jSONObject.opt("tone"));
                                            } catch (Exception e2) {
                                                c1447Nx1 = new C1447Nx1("unreadable: ".concat(e2.getClass().getSimpleName()));
                                            }
                                        } else {
                                            c1447Nx1 = C1239Lx1.a;
                                        }
                                        nu1 = new C7325rE1(strOptString, str, arrayList, p60, c1447Nx1);
                                    }
                                } else {
                                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i2);
                                    if (jSONObjectOptJSONObject2 != null) {
                                        String strOptString2 = jSONObjectOptJSONObject2.optString("role");
                                        String strOptString3 = jSONObjectOptJSONObject2.optString("file");
                                        c0076As1 = c0076As2;
                                        try {
                                            long jOptLong = jSONObjectOptJSONObject2.optLong("size", -1L);
                                            int length3 = strOptString2.length();
                                            if (1 <= length3 && length3 < 49) {
                                                int i4 = 0;
                                                while (true) {
                                                    if (i4 < strOptString2.length()) {
                                                        char cCharAt = strOptString2.charAt(i4);
                                                        if (('a' > cCharAt || cCharAt >= '{') && (('0' > cCharAt || cCharAt >= ':') && cCharAt != '/' && cCharAt != '_' && cCharAt != '-')) {
                                                        }
                                                        i4++;
                                                    } else if (!AbstractC8011tn2.u(strOptString2, "/", false) && !AbstractC8011tn2.l(strOptString2, "/", false) && !AbstractC5868ln2.x(strOptString2, "//", false) && AbstractC9028xb3.g(strOptString3) && jOptLong > 0 && jOptLong <= 1073741824) {
                                                        if (!arrayList.isEmpty()) {
                                                            Iterator it3 = arrayList.iterator();
                                                            while (true) {
                                                                if (it3.hasNext()) {
                                                                    C7058qE1 c7058qE1 = (C7058qE1) it3.next();
                                                                    if (!AbstractC2894ag3.b(c7058qE1.a, strOptString2) && !AbstractC2894ag3.b(c7058qE1.b, strOptString3)) {
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                            }
                                                        }
                                                        arrayList.add(new C7058qE1(strOptString2, strOptString3, jOptLong));
                                                        i2++;
                                                        c0076As2 = c0076As1;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            nu1 = new NU1(th);
                                        }
                                    }
                                    nu1 = null;
                                }
                            }
                        }
                    }
                    c0076As1 = c0076As2;
                    nu1 = null;
                } else {
                    c0076As1 = c0076As2;
                    nu1 = null;
                }
            } catch (Throwable th2) {
                th = th2;
                c0076As1 = c0076As2;
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            C7325rE1 c7325rE1 = (C7325rE1) nu1;
            if (c7325rE1 == null) {
                return c0076As1;
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : c7325rE1.c) {
                C7058qE1 c7058qE2 = (C7058qE1) obj;
                File file3 = new File(file, c7058qE2.b);
                if (!file3.isFile() || file3.length() != c7058qE2.c) {
                    arrayList3.add(obj);
                }
            }
            ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(arrayList3, 10));
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                arrayList4.add(((C7058qE1) it4.next()).b);
            }
            return arrayList4.isEmpty() ? new C0388Ds1(c7325rE1) : new C9638zs1(c7325rE1, arrayList4);
        } catch (IOException e3) {
            return new C0284Cs1(e3.getClass().getSimpleName());
        } catch (SecurityException e4) {
            return new C0284Cs1(e4.getClass().getSimpleName());
        }
    }

    public static File p(Context context, A12 a12) {
        return new File(new File(new File(context.getApplicationContext().getFilesDir(), "voice_packs"), "sealed"), a12.a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    public static String q(File file) {
        Object nu1;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[65536];
                while (true) {
                    int i2 = fileInputStream.read(bArr);
                    if (i2 < 0) {
                        break;
                    }
                    messageDigest.update(bArr, 0, i2);
                    nu1 = new NU1(th);
                    if (nu1 instanceof NU1) {
                        nu1 = "";
                    }
                    return (String) nu1;
                }
                AbstractC8254uh3.a(fileInputStream, null);
                nu1 = AbstractC0450Ei.D(messageDigest.digest(), "", null, null, C0880Il1.k0, 30);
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
        if (nu1 instanceof NU1) {
            nu1 = "";
        }
        return (String) nu1;
    }

    public static InterfaceC1635Ps1 r(InterfaceC9102xs1 interfaceC9102xs1, long j2) {
        if (interfaceC9102xs1.equals(C8298us1.a)) {
            return C1323Ms1.a;
        }
        if (interfaceC9102xs1 instanceof C8834ws1) {
            return new C1427Ns1(((C8834ws1) interfaceC9102xs1).a);
        }
        if (!(interfaceC9102xs1 instanceof C8566vs1)) {
            throw new C6288nN();
        }
        C8566vs1 c8566vs1 = (C8566vs1) interfaceC9102xs1;
        return new C1012Js1(c8566vs1.a, c8566vs1.b, j2, c8566vs1.c);
    }

    public static void s(String str) {
        try {
            AbstractC3806e6.c(str);
        } catch (Throwable unused) {
        }
    }

    public static long t(InterfaceC1635Ps1 interfaceC1635Ps1) {
        if (interfaceC1635Ps1 instanceof C1012Js1) {
            return ((C1012Js1) interfaceC1635Ps1).b;
        }
        if (interfaceC1635Ps1 instanceof C1219Ls1) {
            return ((C1219Ls1) interfaceC1635Ps1).c;
        }
        if (interfaceC1635Ps1 instanceof C1531Os1) {
            return ((C1531Os1) interfaceC1635Ps1).a;
        }
        if (interfaceC1635Ps1 instanceof C1116Ks1) {
            return ((C1116Ks1) interfaceC1635Ps1).a;
        }
        if (interfaceC1635Ps1 instanceof C1427Ns1) {
            return ((C1427Ns1) interfaceC1635Ps1).a;
        }
        if (interfaceC1635Ps1.equals(C1323Ms1.a)) {
            return 0L;
        }
        throw new C6288nN();
    }

    public static void u(File file) throws IOException {
        File file2 = new File(file, ".verified.tmp");
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            fileOutputStream.write(b.h.getBytes(SD.a));
            fileOutputStream.flush();
            try {
                fileOutputStream.getFD().sync();
            } catch (Throwable unused) {
            }
            AbstractC8254uh3.a(fileOutputStream, null);
            File file3 = new File(file, ".verified");
            file3.delete();
            if (!file2.renameTo(file3)) {
                throw new IOException("could not write the mark");
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8254uh3.a(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public final synchronized void d(Context context) {
        C2020Tk2 c2020Tk2 = h;
        if (c2020Tk2 != null) {
            if (!c2020Tk2.c()) {
                c2020Tk2 = null;
            }
            if (c2020Tk2 != null) {
                return;
            }
        }
        f(null);
        h = AbstractC5030if3.f(g, null, 0, new C1843Rs1(context.getApplicationContext(), null), 3);
    }

    public final synchronized boolean f(ConnectivityManager.NetworkCallback networkCallback) {
        C8747wZ c8747wZ = j;
        if (c8747wZ == null) {
            return false;
        }
        if (networkCallback != null && c8747wZ != networkCallback) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = k;
            if (connectivityManager != null) {
                connectivityManager.unregisterNetworkCallback(c8747wZ);
            }
        } catch (Throwable unused) {
        }
        j = null;
        k = null;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006a  */
    /* JADX WARN: Code duplicated, block: B:83:0x016c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x018b A[SYNTHETIC] */
    public final void k(Context context) {
        String strJ;
        String str;
        Set set;
        Object nu1;
        List list = c;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (p(context, (A12) it.next()).exists()) {
                    ArrayList arrayListE = e(context, C7833t8.a);
                    A12 a12 = b;
                    InterfaceC9102xs1 interfaceC9102xs1J = j(p(context, a12), a12);
                    int iB = b(interfaceC9102xs1J, C7833t8.d.a(a12.a), arrayListE);
                    d = iB;
                    int i2 = 0;
                    for (A12 a13 : c) {
                        int i3 = i2 + 1;
                        if (i2 != iB && p(context, a13).exists()) {
                            A12 a14 = b;
                            EnumC0616Fx1 enumC0616Fx1A = C7833t8.d.a(a14.a);
                            if ((interfaceC9102xs1J instanceof C8834ws1) && enumC0616Fx1A == EnumC0616Fx1.O) {
                                strJ = AbstractC1329Mu.h("replaced by ", a14.a);
                            } else if (((C9370ys1) arrayListE.get(i2)).a instanceof C8834ws1) {
                                strJ = iB >= 0 ? AbstractC3708dj.j(((A12) c.get(iB)).a, " speaks") : "key ".concat(((C9370ys1) arrayListE.get(i2)).b.name().toLowerCase(Locale.ROOT));
                            } else {
                                strJ = "not whole";
                            }
                            String str2 = strJ;
                            File fileP = p(context, a13);
                            if (fileP.exists()) {
                                Set set2 = i;
                                String str3 = a13.a;
                                if (set2.add(str3)) {
                                    try {
                                        String str4 = a13.a;
                                        String str5 = a13.h;
                                        String str6 = a14.a;
                                        String str7 = a14.h;
                                        InterfaceC8830wr1 interfaceC8830wr1B0 = C8770wd3.b0(C8770wd3.c0(context, str4), str5, C8770wd3.p(), AbstractC7404rY0.j());
                                        C8562vr1 c8562vr1 = interfaceC8830wr1B0 instanceof C8562vr1 ? (C8562vr1) interfaceC8830wr1B0 : null;
                                        if (c8562vr1 != null) {
                                            if (C8770wd3.b0(C8770wd3.c0(context, str6), str7, C8770wd3.p(), AbstractC7404rY0.j()) == null) {
                                                C8770wd3.S(context, str6, str7, c8562vr1);
                                            }
                                        }
                                    } catch (Throwable unused) {
                                    }
                                    try {
                                        context.getApplicationContext().getSharedPreferences("ondevice_voice", 0).edit().remove("speed.".concat(str3)).remove("late.".concat(str3)).apply();
                                    } catch (Throwable unused2) {
                                    }
                                    try {
                                        str = str3;
                                        set = set2;
                                        try {
                                            try {
                                                AbstractC5030if3.f(C7345rJ1.b, null, 0, new C5738lJ1(str, new C1591Ph1(this, a13, str2, fileP, 3), null), 3);
                                                nu1 = UG2.a;
                                            } catch (Throwable th) {
                                                th = th;
                                                nu1 = new NU1(th);
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            nu1 = new NU1(th);
                                            if (!(!(nu1 instanceof NU1))) {
                                                try {
                                                    AbstractC3946ed0.h(fileP);
                                                } catch (Throwable unused3) {
                                                }
                                                set.remove(str);
                                                s("TTS-LOCAL pack " + str + " removed: " + str2);
                                            }
                                            context = context;
                                            i2 = i3;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        str = str3;
                                        set = set2;
                                    }
                                    if (!(!(nu1 instanceof NU1))) {
                                        AbstractC3946ed0.h(fileP);
                                        set.remove(str);
                                        s("TTS-LOCAL pack " + str + " removed: " + str2);
                                    }
                                }
                            }
                        }
                        context = context;
                        i2 = i3;
                    }
                    return;
                }
            }
        }
        d = -1;
    }

    public final InterfaceC1635Ps1 o(Context context) {
        C2020Tk2 c2020Tk2;
        try {
            k(context.getApplicationContext());
        } catch (Throwable unused) {
        }
        C2544Yl2 c2544Yl2 = e;
        InterfaceC1635Ps1 interfaceC1635Ps1 = (InterfaceC1635Ps1) c2544Yl2.getValue();
        if ((interfaceC1635Ps1 instanceof C1116Ks1) && (c2020Tk2 = h) != null && c2020Tk2.c()) {
            return interfaceC1635Ps1;
        }
        if ((interfaceC1635Ps1 instanceof C1531Os1) && j != null) {
            return interfaceC1635Ps1;
        }
        A12 a12 = b;
        InterfaceC1635Ps1 interfaceC1635Ps1R = r(j(p(context, a12), a12), a12.f);
        if ((interfaceC1635Ps1 instanceof C1219Ls1) && !(interfaceC1635Ps1R instanceof C1427Ns1)) {
            return interfaceC1635Ps1;
        }
        c2544Yl2.getClass();
        c2544Yl2.j(null, interfaceC1635Ps1R);
        return interfaceC1635Ps1R;
    }
}
