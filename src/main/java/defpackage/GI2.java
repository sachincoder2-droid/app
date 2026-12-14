package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class GI2 {
    public final Context a;
    public final C2207Vf1 b;
    public final Q70 c;
    public final YD0 d;
    public final Executor e;
    public final InterfaceC2252Vq2 f;
    public final KI2 g;
    public final KI2 h;
    public final InterfaceC4662hI i;

    public GI2(Context context, C2207Vf1 c2207Vf1, Q70 q70, YD0 yd0, Executor executor, InterfaceC2252Vq2 interfaceC2252Vq2, KI2 ki2, KI2 ki3, InterfaceC4662hI interfaceC4662hI) {
        this.a = context;
        this.b = c2207Vf1;
        this.c = q70;
        this.d = yd0;
        this.e = executor;
        this.f = interfaceC2252Vq2;
        this.g = ki2;
        this.h = ki3;
        this.i = interfaceC4662hI;
    }

    /* JADX WARN: Code duplicated, block: B:207:0x055d A[Catch: IOException -> 0x05ce, TryCatch #18 {IOException -> 0x05ce, blocks: (B:205:0x0557, B:207:0x055d, B:210:0x0578, B:215:0x0589, B:217:0x058f, B:228:0x05ac, B:230:0x05b4, B:231:0x05be, B:199:0x053b, B:204:0x0554), top: B:300:0x0557 }] */
    /* JADX WARN: Code duplicated, block: B:208:0x0575  */
    /* JADX WARN: Code duplicated, block: B:210:0x0578 A[Catch: IOException -> 0x05ce, TryCatch #18 {IOException -> 0x05ce, blocks: (B:205:0x0557, B:207:0x055d, B:210:0x0578, B:215:0x0589, B:217:0x058f, B:228:0x05ac, B:230:0x05b4, B:231:0x05be, B:199:0x053b, B:204:0x0554), top: B:300:0x0557 }] */
    /* JADX WARN: Code duplicated, block: B:213:0x057e A[LOOP:6: B:88:0x0376->B:213:0x057e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:217:0x058f A[Catch: IOException -> 0x05ce, TRY_LEAVE, TryCatch #18 {IOException -> 0x05ce, blocks: (B:205:0x0557, B:207:0x055d, B:210:0x0578, B:215:0x0589, B:217:0x058f, B:228:0x05ac, B:230:0x05b4, B:231:0x05be, B:199:0x053b, B:204:0x0554), top: B:300:0x0557 }] */
    /* JADX WARN: Code duplicated, block: B:219:0x0598  */
    /* JADX WARN: Code duplicated, block: B:223:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:240:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:242:0x0612  */
    /* JADX WARN: Code duplicated, block: B:244:0x061c  */
    /* JADX WARN: Code duplicated, block: B:246:0x0628  */
    /* JADX WARN: Code duplicated, block: B:248:0x062d  */
    /* JADX WARN: Code duplicated, block: B:251:0x063c  */
    /* JADX WARN: Code duplicated, block: B:256:0x0675  */
    /* JADX WARN: Code duplicated, block: B:323:0x05dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:327:0x0655 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:328:0x064c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:344:0x0588 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:345:0x057d A[SYNTHETIC] */
    public final void a(C0674Gm c0674Gm, int i) {
        VE2 ve2;
        C6866pX1 c6866pX1;
        C8268ul c8268ul;
        String str;
        byte[] bArr;
        int i2;
        C3303cD c3303cD;
        int i3;
        C3036bD c3036bD;
        C7398rW2 c7398rW2;
        URL url;
        int i4;
        int i5;
        String str2;
        Integer numValueOf;
        String str3;
        IN in;
        int i6;
        C6866pX1 c6866pX2;
        Iterable iterable;
        int i7;
        long jMax;
        HashMap map;
        Iterator it;
        String str4;
        final GI2 gi2 = this;
        final C0674Gm c0674Gm2 = c0674Gm;
        final int i8 = 1;
        final int i9 = 0;
        VE2 ve2A = gi2.b.a(c0674Gm2.a);
        long j = 0;
        while (true) {
            InterfaceC2148Uq2 interfaceC2148Uq2 = new InterfaceC2148Uq2(gi2) { // from class: FI2
                public final /* synthetic */ GI2 P;

                {
                    this.P = gi2;
                }

                @Override // defpackage.InterfaceC2148Uq2
                public final Object b() {
                    Boolean bool;
                    switch (i9) {
                        case 0:
                            C0674Gm c0674Gm3 = c0674Gm2;
                            C6866pX1 c6866pX3 = (C6866pX1) this.P.c;
                            SQLiteDatabase sQLiteDatabaseC = c6866pX3.c();
                            sQLiteDatabaseC.beginTransaction();
                            try {
                                Long lD = C6866pX1.d(sQLiteDatabaseC, c0674Gm3);
                                if (lD == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor cursorRawQuery = c6866pX3.c().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lD.toString()});
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                        cursorRawQuery.close();
                                        bool = boolValueOf;
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                sQLiteDatabaseC.setTransactionSuccessful();
                                sQLiteDatabaseC.endTransaction();
                                return bool;
                            } catch (Throwable th2) {
                                sQLiteDatabaseC.endTransaction();
                                throw th2;
                            }
                        default:
                            C6866pX1 c6866pX4 = (C6866pX1) this.P.c;
                            c6866pX4.getClass();
                            return (Iterable) c6866pX4.g(new C1445Nx(9, c6866pX4, c0674Gm2));
                    }
                }
            };
            C6866pX1 c6866pX3 = (C6866pX1) gi2.f;
            if (!((Boolean) c6866pX3.y(interfaceC2148Uq2)).booleanValue()) {
                c6866pX3.y(new C5794lX1(gi2, j, c0674Gm2));
                return;
            }
            Iterable iterable2 = (Iterable) c6866pX3.y(new InterfaceC2148Uq2(gi2) { // from class: FI2
                public final /* synthetic */ GI2 P;

                {
                    this.P = gi2;
                }

                @Override // defpackage.InterfaceC2148Uq2
                public final Object b() {
                    Boolean bool;
                    switch (i8) {
                        case 0:
                            C0674Gm c0674Gm3 = c0674Gm2;
                            C6866pX1 c6866pX4 = (C6866pX1) this.P.c;
                            SQLiteDatabase sQLiteDatabaseC = c6866pX4.c();
                            sQLiteDatabaseC.beginTransaction();
                            try {
                                Long lD = C6866pX1.d(sQLiteDatabaseC, c0674Gm3);
                                if (lD == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor cursorRawQuery = c6866pX4.c().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lD.toString()});
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                        cursorRawQuery.close();
                                        bool = boolValueOf;
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                sQLiteDatabaseC.setTransactionSuccessful();
                                sQLiteDatabaseC.endTransaction();
                                return bool;
                            } catch (Throwable th2) {
                                sQLiteDatabaseC.endTransaction();
                                throw th2;
                            }
                        default:
                            C6866pX1 c6866pX5 = (C6866pX1) this.P.c;
                            c6866pX5.getClass();
                            return (Iterable) c6866pX5.g(new C1445Nx(9, c6866pX5, c0674Gm2));
                    }
                }
            });
            if (!iterable2.iterator().hasNext()) {
                return;
            }
            byte[] bArr2 = c0674Gm2.b;
            if (ve2A == null) {
                AbstractC5312ji3.r(c0674Gm2, "Uploader", "Unknown backend for %s, deleting event batch for it...");
                c8268ul = new C8268ul(3, -1L);
                ve2 = ve2A;
                c6866pX1 = c6866pX3;
            } else {
                ArrayList<C1086Kl> arrayList = new ArrayList();
                Iterator it2 = iterable2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((C4255fm) it2.next()).c);
                }
                String str5 = "proto";
                if ((bArr2 != null ? 1 : i9) != 0) {
                    InterfaceC4662hI interfaceC4662hI = gi2.i;
                    Objects.requireNonNull(interfaceC4662hI);
                    C5464kI c5464kI = (C5464kI) c6866pX3.y(new C8019tp2(interfaceC4662hI, 7));
                    C4561gv1 c4561gv1 = new C4561gv1();
                    c4561gv1.f = new HashMap();
                    c4561gv1.d = Long.valueOf(gi2.g.a());
                    c4561gv1.e = Long.valueOf(gi2.h.a());
                    c4561gv1.a = "GDT_CLIENT_METRICS";
                    B60 b60 = new B60("proto");
                    c5464kI.getClass();
                    DM1 dm1 = AbstractC8697wM1.a;
                    dm1.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        dm1.a(c5464kI, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    c4561gv1.c = new C2737a60(b60, byteArrayOutputStream.toByteArray());
                    arrayList.add(((C3303cD) ve2A).a(c4561gv1.f()));
                }
                C3303cD c3303cD2 = (C3303cD) ve2A;
                HashMap map2 = new HashMap();
                for (C1086Kl c1086Kl : arrayList) {
                    String str6 = c1086Kl.a;
                    if (map2.containsKey(str6)) {
                        ((List) map2.get(str6)).add(c1086Kl);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(c1086Kl);
                        map2.put(str6, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = map2.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entry = (Map.Entry) it3.next();
                    Iterator it4 = it3;
                    C1086Kl c1086Kl2 = (C1086Kl) ((List) entry.getValue()).get(0);
                    VM1 vm1 = VM1.O;
                    long jA = c3303cD2.f.a();
                    long jA2 = c3303cD2.e.a();
                    C0254Cl c0254Cl = new C0254Cl(new C6393nl(Integer.valueOf(c1086Kl2.b("sdk-version")), c1086Kl2.a("model"), c1086Kl2.a("hardware"), c1086Kl2.a("device"), c1086Kl2.a("product"), c1086Kl2.a("os-uild"), c1086Kl2.a("manufacturer"), c1086Kl2.a("fingerprint"), c1086Kl2.a("locale"), c1086Kl2.a("country"), c1086Kl2.a("mcc_mnc"), c1086Kl2.a("application_build")));
                    try {
                        numValueOf = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        numValueOf = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it5 = ((List) entry.getValue()).iterator();
                    while (it5.hasNext()) {
                        VE2 ve3 = ve2A;
                        C1086Kl c1086Kl3 = (C1086Kl) it5.next();
                        Iterator it6 = it5;
                        C2737a60 c2737a60 = c1086Kl3.c;
                        B60 b61 = c2737a60.a;
                        boolean zEquals = b61.equals(new B60(str5));
                        byte[] bArr3 = c2737a60.b;
                        if (zEquals) {
                            in = new IN();
                            in.d = bArr3;
                            str3 = str5;
                        } else {
                            str3 = str5;
                            if (b61.equals(new B60("json"))) {
                                String str7 = new String(bArr3, Charset.forName("UTF-8"));
                                IN in2 = new IN();
                                in2.e = str7;
                                in = in2;
                            } else {
                                c6866pX3 = c6866pX3;
                                if (Log.isLoggable("TRuntime.".concat("CctTransportBackend"), 5)) {
                                    b61.toString();
                                }
                            }
                            it5 = it6;
                            ve2A = ve3;
                            str5 = str3;
                            c6866pX3 = c6866pX3;
                        }
                        in.a = Long.valueOf(c1086Kl3.d);
                        in.c = Long.valueOf(c1086Kl3.e);
                        String str8 = (String) c1086Kl3.f.get("tz-offset");
                        in.f = Long.valueOf(str8 == null ? 0L : Long.valueOf(str8).longValue());
                        in.g = new C3185bm((EnumC4529gn1) EnumC4529gn1.O.get(c1086Kl3.b("net-type")), (EnumC4261fn1) EnumC4261fn1.O.get(c1086Kl3.b("mobile-subtype")));
                        Integer num = c1086Kl3.b;
                        if (num != null) {
                            in.b = num;
                        }
                        String strJ = ((Long) in.a) == null ? " eventTimeMs" : "";
                        if (((Long) in.c) == null) {
                            strJ = strJ.concat(" eventUptimeMs");
                        }
                        if (((Long) in.f) == null) {
                            strJ = AbstractC3708dj.j(strJ, " timezoneOffsetSeconds");
                        }
                        if (!strJ.isEmpty()) {
                            throw new IllegalStateException("Missing required properties:".concat(strJ));
                        }
                        arrayList4.add(new C2333Wl(((Long) in.a).longValue(), (Integer) in.b, ((Long) in.c).longValue(), (byte[]) in.d, (String) in.e, ((Long) in.f).longValue(), (C3185bm) ((AbstractC4797hn1) in.g)));
                        it5 = it6;
                        ve2A = ve3;
                        str5 = str3;
                        c6866pX3 = c6866pX3;
                    }
                    arrayList3.add(new C2437Xl(jA, jA2, c0254Cl, numValueOf, str2, arrayList4));
                    it3 = it4;
                    ve2A = ve2A;
                    str5 = str5;
                    c6866pX3 = c6866pX3;
                }
                ve2 = ve2A;
                c6866pX1 = c6866pX3;
                C8536vl c8536vl = new C8536vl(arrayList3);
                URL urlB = c3303cD2.d;
                if (bArr2 != null) {
                    try {
                        C1953Su c1953SuA = C1953Su.a(bArr2);
                        str = c1953SuA.b;
                        if (str == null) {
                            str = null;
                        }
                        String str9 = c1953SuA.a;
                        if (str9 != null) {
                            urlB = C3303cD.b(str9);
                        }
                    } catch (IllegalArgumentException unused3) {
                        c8268ul = new C8268ul(3, -1L);
                        bArr = bArr2;
                    }
                } else {
                    str = null;
                }
                try {
                    C7398rW2 c7398rW3 = new C7398rW2(14, str, urlB, c8536vl);
                    int i10 = 5;
                    while (true) {
                        URL url2 = (URL) c7398rW3.P;
                        if (Log.isLoggable("TRuntime.".concat("CctTransportBackend"), 4)) {
                            Objects.toString(url2);
                        }
                        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URL) c7398rW3.P).openConnection();
                        httpURLConnection.setConnectTimeout(30000);
                        httpURLConnection.setReadTimeout(c3303cD2.g);
                        httpURLConnection.setDoOutput(true);
                        httpURLConnection.setInstanceFollowRedirects(false);
                        httpURLConnection.setRequestMethod("POST");
                        httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.1.9 android/");
                        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
                        httpURLConnection.setRequestProperty("Content-Type", "application/json");
                        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
                        String str10 = (String) c7398rW3.R;
                        if (str10 != null) {
                            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str10);
                        }
                        try {
                            OutputStream outputStream = httpURLConnection.getOutputStream();
                            try {
                                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                                try {
                                    LS1 ls1 = c3303cD2.a;
                                    c3303cD = c3303cD2;
                                    try {
                                        AbstractC9356yp abstractC9356yp = (AbstractC9356yp) c7398rW3.Q;
                                        bArr = bArr2;
                                        try {
                                            j = j;
                                            try {
                                                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                                                try {
                                                    AE0 ae0 = (AE0) ls1.O;
                                                    iterable2 = iterable2;
                                                    try {
                                                        i3 = i10;
                                                        try {
                                                            NE0 ne0 = new NE0(bufferedWriter, ae0.O, ae0.P, ae0.Q, ae0.R);
                                                            ne0.f(abstractC9356yp);
                                                            ne0.h();
                                                            ne0.b.flush();
                                                            try {
                                                                gZIPOutputStream.close();
                                                                if (outputStream != null) {
                                                                    try {
                                                                        outputStream.close();
                                                                    } catch (C60 | IOException unused4) {
                                                                        AbstractC5312ji3.s("CctTransportBackend");
                                                                        c3036bD = new C3036bD(400, (URL) null, 0L);
                                                                    } catch (ConnectException | UnknownHostException unused5) {
                                                                        AbstractC5312ji3.s("CctTransportBackend");
                                                                        c7398rW2 = null;
                                                                        c3036bD = new C3036bD(500, (URL) null, 0L);
                                                                        url = (URL) c3036bD.c;
                                                                        if (url != null) {
                                                                            AbstractC5312ji3.r(url, "CctTransportBackend", "Following redirect to: %s");
                                                                            c7398rW3 = new C7398rW2(14, (String) c7398rW3.R, url, (C8536vl) ((AbstractC9356yp) c7398rW3.Q));
                                                                        } else {
                                                                            c7398rW3 = c7398rW2;
                                                                        }
                                                                        if (c7398rW3 != null) {
                                                                            i4 = 1;
                                                                            break;
                                                                        }
                                                                        i10 = i3 - 1;
                                                                        i4 = 1;
                                                                        if (i10 < 1) {
                                                                            break;
                                                                        }
                                                                        c3303cD2 = c3303cD;
                                                                        bArr2 = bArr;
                                                                        iterable2 = iterable2;
                                                                        j = j;
                                                                        i5 = c3036bD.a;
                                                                        if (i5 == 200) {
                                                                            c8268ul = new C8268ul(i4, c3036bD.b);
                                                                        } else {
                                                                            c8268ul = i5 >= 500 ? new C8268ul(2, -1L) : new C8268ul(2, -1L);
                                                                        }
                                                                        i2 = 2;
                                                                        i6 = c8268ul.a;
                                                                        if (i6 == i2) {
                                                                            c6866pX1.y(new TX(this, iterable2, c0674Gm, j));
                                                                            this.d.a(c0674Gm, i + 1, true);
                                                                            return;
                                                                        }
                                                                        c6866pX2 = c6866pX1;
                                                                        iterable = iterable2;
                                                                        c6866pX2.y(new C1445Nx(14, this, iterable));
                                                                        if (i6 == 1) {
                                                                            jMax = Math.max(j, c8268ul.b);
                                                                            if (bArr != null) {
                                                                                c6866pX2.y(new C8019tp2(this, 9));
                                                                            }
                                                                            i7 = 1;
                                                                        } else {
                                                                            long j2 = j;
                                                                            if (i6 == 4) {
                                                                                map = new HashMap();
                                                                                it = iterable.iterator();
                                                                                while (it.hasNext()) {
                                                                                    str4 = ((C4255fm) it.next()).c.a;
                                                                                    if (map.containsKey(str4)) {
                                                                                        map.put(str4, Integer.valueOf(((Integer) map.get(str4)).intValue() + 1));
                                                                                    } else {
                                                                                        map.put(str4, 1);
                                                                                    }
                                                                                }
                                                                                i7 = 1;
                                                                                c6866pX2.y(new C1445Nx(15, this, map));
                                                                            } else {
                                                                                i7 = 1;
                                                                            }
                                                                            jMax = j2;
                                                                        }
                                                                        j = jMax;
                                                                        i8 = i7;
                                                                        ve2A = ve2;
                                                                        i9 = 0;
                                                                        c0674Gm2 = c0674Gm;
                                                                        gi2 = this;
                                                                    }
                                                                }
                                                                try {
                                                                    int responseCode = httpURLConnection.getResponseCode();
                                                                    Integer numValueOf2 = Integer.valueOf(responseCode);
                                                                    if (Log.isLoggable("TRuntime.".concat("CctTransportBackend"), 4)) {
                                                                        String.format("Status Code: %d", numValueOf2);
                                                                    }
                                                                    AbstractC5312ji3.r(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                                                                    AbstractC5312ji3.r(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                                                                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                                                                        c3036bD = new C3036bD(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                                                                    } else if (responseCode != 200) {
                                                                        try {
                                                                            c3036bD = new C3036bD(responseCode, (URL) null, 0L);
                                                                        } catch (IOException unused6) {
                                                                            AbstractC5312ji3.s("CctTransportBackend");
                                                                            i2 = 2;
                                                                            c8268ul = new C8268ul(2, -1L);
                                                                            i6 = c8268ul.a;
                                                                            if (i6 == i2) {
                                                                                c6866pX1.y(new TX(this, iterable2, c0674Gm, j));
                                                                                this.d.a(c0674Gm, i + 1, true);
                                                                                return;
                                                                            }
                                                                            c6866pX2 = c6866pX1;
                                                                            iterable = iterable2;
                                                                            c6866pX2.y(new C1445Nx(14, this, iterable));
                                                                            if (i6 == 1) {
                                                                                jMax = Math.max(j, c8268ul.b);
                                                                                if (bArr != null) {
                                                                                    c6866pX2.y(new C8019tp2(this, 9));
                                                                                }
                                                                                i7 = 1;
                                                                            } else {
                                                                                long j3 = j;
                                                                                if (i6 == 4) {
                                                                                    map = new HashMap();
                                                                                    it = iterable.iterator();
                                                                                    while (it.hasNext()) {
                                                                                        str4 = ((C4255fm) it.next()).c.a;
                                                                                        if (map.containsKey(str4)) {
                                                                                            map.put(str4, 1);
                                                                                        } else {
                                                                                            map.put(str4, Integer.valueOf(((Integer) map.get(str4)).intValue() + 1));
                                                                                        }
                                                                                    }
                                                                                    i7 = 1;
                                                                                    c6866pX2.y(new C1445Nx(15, this, map));
                                                                                } else {
                                                                                    i7 = 1;
                                                                                }
                                                                                jMax = j3;
                                                                            }
                                                                            j = jMax;
                                                                            i8 = i7;
                                                                            ve2A = ve2;
                                                                            i9 = 0;
                                                                            c0674Gm2 = c0674Gm;
                                                                            gi2 = this;
                                                                        }
                                                                    } else {
                                                                        InputStream inputStream = httpURLConnection.getInputStream();
                                                                        try {
                                                                            InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                                                                            try {
                                                                                c3036bD = new C3036bD(responseCode, (URL) null, C2541Yl.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).a);
                                                                                if (gZIPInputStream != null) {
                                                                                    gZIPInputStream.close();
                                                                                }
                                                                                if (inputStream != null) {
                                                                                    inputStream.close();
                                                                                }
                                                                            } catch (Throwable th) {
                                                                                if (gZIPInputStream != null) {
                                                                                    try {
                                                                                        gZIPInputStream.close();
                                                                                    } catch (Throwable th2) {
                                                                                        th.addSuppressed(th2);
                                                                                    }
                                                                                }
                                                                                throw th;
                                                                            }
                                                                        } catch (Throwable th3) {
                                                                            if (inputStream != null) {
                                                                                try {
                                                                                    inputStream.close();
                                                                                } catch (Throwable th4) {
                                                                                    th3.addSuppressed(th4);
                                                                                }
                                                                            }
                                                                            throw th3;
                                                                        }
                                                                    }
                                                                    c7398rW2 = null;
                                                                    try {
                                                                        url = (URL) c3036bD.c;
                                                                        if (url != null) {
                                                                            AbstractC5312ji3.r(url, "CctTransportBackend", "Following redirect to: %s");
                                                                            c7398rW3 = new C7398rW2(14, (String) c7398rW3.R, url, (C8536vl) ((AbstractC9356yp) c7398rW3.Q));
                                                                        } else {
                                                                            c7398rW3 = c7398rW2;
                                                                        }
                                                                        if (c7398rW3 != null) {
                                                                            i4 = 1;
                                                                            break;
                                                                        }
                                                                        i10 = i3 - 1;
                                                                        i4 = 1;
                                                                        if (i10 < 1) {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        c3303cD2 = c3303cD;
                                                                        bArr2 = bArr;
                                                                        iterable2 = iterable2;
                                                                        j = j;
                                                                    } catch (IOException unused7) {
                                                                    }
                                                                } catch (IOException unused8) {
                                                                    AbstractC5312ji3.s("CctTransportBackend");
                                                                    i2 = 2;
                                                                    c8268ul = new C8268ul(2, -1L);
                                                                    i6 = c8268ul.a;
                                                                    if (i6 == i2) {
                                                                        c6866pX1.y(new TX(this, iterable2, c0674Gm, j));
                                                                        this.d.a(c0674Gm, i + 1, true);
                                                                        return;
                                                                    }
                                                                    c6866pX2 = c6866pX1;
                                                                    iterable = iterable2;
                                                                    c6866pX2.y(new C1445Nx(14, this, iterable));
                                                                    if (i6 == 1) {
                                                                        jMax = Math.max(j, c8268ul.b);
                                                                        if (bArr != null) {
                                                                            c6866pX2.y(new C8019tp2(this, 9));
                                                                        }
                                                                        i7 = 1;
                                                                    } else {
                                                                        long j4 = j;
                                                                        if (i6 == 4) {
                                                                            map = new HashMap();
                                                                            it = iterable.iterator();
                                                                            while (it.hasNext()) {
                                                                                str4 = ((C4255fm) it.next()).c.a;
                                                                                if (map.containsKey(str4)) {
                                                                                    map.put(str4, 1);
                                                                                } else {
                                                                                    map.put(str4, Integer.valueOf(((Integer) map.get(str4)).intValue() + 1));
                                                                                }
                                                                            }
                                                                            i7 = 1;
                                                                            c6866pX2.y(new C1445Nx(15, this, map));
                                                                        } else {
                                                                            i7 = 1;
                                                                        }
                                                                        jMax = j4;
                                                                    }
                                                                    j = jMax;
                                                                    i8 = i7;
                                                                    ve2A = ve2;
                                                                    i9 = 0;
                                                                    c0674Gm2 = c0674Gm;
                                                                    gi2 = this;
                                                                }
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                Throwable th6 = th;
                                                                if (outputStream != null) {
                                                                    try {
                                                                        outputStream.close();
                                                                    } catch (Throwable th7) {
                                                                        th6.addSuppressed(th7);
                                                                    }
                                                                }
                                                                throw th6;
                                                            }
                                                        } catch (Throwable th8) {
                                                            th = th8;
                                                            Throwable th9 = th;
                                                            try {
                                                                gZIPOutputStream.close();
                                                            } catch (Throwable th10) {
                                                                th9.addSuppressed(th10);
                                                            }
                                                            throw th9;
                                                        }
                                                    } catch (Throwable th11) {
                                                        th = th11;
                                                        i3 = i10;
                                                        Throwable th12 = th;
                                                        gZIPOutputStream.close();
                                                        throw th12;
                                                    }
                                                } catch (Throwable th13) {
                                                    th = th13;
                                                    iterable2 = iterable2;
                                                }
                                            } catch (Throwable th14) {
                                                th = th14;
                                                iterable2 = iterable2;
                                            }
                                        } catch (Throwable th15) {
                                            th = th15;
                                            iterable2 = iterable2;
                                            j = j;
                                        }
                                    } catch (Throwable th16) {
                                        th = th16;
                                        iterable2 = iterable2;
                                        j = j;
                                        bArr = bArr2;
                                    }
                                } catch (Throwable th17) {
                                    th = th17;
                                    c3303cD = c3303cD2;
                                    iterable2 = iterable2;
                                    j = j;
                                    bArr = bArr2;
                                }
                            } catch (Throwable th18) {
                                th = th18;
                                c3303cD = c3303cD2;
                                iterable2 = iterable2;
                                j = j;
                                bArr = bArr2;
                                i3 = i10;
                            }
                        } catch (C60 | IOException unused9) {
                            c3303cD = c3303cD2;
                            iterable2 = iterable2;
                            j = j;
                            bArr = bArr2;
                            i3 = i10;
                        } catch (ConnectException | UnknownHostException unused10) {
                            c3303cD = c3303cD2;
                            iterable2 = iterable2;
                            j = j;
                            bArr = bArr2;
                            i3 = i10;
                        }
                    }
                    i5 = c3036bD.a;
                    if (i5 == 200) {
                        c8268ul = new C8268ul(i4, c3036bD.b);
                    } else if (i5 >= 500 && i5 != 404) {
                        if (i5 == 400) {
                            try {
                                c8268ul = new C8268ul(4, -1L);
                            } catch (IOException unused11) {
                                AbstractC5312ji3.s("CctTransportBackend");
                                i2 = 2;
                                c8268ul = new C8268ul(2, -1L);
                            }
                        } else {
                            c8268ul = new C8268ul(3, -1L);
                        }
                    }
                    i2 = 2;
                } catch (IOException unused12) {
                    iterable2 = iterable2;
                    j = j;
                    bArr = bArr2;
                }
                i6 = c8268ul.a;
                if (i6 == i2) {
                    c6866pX1.y(new TX(this, iterable2, c0674Gm, j));
                    this.d.a(c0674Gm, i + 1, true);
                    return;
                }
                c6866pX2 = c6866pX1;
                iterable = iterable2;
                c6866pX2.y(new C1445Nx(14, this, iterable));
                if (i6 == 1) {
                    jMax = Math.max(j, c8268ul.b);
                    if (bArr != null) {
                        c6866pX2.y(new C8019tp2(this, 9));
                    }
                    i7 = 1;
                } else {
                    long j5 = j;
                    if (i6 == 4) {
                        map = new HashMap();
                        it = iterable.iterator();
                        while (it.hasNext()) {
                            str4 = ((C4255fm) it.next()).c.a;
                            if (map.containsKey(str4)) {
                                map.put(str4, 1);
                            } else {
                                map.put(str4, Integer.valueOf(((Integer) map.get(str4)).intValue() + 1));
                            }
                        }
                        i7 = 1;
                        c6866pX2.y(new C1445Nx(15, this, map));
                    } else {
                        i7 = 1;
                    }
                    jMax = j5;
                }
                j = jMax;
                i8 = i7;
                ve2A = ve2;
                i9 = 0;
                c0674Gm2 = c0674Gm;
                gi2 = this;
            }
            bArr = bArr2;
            i2 = 2;
            i6 = c8268ul.a;
            if (i6 == i2) {
                c6866pX1.y(new TX(this, iterable2, c0674Gm, j));
                this.d.a(c0674Gm, i + 1, true);
                return;
            }
            c6866pX2 = c6866pX1;
            iterable = iterable2;
            c6866pX2.y(new C1445Nx(14, this, iterable));
            if (i6 == 1) {
                jMax = Math.max(j, c8268ul.b);
                if (bArr != null) {
                    c6866pX2.y(new C8019tp2(this, 9));
                }
                i7 = 1;
            } else {
                long j6 = j;
                if (i6 == 4) {
                    map = new HashMap();
                    it = iterable.iterator();
                    while (it.hasNext()) {
                        str4 = ((C4255fm) it.next()).c.a;
                        if (map.containsKey(str4)) {
                            map.put(str4, 1);
                        } else {
                            map.put(str4, Integer.valueOf(((Integer) map.get(str4)).intValue() + 1));
                        }
                    }
                    i7 = 1;
                    c6866pX2.y(new C1445Nx(15, this, map));
                } else {
                    i7 = 1;
                }
                jMax = j6;
            }
            j = jMax;
            i8 = i7;
            ve2A = ve2;
            i9 = 0;
            c0674Gm2 = c0674Gm;
            gi2 = this;
        }
    }
}
